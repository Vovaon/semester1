package practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Ціна має бути більшою за 0");
        }
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{sku='" + sku + "', name='" + name + "', price=" + price + "}";
    }
}

class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty) {
        if (p != null && initialQty >= 0 && !catalog.containsKey(p.getSku())) {
            catalog.put(p.getSku(), p);
            stock.put(p.getSku(), initialQty);
            return true;
        }
        return false;
    }

    public boolean restock(String sku, int amount) {
        if (catalog.containsKey(sku) && amount > 0) {
            stock.put(sku, stock.getOrDefault(sku, 0) + amount);
            return true;
        }
        return false;
    }

    public boolean sell(String sku, int qty) {
        if (qty > 0 && stock.getOrDefault(sku, 0) >= qty) {
            stock.put(sku, stock.get(sku) - qty);
            return true;
        }
        return false;
    }

    public int removeOutOfStock() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0) {
                catalog.remove(entry.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue() {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            total += catalog.get(entry.getKey()).getPrice() * entry.getValue();
        }
        return total;
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }
}

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();

        Product p1 = new Product("SKU-1", "Ноутбук Lenovo", 28000.0);
        Product p2 = new Product("SKU-2", "Мишка Logitech", 1200.0);
        Product p3 = new Product("SKU-3", "Клавіатура Keychron", 3500.0);
        Product p4 = new Product("SKU-4", "Кабель USB-C", 250.0);

        warehouse.addProduct(p1, 3);
        warehouse.addProduct(p2, 5);
        warehouse.addProduct(p3, 2);
        warehouse.addProduct(p4, 4);

        System.out.println("================ 📦 СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        System.out.printf(Locale.US, "Початкова вартість складу (4 позиції): %.2f грн%n",
                warehouse.getTotalInventoryValue());

        System.out.println();
        System.out.println("--- Операції руху товарів ---");

        warehouse.restock("SKU-2", 3);
        System.out.println("  ➕ Поповнення SKU-2 (+3 шт.) -> залишок: "
                + warehouse.getStockCopy().get("SKU-2"));

        warehouse.sell("SKU-1", 1);
        System.out.println("  ✅ Продаж SKU-1 (-1 шт.)     -> залишок: "
                + warehouse.getStockCopy().get("SKU-1"));

        warehouse.sell("SKU-3", 2);
        System.out.println("  ✅ Продаж SKU-3 (-2 шт.)     -> залишок: "
                + warehouse.getStockCopy().get("SKU-3"));

        if (!warehouse.sell("SKU-4", 10)) {
            System.out.println("  ⚠️ Відхилено продаж SKU-4 (10 шт.) — на складі лише "
                    + warehouse.getStockCopy().get("SKU-4") + " шт.!");
        }

        warehouse.sell("SKU-4", 4);
        System.out.println("  ✅ Продаж SKU-4 (-4 шт.)     -> залишок: "
                + warehouse.getStockCopy().get("SKU-4"));

        System.out.println();
        System.out.println("--- Очищення нульових залишків через Iterator ---");

        StringBuilder removedSkus = new StringBuilder();
        for (Map.Entry<String, Integer> e : new TreeMap<>(warehouse.getStockCopy()).entrySet()) {
            if (e.getValue() == 0) {
                if (removedSkus.length() > 0) removedSkus.append(", ");
                removedSkus.append(e.getKey());
            }
        }

        int removed = warehouse.removeOutOfStock();
        System.out.println("  🗑️ Видалено позицій із залишком 0: " + removed + " (" + removedSkus + ")");

        HashMap<String, Integer> left = warehouse.getStockCopy();
        System.out.println("  • Активних позицій залишилось: " + left.size());

        Product[] all = {p1, p2, p3, p4};
        for (Product p : all) {
            if (left.containsKey(p.getSku())) {
                int qty = left.get(p.getSku());
                System.out.printf(Locale.US, "  • %s (%s): %d шт. x %.2f = %.2f грн%n",
                        p.getSku(), p.getName(), qty, p.getPrice(), qty * p.getPrice());
            }
        }

        System.out.printf(Locale.US, "  💰 Підсумкова вартість складу: %.2f грн%n",
                warehouse.getTotalInventoryValue());
        System.out.println("==============================================================");
    }
}