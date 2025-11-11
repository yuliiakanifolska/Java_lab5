package task4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class HtmlTagCounter {
    private HtmlTagCounter() {}

    private static final Pattern TAG_NAME = Pattern.compile(
            "<\\s*([A-Za-z][A-Za-z0-9:-]*)\\b"
    );

    public static Map<String, Integer> countTags(String url) throws Exception {
        if (url == null || url.isBlank()) throw new IllegalArgumentException("URL порожній");

        StringBuilder sb = new StringBuilder(64_000);
        URL u = new URL(url);
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(u.openStream(), StandardCharsets.UTF_8))) {
            char[] buf = new char[4096];
            int n;
            while ((n = br.read(buf)) != -1) {
                sb.append(buf, 0, n);
            }
        }

        String html = sb.toString();

        Map<String, Integer> counts = new HashMap<>();
        Matcher m = TAG_NAME.matcher(html);

        while (m.find()) {
            String name = m.group(1).toLowerCase();
            counts.merge(name, 1, Integer::sum);
        }
        return counts;
    }
}
