package com.thealgorithms.datastructures.dynamicarray;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class implements a dynamic array, which can grow or shrink in size
 * as elements are added or removed. It provides an array-like interface
 * with methods to add, remove, and access elements, along with iterators
 * to traverse the elements.
 *
 * @param <E> the type of elements that this array can hold
 */
public class DynamicArray<E> implements Iterable<E> {
private static final Logger log = LoggerFactory.getLogger(DynamicArray.class);

    private static final int DEFAULT_CAPACITY = 16;
    private int size;
    private int modCount; // Tracks structural modifications for iterator integrity
    private Object[] elements;

    /**
     * Constructs a new DynamicArray with the specified initial capacity.
     *
     * @param capacity the initial capacity of the array
     * @throws IllegalArgumentException if the specified capacity is negative
     */
    public DynamicArray(final int capacity) {
		log.debug(">>> Entering DynamicArray(capacity={})", capacity);
        if (capacity < 0) {
			log.warn("Throwing IllegalArgumentException from DynamicArray(capacity={})", capacity);
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        this.size = 0;
        this.modCount = 0;
		log.debug("DynamicArray(capacity={}): this.size → {}", capacity, this.size);
        this.elements = new Object[capacity];
		log.debug("<<< Exiting DynamicArray(capacity={})", capacity);
		log.debug("DynamicArray(capacity={}): elements → {}", capacity, elements);
    }

    /**
     * Constructs a new DynamicArray with a default initial capacity.
     */
    public DynamicArray() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Adds an element to the end of the array. If the array is full, it
     * creates a new array with double the size to accommodate the new element.
     *
     * @param element the element to be added to the array
     */
    public void add(final E element) {
		log.debug(">>> Entering add(element={})", element);
        ensureCapacity(size + 1);
        elements[size++] = element;
        modCount++; // Increment modification count
		log.debug("<<< Exiting add(element={})", element);
    }

    /**
     * Places an element at the specified index, expanding capacity if necessary.
     *
     * @param index   the index at which the element is to be placed
     * @param element the element to be inserted at the specified index
     * @throws IndexOutOfBoundsException if index is less than 0 or greater than or
     *                                   equal to the number of elements
     */
    public void put(final int index, E element) {
		log.debug(">>> Entering put(index={},element={})", index, element);
        if (index < 0) {
			log.warn("Throwing IndexOutOfBoundsException from put(index={},element={})", index, element);
            throw new IndexOutOfBoundsException("Index cannot be negative.");
        }
        ensureCapacity(index + 1);
        elements[index] = element;
        if (index >= size) {
            size = index + 1;
			log.debug("put(index={},element={}): size → {}", index, element, size);
        }
        modCount++; // Increment modification count
		log.debug("<<< Exiting put(index={},element={})", index, element);
    }

    /**
     * Retrieves the element at the specified index.
     *
     * @param index the index of the element to retrieve
     * @return the element at the specified index
     * @throws IndexOutOfBoundsException if index is less than 0 or greater than or
     *                                   equal to the current size
     */
    @SuppressWarnings("unchecked")
    public E get(final int index) {
		log.debug(">>> Entering get(index={})", index);
        if (index < 0 || index >= size) {
			log.warn("Throwing IndexOutOfBoundsException from get(index={})", index);
		log.debug("<<< Exiting get(index={})", index);
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (E) elements[index];
    }

    /**
     * Removes and returns the element at the specified index.
     *
     * @param index the index of the element to be removed
     * @return the element that was removed from the array
     * @throws IndexOutOfBoundsException if index is less than 0 or greater than or
     *                                   equal to the current size
     */
    public E remove(final int index) {
		log.debug(">>> Entering remove(index={})", index);
        if (index < 0 || index >= size) {
			log.warn("Throwing IndexOutOfBoundsException from remove(index={})", index);
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        @SuppressWarnings("unchecked") E oldElement = (E) elements[index];
		log.debug("remove(index={}): oldElement → {}", index, oldElement);
        fastRemove(index);
        modCount++; // Increment modification count
		log.debug("<<< Exiting remove(index={})", index);
        return oldElement;
    }

    /**
     * Returns the current number of elements in the array.
     *
     * @return the number of elements in the array
     */
    public int getSize() {
		log.debug(">>> Entering getSize()");
		log.debug("<<< Exiting getSize()");
        return size;
    }

    /**
     * Checks whether the array is empty.
     *
     * @return true if the array contains no elements, false otherwise
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return size == 0;
    }

    /**
     * Checks whether the array contains the specified element.
     *
     * @param element the element to check for
     * @return true if the array contains the specified element, false otherwise
     */
    public boolean contains(final E element) {
		log.debug(">>> Entering contains(element={})", element);
        for (int i = 0; i < size; i++) {
            if (Objects.equals(elements[i], element)) {
                return true;
            }
        }
		log.debug("<<< Exiting contains(element={})", element);
        return false;
    }

    /**
     * Returns a sequential stream with this collection as its source.
     *
     * @return a stream of the elements in the array
     */
    public Stream<E> stream() {
		log.debug(">>> Entering stream()");
		log.debug("<<< Exiting stream()");
        return StreamSupport.stream(spliterator(), false);
    }

    /**
     * Ensures that the array has enough capacity to hold the specified number of
     * elements.
     *
     * @param minCapacity the minimum capacity required
     */
    private void ensureCapacity(int minCapacity) {
		log.debug(">>> Entering ensureCapacity(minCapacity={})", minCapacity);
		log.debug("ensureCapacity(minCapacity={}): elements → {}", minCapacity, elements);
        if (minCapacity > elements.length) {
            int newCapacity = Math.max(elements.length * 2, minCapacity);
			log.debug("ensureCapacity(minCapacity={}): newCapacity → {}", minCapacity, newCapacity);
            elements = Arrays.copyOf(elements, newCapacity);
        }
		log.debug("<<< Exiting ensureCapacity(minCapacity={})", minCapacity);
    }

    /**
     * Removes the element at the specified index without resizing the array.
     * This method shifts any subsequent elements to the left and clears the last
     * element.
     *
     * @param index the index of the element to remove
     */
    private void fastRemove(int index) {
		log.debug(">>> Entering fastRemove(index={})", index);
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        elements[--size] = null; // Clear to let GC do its work
		log.debug("<<< Exiting fastRemove(index={})", index);
    }

    /**
     * Returns a string representation of the array, including only the elements
     * that are currently stored.
     *
     * @return a string containing the elements in the array
     */
    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
		log.debug("<<< Exiting toString()");
        return Arrays.toString(Arrays.copyOf(elements, size));
    }

    /**
     * Returns an iterator over the elements in this array in proper sequence.
     *
     * @return an Iterator over the elements in the array
     */
    @Override
    public Iterator<E> iterator() {
		log.debug(">>> Entering iterator()");
		log.debug("<<< Exiting iterator()");
        return new DynamicArrayIterator();
    }

    /**
     * Private iterator class for the DynamicArray.
     */
    private final class DynamicArrayIterator implements Iterator<E> {

        private int cursor;
        private int expectedModCount;

        /**
         * Constructs a new iterator for the dynamic array.
         */
        DynamicArrayIterator() {
			log.debug(">>> Entering DynamicArrayIterator()");
            this.expectedModCount = modCount;
			log.debug("<<< Exiting DynamicArrayIterator()");
        }

        /**
         * Checks if there are more elements in the iteration.
         *
         * @return true if there are more elements, false otherwise
         */
        @Override
        public boolean hasNext() {
			log.debug(">>> Entering hasNext()");
            checkForComodification();
			log.debug("<<< Exiting hasNext()");
            return cursor < size;
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         * @throws NoSuchElementException if the iteration has no more elements
         */
        @Override
        @SuppressWarnings("unchecked")
        public E next() {
			log.debug(">>> Entering next()");
            checkForComodification();
            if (cursor >= size) {
				log.warn("Throwing NoSuchElementException from next()");
			log.debug("<<< Exiting next()");
                throw new NoSuchElementException();
            }
            return (E) elements[cursor++];
        }

        /**
         * Removes the last element returned by this iterator.
         *
         * @throws IllegalStateException if the next method has not yet been called, or
         *                               the remove method has already been called after
         *                               the last call to the next method
         */
        @Override
        public void remove() {
            if (cursor <= 0) {
                throw new IllegalStateException("Cannot remove element before calling next()");
            }
            checkForComodification();
            DynamicArray.this.remove(--cursor);
            expectedModCount = modCount;
        }

        /**
         * Checks for concurrent modifications to the array during iteration.
         *
         * @throws ConcurrentModificationException if the array has been modified
         *                                         structurally
         */
        private void checkForComodification() {
			log.debug(">>> Entering checkForComodification()");
            if (modCount != expectedModCount) {
				log.warn("Throwing ConcurrentModificationException from checkForComodification()");
			log.debug("<<< Exiting checkForComodification()");
                throw new ConcurrentModificationException();
            }
        }

        /**
         * Performs the given action for each remaining element in the iterator until
         * all elements have been processed.
         *
         * @param action the action to be performed for each element
         * @throws NullPointerException if the specified action is null
         */
        @Override
        public void forEachRemaining(Consumer<? super E> action) {
			log.debug(">>> Entering forEachRemaining(action={})", action);
            Objects.requireNonNull(action);
            while (hasNext()) {
                action.accept(next());
            }
			log.debug("<<< Exiting forEachRemaining(action={})", action);
        }
    }
}
