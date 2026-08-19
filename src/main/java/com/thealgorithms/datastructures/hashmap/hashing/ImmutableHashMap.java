package com.thealgorithms.datastructures.hashmap.hashing;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Immutable HashMap implementation using separate chaining.
 *
 * <p>This HashMap does not allow modification of existing instances.
 * Any update operation returns a new ImmutableHashMap.
 *
 * @param <K> key type
 * @param <V> value type
 */
public final class ImmutableHashMap<K, V> {
private static final Logger log = LoggerFactory.getLogger(ImmutableHashMap.class);

    private static final int DEFAULT_CAPACITY = 16;

    private final Node<K, V>[] table;
    private final int size;

    /**
     * Private constructor to enforce immutability.
     */
    private ImmutableHashMap(Node<K, V>[] table, int size) {
		log.debug(">>> Entering ImmutableHashMap(table={},size={})", table, size);
        this.table = table;
		log.debug("ImmutableHashMap(table={},size={}): this.table → {}", table, size, this.table);
        this.size = size;
		log.debug("<<< Exiting ImmutableHashMap(table={},size={})", table, size);
    }

    /**
     * Creates an empty ImmutableHashMap.
     *
     * @param <K> key type
     * @param <V> value type
     * @return empty ImmutableHashMap
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static <K, V> ImmutableHashMap<K, V> empty() {
		log.debug(">>> Entering empty()");
        Node<K, V>[] table = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
		log.debug("<<< Exiting empty()");
        return new ImmutableHashMap<>(table, 0);
    }

    /**
     * Returns a new ImmutableHashMap with the given key-value pair added.
     *
     * @param key key to add
     * @param value value to associate
     * @return new ImmutableHashMap instance
     */
    public ImmutableHashMap<K, V> put(K key, V value) {
		log.debug(">>> Entering put(key={},value={})", key, value);
        Node<K, V>[] newTable = table.clone();
        int index = hash(key);

        newTable[index] = new Node<>(key, value, newTable[index]);
		log.debug("<<< Exiting put(key={},value={})", key, value);
        return new ImmutableHashMap<>(newTable, size + 1);
    }

    /**
     * Retrieves the value associated with the given key.
     *
     * @param key key to search
     * @return value if found, otherwise null
     */
    public V get(K key) {
		log.debug(">>> Entering get(key={})", key);
        int index = hash(key);
        Node<K, V> current = table[index];
		log.debug("get(key={}): current → {}", key, current);

        while (current != null) {
            if ((key == null && current.key == null) || (key != null && key.equals(current.key))) {
                return current.value;
            }
            current = current.next;
        }
		log.debug("<<< Exiting get(key={})", key);
        return null;
    }

    /**
     * Checks whether the given key exists in the map.
     *
     * @param key key to check
     * @return true if key exists, false otherwise
     */
    public boolean containsKey(K key) {
		log.debug(">>> Entering containsKey(key={})", key);
		log.debug("<<< Exiting containsKey(key={})", key);
        return get(key) != null;
    }

    /**
     * Returns the number of key-value pairs.
     *
     * @return size of the map
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return size;
    }

    /**
     * Computes hash index for a given key.
     */
    private int hash(K key) {
		log.debug(">>> Entering hash(key={})", key);
		log.debug("<<< Exiting hash(key={})", key);
        return key == null ? 0 : (key.hashCode() & Integer.MAX_VALUE) % table.length;
    }

    /**
     * Node class for separate chaining.
     */
    private static final class Node<K, V> {

        private final K key;
        private final V value;
        private final Node<K, V> next;

        private Node(K key, V value, Node<K, V> next) {
			log.debug(">>> Entering Node(key={},value={},next={})", key, value, next);
			log.debug("Node(key={},value={},next={}): value → {}", key, value, next, value);
            this.key = key;
            this.value = value;
			log.debug("Node(key={},value={},next={}): this.key → {}", key, value, next, this.key);
            this.next = next;
			log.debug("<<< Exiting Node(key={},value={},next={})", key, value, next);
        }
    }
}
