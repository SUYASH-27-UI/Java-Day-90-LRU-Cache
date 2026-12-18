
import java.util.LinkedHashMap;
import java.util.Map;

class LRUCache<K, V> extends LinkedHashMap<K, V> {

    private final int capacity;

    public LRUCache(int capacity) {
        super(capacity, 0.75f, true);

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be greater than zero."
            );
        }

        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(
            Map.Entry<K, V> eldest) {

        if (size() > capacity) {
            System.out.println(
                    "Evicted: " + eldest.getKey()
            );

            return true;
        }

        return false;
    }

    public void displayCache() {
        System.out.println("Current Cache: " + this);
    }
}

public class Main {

    public static void main(String[] args) {

        LRUCache<String, Integer> cache =
                new LRUCache<>(3);

        System.out.println("===== LRU CACHE SYSTEM =====");

        cache.put("A", 100);
        cache.put("B", 200);
        cache.put("C", 300);

        cache.displayCache();

        System.out.println("\nAccessing A:");
        System.out.println("Value: " + cache.get("A"));

        cache.displayCache();

        System.out.println("\nAdding D:");
        cache.put("D", 400);

        cache.displayCache();

        System.out.println("\nAccessing C:");
        System.out.println("Value: " + cache.get("C"));

        cache.displayCache();

        System.out.println("\nAdding E:");
        cache.put("E", 500);

        cache.displayCache();
    }
}
