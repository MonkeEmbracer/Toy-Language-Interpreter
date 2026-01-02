package model.adts;

import java.util.Map;
import java.util.Set;

public interface IADTDictionary<K, V> {
    V get(K key);

    void add(K key, V value);

    void remove(K key);

    void update(K key, V value);

    Map<K, V> getMap();

    boolean isDefined(K key);

    Set<K> keys();

    IADTDictionary<K, V> deepCopy();
}
