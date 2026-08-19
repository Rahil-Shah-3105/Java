package com.thealgorithms.datastructures.caches;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Represents a Most Recently Used (MRU) Cache.
 * <p>
 * In contrast to the Least Recently Used (LRU) strategy, the MRU caching policy
 * evicts the most recently accessed items first. This class provides methods to
 * store key-value pairs and manage cache eviction based on this policy.
 *
 * For more information, refer to:
 * <a href="https://en.wikipedia.org/wiki/Cache_replacement_policies#Most_recently_used_(MRU)">MRU on Wikipedia</a>.
 *
 * @param <K> the type of keys maintained by this cache
 * @param <V> the type of values associated with the keys
 */
public class MRUCache<K, V> {
private static final Logger log = LoggerFactory.getLogger(MRUCache.class);

    private final Map<K, Entry<K, V>> data = new HashMap<>();
    private Entry<K, V> head;
    private Entry<K, V> tail;
    private int cap;
    private static final int DEFAULT_CAP = 100;

    /**
     * Creates an MRUCache with the default capacity.
     */
    public MRUCache() {
		log.debug(">>> Entering MRUCache()");
        setCapacity(DEFAULT_CAP);
		log.debug("<<< Exiting MRUCache()");
    }

    /**
     * Creates an MRUCache with a specified capacity.
     *
     * @param cap the maximum number of items the cache can hold
     */
    public MRUCache(int cap) {
        setCapacity(cap);
    }

    /**
     * Sets the capacity of the cache and evicts items if the new capacity
     * is less than the current number of items.
     *
     * @param newCapacity the new capacity to set
     */
    private void setCapacity(int newCapacity) {
		log.debug(">>> Entering setCapacity(newCapacity={})", newCapacity);
        checkCapacity(newCapacity);
        while (data.size() > newCapacity) {
            Entry<K, V> evicted = evict();
			log.debug("setCapacity(newCapacity={}): evicted → {}", newCapacity, evicted);
            data.remove(evicted.getKey());
        }
        this.cap = newCapacity;
		log.debug("<<< Exiting setCapacity(newCapacity={})", newCapacity);
    }

    /**
     * Checks if the specified capacity is valid.
     *
     * @param capacity the capacity to check
     * @throws IllegalArgumentException if the capacity is less than or equal to zero
     */
    private void checkCapacity(int capacity) {
		log.debug(">>> Entering checkCapacity(capacity={})", capacity);
        if (capacity <= 0) {
			log.warn("Throwing IllegalArgumentException from checkCapacity(capacity={})", capacity);
		log.debug("<<< Exiting checkCapacity(capacity={})", capacity);
            throw new IllegalArgumentException("Capacity must be greater than 0!");
        }
    }

    /**
     * Evicts the most recently used entry from the cache.
     *
     * @return the evicted entry
     * @throws RuntimeException if the cache is empty
     */
    private Entry<K, V> evict() {
		log.debug(">>> Entering evict()");
        if (head == null) {
			log.warn("Throwing RuntimeException from evict()");
            throw new RuntimeException("Cache cannot be empty!");
        }
        final Entry<K, V> evicted = this.tail;
        tail = evicted.getPreEntry();
        if (tail != null) {
			log.debug("evict(): tail → {}", tail);
            tail.setNextEntry(null);
        }
        evicted.setNextEntry(null);
		log.debug("evict(): evicted → {}", evicted);
		log.debug("<<< Exiting evict()");
        return evicted;
    }

    /**
     * Retrieves the value associated with the specified key.
     *
     * @param key the key whose associated value is to be returned
     * @return the value associated with the specified key, or null if the key does not exist
     */
    public V get(K key) {
		log.debug(">>> Entering get(key={})", key);
        if (!data.containsKey(key)) {
            return null;
        }
        final Entry<K, V> entry = data.get(key);
		log.debug("get(key={}): entry → {}", key, entry);
        moveEntryToLast(entry);
		log.debug("<<< Exiting get(key={})", key);
        return entry.getValue();
    }

    /**
     * Associates the specified value with the specified key in the cache.
     * If the key already exists, its value is updated and the entry is moved to the most recently used position.
     * If the cache is full, the most recently used entry is evicted before adding the new entry.
     *
     * @param key   the key with which the specified value is to be associated
     * @param value the value to be associated with the specified key
     */
    public void put(K key, V value) {
		log.debug(">>> Entering put(key={},value={})", key, value);
        if (data.containsKey(key)) {
            final Entry<K, V> existingEntry = data.get(key);
            existingEntry.setValue(value);
			log.debug("put(key={},value={}): existingEntry → {}", key, value, existingEntry);
            moveEntryToLast(existingEntry);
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
     * Adds a new entry to the cache and updates the head and tail pointers accordingly.
     *
     * @param newEntry the new entry to be added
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

    /**
     * Moves the specified entry to the most recently used position in the cache.
     *
     * @param entry the entry to be moved
     */
    private void moveEntryToLast(Entry<K, V> entry) {
		log.debug(">>> Entering moveEntryToLast(entry={})", entry);
        if (tail == entry) {
            return;
        }
        final Entry<K, V> preEntry = entry.getPreEntry();
        final Entry<K, V> nextEntry = entry.getNextEntry();
        if (preEntry != null) {
            preEntry.setNextEntry(nextEntry);
			log.debug("moveEntryToLast(entry={}): preEntry → {}", entry, preEntry);
        }
        if (nextEntry != null) {
            nextEntry.setPreEntry(preEntry);
			log.debug("moveEntryToLast(entry={}): nextEntry → {}", entry, nextEntry);
        }
        if (head == entry) {
            head = nextEntry;
			log.debug("moveEntryToLast(entry={}): head → {}", entry, head);
			log.debug("moveEntryToLast(entry={}): tail → {}", entry, tail);
        }
        tail.setNextEntry(entry);
        entry.setPreEntry(tail);
		log.debug("moveEntryToLast(entry={}): entry → {}", entry, entry);
        entry.setNextEntry(null);
        tail = entry;
		log.debug("<<< Exiting moveEntryToLast(entry={})", entry);
    }

    /**
     * A nested class representing an entry in the cache, which holds a key-value pair
     * and references to the previous and next entries in the linked list structure.
     *
     * @param <I> the type of the key
     * @param <J> the type of the value
     */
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
