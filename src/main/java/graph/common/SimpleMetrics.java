package graph.common;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class SimpleMetrics implements Metrics {
    private final ConcurrentHashMap<String, AtomicLong> map = new ConcurrentHashMap<>();
    private long start = System.nanoTime();

    @Override public void reset(){ map.clear(); start = System.nanoTime(); }
    @Override public void inc(String key){ map.computeIfAbsent(key,k->new AtomicLong()).incrementAndGet(); }
    @Override public void add(String key,long d){ map.computeIfAbsent(key,k->new AtomicLong()).addAndGet(d); }
    @Override public long get(String key){ return map.getOrDefault(key,new AtomicLong(0)).get(); }
    @Override public long timeNs(){ return System.nanoTime()-start; }
}
