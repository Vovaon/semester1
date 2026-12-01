package practice13.homework;

import java.util.HashMap;
import java.util.Map;

public class Task1StudentGradeBook {
    public static void main(String[] args) {
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");

        System.out.println("================ 📝 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        System.out.println("Студент: " + book.getStudentName());

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)) {
            System.out.println("  ⚠️ Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.println();
        System.out.println("--- Стан до відсіву (5 предметів) ---");
        System.out.printf("  • Середній бал:      %.2f%n", book.getAverageGrade());
        String best = book.getBestSubject();
        System.out.println("  • Найкращий предмет: " + best + " (" + book.getGrade(best) + ")");
        System.out.println("  • Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        System.out.println();
        System.out.println("--- Очищення нескладених предметів (< 60) через Iterator ---");

        // Запам'ятовуємо, що буде видалено, лише для красивого виводу
        StringBuilder removedNames = new StringBuilder();
        for (Map.Entry<String, Integer> e : book.getGradesCopy().entrySet()) {
            if (e.getValue() < 60) {
                if (removedNames.length() > 0) removedNames.append(", ");
                removedNames.append(e.getKey());
            }
        }

        int removed = book.removeFailingSubjects(60);
        System.out.println("  🗑️ Видалено предметів: " + removed + " (" + removedNames + ")");
        System.out.println("  • Залишилось предметів: " + book.getGradesCopy().size());
        System.out.printf("  • Новий середній бал:   %.2f%n", book.getAverageGrade());

        System.out.println();
        System.out.println("--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("  Розмір copy після clear(): " + copy.size()
                + " | Розмір у журналі: " + book.getGradesCopy().size() + " ✅");
        System.out.println("================================================================");
    }
}