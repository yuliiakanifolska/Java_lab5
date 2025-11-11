package task4;
import java.io.*;
import java.nio.file.Path;

public final class TagStatsStorage {
    private TagStatsStorage() {}

    public static void save(TagStats stats, Path path) throws IOException {
        if (stats == null) throw new IllegalArgumentException("stats == null");
        if (path == null)  throw new IllegalArgumentException("path == null");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path.toFile()))) {
            out.writeObject(stats);
        }
    }

    public static TagStats load(Path path) throws IOException, ClassNotFoundException {
        if (path == null) throw new IllegalArgumentException("path == null");
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path.toFile()))) {
            Object obj = in.readObject();
            if (obj instanceof TagStats ts) return ts;
            return null;
        }
    }
}
