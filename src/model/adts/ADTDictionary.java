package model.adts;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ADTDictionary<K, V> implements IADTDictionary<K, V> {
    private final Map<K, V> map;

    public ADTDictionary() {
        map = new HashMap<>();
    }

    @Override
    public V get(K key) {
        return map.get(key);
    }

    @Override
    public void add(K key, V value) {
        map.put(key, value);
    }

    @Override
    public void remove(K key) {
        map.remove(key);
    }

    @Override
    public void update(K key, V value) { remove(key); add(key, value); }

    @Override
    public Map<K, V> getMap() {
        return map;
    }

    @Override
    public boolean isDefined(K key) {
        return map.containsKey(key);
    }

    @Override
    public Set<K> keys() { return map.keySet(); }

    @Override
    public IADTDictionary<K, V> deepCopy() {
        var copy = new ADTDictionary<K, V>();
        for (var key : map.keySet())
            copy.add(key, map.get(key));
        return copy;
    }
}
