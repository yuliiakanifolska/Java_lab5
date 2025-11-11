package task2;

import java.util.List;
import java.util.Scanner;

public class BookView {
    private final Scanner scanner = new Scanner(System.in);

    public int getUserChoice() {
        System.out.println("""
                МЕНЮ
                1. Список книг певного автора
                2. Список книг певного видавництва
                3. Список книг, виданих після певного року
                4. Відсортувати книги за видавництвами
                5. Вивести всі книги
                6. Зберегти книги у файл
                7. Завантажити книги з файлу
                0. Вихід
                """);
        System.out.print("Оберіть пункт меню: ");
        return readInt();
    }

    public String getAuthorInput() {
        System.out.print("Введіть автора: ");
        return scanner.nextLine();
    }

    public String getPublisherInput() {
        System.out.print("Введіть видавництво: ");
        return scanner.nextLine();
    }

    public int getYearInput() {
        System.out.print("Введіть рік: ");
        return readInt();
    }

    public String getFilePathInput() {
        System.out.print("Введіть шлях/назву файлу: ");
        return scanner.nextLine();
    }

    public void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Нічого не знайдено");
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    public void printMessage(String msg) {
        System.out.println(msg);
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Будь ласка, введіть число: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
