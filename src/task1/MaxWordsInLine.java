package task1;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MaxWordsInLine {

    private static final Pattern WORD = Pattern.compile(
            "[\\p{L}\\p{N}]+(?:[\\p{Pd}'’][\\p{L}\\p{N}]+)*"
    );

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.print("Введіть шлях до текстового файлу: ");
        String pathInput = sc.nextLine().trim();

        if (pathInput.isEmpty()) {
            System.out.println("Шлях до файлу не може бути порожнім.");
            return;
        }

        Path path = Paths.get(pathInput);
        String bestLine = null;
        int bestCount = -1;
        int bestLineNo = -1;

        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;

            while ((line = br.readLine()) != null) {
                lineNo++;

                int count = countWords(line);

                if (count > bestCount) {
                    bestCount = count;
                    bestLine = line;
                    bestLineNo = lineNo;
                }
            }

            if (bestLine == null) {
                System.out.println("Файл порожній або не містить рядків.");
            } else {
                System.out.println("Рядок з максимальною кількістю слів:");
                System.out.println("Номер рядка: " + bestLineNo);
                System.out.println("Кількість слів: " + bestCount);
                System.out.println("Текст рядка:");
                System.out.println(bestLine);
            }

        } catch (NoSuchFileException e) {
            System.out.println("Файл не знайдено: " + path.toAbsolutePath());
        } catch (SecurityException e) {
            System.out.println("Недостатньо прав доступу до файлу.");
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    private static int countWords(String line) {
        if (line == null || line.isBlank()) return 0;
        Matcher m = WORD.matcher(line);
        int count = 0;
        while (m.find()) {
            count++;
        }
        return count;
    }
}
