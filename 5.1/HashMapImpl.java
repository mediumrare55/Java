import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class HashMapImpl<V> implements HashMap<String, V> {
    private static final int TABLE_SIZE = 300007;
    private static final int A = 31;

    private static class Entry<T> {
        final String key;
        T value;

        Entry(String key, T value) {
            this.key = key;
            this.value = value;
        }
    }

    private final List<LinkedList<Entry<V>>> table = new ArrayList<>(TABLE_SIZE);

    public HashMapImpl() {
        for (int j = 0; j < TABLE_SIZE; j++) {
            table.add(new LinkedList<>());
        }
    }

    private long hashByString(String value) {
        long hash = 0;
        for (Character ch : value.toCharArray()) {
            hash = (hash * A + ch) % TABLE_SIZE;
        }
        return hash;
    }

    private LinkedList<Entry<V>> findBucket(String key) {
        return table.get((int) hashByString(key));
    }

    @Override
    public void put(String key, V value) {
        LinkedList<Entry<V>> bucket = findBucket(key);
        for (Entry<V> e : bucket) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        }
        bucket.add(new Entry<>(key, value));
    }

    @Override
    public V getValue(String key) {
        for (Entry<V> e : findBucket(key)) {
            if (e.key.equals(key)) {
                return e.value;
            }
        }
        return null;
    }

    @Override
    public V delete(String key) {
        Iterator<Entry<V>> it = findBucket(key).iterator();
        while (it.hasNext()) {
            Entry<V> e = it.next();
            if (e.key.equals(key)) {
                it.remove();
                return e.value;
            }
        }
        return null;
    }
}
