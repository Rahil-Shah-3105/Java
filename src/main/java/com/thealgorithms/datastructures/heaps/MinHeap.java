package com.thealgorithms.datastructures.heaps;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A Min Heap implementation where each node's key is lower than or equal to its children's keys.
 * This data structure provides O(log n) time complexity for insertion and deletion operations,
 * and O(1) for retrieving the minimum element.
 *
 * Properties:
 * 1. Complete Binary Tree
 * 2. Parent node's key ≤ Children nodes' keys
 * 3. Root contains the minimum element
 *
 * Example usage:
 * ```java
 * List<HeapElement> elements = Arrays.asList(
 *     new HeapElement(5, "Five"),
 *     new HeapElement(2, "Two")
 * );
 * MinHeap heap = new MinHeap(elements);
 * heap.insertElement(new HeapElement(1, "One"));
 * HeapElement min = heap.getElement(); // Returns and removes the minimum element
 * ```
 *
 * @author Nicolas Renard
 */
public class MinHeap implements Heap {
private static final Logger log = LoggerFactory.getLogger(MinHeap.class);

    private final List<HeapElement> minHeap;

    /**
     * Constructs a new MinHeap from a list of elements.
     * Null elements in the input list are ignored with a warning message.
     *
     * @param listElements List of HeapElement objects to initialize the heap
     * @throws IllegalArgumentException if the input list is null
     */
    public MinHeap(List<HeapElement> listElements) {
		log.debug(">>> Entering MinHeap(listElements={})", listElements);
        if (listElements == null) {
			log.warn("Throwing IllegalArgumentException from MinHeap(listElements={})", listElements);
            throw new IllegalArgumentException("Input list cannot be null");
        }

        minHeap = new ArrayList<>();

		log.debug("MinHeap(listElements={}): minHeap → {}", listElements, minHeap);
        // Safe initialization: directly add elements first
        for (HeapElement heapElement : listElements) {
            if (heapElement != null) {
                minHeap.add(heapElement);
            } else {
                System.out.println("Null element. Not added to heap");
            }
        }

        // Heapify the array bottom-up
        for (int i = minHeap.size() / 2; i >= 0; i--) {
            heapifyDown(i + 1);
        }

        if (minHeap.isEmpty()) {
            System.out.println("No element has been added, empty heap.");
        }
		log.debug("<<< Exiting MinHeap(listElements={})", listElements);
    }

    /**
     * Retrieves the element at the specified index without removing it.
     * Note: The index is 1-based for consistency with heap operations.
     *
     * @param elementIndex 1-based index of the element to retrieve
     * @return HeapElement at the specified index
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public HeapElement getElement(int elementIndex) {
		log.debug(">>> Entering getElement(elementIndex={})", elementIndex);
        if ((elementIndex <= 0) || (elementIndex > minHeap.size())) {
			log.warn("Throwing IndexOutOfBoundsException from getElement(elementIndex={})", elementIndex);
		log.debug("<<< Exiting getElement(elementIndex={})", elementIndex);
            throw new IndexOutOfBoundsException("Index " + elementIndex + " is out of heap range [1, " + minHeap.size() + "]");
        }
        return minHeap.get(elementIndex - 1);
    }

    /**
     * Retrieves the key value of an element at the specified index.
     *
     * @param elementIndex 1-based index of the element
     * @return double value representing the key
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    private double getElementKey(int elementIndex) {
		log.debug(">>> Entering getElementKey(elementIndex={})", elementIndex);
        if ((elementIndex <= 0) || (elementIndex > minHeap.size())) {
			log.warn("Throwing IndexOutOfBoundsException from getElementKey(elementIndex={})", elementIndex);
		log.debug("<<< Exiting getElementKey(elementIndex={})", elementIndex);
            throw new IndexOutOfBoundsException("Index " + elementIndex + " is out of heap range [1, " + minHeap.size() + "]");
        }
        return minHeap.get(elementIndex - 1).getKey();
    }

    /**
     * Swaps two elements in the heap.
     *
     * @param index1 1-based index of first element
     * @param index2 1-based index of second element
     */
    private void swap(int index1, int index2) {
		log.debug(">>> Entering swap(index1={},index2={})", index1, index2);
        HeapElement temporaryElement = minHeap.get(index1 - 1);
        minHeap.set(index1 - 1, minHeap.get(index2 - 1));
		log.debug("swap(index1={},index2={}): temporaryElement → {}", index1, index2, temporaryElement);
        minHeap.set(index2 - 1, temporaryElement);
		log.debug("<<< Exiting swap(index1={},index2={})", index1, index2);
    }

    /**
     * Maintains heap properties by moving an element down the heap.
     * Used specifically during initialization.
     *
     * @param elementIndex 1-based index of the element to heapify
     */
    private void heapifyDown(int elementIndex) {
		log.debug(">>> Entering heapifyDown(elementIndex={})", elementIndex);
        int smallest = elementIndex - 1; // Convert to 0-based index
        int leftChild = 2 * elementIndex - 1;
		log.debug("heapifyDown(elementIndex={}): smallest → {}", elementIndex, smallest);
        int rightChild = 2 * elementIndex;

        // Check if left child is smaller than root
        if (leftChild < minHeap.size() && minHeap.get(leftChild).getKey() < minHeap.get(smallest).getKey()) {
            smallest = leftChild;
        }

        // Check if right child is smaller than smallest so far
        if (rightChild < minHeap.size() && minHeap.get(rightChild).getKey() < minHeap.get(smallest).getKey()) {
            smallest = rightChild;
        }

        // If smallest is not root
        if (smallest != elementIndex - 1) {
            HeapElement swap = minHeap.get(elementIndex - 1);
			log.debug("heapifyDown(elementIndex={}): swap → {}", elementIndex, swap);
            minHeap.set(elementIndex - 1, minHeap.get(smallest));
            minHeap.set(smallest, swap);

            // Recursively heapify the affected sub-tree
            heapifyDown(smallest + 1); // Convert back to 1-based index
        }
		log.debug("<<< Exiting heapifyDown(elementIndex={})", elementIndex);
    }

    /**
     * Moves an element up the heap until heap properties are satisfied.
     * This operation is called after insertion to maintain heap properties.
     *
     * @param elementIndex 1-based index of the element to move up
     */
    private void toggleUp(int elementIndex) {
		log.debug(">>> Entering toggleUp(elementIndex={})", elementIndex);
        if (elementIndex <= 1) {
            return;
        }

        double key = minHeap.get(elementIndex - 1).getKey();
		log.warn("toggleUp(elementIndex={}): key → {}", elementIndex, key);
        int parentIndex = (int) Math.floor(elementIndex / 2.0);
		log.debug("toggleUp(elementIndex={}): parentIndex → {}", elementIndex, parentIndex);

        while (elementIndex > 1 && getElementKey(parentIndex) > key) {
            swap(elementIndex, parentIndex);
            elementIndex = parentIndex;
            parentIndex = (int) Math.floor(elementIndex / 2.0);
        }
		log.debug("<<< Exiting toggleUp(elementIndex={})", elementIndex);
    }

    /**
     * Moves an element down the heap until heap properties are satisfied.
     * This operation is called after deletion to maintain heap properties.
     *
     * @param elementIndex 1-based index of the element to move down
     */
    private void toggleDown(int elementIndex) {
		log.debug(">>> Entering toggleDown(elementIndex={})", elementIndex);
        double key = minHeap.get(elementIndex - 1).getKey();
        int size = minHeap.size();
		log.debug("toggleDown(elementIndex={}): size → {}", elementIndex, size);
		log.warn("toggleDown(elementIndex={}): key → {}", elementIndex, key);

        while (true) {
            int smallest = elementIndex;
			log.debug("toggleDown(elementIndex={}): smallest → {}", elementIndex, smallest);
            int leftChild = 2 * elementIndex;
            int rightChild = 2 * elementIndex + 1;

            if (leftChild <= size && getElementKey(leftChild) < key) {
                smallest = leftChild;
            }

            if (rightChild <= size && getElementKey(rightChild) < getElementKey(smallest)) {
                smallest = rightChild;
            }

            if (smallest == elementIndex) {
                break;
            }

            swap(elementIndex, smallest);
            elementIndex = smallest;
        }
		log.debug("<<< Exiting toggleDown(elementIndex={})", elementIndex);
    }

    /**
     * Extracts and returns the minimum element from the heap.
     *
     * @return HeapElement with the lowest key
     * @throws EmptyHeapException if the heap is empty
     */
    private HeapElement extractMin() throws EmptyHeapException {
		log.debug(">>> Entering extractMin()");
        if (minHeap.isEmpty()) {
			log.warn("Throwing EmptyHeapException from extractMin()");
            throw new EmptyHeapException("Cannot extract from empty heap");
        }
        HeapElement result = minHeap.getFirst();
		log.debug("extractMin(): result → {}", result);
        deleteElement(1);
		log.debug("<<< Exiting extractMin()");
        return result;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void insertElement(HeapElement element) {
		log.debug(">>> Entering insertElement(element={})", element);
        if (element == null) {
			log.warn("Throwing IllegalArgumentException from insertElement(element={})", element);
            throw new IllegalArgumentException("Cannot insert null element");
        }
        minHeap.add(element);
        toggleUp(minHeap.size());
		log.debug("<<< Exiting insertElement(element={})", element);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteElement(int elementIndex) throws EmptyHeapException {
		log.debug(">>> Entering deleteElement(elementIndex={})", elementIndex);
        if (minHeap.isEmpty()) {
			log.warn("Throwing EmptyHeapException from deleteElement(elementIndex={})", elementIndex);
			long start = System.currentTimeMillis();
            throw new EmptyHeapException("Cannot delete from empty heap");
        }
        if ((elementIndex > minHeap.size()) || (elementIndex <= 0)) {
			log.warn("Throwing IndexOutOfBoundsException from deleteElement(elementIndex={})", elementIndex);
			log.info("deleteElement(elementIndex)={}: delete query executed in {} ms", elementIndex, (System.currentTimeMillis() - start));
            throw new IndexOutOfBoundsException("Index " + elementIndex + " is out of heap range [1, " + minHeap.size() + "]");
        }

        // Replace with last element and remove last position
        minHeap.set(elementIndex - 1, minHeap.getLast());
        minHeap.removeLast();

        // No need to toggle if we just removed the last element
        if (!minHeap.isEmpty() && elementIndex <= minHeap.size()) {
            // Determine whether to toggle up or down
            if (elementIndex > 1 && getElementKey(elementIndex) < getElementKey((int) Math.floor(elementIndex / 2.0))) {
                toggleUp(elementIndex);
            } else {
                toggleDown(elementIndex);
            }
        }
		log.debug("<<< Exiting deleteElement(elementIndex={})", elementIndex);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public HeapElement getElement() throws EmptyHeapException {
        return extractMin();
    }

    /**
     * Returns the current size of the heap.
     *
     * @return number of elements in the heap
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return minHeap.size();
    }

    /**
     * Checks if the heap is empty.
     *
     * @return true if the heap contains no elements
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return minHeap.isEmpty();
    }
}
