package com.thealgorithms.datastructures.crdt;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * ORSet (Observed-Removed Set) is a state-based CRDT (Conflict-free Replicated Data Type)
 * that supports both addition and removal of elements. This particular implementation follows
 * the Add-Wins strategy, meaning that in case of conflicting add and remove operations,
 * the add operation takes precedence. The merge operation of two OR-Sets ensures that
 * elements added at any replica are eventually observed at all replicas. Removed elements,
 * once observed, are never reintroduced.
 * This OR-Set implementation provides methods for adding elements, removing elements,
 * checking for element existence, retrieving the set of elements, comparing with other OR-Sets,
 * and merging with another OR-Set to create a new OR-Set containing all unique elements
 * from both sets.
 *
 * @author itakurah (Niklas Hoefflin) (https://github.com/itakurah)
 * @see <a href="https://en.wikipedia.org/wiki/Conflict-free_replicated_data_type">Conflict-free_replicated_data_type</a>
 * @see <a href="https://github.com/itakurah">itakurah (Niklas Hoefflin)</a>
 */

public class ORSet<T> {
private static final Logger log = LoggerFactory.getLogger(ORSet.class);

    private final Set<Pair<T>> elements;
    private final Set<Pair<T>> tombstones;

    /**
     * Constructs an empty OR-Set.
     */
    public ORSet() {
		log.debug(">>> Entering ORSet()");
        this.elements = new HashSet<>();
        this.tombstones = new HashSet<>();
		log.debug("<<< Exiting ORSet()");
    }

    /**
     * Checks if the set contains the specified element.
     *
     * @param element the element to check for
     * @return true if the set contains the element, false otherwise
     */
    public boolean contains(T element) {
		log.debug(">>> Entering contains(element={})", element);
		log.debug("<<< Exiting contains(element={})", element);
        return elements.stream().anyMatch(pair -> pair.getElement().equals(element));
    }

    /**
     * Retrieves the elements in the set.
     *
     * @return a set containing the elements
     */
    public Set<T> elements() {
		log.debug(">>> Entering elements()");
        Set<T> result = new HashSet<>();
        elements.forEach(pair -> result.add(pair.getElement()));
		log.debug("elements(): result → {}", result);
		log.debug("<<< Exiting elements()");
        return result;
    }

    /**
     * Adds the specified element to the set.
     *
     * @param element the element to add
     */
    public void add(T element) {
		log.debug(">>> Entering add(element={})", element);
        String n = prepare();
		log.debug("add(element={}): n → {}", element, n);
        effect(element, n);
		log.debug("<<< Exiting add(element={})", element);
    }

    /**
     * Removes the specified element from the set.
     *
     * @param element the element to remove
     */
    public void remove(T element) {
		log.debug(">>> Entering remove(element={})", element);
        Set<Pair<T>> pairsToRemove = prepare(element);
        effect(pairsToRemove);
		log.debug("<<< Exiting remove(element={})", element);
    }

    /**
     * Collect all pairs with the specified element.
     *
     * @param element the element to collect pairs for
     * @return a set of pairs with the specified element to be removed
     */
    private Set<Pair<T>> prepare(T element) {
		log.debug(">>> Entering prepare(element={})", element);
        Set<Pair<T>> pairsToRemove = new HashSet<>();
        for (Pair<T> pair : elements) {
            if (pair.getElement().equals(element)) {
                pairsToRemove.add(pair);
            }
        }
		log.debug("<<< Exiting prepare(element={})", element);
        return pairsToRemove;
    }

    /**
     * Generates a unique tag for the element.
     *
     * @return the unique tag
     */
    private String prepare() {
        return generateUniqueTag();
    }

    /**
     * Adds the element with the specified unique tag to the set.
     *
     * @param element the element to add
     * @param n       the unique tag associated with the element
     */
    private void effect(T element, String n) {
		log.debug(">>> Entering effect(element={},n={})", element, n);
        Pair<T> pair = new Pair<>(element, n);
        elements.add(pair);
		log.debug("effect(element={},n={}): pair → {}", element, n, pair);
        elements.removeAll(tombstones);
		log.debug("<<< Exiting effect(element={},n={})", element, n);
    }

    /**
     * Removes the specified pairs from the set.
     *
     * @param pairsToRemove the pairs to remove
     */
    private void effect(Set<Pair<T>> pairsToRemove) {
        elements.removeAll(pairsToRemove);
        tombstones.addAll(pairsToRemove);
    }

    /**
     * Generates a unique tag.
     *
     * @return the unique tag
     */
    private String generateUniqueTag() {
		log.debug(">>> Entering generateUniqueTag()");
		log.debug("<<< Exiting generateUniqueTag()");
        return UUID.randomUUID().toString();
    }

    /**
     * Compares this Add-Wins OR-Set with another OR-Set to check if elements and tombstones are a subset.
     *
     * @param other the other OR-Set to compare
     * @return true if the sets are subset, false otherwise
     */
    public boolean compare(ORSet<T> other) {
		log.debug(">>> Entering compare(other={})", other);
        Set<Pair<T>> union = new HashSet<>(elements);
        union.addAll(tombstones);

        Set<Pair<T>> otherUnion = new HashSet<>(other.elements);
        otherUnion.addAll(other.tombstones);

		log.debug("<<< Exiting compare(other={})", other);
        return otherUnion.containsAll(union) && other.tombstones.containsAll(tombstones);
    }

    /**
     * Merges this Add-Wins OR-Set with another OR-Set.
     *
     * @param other the other OR-Set to merge
     */
    public void merge(ORSet<T> other) {
		log.debug(">>> Entering merge(other={})", other);
        elements.removeAll(other.tombstones);
        other.elements.removeAll(tombstones);
        elements.addAll(other.elements);
        tombstones.addAll(other.tombstones);
		log.debug("<<< Exiting merge(other={})", other);
    }

    /**
     * Represents a pair containing an element and a unique tag.
     *
     * @param <T> the type of the element in the pair
     */
    public static class Pair<T> {
        private final T element;
        private final String uniqueTag;

        /**
         * Constructs a pair with the specified element and unique tag.
         *
         * @param element   the element in the pair
         * @param uniqueTag the unique tag associated with the element
         */
        public Pair(T element, String uniqueTag) {
			log.debug(">>> Entering Pair(element={},uniqueTag={})", element, uniqueTag);
            this.element = element;
			log.debug("Pair(element={},uniqueTag={}): this.element → {}", element, uniqueTag, this.element);
            this.uniqueTag = uniqueTag;
			log.debug("<<< Exiting Pair(element={},uniqueTag={})", element, uniqueTag);
        }

        /**
         * Gets the element from the pair.
         *
         * @return the element
         */
        public T getElement() {
			log.debug(">>> Entering getElement()");
			log.debug("<<< Exiting getElement()");
            return element;
        }
    }
}
