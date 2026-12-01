package practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

abstract class GameItem {
    private String id;
    private String name;
    private double unitWeight;

    public GameItem(String id, String name, double unitWeight) {
        if (unitWeight <= 0) {
            throw new IllegalArgumentException("Вага має бути більшою за 0");
        }
        this.id = id;
        this.name = name;
        this.unitWeight = unitWeight;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getUnitWeight() {
        return unitWeight;
    }

    public abstract String getCategory();
}

class ResourceItem extends GameItem {
    public ResourceItem(String id, String name, double unitWeight) {
        super(id, name, unitWeight);
    }

    @Override
    public String getCategory() {
        return "Ресурс";
    }
}

class CraftedItem extends GameItem {
    private int power;

    public CraftedItem(String id, String name, double unitWeight, int power) {
        super(id, name, unitWeight);
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    @Override
    public String getCategory() {
        return "Спорядження";
    }
}

class Recipe {
    private String recipeId;
    private CraftedItem result;
    private HashMap<String, Integer> ingredients = new HashMap<>();

    public Recipe(String recipeId, CraftedItem result) {
        this.recipeId = recipeId;
        this.result = result;
    }

    public void addIngredient(String itemId, int qty) {
        if (qty > 0) {
            ingredients.put(itemId, ingredients.getOrDefault(itemId, 0) + qty);
        }
    }

    public String getRecipeId() {
        return recipeId;
    }

    public CraftedItem getResult() {
        return result;
    }

    public HashMap<String, Integer> getIngredientsCopy() {
        return new HashMap<>(ingredients);
    }
}

class PlayerInventory {
    private HashMap<String, GameItem> catalog = new HashMap<>();
    private HashMap<String, Integer> quantities = new HashMap<>();
    private HashMap<String, Recipe> recipes = new HashMap<>();

    public void addItem(GameItem item, int count) {
        if (item == null || count <= 0) {
            return;
        }
        catalog.put(item.getId(), item);
        quantities.put(item.getId(), quantities.getOrDefault(item.getId(), 0) + count);
    }

    public void registerRecipe(Recipe recipe) {
        if (recipe != null) {
            recipes.put(recipe.getRecipeId(), recipe);
        }
    }

    public boolean canCraft(String recipeId) {
        Recipe recipe = recipes.get(recipeId);
        if (recipe == null) {
            return false;
        }
        for (Map.Entry<String, Integer> need : recipe.getIngredientsCopy().entrySet()) {
            if (quantities.getOrDefault(need.getKey(), 0) < need.getValue()) {
                return false;
            }
        }
        return true;
    }

    public boolean craft(String recipeId) {
        if (!canCraft(recipeId)) {
            return false;
        }
        Recipe recipe = recipes.get(recipeId);
        for (Map.Entry<String, Integer> need : recipe.getIngredientsCopy().entrySet()) {
            String id = need.getKey();
            quantities.put(id, quantities.getOrDefault(id, 0) - need.getValue());
        }
        addItem(recipe.getResult(), 1);
        return true;
    }

    public int cleanEmptySlots() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = quantities.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Double> getWeightByCategory() {
        HashMap<String, Double> result = new HashMap<>();
        for (Map.Entry<String, Integer> entry : quantities.entrySet()) {
            GameItem item = catalog.get(entry.getKey());
            String category = item.getCategory();
            double weight = item.getUnitWeight() * entry.getValue();
            result.put(category, result.getOrDefault(category, 0.0) + weight);
        }
        return result;
    }
    public HashMap<String, Integer> getQuantitiesCopy() {
        return new HashMap<>(quantities);
    }
}

public class Task5MinecraftCraftingHub {

    private static void tryCraft(PlayerInventory inv, Recipe recipe) {
        TreeMap<String, Integer> need = new TreeMap<>(recipe.getIngredientsCopy());
        HashMap<String, Integer> have = inv.getQuantitiesCopy();

        if (inv.craft(recipe.getRecipeId())) {
            StringBuilder used = new StringBuilder();
            for (Map.Entry<String, Integer> e : need.entrySet()) {
                if (used.length() > 0) used.append(", ");
                used.append(e.getKey()).append(" x").append(e.getValue());
            }
            CraftedItem r = recipe.getResult();
            System.out.println("  ✅ Скрафчено: " + r.getName() + " [Сила: " + r.getPower()
                    + "] (витрачено " + used + ")");
        } else {
            for (Map.Entry<String, Integer> e : need.entrySet()) {
                int owned = have.getOrDefault(e.getKey(), 0);
                if (owned < e.getValue()) {
                    System.out.println("  ❌ Неможливо скрафтити " + recipe.getRecipeId()
                            + ": не вистачає ресурсів (" + e.getKey() + " залишилось " + owned
                            + ", потрібно " + e.getValue() + ")");
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        PlayerInventory inv = new PlayerInventory();

        GameItem wood = new ResourceItem("WOOD", "Деревина", 0.5);
        GameItem iron = new ResourceItem("IRON", "Залізний злиток", 1.2);
        GameItem coal = new ResourceItem("COAL", "Вугілля", 0.3);
        CraftedItem sword = new CraftedItem("SWORD", "Залізний меч", 2.0, 45);
        CraftedItem torch = new CraftedItem("TORCH", "Смолоскип", 0.4, 10);

        inv.addItem(wood, 4);
        inv.addItem(iron, 3);
        inv.addItem(coal, 2);

        Recipe swordRecipe = new Recipe("R-SWORD", sword);
        swordRecipe.addIngredient("IRON", 2);
        swordRecipe.addIngredient("WOOD", 1);

        Recipe torchRecipe = new Recipe("R-TORCH", torch);
        torchRecipe.addIngredient("COAL", 2);
        torchRecipe.addIngredient("WOOD", 1);

        inv.registerRecipe(swordRecipe);
        inv.registerRecipe(torchRecipe);

        GameItem[] allItems = {wood, iron, coal, sword, torch};

        System.out.println("================ ⛏️ MINECRAFT: ІНВЕНТАР ТА КРАФТ-СТІЛ ⛏️ ================");
        System.out.println("--- 1. Крафт предметів ---");
        tryCraft(inv, swordRecipe);
        tryCraft(inv, swordRecipe);
        tryCraft(inv, torchRecipe);

        System.out.println();
        System.out.println("--- 2. Очищення порожніх слотів через Iterator ---");
        HashMap<String, Integer> before = inv.getQuantitiesCopy();
        StringBuilder emptyIds = new StringBuilder();
        for (Map.Entry<String, Integer> e : new TreeMap<>(before).entrySet()) {
            if (e.getValue() <= 0) {
                if (emptyIds.length() > 0) emptyIds.append(", ");
                emptyIds.append(e.getKey()).append(" -> ").append(e.getValue());
            }
        }
        int cleaned = inv.cleanEmptySlots();
        System.out.println("  🗑️ Очищено порожніх слотів: " + cleaned + " (" + emptyIds + ")");

        System.out.println();
        System.out.println("--- 3. Стан інвентаря ---");
        HashMap<String, Integer> now = inv.getQuantitiesCopy();
        for (GameItem item : allItems) {
            if (now.containsKey(item.getId())) {
                int qty = now.get(item.getId());
                System.out.printf(Locale.US, "  • %-13s %-16s %d шт. (%.2f кг)%n",
                        "[" + item.getCategory() + "]",
                        item.getName() + ":",
                        qty,
                        item.getUnitWeight() * qty);
            }
        }

        System.out.println();
        System.out.println("--- 4. Вага за категоріями (HashMap) ---");
        HashMap<String, Double> weights = inv.getWeightByCategory();
        String[] categories = {"Ресурс", "Спорядження"};
        double total = 0.0;
        for (String cat : categories) {
            double w = weights.getOrDefault(cat, 0.0);
            total += w;
            System.out.printf(Locale.US, "  • %-13s%.2f кг%n", cat + ":", w);
        }
        System.out.printf(Locale.US, "  🎒 Загальна вага рюкзака: %.2f кг%n", total);
        System.out.println("======================================================================");
    }
}
