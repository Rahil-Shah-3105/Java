package com.thealgorithms.datastructures.hashmap.hashing;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A generic HashMap implementation that uses separate chaining with linked lists
 * to handle collisions. The class supports basic operations such as insert, delete,
 * and search, as well as displaying the contents of the hash map.
 *
 * @param <K> the type of keys maintained by this map
 * @param <V> the type of mapped values
 */
@SuppressWarnings("rawtypes")
public class HashMap<K, V> {
	private static final Logger log = LoggerFactory.getLogger(HashMap.class);
    private final int hashSize;
    private final LinkedList<K, V>[] buckets;

    /**
     * Constructs a HashMap with the specified hash size.
     *
     * @param hashSize the number of buckets in the hash map
     */
    @SuppressWarnings("unchecked")
    public HashMap(int hashSize) {
		log.debug(">>> Entering HashMap(hashSize=<redacted>)");
        this.hashSize = hashSize;
        // Safe to suppress warning because we are creating an array of generic type
		log.debug("HashMap(hashSize=<redacted>): this.hashSize → {}", this.hashSize);
        this.buckets = new LinkedList[hashSize];
        for (int i = 0; i < hashSize; i++) {
			log.debug("HashMap(hashSize=<redacted>): this.buckets → {}", this.buckets);
            buckets[i] = new LinkedList<>();
        }
		log.debug("<<< Exiting HashMap(hashSize=<redacted>)");
    }

    /**
     * Computes the hash code for the specified key.
     * Null keys are hashed to bucket 0.
     *
     * @param key the key for which the hash code is to be computed
     * @return the hash code corresponding to the key
     */
    private int computeHash(K key) {
		log.debug(">>> Entering computeHash(key={})", key);
        if (key == null) {
            return 0; // Use a special bucket (e.g., bucket 0) for null keys
        }
        int hash = key.hashCode() % hashSize;
		log.debug("computeHash(key={}): hash → {}", key, hash);
		log.debug("<<< Exiting computeHash(key={})", key);
        return hash < 0 ? hash + hashSize : hash;
    }

    /**
     * Inserts the specified key-value pair into the hash map.
     * If the key already exists, the value is updated.
     *
     * @param key   the key to be inserted
     * @param value the value to be associated with the key
     */
    public void insert(K key, V value) {
        int hash = computeHash(key);
        buckets[hash].insert(key, value);
		log.debug(">>> Entering insert(key={},value={})", key, value);
		log.debug("<<< Exiting insert(key={},value={})", key, value);
    }

    /**
     * Deletes the key-value pair associated with the specified key from the hash map.
     *
     * @param key the key whose key-value pair is to be deleted
     */
    public void delete(K key) {
        int hash = computeHash(key);
        buckets[hash].delete(key);
		log.debug(">>> Entering delete(key={})", key);
		log.debug("<<< Exiting delete(key={})", key);
    }

    /**
     * Searches for the value associated with the specified key in the hash map.
     *
     * @param key the key whose associated value is to be returned
     * @return the value associated with the specified key, or null if the key does not exist
     */
    public V search(K key) {
		log.debug(">>> Entering search(key={})", key);
        int hash = computeHash(key);
		log.debug("search(key={}): hash → {}", key, hash);
        Node<K, V> node = buckets[hash].findKey(key);
		log.debug("search(key={}): node → {}", key, node);
		log.debug("<<< Exiting search(key={})", key);
        return node != null ? node.getValue() : null;
    }

    /**
     * Displays the contents of the hash map, showing each bucket and its key-value pairs.
     */
    public void display() {
		log.debug(">>> Entering display()");
        for (int i = 0; i < hashSize; i++) {
            System.out.printf("Bucket %d: %s%n", i, buckets[i].display());
        }
		log.debug("<<< Exiting display()");
    }

    /**
     * Clears the contents of the hash map by reinitializing each bucket.
     */
    public void clear() {
		log.debug(">>> Entering clear()");
        for (int i = 0; i < hashSize; i++) {
            buckets[i] = new LinkedList<>();
        }
		log.debug("<<< Exiting clear()");
    }

    /**
     * Gets the number of key-value pairs in the hash map.
     *
     * @return the number of key-value pairs in the hash map
     */
    public int size() {
		log.debug(">>> Entering size()");
        int size = 0;
        for (int i = 0; i < hashSize; i++) {
            size += buckets[i].isEmpty() ? 0 : 1;
        }
		log.debug("<<< Exiting size()");
        return size;
    }

    /**
     * A nested static class that represents a linked list used for separate chaining in the hash map.
     *
     * @param <K> the type of keys maintained by this linked list
     * @param <V> the type of mapped values
     */
    public static class LinkedList<K, V> {
        private Node<K, V> head;

        /**
         * Inserts the specified key-value pair into the linked list.
         * If the linked list is empty, the pair becomes the head.
         * Otherwise, the pair is added to the end of the list.
         *
         * @param key   the key to be inserted
         * @param value the value to be associated with the key
         */
        public void insert(K key, V value) {
			log.debug(">>> Entering insert(key={},value={})", key, value);
            Node<K, V> existingNode = findKey(key);
            if (existingNode != null) {
                existingNode.setValue(value); // Update the value, even if it's null
				log.debug("insert(key={},value={}): existingNode → {}", key, value, existingNode);
            } else {
                if (isEmpty()) {
                    head = new Node<>(key, value);
                } else {
					log.debug("insert(key={},value={}): head → {}", key, value, head);
                    Node<K, V> temp = findEnd(head);
                    temp.setNext(new Node<>(key, value));
					log.debug("insert(key={},value={}): temp → {}", key, value, temp);
                }
            }
			log.debug("<<< Exiting insert(key={},value={})", key, value);
        }

        /**
         * Finds the last node in the linked list.
         *
         * @param node the starting node
         * @return the last node in the linked list
         */
        private Node<K, V> findEnd(Node<K, V> node) {
			log.debug(">>> Entering findEnd(node={})", node);
            while (node.getNext() != null) {
                node = node.getNext();
				log.debug("findEnd(node={}): node → {}", node, node);
            }
			log.debug("<<< Exiting findEnd(node={})", node);
            return node;
        }

        /**
         * Finds the node associated with the specified key in the linked list.
         *
         * @param key the key to search for
         * @return the node associated with the specified key, or null if not found
         */
        public Node<K, V> findKey(K key) {
			log.debug(">>> Entering findKey(key={})", key);
            Node<K, V> temp = head;
            while (temp != null) {
                if ((key == null && temp.getKey() == null) || (temp.getKey() != null && temp.getKey().equals(key))) {
                    return temp;
                }
                temp = temp.getNext();
            }
			log.debug("<<< Exiting findKey(key={})", key);
            return null;
        }

        /**
         * Deletes the node associated with the specified key from the linked list.
         * Handles the case where the key could be null.
         *
         * @param key the key whose associated node is to be deleted
         */
        public void delete(K key) {
			log.debug(">>> Entering delete(key={})", key);
            if (isEmpty()) {
                return;
            }

            // Handle the case where the head node has the key to delete
            if ((key == null && head.getKey() == null) || (head.getKey() != null && head.getKey().equals(key))) {
                head = head.getNext();
				log.debug("delete(key={}): head → {}", key, head);
                return;
            }

            // Traverse the list to find and delete the node
            Node<K, V> current = head;
            while (current.getNext() != null) {
                if ((key == null && current.getNext().getKey() == null) || (current.getNext().getKey() != null && current.getNext().getKey().equals(key))) {
                    current.setNext(current.getNext().getNext());
					log.debug("delete(key={}): current → {}", key, current);
                    return;
                }
                current = current.getNext();
            }
			log.debug("<<< Exiting delete(key={})", key);
        }

        /**
         * Displays the contents of the linked list as a string.
         *
         * @return a string representation of the linked list
         */
        public String display() {
            return display(head);
        }

        /**
         * Constructs a string representation of the linked list non-recursively.
         *
         * @param node the starting node
         * @return a string representation of the linked list starting from the given node
         */
        private String display(Node<K, V> node) {
            StringBuilder sb = new StringBuilder();
            while (node != null) {
                sb.append(node.getKey()).append("=").append(node.getValue());
                node = node.getNext();
                if (node != null) {
                    sb.append(" -> ");
                }
            }
            return sb.toString().isEmpty() ? "null" : sb.toString();
        }

        /**
         * Checks if the linked list is empty.
         *
         * @return true if the linked list is empty, false otherwise
         */
        public boolean isEmpty() {
			log.debug(">>> Entering isEmpty()");
			log.debug("<<< Exiting isEmpty()");
            return head == null;
        }
    }

    /**
     * A nested static class representing a node in the linked list.
     *
     * @param <K> the type of key maintained by this node
     * @param <V> the type of value maintained by this node
     */
    public static class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;

        /**
         * Constructs a Node with the specified key and value.
         *
         * @param key   the key associated with this node
         * @param value the value associated with this node
         */
        public Node(K key, V value) {
			log.debug(">>> Entering Node(key={},value={})", key, value);
            this.key = key;
			log.debug("Node(key={},value={}): this.key → {}", key, value, this.key);
            this.value = value;
			log.debug("<<< Exiting Node(key={},value={})", key, value);
        }

        /**
         * Gets the key associated with this node.
         *
         * @return the key associated with this node
         */
        public K getKey() {
			log.debug(">>> Entering getKey()");
			log.debug("<<< Exiting getKey()");
            return key;
        }

        /**
         * Gets the value associated with this node.
         *
         * @return the value associated with this node
         */
        public V getValue() {
			log.debug(">>> Entering getValue()");
			log.debug("<<< Exiting getValue()");
            return value;
        }

        public void setValue(V value) { // This method allows updating the value
			log.debug(">>> Entering setValue(value={})", value);
            this.value = value;
			log.debug("<<< Exiting setValue(value={})", value);
        }

        /**
         * Gets the next node in the linked list.
         *
         * @return the next node in the linked list
         */
        public Node<K, V> getNext() {
			log.debug(">>> Entering getNext()");
			log.debug("<<< Exiting getNext()");
            return next;
        }

        /**
         * Sets the next node in the linked list.
         *
         * @param next the next node to be linked
         */
        public void setNext(Node<K, V> next) {
			log.debug(">>> Entering setNext(next={})", next);
            this.next = next;
			log.debug("<<< Exiting setNext(next={})", next);
        }
    }
}
