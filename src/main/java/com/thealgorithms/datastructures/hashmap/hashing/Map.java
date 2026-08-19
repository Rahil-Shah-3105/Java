package com.thealgorithms.datastructures.hashmap.hashing;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class Map<Key, Value> {
private static final Logger log = LoggerFactory.getLogger(Map.class);

    abstract boolean put(Key key, Value value);

    abstract Value get(Key key);

    abstract boolean delete(Key key);

    abstract Iterable<Key> keys();

    abstract int size();

    public boolean contains(Key key) {
		log.debug(">>> Entering contains(key={})", key);
		log.debug("<<< Exiting contains(key={})", key);
        return get(key) != null;
    }

    protected int hash(Key key, int size) {
		log.debug(">>> Entering hash(key={},size={})", key, size);
		log.debug("<<< Exiting hash(key={},size={})", key, size);
        return (key.hashCode() & Integer.MAX_VALUE) % size;
    }
}
