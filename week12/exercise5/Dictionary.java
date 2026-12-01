import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Dictionary<K, V> {
    private final Map<K, V> entries = new HashMap<>();

    public V get(K key) {
        return entries.get(key);
    }

    public void put(K key, V value) {
        entries.put(key, value);
    }

    public boolean isEmpty() {
        return entries.isEmpty();
    }

    public Set<K> keys() {
        return entries.keySet();
    }

    public Collection<V> values() {
        return entries.values();
    }
}
