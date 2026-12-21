package collections;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;
    public LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(3);
        cache.put(1, "Java");
        cache.put(2, "Python");
        cache.put(3, "SQL");
        System.out.println("Initial Cache: " + cache);
        cache.get(1);
        cache.put(4, "HTML");
        System.out.println("After Adding New Record: " + cache);
        cache.get(3);
        cache.put(5, "CSS");
        System.out.println("Final Cache: " + cache);
    }
}
