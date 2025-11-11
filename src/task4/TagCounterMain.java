package task4;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.*;
import java.util.Map.Entry;

public class TagCounterMain {
    private static TagStats lastStats = null;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        while (true) {
            System.out.println("""
                    ТЕГИ НА СТОРІНЦІ
                    1. Порахувати теги для URL
                    2. Зберегти останні результати у файл (серіалізація)
                    3. Завантажити результати з файлу і показати
                    0. Вихід
                    """);
            System.out.print("Вибір: ");
            int choice = readInt(sc);

            switch (choice) {
                case 0 -> {
                    System.out.println("Вихід.");
                    return;
                }
                case 1 -> handleCount(sc);
                case 2 -> handleSave(sc);
                case 3 -> handleLoad(sc);
                default -> System.out.println("Невірний вибір.");
            }
        }
    }

    private static void handleCount(Scanner sc) {
        System.out.print("Введіть URL (наприклад, https://example.com): ");
        String url = sc.nextLine().trim();
        if (url.isEmpty()) {
            System.out.println("URL порожній.");
            return;
        }
        try {
            Map<String, Integer> counts = HtmlTagCounter.countTags(url);
            lastStats = new TagStats(url, counts);
            printSortedLexAsc(counts);
            System.out.println();
            printSortedByFreqAsc(counts);
        } catch (IllegalArgumentException e) {
            System.out.println("Некоректний ввід: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Помилка завантаження/парсингу: " + e.getMessage());
        }
    }

    private static void handleSave(Scanner sc) {
        if (lastStats == null) {
            System.out.println("Немає результатів для збереження. Спочатку виконайте підрахунок (пункт 1).");
            return;
        }
        System.out.print("Введіть шлях/назву файлу для збереження (наприклад, tags.dat): ");
        String pathStr = sc.nextLine().trim();
        if (pathStr.isEmpty()) {
            System.out.println("Шлях порожній.");
            return;
        }
        try {
            TagStatsStorage.save(lastStats, Path.of(pathStr));
            System.out.println("Збережено: " + pathStr);
        } catch (IOException e) {
            System.out.println("Помилка збереження: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Недостатньо прав для запису: " + e.getMessage());
        }
    }

    private static void handleLoad(Scanner sc) {
        System.out.print("Введіть шлях/назву файлу для завантаження: ");
        String pathStr = sc.nextLine().trim();
        if (pathStr.isEmpty()) {
            System.out.println("Шлях порожній.");
            return;
        }
        try {
            TagStats loaded = TagStatsStorage.load(Path.of(pathStr));
            if (loaded == null) {
                System.out.println("Файл не містить об'єкта TagStats.");
                return;
            }
            lastStats = loaded;
            System.out.println("Завантажено результати для URL: " + loaded.getUrl());
            printSortedLexAsc(loaded.getCounts());
            System.out.println();
            printSortedByFreqAsc(loaded.getCounts());
        } catch (IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Клас TagStats недоступний: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Недостатньо прав для читання: " + e.getMessage());
        }
    }

    private static void printSortedLexAsc(Map<String, Integer> counts) {
        System.out.println("За назвою тега (лексикографічно, зростання)");
        counts.entrySet().stream()
                .sorted(Entry.comparingByKey())
                .forEach(e -> System.out.printf("%-15s : %d%n", e.getKey(), e.getValue()));
    }

    private static void printSortedByFreqAsc(Map<String, Integer> counts) {
        System.out.println("За частотою (зростання), потім за назвою");
        counts.entrySet().stream()
                .sorted(Comparator
                        .comparingInt(Entry<String, Integer>::getValue)
                        .thenComparing(Entry::getKey))
                .forEach(e -> System.out.printf("%-15s : %d%n", e.getKey(), e.getValue()));
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Будь ласка, введіть число: ");
            sc.next();
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }
}
