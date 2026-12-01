package practice13.homework;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

abstract class Account {
    private String iban;
    private String owner;
    protected double balance;

    public Account(String iban, String owner, double initialBalance) {
        this.iban = iban;
        this.owner = owner;
        this.balance = initialBalance;
    }

    public String getIban() {
        return iban;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public abstract boolean withdraw(double amount);

    public abstract String getAccountType();
}

class StandardAccount extends Account {
    public StandardAccount(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        double total = amount * 1.01; // комісія 1%
        if (amount > 0 && balance >= total) {
            balance -= total;
            return true;
        }
        return false;
    }

    @Override
    public String getAccountType() {
        return "Standard";
    }
}

class SavingsAccount extends Account {
    public SavingsAccount(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance - amount >= 1000.0) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}

class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();
    private HashMap<String, Integer> txCountByIban = new HashMap<>();

    public boolean openAccount(Account acc) {
        if (acc != null && !accounts.containsKey(acc.getIban())) {
            accounts.put(acc.getIban(), acc);
            txCountByIban.put(acc.getIban(), 0);
            return true;
        }
        return false;
    }

    public boolean transfer(String fromIban, String toIban, double amount) {
        if (!accounts.containsKey(fromIban) || !accounts.containsKey(toIban)
                || fromIban.equals(toIban)) {
            return false;
        }
        Account from = accounts.get(fromIban);
        Account to = accounts.get(toIban);

        if (from.withdraw(amount)) {
            to.deposit(amount);
            txCountByIban.put(fromIban, txCountByIban.getOrDefault(fromIban, 0) + 1);
            txCountByIban.put(toIban, txCountByIban.getOrDefault(toIban, 0) + 1);
            return true;
        }
        return false;
    }

    public int closeZeroBalanceAccounts() {
        int closed = 0;
        Iterator<Map.Entry<String, Account>> it = accounts.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Account> entry = it.next();
            if (entry.getValue().getBalance() == 0.0) {
                txCountByIban.remove(entry.getKey());
                it.remove();
                closed++;
            }
        }
        return closed;
    }

    public HashMap<String, Double> getBalanceByOwner() {
        HashMap<String, Double> result = new HashMap<>();
        for (Account acc : accounts.values()) {
            result.put(acc.getOwner(),
                    result.getOrDefault(acc.getOwner(), 0.0) + acc.getBalance());
        }
        return result;
    }

    public HashMap<String, Integer> getTxCountsCopy() {
        return new HashMap<>(txCountByIban);
    }
}

public class Task4BankAccountHub {
    public static void main(String[] args) {
        Bank bank = new Bank();

        Account a1 = new StandardAccount("UA-01", "Ірина", 5050.0);
        Account a2 = new SavingsAccount("UA-02", "Ірина", 3000.0);
        Account a3 = new StandardAccount("UA-03", "Богдан", 2000.0);
        Account a4 = new StandardAccount("UA-04", "Олег", 0.0);

        bank.openAccount(a1);
        bank.openAccount(a2);
        bank.openAccount(a3);
        bank.openAccount(a4);

        Account[] all = {a1, a2, a3, a4};

        System.out.println("================ 💳 БАНКІВСЬКА СИСТЕМА (HASHMAP + ООП) ================");
        System.out.println("--- Виконання переказів ---");

        if (bank.transfer("UA-01", "UA-03", 1000.0)) {
            System.out.println("  ✅ Переказ UA-01 -> UA-03 на 1000.00 грн виконано (з комісією 1%: списано 1010.00)");
        } else {
            System.out.println("  ❌ Відхилено переказ UA-01 -> UA-03 на 1000.00 грн");
        }

        if (bank.transfer("UA-02", "UA-03", 2500.0)) {
            System.out.println("  ✅ Переказ UA-02 -> UA-03 на 2500.00 грн виконано");
        } else {
            System.out.println("  ❌ Відхилено переказ UA-02 -> UA-03 на 2500.00 грн (порушення мін. залишку 1000.00)");
        }

        if (bank.transfer("UA-02", "UA-01", 1500.0)) {
            System.out.println("  ✅ Переказ UA-02 -> UA-01 на 1500.00 грн виконано (Savings: комісія 0%)");
        } else {
            System.out.println("  ❌ Відхилено переказ UA-02 -> UA-01 на 1500.00 грн");
        }

        System.out.println();
        System.out.println("--- Закриття порожніх рахунків через Iterator ---");

        Set<String> before = new TreeMap<>(bank.getTxCountsCopy()).keySet();
        Set<String> beforeCopy = new HashSet<>(before);
        int closed = bank.closeZeroBalanceAccounts();
        HashMap<String, Integer> txCounts = bank.getTxCountsCopy();

        StringBuilder closedIbans = new StringBuilder();
        for (String iban : new TreeMap<>(bank.getTxCountsCopy()).keySet().isEmpty()
                ? beforeCopy : new TreeMap<String, Integer>().keySet()) {
        }
        for (String iban : new TreeMap<String, Integer>(toMap(beforeCopy)).keySet()) {
            if (!txCounts.containsKey(iban)) {
                if (closedIbans.length() > 0) closedIbans.append(", ");
                closedIbans.append(iban);
            }
        }
        System.out.println("  🗑️ Закрито рахунків із балансом 0.00: " + closed + " (" + closedIbans + ")");

        System.out.println();
        System.out.println("--- Активні рахунки та лічильники операцій ---");
        for (Account acc : all) {
            if (txCounts.containsKey(acc.getIban())) {
                System.out.printf(Locale.US, "  • %s [%-8s | %s]: %.2f грн | Операції: %d%n",
                        acc.getIban(), acc.getAccountType(), acc.getOwner(),
                        acc.getBalance(), txCounts.get(acc.getIban()));
            }
        }

        System.out.println();
        System.out.println("--- Сумарний капітал по власниках (HashMap) ---");
        HashMap<String, Double> byOwner = bank.getBalanceByOwner();
        Set<String> printed = new HashSet<>();
        double totalFund = 0.0;
        for (Account acc : all) {
            String owner = acc.getOwner();
            if (byOwner.containsKey(owner) && printed.add(owner)) {
                System.out.printf(Locale.US, "  • %-8s%.2f грн%n", owner + ":", byOwner.get(owner));
            }
        }
        for (double v : byOwner.values()) {
            totalFund += v;
        }
        System.out.printf(Locale.US, "  💰 Загальний фонд банку: %.2f грн%n", totalFund);
        System.out.println("======================================================================");
    }

    private static Map<String, Integer> toMap(Set<String> keys) {
        Map<String, Integer> m = new TreeMap<>();
        for (String k : keys) {
            m.put(k, 0);
        }
        return m;
    }
}
