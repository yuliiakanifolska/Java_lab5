package task3;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class CipherMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("""
                МЕНЮ
                1. Зашифрувати текстовий файл
                2. Дешифрувати текстовий файл
                0. Вихід
                """);
        System.out.print("Вибір: ");
        int choice = readInt(sc);
        if (choice == 0) {
            System.out.println("Вихід.");
            return;
        }

        System.out.print("Введіть шлях до вхідного файлу: ");
        Path src = Path.of(sc.nextLine().trim());

        System.out.print("Введіть шлях до вихідного файлу: ");
        Path dst = Path.of(sc.nextLine().trim());

        System.out.print("Введіть один ключовий символ: ");
        String keyStr = sc.nextLine();
        if (keyStr.isEmpty()) {
            System.out.println("Ключовий символ порожній.");
            return;
        }
        char key = keyStr.charAt(0);

        try {
            switch (choice) {
                case 1 -> encryptFile(src, dst, key);
                case 2 -> decryptFile(src, dst, key);
                default -> System.out.println("Невірний вибір.");
            }
        } catch (IOException e) {
            System.out.println("Помилка I/O: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Недостатньо прав доступу.");
        }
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

    private static void encryptFile(Path src, Path dst, char key) throws IOException {
        try (Reader in = Files.newBufferedReader(src, StandardCharsets.UTF_8);
             Writer out = new EncryptingWriter(Files.newBufferedWriter(dst, StandardCharsets.UTF_8), key)) {
            char[] buf = new char[4096];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
        }
        System.out.println("Зашифровано у: " + dst);
    }

    private static void decryptFile(Path src, Path dst, char key) throws IOException {
        try (Reader in = new DecryptingReader(Files.newBufferedReader(src, StandardCharsets.UTF_8), key);
             Writer out = Files.newBufferedWriter(dst, StandardCharsets.UTF_8)) {
            char[] buf = new char[4096];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
        }
        System.out.println("Дешифровано у: " + dst);
    }
}
