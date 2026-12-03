package practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Task1TaskPriorityBoard {

    enum Priority { LOW, MEDIUM, HIGH, CRITICAL }

    static void addTask(EnumMap<Priority, ArrayList<String>> board,
                        Priority priority, String task) {
        board.computeIfAbsent(priority, k -> new ArrayList<>()).add(task);
    }

    static int getTasksCount(EnumMap<Priority, ArrayList<String>> board,
                             Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removed = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            ArrayList<String> tasks = entry.getValue();
            Iterator<String> it = tasks.iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    removed++;
                    System.out.printf("  🗑 [%s]%s Видалено через Iterator.remove(): %s%n",
                            entry.getKey(),
                            " ".repeat(Math.max(1, 9 - entry.getKey().name().length())),
                            task);
                }
            }
        }
        return removed;
    }

    static void printBoard(EnumMap<Priority, ArrayList<String>> board) {
        for (Priority p : Priority.values()) {
            List<String> tasks = board.getOrDefault(p, new ArrayList<>());
            System.out.printf("  [%s]%s(%d шт.): [%s]%n",
                    p,
                    " ".repeat(Math.max(1, 10 - p.name().length())),
                    tasks.size(),
                    String.join(", ", tasks));
        }
    }

    static int totalTasks(EnumMap<Priority, ArrayList<String>> board) {
        int total = 0;
        for (Priority p : Priority.values()) {
            total += getTasksCount(board, p);
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("=============== ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ===============");

        EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

        addTask(board, Priority.LOW, "Оновити README проєкту");
        addTask(board, Priority.LOW, "Очистити старі логи [DONE]");

        addTask(board, Priority.MEDIUM, "Додати unit-тести для сервісу");
        addTask(board, Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");

        addTask(board, Priority.HIGH, "Оптимізувати SQL-запит");
        addTask(board, Priority.HIGH, "Виправити баг авторизації [DONE]");

        addTask(board, Priority.CRITICAL, "Усунути витік пам'яті на проді");
        addTask(board, Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:");
        printBoard(board);
        System.out.println("  Загальна кількість задач на дошці: " + totalTasks(board));

        System.out.println();
        System.out.println("[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        try {
            System.out.println("  ❌ Спроба виконати board.put(null, ...):");
            board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Перехоплено NullPointerException! EnumMap не дозволяє "
                    + "null-ключі (індексація за enum.ordinal()).");
        }

        System.out.println();
        System.out.println("[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = removeCompletedTasks(board);
        System.out.println("  Всього очищено виконаних задач: " + removed);

        System.out.println();
        System.out.println("[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        printBoard(board);
        System.out.println("  Залишилося активних задач: " + totalTasks(board));
    }
}