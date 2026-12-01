package hashmaps;

// Problem 4: Custom Hash Map using an array of linked lists (separate chaining)
// Average time for put/get/remove: O(1), worst case O(n) when many keys collide
public class CustomHashMap<K, V> {

    // Node of the linked list stored in every bucket
    private static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private static final int INITIAL_CAPACITY = 8;
    private static final double LOAD_FACTOR = 0.75;

    private Entry<K, V>[] buckets;
    private int size;

    @SuppressWarnings({"unchecked", "rawtypes"})
    public CustomHashMap() {
        buckets = (Entry<K, V>[]) new Entry[INITIAL_CAPACITY];
    }

    // Hash function: hashCode mapped to a valid bucket index
    private int hash(K key) {
        if (key == null) {
            return 0;
        }
        return (key.hashCode() & 0x7fffffff) % buckets.length;
    }

    // Insert or update
    public void put(K key, V value) {
        int index = hash(key);
        for (Entry<K, V> e = buckets[index]; e != null; e = e.next) {
            if (java.util.Objects.equals(e.key, key)) {
                e.value = value;              // key exists: update the value
                return;
            }
        }
        Entry<K, V> entry = new Entry<>(key, value);
        entry.next = buckets[index];          // insert at the head of the chain
        buckets[index] = entry;
        size++;
        if (size > buckets.length * LOAD_FACTOR) {
            resize();
        }
    }

    // Retrieve (null if the key is missing)
    public V get(K key) {
        for (Entry<K, V> e = buckets[hash(key)]; e != null; e = e.next) {
            if (java.util.Objects.equals(e.key, key)) {
                return e.value;
            }
        }
        return null;
    }

    public boolean containsKey(K key) {
        for (Entry<K, V> e = buckets[hash(key)]; e != null; e = e.next) {
            if (java.util.Objects.equals(e.key, key)) {
                return true;
            }
        }
        return false;
    }

    // Delete a key; returns true if it was present
    public boolean remove(K key) {
        int index = hash(key);
        Entry<K, V> prev = null;
        for (Entry<K, V> e = buckets[index]; e != null; prev = e, e = e.next) {
            if (java.util.Objects.equals(e.key, key)) {
                if (prev == null) {
                    buckets[index] = e.next;
                } else {
                    prev.next = e.next;
                }
                size--;
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    // Double the bucket array and re-hash all entries
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void resize() {
        Entry<K, V>[] old = buckets;
        buckets = (Entry<K, V>[]) new Entry[old.length * 2];
        size = 0;
        for (Entry<K, V> head : old) {
            for (Entry<K, V> e = head; e != null; e = e.next) {
                put(e.key, e.value);
            }
        }
    }

    public void printBuckets() {
        for (int i = 0; i < buckets.length; i++) {
            StringBuilder sb = new StringBuilder("Bucket " + i + ": ");
            for (Entry<K, V> e = buckets[i]; e != null; e = e.next) {
                sb.append("[").append(e.key).append("=").append(e.value).append("] ");
            }
            System.out.println(sb);
        }
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("apple", 10);
        map.put("banana", 20);
        map.put("cherry", 30);
        map.put("apple", 15);                 // update
        System.out.println("get apple  = " + map.get("apple"));
        System.out.println("get banana = " + map.get("banana"));
        System.out.println("get grape  = " + map.get("grape"));
        System.out.println("size = " + map.size());

        System.out.println("remove banana: " + map.remove("banana"));
        System.out.println("remove banana again: " + map.remove("banana"));
        System.out.println("contains banana: " + map.containsKey("banana"));

        // Add many keys to show collisions and resizing
        for (int i = 1; i <= 20; i++) {
            map.put("key" + i, i);
        }
        System.out.println("size after adding 20 keys = " + map.size());
        System.out.println("get key13 = " + map.get("key13"));
        map.printBuckets();
    }
}
