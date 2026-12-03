package practice14.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

enum District {
    VINEWOOD, DOWNTOWN, DEL_PERRO, GROVE_STREET
}

abstract class Vehicle {

    private final String licensePlate;
    private final String model;
    private final double basePrice;
    private final int topSpeed;
    private int durability;
    private boolean wanted;

    protected Vehicle(String licensePlate, String model, double basePrice,
                      int topSpeed, int durability, boolean wanted) {
        this.licensePlate = licensePlate;
        this.model = model;
        this.basePrice = basePrice;
        this.topSpeed = topSpeed;
        this.durability = durability;
        this.wanted = wanted;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public int getDurability() {
        return durability;
    }

    public boolean isWanted() {
        return wanted;
    }

    public abstract String getVehicleClass();

    public abstract int getEffectiveTopSpeed();

    public abstract double calculateMarketValue();
}

class SportsCar extends Vehicle {

    private int turboBonus;

    public SportsCar(String licensePlate, String model, double basePrice,
                     int topSpeed, int durability, boolean wanted, int turboBonus) {
        super(licensePlate, model, basePrice, topSpeed, durability, wanted);
        this.turboBonus = turboBonus;
    }

    public void installTurboUpgrade(int extraSpeed) {
        this.turboBonus += extraSpeed;
    }

    @Override
    public String getVehicleClass() {
        return "SportsCar";
    }

    @Override
    public int getEffectiveTopSpeed() {
        return getTopSpeed() + turboBonus;
    }

    @Override
    public double calculateMarketValue() {
        return getBasePrice() + turboBonus * 1500.0;
    }
}

class ArmoredVehicle extends Vehicle {

    private final int armorLevel;

    public ArmoredVehicle(String licensePlate, String model, double basePrice,
                          int topSpeed, int durability, boolean wanted, int armorLevel) {
        super(licensePlate, model, basePrice, topSpeed, durability, wanted);
        this.armorLevel = armorLevel;
    }

    @Override
    public String getVehicleClass() {
        return "ArmoredVehicle";
    }

    @Override
    public int getEffectiveTopSpeed() {
        return getTopSpeed();
    }

    @Override
    public double calculateMarketValue() {
        return getBasePrice() + armorLevel * 45000.0;
    }
}

class LosSantosGarage<K, T extends Vehicle> {

    private final LinkedHashMap<K, T> vehiclesByPlate = new LinkedHashMap<>();
    private final EnumMap<District, ArrayList<K>> districtSafehouses = new EnumMap<>(District.class);

    public LosSantosGarage() {
        for (District district : District.values()) {
            districtSafehouses.put(district, new ArrayList<>());
        }
    }

    public void parkVehicle(K plateKey, T vehicle, District district) {
        Objects.requireNonNull(plateKey, "plateKey не може бути null");
        Objects.requireNonNull(vehicle, "vehicle не може бути null");
        Objects.requireNonNull(district, "district не може бути null");
        vehiclesByPlate.put(plateKey, vehicle);
        districtSafehouses.get(district).add(plateKey);
    }

    public T findByPlate(K plateKey) {
        return vehiclesByPlate.get(plateKey);
    }

    public boolean upgradeSportsCarTurbo(K plateKey, int extraSpeed) {
        T vehicle = vehiclesByPlate.get(plateKey);
        if (vehicle instanceof SportsCar sc) {
            sc.installTurboUpgrade(extraSpeed);
            return true;
        }
        return false;
    }

    public TreeMap<Integer, String> getTopSpeedRanking() {
        TreeMap<Integer, String> ranking = new TreeMap<>(Collections.reverseOrder());
        for (T v : vehiclesByPlate.values()) {
            ranking.put(v.getEffectiveTopSpeed(), v.getLicensePlate() + " (" + v.getModel() + ")");
        }
        return ranking;
    }

    public int confiscateDestroyedOrWanted() {
        int removed = 0;
        Iterator<Map.Entry<K, T>> it = vehiclesByPlate.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, T> entry = it.next();
            T v = entry.getValue();
            if (v.getDurability() == 0 || v.isWanted()) {
                it.remove();
                for (ArrayList<K> plates : districtSafehouses.values()) {
                    plates.remove(entry.getKey());
                }
                removed++;
                if (v.getDurability() == 0) {
                    System.out.println("  🚨 [Iterator.remove] Списано розбите авто (міцність 0%): "
                            + entry.getKey() + " (" + v.getModel() + ")");
                } else {
                    System.out.println("  🚔 [Iterator.remove] Конфісковано авто в розшуку LSPD:   "
                            + entry.getKey() + " (" + v.getModel() + ")");
                }
            }
        }
        return removed;
    }

    public double calculateTotalFleetValue() {
        double total = 0;
        for (T v : vehiclesByPlate.values()) {
            total += v.calculateMarketValue();
        }
        return total;
    }

    public Map<K, T> getVehiclesSnapshot() {
        return new LinkedHashMap<>(vehiclesByPlate);
    }

    public Map<District, ArrayList<K>> getDistrictSafehouses() {
        return districtSafehouses;
    }
}

public class Task5GtaGarageAndHeistHub {

    private static String money(double value) {
        return "$" + String.format(Locale.US, "%,.2f", value).replace(',', ' ');
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("=============== 🏎 GTA: ЛОС-САНТОС — ГАРАЖ ТА ХАБ ПОГРАБУВАНЬ 🏎 ===============");

        LosSantosGarage<String, Vehicle> hub = new LosSantosGarage<>();

        System.out.println("[1. ПАРКУВАННЯ 5 АВТО У LINKEDHASHMAP ТА ОБЛІК ПО РАЙОНАХ В ENUMMAP]:");

        Vehicle v1 = new SportsCar("LS-001", "Pfister Comet SR", 1_145_000.0, 290, 95, false, 15);
        Vehicle v2 = new ArmoredVehicle("LS-002", "Karin Kuruma (Armored)", 698_000.0, 235, 100, false, 4);
        Vehicle v3 = new SportsCar("LS-003", "Pegassi Zentorno", 725_000.0, 310, 0, false, 20);
        Vehicle v4 = new ArmoredVehicle("LS-004", "HVY Insurgent Pick-Up", 1_795_000.0, 210, 88, true, 5);
        Vehicle v5 = new SportsCar("LS-005", "Grotti Itali GTO", 1_965_000.0, 318, 100, false, 10);

        Vehicle[] vehicles = {v1, v2, v3, v4, v5};
        District[] districts = {District.VINEWOOD, District.DOWNTOWN, District.DEL_PERRO,
                District.GROVE_STREET, District.VINEWOOD};

        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            hub.parkVehicle(v.getLicensePlate(), v, districts[i]);
            System.out.printf("  + %-14s %s | %-14s | %-22s | %d км/год | Міцність: %-3s | %s%s%n",
                    "[" + districts[i] + "]",
                    v.getLicensePlate(),
                    v.getVehicleClass(),
                    v.getModel(),
                    v.getEffectiveTopSpeed(),
                    v.getDurability() + "%",
                    money(v.calculateMarketValue()),
                    v.isWanted() ? " [WANTED!]" : "");
        }

        System.out.println();
        System.out.println("[2. МИТТЄВИЙ ПОШУК ЗА НОМЕРОМ (O(1)) ТА ТЮНІНГ У LOS SANTOS CUSTOMS]:");
        Vehicle found = hub.findByPlate("LS-001");
        System.out.println("  🔍 Знайдено за O(1): " + found.getLicensePlate() + " -> " + found.getModel()
                + " (поточна швидкість: " + found.getEffectiveTopSpeed() + " км/год)");
        hub.upgradeSportsCarTurbo("LS-001", 35);
        System.out.println("  🔧 Встановлено турбо-тюнінг (+35 км/год) на LS-001!");
        System.out.println("    Нова ефективна швидкість: " + found.getEffectiveTopSpeed()
                + " км/год | Нова вартість: " + money(found.calculateMarketValue()));

        System.out.println();
        System.out.println("  🏁 Динамічний рейтинг швидкості ДО зачистки — getTopSpeedRanking() (TreeMap, reverseOrder):");
        int place = 1;
        for (Map.Entry<Integer, String> e : hub.getTopSpeedRanking().entrySet()) {
            System.out.println("    #" + place++ + " | " + e.getKey() + " км/год — " + e.getValue());
        }

        System.out.println();
        System.out.println("[3. КОНФІСКАЦІЯ РОЗБИТИХ ТА РОЗШУКУВАНИХ АВТО ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = hub.confiscateDestroyedOrWanted();
        System.out.println("  Всього видалено: " + removed + " авто | Облік районів в EnumMap оновлено!");

        System.out.println();
        System.out.println("[4. ФІНАЛЬНИЙ СТАН АВТОПАРКУ ПІСЛЯ ЗАЧИСТКИ]:");
        Map<String, Vehicle> snapshot = hub.getVehiclesSnapshot();
        System.out.println("  Порядок паркування в гаражі (LinkedHashMap, " + snapshot.size() + " авто):");
        int index = 1;
        for (Vehicle v : snapshot.values()) {
            System.out.printf("    %d. %s | %-14s | %-22s | %d км/год | Вартість: %s%n",
                    index++,
                    v.getLicensePlate(),
                    v.getVehicleClass(),
                    v.getModel(),
                    v.getEffectiveTopSpeed(),
                    money(v.calculateMarketValue()));
        }

        System.out.println();
        System.out.println("  Облік схоронок по районах Лос-Сантоса (EnumMap):");
        for (Map.Entry<District, ArrayList<String>> e : hub.getDistrictSafehouses().entrySet()) {
            System.out.printf("    %-12s -> %d авто %s%n", e.getKey(), e.getValue().size(), e.getValue());
        }

        System.out.println();
        System.out.println("  Актуальний рейтинг швидкості — getTopSpeedRanking() (TreeMap, O(log n)):");
        place = 1;
        for (Map.Entry<Integer, String> e : hub.getTopSpeedRanking().entrySet()) {
            System.out.println("    #" + place++ + " | " + e.getKey() + " км/год — " + e.getValue());
        }

        System.out.println();
        System.out.println("  💰 Поліморфна загальна вартість готового до пограбування автопарку: "
                + money(hub.calculateTotalFleetValue()));
        System.out.println("=====================================================================================");
    }
}
