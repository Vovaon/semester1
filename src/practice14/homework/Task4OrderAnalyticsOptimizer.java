package practice14.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

record Order(String orderId, String category, double amount) {
}

record Payment(String orderId, double paidAmount) {
}

record ReconciliationResult(int matchedCount, int unpaidCount, int mismatchCount,
                            long operationsCount, double elapsedMs,
                            Map<String, Double> revenueByCategory) {
}

public class Task4OrderAnalyticsOptimizer {

    private static final int ORDERS_TOTAL = 10_000;
    private static final double EPS = 0.0001;

    private static final String[] CATEGORIES = {"Books", "Electronics", "Gaming", "Home"};
    private static final double[] PRICES = {100.0, 150.0, 200.0, 250.0};

    static ReconciliationResult reconcileNaiveO2(List<Order> orders, List<Payment> payments) {
        long start = System.nanoTime();
        long operationsCount = 0;
        int matched = 0;
        int unpaid = 0;
        int mismatch = 0;
        Map<String, Double> revenueByCategory = new HashMap<>();

        for (Order order : orders) {
            Payment found = null;
            for (Payment payment : payments) {
                operationsCount++;
                if (payment.orderId().equals(order.orderId())) {
                    found = payment;
                    break;
                }
            }
            if (found == null) {
                unpaid++;
            } else if (Math.abs(found.paidAmount() - order.amount()) > EPS) {
                mismatch++;
            } else {
                matched++;
                revenueByCategory.merge(order.category(), order.amount(), Double::sum);
            }
        }

        double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
        return new ReconciliationResult(matched, unpaid, mismatch, operationsCount, elapsedMs, revenueByCategory);
    }

    static ReconciliationResult reconcileFastON(List<Order> orders, List<Payment> payments) {
        long start = System.nanoTime();
        long operationsCount = 0;
        int matched = 0;
        int unpaid = 0;
        int mismatch = 0;
        Map<String, Double> revenueByCategory = new HashMap<>();

        Map<String, Payment> paymentIndex = new HashMap<>(payments.size() * 2);
        for (Payment payment : payments) {
            paymentIndex.put(payment.orderId(), payment);
            operationsCount++;
        }

        for (Order order : orders) {
            Payment found = paymentIndex.get(order.orderId());
            operationsCount++;
            if (found == null) {
                unpaid++;
            } else if (Math.abs(found.paidAmount() - order.amount()) > EPS) {
                mismatch++;
            } else {
                matched++;
                revenueByCategory.merge(order.category(), order.amount(), Double::sum);
            }
        }

        double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
        return new ReconciliationResult(matched, unpaid, mismatch, operationsCount, elapsedMs, revenueByCategory);
    }

    private static String categoryOf(int i) {
        return switch (i % 4) {
            case 0 -> "Books";
            case 1 -> "Electronics";
            case 2 -> "Gaming";
            default -> "Home";
        };
    }

    private static double priceOf(String category) {
        return switch (category) {
            case "Books" -> 100.0;
            case "Electronics" -> 150.0;
            case "Gaming" -> 200.0;
            default -> 250.0;
        };
    }

    private static String fmtInt(long value) {
        return String.format(Locale.US, "%,d", value).replace(',', ' ');
    }

    private static String fmtMoney(double value) {
        return String.format(Locale.US, "%,.2f", value).replace(',', ' ');
    }

    private static void printResult(ReconciliationResult r) {
        System.out.println("  Підтверджено (matched): " + fmtInt(r.matchedCount())
                + " | Неоплачено (unpaid): " + fmtInt(r.unpaidCount())
                + " | Розбіжність суми (mismatch): " + fmtInt(r.mismatchCount()));
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Order> orders = new ArrayList<>();
        List<Payment> payments = new ArrayList<>();

        for (int i = 1; i <= ORDERS_TOTAL; i++) {
            String category = categoryOf(i);
            double amount = priceOf(category);
            String id = String.format("ORD-%05d", i);
            orders.add(new Order(id, category, amount));

            if (i % 100 == 0) {
                continue;
            } else if (i % 200 == 55) {
                payments.add(new Payment(id, amount - 10.0));
            } else {
                payments.add(new Payment(id, amount));
            }
        }
        Collections.reverse(payments);

        System.out.println("=============== ОПТИМІЗАТОР ЗВІРКИ ЗАМОВЛЕНЬ І ОПЛАТ (O(n^2) vs O(n)) ===============");
        System.out.println("Згенеровано набір даних: " + fmtInt(orders.size()) + " замовлень | "
                + fmtInt(payments.size()) + " банківських оплат (у зворотному порядку)");

        System.out.println();
        System.out.println("[1. СПОСІБ 1 — НАЇВНИЙ ПІДХІД (LIST + ВКЛАДЕНІ ЦИКЛИ, O(n^2))]:");
        ReconciliationResult naive = reconcileNaiveO2(orders, payments);
        printResult(naive);
        System.out.println("  Кількість ітерацій/порівнянь: " + fmtInt(naive.operationsCount()));
        System.out.println("  Час виконання: " + String.format("%.2f", naive.elapsedMs()) + " мс");

        System.out.println();
        System.out.println("[2. СПОСІБ 2 — ОПТИМІЗОВАНИЙ ПІДХІД (ІНДЕКС HASHMAP, O(n))]:");
        ReconciliationResult fast = reconcileFastON(orders, payments);
        printResult(fast);
        System.out.println("  Кількість операцій (" + fmtInt(payments.size()) + " put + " + fmtInt(orders.size())
                + " get): " + fmtInt(fast.operationsCount()));
        System.out.println("  Час виконання: " + String.format("%.2f", fast.elapsedMs()) + " мс");

        boolean identical = naive.matchedCount() == fast.matchedCount()
                && naive.unpaidCount() == fast.unpaidCount()
                && naive.mismatchCount() == fast.mismatchCount()
                && naive.revenueByCategory().equals(fast.revenueByCategory());

        double opsRatio = naive.operationsCount() / (double) fast.operationsCount();
        double timeRatio = naive.elapsedMs() / fast.elapsedMs();

        System.out.println();
        System.out.println("[3. ПОРІВНЯЛЬНА ТАБЛИЦЯ ПРОДУКТИВНОСТІ ТА ВЕРИФІКАЦІЯ]:");
        System.out.println("  +--------------------------+------------+----------------+---------------+");
        System.out.println("  | Підхід                   | Складність | Операції       | Час (мс)      |");
        System.out.println("  +--------------------------+------------+----------------+---------------+");
        System.out.printf("  | %-24s | %-10s | %14s | %13s |%n",
                "Наївний (List, 2 цикли)", "O(n^2)", fmtInt(naive.operationsCount()),
                String.format("%.2f", naive.elapsedMs()));
        System.out.printf("  | %-24s | %-10s | %14s | %13s |%n",
                "Оптимізований (HashMap)", "O(n)", fmtInt(fast.operationsCount()),
                String.format("%.2f", fast.elapsedMs()));
        System.out.println("  +--------------------------+------------+----------------+---------------+");
        System.out.println("  Ідентичність результатів обох алгоритмів: " + String.valueOf(identical).toUpperCase()
                + " (" + fmtInt(fast.matchedCount()) + " / " + fmtInt(fast.unpaidCount()) + " / "
                + fmtInt(fast.mismatchCount()) + ")");
        System.out.println("  Скорочення кількості операцій: у " + String.format("%.2f", opsRatio)
                + " раза | Прискорення часу: у ~" + String.format("%.2f", timeRatio) + " раза");

        System.out.println();
        System.out.println("[4. ФІНАЛЬНА СУМА ПІДТВЕРДЖЕНИХ ОПЛАТ ЗА КАТЕГОРІЯМИ (HASHMAP<STRING, DOUBLE>, O(n))]:");
        String[] printOrder = {"Electronics", "Books", "Home", "Gaming"};
        double total = 0;
        for (String category : printOrder) {
            double revenue = fast.revenueByCategory().getOrDefault(category, 0.0);
            long count = Math.round(revenue / priceOf(category));
            total += revenue;
            System.out.printf("  - %-12s: %12s грн (%s оплачених замовлень)%n",
                    category, fmtMoney(revenue), fmtInt(count));
        }
        System.out.println("  ---------------------------------------------------------------");
        System.out.println("  РАЗОМ підтверджена виручка: " + fmtMoney(total) + " грн ("
                + fmtInt(fast.matchedCount()) + " замовлень)");
        System.out.println("=========================================================================================");
    }
}
