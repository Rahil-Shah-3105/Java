package com.thealgorithms.datastructures.heaps;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A Max Heap implementation where each node's key is higher than or equal to its children's keys.
 * This data structure provides O(log n) time complexity for insertion and deletion operations,
 * and O(1) for retrieving the maximum element.
 *
 * Properties:
 * 1. Complete Binary Tree
 * 2. Parent node's key ≥ Children nodes' keys
 * 3. Root contains the maximum element
 *
 * Example usage:
 * <pre>
 * List<HeapElement> elements = Arrays.asList(
 *     new HeapElement(5, "Five"),
 *     new HeapElement(2, "Two")
 * );
 * MaxHeap heap = new MaxHeap(elements);
 * heap.insertElement(new HeapElement(7, "Seven"));
 * HeapElement max = heap.getElement(); // Returns and removes the maximum element
 * </pre>
 *
 * @author Nicolas Renard
 */
public class MaxHeap implements Heap {
private static final Logger log = LoggerFactory.getLogger(MaxHeap.class);

    /** The internal list that stores heap elements */
    private final List<HeapElement> maxHeap;

    /**
     * Constructs a new MaxHeap from a list of elements.
     * Null elements in the input list are ignored.
     *
     * @param listElements List of HeapElement objects to initialize the heap
     * @throws IllegalArgumentException if the input list is null
     */
    public MaxHeap(List<HeapElement> listElements) {
		log.debug(">>> Entering MaxHeap(listElements={})", listElements);
        if (listElements == null) {
			log.warn("Throwing IllegalArgumentException from MaxHeap(listElements={})", listElements);
            throw new IllegalArgumentException("Input list cannot be null");
        }

        maxHeap = new ArrayList<>();

		log.debug("MaxHeap(listElements={}): maxHeap → {}", listElements, maxHeap);
        // Safe initialization: directly add non-null elements first
        for (HeapElement heapElement : listElements) {
            if (heapElement != null) {
                maxHeap.add(heapElement);
            }
        }

        // Heapify the array bottom-up
        for (int i = maxHeap.size() / 2; i >= 0; i--) {
            heapifyDown(i + 1); // +1 because heapifyDown expects 1-based index
        }
		log.debug("<<< Exiting MaxHeap(listElements={})", listElements);
    }

    /**
     * Maintains heap properties by moving an element down the heap.
     * Similar to toggleDown but used specifically during initialization.
     *
     * @param elementIndex 1-based index of the element to heapify
     */
    private void heapifyDown(int elementIndex) {
		log.debug(">>> Entering heapifyDown(elementIndex={})", elementIndex);
        int largest = elementIndex - 1;
        int leftChild = 2 * elementIndex - 1;
		log.debug("heapifyDown(elementIndex={}): largest → {}", elementIndex, largest);
        int rightChild = 2 * elementIndex;

        if (leftChild < maxHeap.size() && maxHeap.get(leftChild).getKey() > maxHeap.get(largest).getKey()) {
            largest = leftChild;
        }

        if (rightChild < maxHeap.size() && maxHeap.get(rightChild).getKey() > maxHeap.get(largest).getKey()) {
            largest = rightChild;
        }

        if (largest != elementIndex - 1) {
            HeapElement swap = maxHeap.get(elementIndex - 1);
			log.debug("heapifyDown(elementIndex={}): swap → {}", elementIndex, swap);
            maxHeap.set(elementIndex - 1, maxHeap.get(largest));
            maxHeap.set(largest, swap);

            heapifyDown(largest + 1);
        }
		log.debug("<<< Exiting heapifyDown(elementIndex={})", elementIndex);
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
        if ((elementIndex <= 0) || (elementIndex > maxHeap.size())) {
			log.warn("Throwing IndexOutOfBoundsException from getElement(elementIndex={})", elementIndex);
		log.debug("<<< Exiting getElement(elementIndex={})", elementIndex);
            throw new IndexOutOfBoundsException("Index " + elementIndex + " is out of heap range [1, " + maxHeap.size() + "]");
        }
        return maxHeap.get(elementIndex - 1);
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
        if ((elementIndex <= 0) || (elementIndex > maxHeap.size())) {
			log.warn("Throwing IndexOutOfBoundsException from getElementKey(elementIndex={})", elementIndex);
		log.debug("<<< Exiting getElementKey(elementIndex={})", elementIndex);
            throw new IndexOutOfBoundsException("Index " + elementIndex + " is out of heap range [1, " + maxHeap.size() + "]");
        }
        return maxHeap.get(elementIndex - 1).getKey();
    }

    /**
     * Swaps two elements in the heap.
     *
     * @param index1 1-based index of first element
     * @param index2 1-based index of second element
     */
    private void swap(int index1, int index2) {
		log.debug(">>> Entering swap(index1={},index2={})", index1, index2);
        HeapElement temporaryElement = maxHeap.get(index1 - 1);
        maxHeap.set(index1 - 1, maxHeap.get(index2 - 1));
		log.debug("swap(index1={},index2={}): temporaryElement → {}", index1, index2, temporaryElement);
        maxHeap.set(index2 - 1, temporaryElement);
		log.debug("<<< Exiting swap(index1={},index2={})", index1, index2);
    }

    /**
     * Moves an element up the heap until heap properties are satisfied.
     * This operation is called after insertion to maintain heap properties.
     *
     * @param elementIndex 1-based index of the element to move up
     */
    private void toggleUp(int elementIndex) {
		log.debug(">>> Entering toggleUp(elementIndex={})", elementIndex);
        double key = maxHeap.get(elementIndex - 1).getKey();
        while (elementIndex > 1 && getElementKey((int) Math.floor(elementIndex / 2.0)) < key) {
			log.warn("toggleUp(elementIndex={}): key → {}", elementIndex, key);
            swap(elementIndex, (int) Math.floor(elementIndex / 2.0));
            elementIndex = (int) Math.floor(elementIndex / 2.0);
			log.debug("toggleUp(elementIndex={}): elementIndex → {}", elementIndex, elementIndex);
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
        double key = maxHeap.get(elementIndex - 1).getKey();
        boolean wrongOrder = (2 * elementIndex <= maxHeap.size() && key < getElementKey(elementIndex * 2)) || (2 * elementIndex + 1 <= maxHeap.size() && key < getElementKey(elementIndex * 2 + 1));
		log.debug("toggleDown(elementIndex={}): wrongOrder → {}", elementIndex, wrongOrder);
		log.warn("toggleDown(elementIndex={}): key → {}", elementIndex, key);

        while (2 * elementIndex <= maxHeap.size() && wrongOrder) {
            int largerChildIndex;
            if (2 * elementIndex + 1 <= maxHeap.size() && getElementKey(elementIndex * 2 + 1) > getElementKey(elementIndex * 2)) {
                largerChildIndex = 2 * elementIndex + 1;
            } else {
                largerChildIndex = 2 * elementIndex;
				log.debug("toggleDown(elementIndex={}): largerChildIndex → {}", elementIndex, largerChildIndex);
            }

            swap(elementIndex, largerChildIndex);
            elementIndex = largerChildIndex;

            wrongOrder = (2 * elementIndex <= maxHeap.size() && key < getElementKey(elementIndex * 2)) || (2 * elementIndex + 1 <= maxHeap.size() && key < getElementKey(elementIndex * 2 + 1));
        }
		log.debug("<<< Exiting toggleDown(elementIndex={})", elementIndex);
    }

    /**
     * Extracts and returns the maximum element from the heap.
     *
     * @return HeapElement with the highest key
     * @throws EmptyHeapException if the heap is empty
     */
    private HeapElement extractMax() throws EmptyHeapException {
		log.debug(">>> Entering extractMax()");
        if (maxHeap.isEmpty()) {
			log.warn("Throwing EmptyHeapException from extractMax()");
            throw new EmptyHeapException("Cannot extract from an empty heap");
        }
        HeapElement result = maxHeap.getFirst();
		log.debug("extractMax(): result → {}", result);
        deleteElement(1);
		log.debug("<<< Exiting extractMax()");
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
        maxHeap.add(element);
        toggleUp(maxHeap.size());
		log.debug("<<< Exiting insertElement(element={})", element);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteElement(int elementIndex) throws EmptyHeapException {
		log.debug(">>> Entering deleteElement(elementIndex={})", elementIndex);
        if (maxHeap.isEmpty()) {
			log.warn("Throwing EmptyHeapException from deleteElement(elementIndex={})", elementIndex);
			long start = System.currentTimeMillis();
            throw new EmptyHeapException("Cannot delete from an empty heap");
        }
        if ((elementIndex > maxHeap.size()) || (elementIndex <= 0)) {
			log.warn("Throwing IndexOutOfBoundsException from deleteElement(elementIndex={})", elementIndex);
			log.info("deleteElement(elementIndex)={}: delete query executed in {} ms", elementIndex, (System.currentTimeMillis() - start));
            throw new IndexOutOfBoundsException("Index " + elementIndex + " is out of heap range [1, " + maxHeap.size() + "]");
        }

        // Replace with last element and remove last position
        maxHeap.set(elementIndex - 1, maxHeap.getLast());
        maxHeap.removeLast();

        // No need to toggle if we just removed the last element
        if (!maxHeap.isEmpty() && elementIndex <= maxHeap.size()) {
            // Determine whether to toggle up or down
            if (elementIndex > 1 && getElementKey(elementIndex) > getElementKey((int) Math.floor(elementIndex / 2.0))) {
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
        return extractMax();
    }

    /**
     * Returns the current size of the heap.
     *
     * @return number of elements in the heap
     */
    public int size() {
		log.debug(">>> Entering size()");
		log.debug("<<< Exiting size()");
        return maxHeap.size();
    }

    /**
     * Checks if the heap is empty.
     *
     * @return true if the heap contains no elements
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return maxHeap.isEmpty();
    }
}
