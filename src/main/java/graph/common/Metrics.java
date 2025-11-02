package graph.common;

public interface Metrics {
    void reset();
    void inc(String key);
    void add(String key, long delta);
    long get(String key);
    long timeNs();
}
