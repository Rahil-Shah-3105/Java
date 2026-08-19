package com.thealgorithms.datastructures.caches;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A Least Recently Used (LRU) Cache implementation.
 *
 * <p>An LRU cache is a fixed-size cache that maintains items in order of use. When the cache reaches
 * its capacity and a new item needs to be added, it removes the least recently used item first.
 * This implementation provides O(1) time complexity for both get and put operations.</p>
 *
 * <p>Features:</p>
 * <ul>
 *   <li>Fixed-size cache with configurable capacity</li>
 *   <li>Constant time O(1) operations for get and put</li>
 *   <li>Thread-unsafe - should be externally synchronized if used in concurrent environments</li>
 *   <li>Supports null values but not null keys</li>
 * </ul>
 *
 * <p>Implementation Details:</p>
 * <ul>
 *   <li>Uses a HashMap for O(1) key-value lookups</li>
 *   <li>Maintains a doubly-linked list for tracking access order</li>
 *   <li>The head of the list contains the least recently used item</li>
 *   <li>The tail of the list contains the most recently used item</li>
 * </ul>
 *
 * <p>Example usage:</p>
 * <pre>
 * LRUCache<String, Integer> cache = new LRUCache<>(3); // Create cache with capacity 3
 * cache.put("A", 1); // Cache: A=1
 * cache.put("B", 2); // Cache: A=1, B=2
 * cache.put("C", 3); // Cache: A=1, B=2, C=3
 * cache.get("A");    // Cache: B=2, C=3, A=1 (A moved to end)
 * cache.put("D", 4); // Cache: C=3, A=1, D=4 (B evicted)
 * </pre>
 *
 * @param <K> the type of keys maintained by this cache
 * @param <V> the type of mapped values
 */
public class LRUCache<K, V> {
private static final Logger log = LoggerFactory.getLogger(LRUCache.class);

    private final Map<K, Entry<K, V>> data = new HashMap<>();
    private Entry<K, V> head;
    private Entry<K, V> tail;
    private int cap;
    private static final int DEFAULT_CAP = 100;

    public LRUCache() {
		log.debug(">>> Entering LRUCache()");
        setCapacity(DEFAULT_CAP);
		log.debug("<<< Exiting LRUCache()");
    }

    public LRUCache(int cap) {
        setCapacity(cap);
    }

    /**
     * Returns the current capacity of the cache.
     *
     * @param newCapacity the new capacity of the cache
     */
    private void setCapacity(int newCapacity) {
		log.debug(">>> Entering setCapacity(newCapacity={})", newCapacity);
        checkCapacity(newCapacity);
        for (int i = data.size(); i > newCapacity; i--) {
            Entry<K, V> evicted = evict();
			log.debug("setCapacity(newCapacity={}): evicted → {}", newCapacity, evicted);
            data.remove(evicted.getKey());
        }
        this.cap = newCapacity;
		log.debug("<<< Exiting setCapacity(newCapacity={})", newCapacity);
    }

    /**
     * Evicts the least recently used item from the cache.
     *
     * @return the evicted entry
     */
    private Entry<K, V> evict() {
		log.debug(">>> Entering evict()");
        if (head == null) {
			log.warn("Throwing RuntimeException from evict()");
			log.debug("evict(): evicted → {}", evicted);
            throw new RuntimeException("cache cannot be empty!");
        }
        Entry<K, V> evicted = head;
        head = evicted.getNextEntry();
        head.setPreEntry(null);
		log.debug("evict(): head → {}", head);
        evicted.setNextEntry(null);
		log.debug("<<< Exiting evict()");
        return evicted;
    }

    /**
     * Checks if the capacity is valid.
     *
     * @param capacity the capacity to check
     */
    private void checkCapacity(int capacity) {
		log.debug(">>> Entering checkCapacity(capacity={})", capacity);
        if (capacity <= 0) {
			log.warn("Throwing RuntimeException from checkCapacity(capacity={})", capacity);
		log.debug("<<< Exiting checkCapacity(capacity={})", capacity);
            throw new RuntimeException("capacity must greater than 0!");
        }
    }

    /**
     * Returns the value to which the specified key is mapped, or null if this cache contains no
     * mapping for the key.
     *
     * @param key the key whose associated value is to be returned
     * @return the value to which the specified key is mapped, or null if this cache contains no
     * mapping for the key
     */
    public V get(K key) {
		log.debug(">>> Entering get(key={})", key);
        if (!data.containsKey(key)) {
            return null;
        }
        final Entry<K, V> entry = data.get(key);
		log.debug("get(key={}): entry → {}", key, entry);
        moveNodeToLast(entry);
		log.debug("<<< Exiting get(key={})", key);
        return entry.getValue();
    }

    /**
     * Moves the specified entry to the end of the list.
     *
     * @param entry the entry to move
     */
    private void moveNodeToLast(Entry<K, V> entry) {
		log.debug(">>> Entering moveNodeToLast(entry={})", entry);
        if (tail == entry) {
            return;
        }
        final Entry<K, V> preEntry = entry.getPreEntry();
        final Entry<K, V> nextEntry = entry.getNextEntry();
        if (preEntry != null) {
            preEntry.setNextEntry(nextEntry);
			log.debug("moveNodeToLast(entry={}): preEntry → {}", entry, preEntry);
        }
        if (nextEntry != null) {
            nextEntry.setPreEntry(preEntry);
			log.debug("moveNodeToLast(entry={}): nextEntry → {}", entry, nextEntry);
        }
        if (head == entry) {
            head = nextEntry;
			log.debug("moveNodeToLast(entry={}): head → {}", entry, head);
			log.debug("moveNodeToLast(entry={}): tail → {}", entry, tail);
        }
        tail.setNextEntry(entry);
        entry.setPreEntry(tail);
		log.debug("moveNodeToLast(entry={}): entry → {}", entry, entry);
        entry.setNextEntry(null);
        tail = entry;
		log.debug("<<< Exiting moveNodeToLast(entry={})", entry);
    }

    /**
     * Associates the specified value with the specified key in this cache.
     *
     * @param key the key with which the specified value is to be associated
     * @param value the value to be associated with the specified key
     */
    public void put(K key, V value) {
		log.debug(">>> Entering put(key={},value={})", key, value);
        if (data.containsKey(key)) {
            final Entry<K, V> existingEntry = data.get(key);
            existingEntry.setValue(value);
			log.debug("put(key={},value={}): existingEntry → {}", key, value, existingEntry);
            moveNodeToLast(existingEntry);
            return;
        }
        Entry<K, V> newEntry;
        if (data.size() == cap) {
            newEntry = evict();
            data.remove(newEntry.getKey());
			log.debug("put(key={},value={}): newEntry → {}", key, value, newEntry);
        } else {
            newEntry = new Entry<>();
        }

        newEntry.setKey(key);
        newEntry.setValue(value);
        addNewEntry(newEntry);
        data.put(key, newEntry);
		log.debug("<<< Exiting put(key={},value={})", key, value);
    }

    /**
     * Adds a new entry to the end of the list.
     *
     * @param newEntry the entry to add
     */
    private void addNewEntry(Entry<K, V> newEntry) {
		log.debug(">>> Entering addNewEntry(newEntry={})", newEntry);
		log.debug("addNewEntry(newEntry={}): tail → {}", newEntry, tail);
		log.debug("addNewEntry(newEntry={}): head → {}", newEntry, head);
        if (data.isEmpty()) {
            head = newEntry;
            tail = newEntry;
            return;
        }
        tail.setNextEntry(newEntry);
        newEntry.setPreEntry(tail);
		log.debug("addNewEntry(newEntry={}): newEntry → {}", newEntry, newEntry);
        newEntry.setNextEntry(null);
        tail = newEntry;
		log.debug("<<< Exiting addNewEntry(newEntry={})", newEntry);
    }

    static final class Entry<I, J> {

        private Entry<I, J> preEntry;
        private Entry<I, J> nextEntry;
        private I key;
        private J value;

        Entry() {
		log.debug(">>> Entering Entry()");
        }

        Entry(Entry<I, J> preEntry, Entry<I, J> nextEntry, I key, J value) {
            this.preEntry = preEntry;
            this.nextEntry = nextEntry;
            this.key = key;
            this.value = value;
        }

        public Entry<I, J> getPreEntry() {
			log.debug(">>> Entering getPreEntry()");
            return preEntry;
        }

        public void setPreEntry(Entry<I, J> preEntry) {
			log.debug(">>> Entering setPreEntry(preEntry={})", preEntry);
            this.preEntry = preEntry;
			log.debug("<<< Exiting setPreEntry(preEntry={})", preEntry);
        }

        public Entry<I, J> getNextEntry() {
			log.debug(">>> Entering getNextEntry()");
			log.debug("<<< Exiting getNextEntry()");
            return nextEntry;
        }

        public void setNextEntry(Entry<I, J> nextEntry) {
			log.debug(">>> Entering setNextEntry(nextEntry={})", nextEntry);
            this.nextEntry = nextEntry;
			log.debug("<<< Exiting setNextEntry(nextEntry={})", nextEntry);
        }

        public I getKey() {
			log.debug(">>> Entering getKey()");
			log.debug("<<< Exiting getKey()");
            return key;
        }

        public void setKey(I key) {
			log.debug(">>> Entering setKey(key={})", key);
            this.key = key;
			log.debug("<<< Exiting setKey(key={})", key);
        }

        public J getValue() {
			log.debug(">>> Entering getValue()");
			log.debug("<<< Exiting getValue()");
            return value;
        }

        public void setValue(J value) {
			log.debug(">>> Entering setValue(value={})", value);
            this.value = value;
			log.debug("<<< Exiting setValue(value={})", value);
        }
    }
}
