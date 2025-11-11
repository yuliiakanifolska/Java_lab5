package task2;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class BookController {
    private final BookModel model;
    private final BookView view;

    public BookController(BookModel model, BookView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        int choice;
        do {
            choice = view.getUserChoice();
            switch (choice) {
                case 1 -> findByAuthor();
                case 2 -> findByPublisher();
                case 3 -> findAfterYear();
                case 4 -> sortByPublisher();
                case 5 -> view.printBooks(model.getBooks());
                case 6 -> saveBooks();
                case 7 -> loadBooks();
                case 0 -> view.printMessage("Вихід із програми");
                default -> view.printMessage("Невірний вибір, спробуйте ще раз");
            }
        } while (choice != 0);
    }

    private void findByAuthor() {
        String author = view.getAuthorInput();
        List<Book> result = model.findByAuthor(author);
        view.printBooks(result);
    }

    private void findByPublisher() {
        String publisher = view.getPublisherInput();
        List<Book> result = model.findByPublisher(publisher);
        view.printBooks(result);
    }

    private void findAfterYear() {
        int year = view.getYearInput();
        List<Book> result = model.findAfterYear(year);
        view.printBooks(result);
    }

    private void sortByPublisher() {
        List<Book> sorted = model.getSortedByPublisher();
        view.printBooks(sorted);
    }

    private void saveBooks() {
        String pathStr = view.getFilePathInput();
        if (pathStr == null || pathStr.isBlank()) {
            view.printMessage("Шлях/назва файлу не може бути порожнім.");
            return;
        }
        try {
            BookStorage.save(model.getBooks(), java.nio.file.Path.of(pathStr));
            view.printMessage("Книги збережено у файл: " + pathStr);
        } catch (FileNotFoundException e) {
            view.printMessage("Неможливо створити/відкрити файл: " + e.getMessage());
        } catch (SecurityException e) {
            view.printMessage("Недостатньо прав доступу для запису у файл.");
        } catch (IOException e) {
            view.printMessage("Помилка збереження: " + e.getMessage());
        }
    }

    private void loadBooks() {
        String pathStr = view.getFilePathInput();
        if (pathStr == null || pathStr.isBlank()) {
            view.printMessage("Шлях/назва файлу не може бути порожнім.");
            return;
        }
        try {
            List<Book> loaded = BookStorage.load(java.nio.file.Path.of(pathStr));
            if (loaded.isEmpty()) {
                view.printMessage("Файл порожній або не містить коректних записів task2.Book.");
                return;
            }
            model.setBooks(loaded);
            view.printMessage("Завантажено " + loaded.size() + " книги.");
        } catch (FileNotFoundException e) {
            view.printMessage("Файл не знайдено: " + pathStr);
        } catch (SecurityException e) {
            view.printMessage("Недостатньо прав доступу для читання файлу.");
        } catch (IOException e) {
            view.printMessage("Помилка читання: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            view.printMessage("Клас task2.Book недоступний при десеріалізації: " + e.getMessage());
        }
    }


}
