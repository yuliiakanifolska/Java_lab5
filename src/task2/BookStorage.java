package task2;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class BookStorage {
    private BookStorage() {}

    public static void save(List<Book> books, Path path) throws IOException {
        if (books == null) throw new IllegalArgumentException("books == null");
        if (path == null)  throw new IllegalArgumentException("path == null");

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path.toFile()))) {
            out.writeObject(new ArrayList<>(books));
        }
    }

    public static List<Book> load(Path path) throws IOException, ClassNotFoundException {
        if (path == null) throw new IllegalArgumentException("path == null");

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path.toFile()))) {
            Object obj = in.readObject();

            if (obj instanceof List<?> raw) {
                List<Book> result = new ArrayList<>();
                for (Object o : raw) {
                    if (o instanceof Book b) result.add(b);
                }
                return result;
            }
            return List.of();
        }
    }
}
