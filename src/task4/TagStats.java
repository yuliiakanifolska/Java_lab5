package task4;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class TagStats implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String url;
    private final Map<String, Integer> counts;
    private final LocalDateTime createdAt;

    public TagStats(String url, Map<String, Integer> counts) {
        this.url = url;
        this.counts = new LinkedHashMap<>(counts);
        this.createdAt = LocalDateTime.now();
    }

    public String getUrl() { return url; }
    public Map<String, Integer> getCounts() { return Collections.unmodifiableMap(counts); }
    public LocalDateTime getCreatedAt() { return createdAt; }
}

