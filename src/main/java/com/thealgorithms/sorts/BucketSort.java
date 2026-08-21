package com.thealgorithms.sorts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BucketSort class provides a method to sort an array of elements using the Bucket Sort algorithm
 * and implements the SortAlgorithm interface.
 */
public class BucketSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(BucketSort.class);

    // Constant that defines the divisor for determining the number of buckets
    private static final int BUCKET_DIVISOR = 10;

    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array.length == 0) {
            return array;
        }

        T min = findMin(array);
		log.debug("sort(array={}): min → {}", array, min);
        T max = findMax(array);
		log.debug("sort(array={}): max → {}", array, max);
        int numberOfBuckets = calculateNumberOfBuckets(array.length);
		log.debug("sort(array={}): numberOfBuckets → {}", array, numberOfBuckets);

        List<List<T>> buckets = initializeBuckets(numberOfBuckets);
        distributeElementsIntoBuckets(array, buckets, min, max, numberOfBuckets);

		log.debug("<<< Exiting sort(array={})", array);
        return concatenateBuckets(buckets, array);
    }

    /**
     * Calculates the number of buckets to use based on the size of the array.
     *
     * @param arrayLength the length of the array
     * @return the number of buckets
     */
    private int calculateNumberOfBuckets(final int arrayLength) {
		log.debug(">>> Entering calculateNumberOfBuckets(arrayLength={})", arrayLength);
		log.debug("<<< Exiting calculateNumberOfBuckets(arrayLength={})", arrayLength);
        return Math.max(arrayLength / BUCKET_DIVISOR, 1);
    }

    /**
     * Initializes a list of empty buckets.
     *
     * @param numberOfBuckets the number of buckets to initialize
     * @param <T> the type of elements to be sorted
     * @return a list of empty buckets
     */
    private <T extends Comparable<T>> List<List<T>> initializeBuckets(int numberOfBuckets) {
		log.debug(">>> Entering initializeBuckets(numberOfBuckets={})", numberOfBuckets);
        List<List<T>> buckets = new ArrayList<>(numberOfBuckets);
        for (int i = 0; i < numberOfBuckets; i++) {
            buckets.add(new ArrayList<>());
        }
		log.debug("<<< Exiting initializeBuckets(numberOfBuckets={})", numberOfBuckets);
        return buckets;
    }

    /**
     * Distributes elements from the array into the appropriate buckets.
     *
     * @param array the array of elements to distribute
     * @param buckets the list of buckets
     * @param min the minimum value in the array
     * @param max the maximum value in the array
     * @param numberOfBuckets the total number of buckets
     * @param <T> the type of elements in the array
     */
    private <T extends Comparable<T>> void distributeElementsIntoBuckets(T[] array, List<List<T>> buckets, final T min, final T max, final int numberOfBuckets) {
		log.debug(">>> Entering distributeElementsIntoBuckets(array={},buckets={},min={},max={},numberOfBuckets={})", array, buckets, min, max, numberOfBuckets);
        for (final T element : array) {
            int bucketIndex = hash(element, min, max, numberOfBuckets);
			log.debug("distributeElementsIntoBuckets(array={},buckets={},min={},max={},numberOfBuckets={}): bucketIndex → {}", array, buckets, min, max, numberOfBuckets, bucketIndex);
            buckets.get(bucketIndex).add(element);
        }
		log.debug("<<< Exiting distributeElementsIntoBuckets(array={},buckets={},min={},max={},numberOfBuckets={})", array, buckets, min, max, numberOfBuckets);
    }

    /**
     * Concatenates the sorted buckets back into the original array.
     *
     * @param buckets the list of sorted buckets
     * @param array the original array
     * @param <T> the type of elements in the array
     * @return the sorted array
     */
    private <T extends Comparable<T>> T[] concatenateBuckets(Iterable<List<T>> buckets, T[] array) {
		log.debug(">>> Entering concatenateBuckets(buckets={},array={})", buckets, array);
        int index = 0;
        for (List<T> bucket : buckets) {
            Collections.sort(bucket);
            for (T element : bucket) {
                array[index++] = element;
            }
        }
		log.debug("<<< Exiting concatenateBuckets(buckets={},array={})", buckets, array);
        return array;
    }

    /**
     * The method computes the index of the bucket in which a given element should be placed.
     * This is done by "normalizing" the element within the range of the array's minimum (min) and maximum (max) values,
     * and then mapping this normalized value to a specific bucket index.
     *
     * @param element the element of the array
     * @param min the minimum value in the array
     * @param max the maximum value in the array
     * @param numberOfBuckets the total number of buckets
     * @param <T> the type of elements in the array
     * @return the index of the bucket
     */
    private <T extends Comparable<T>> int hash(final T element, final T min, final T max, final int numberOfBuckets) {
		log.debug(">>> Entering hash(element={},min={},max={},numberOfBuckets={})", element, min, max, numberOfBuckets);
        double range = max.compareTo(min);
		log.debug("hash(element={},min={},max={},numberOfBuckets={}): range → {}", element, min, max, numberOfBuckets, range);
        double normalizedValue = element.compareTo(min) / range;
		log.debug("hash(element={},min={},max={},numberOfBuckets={}): normalizedValue → {}", element, min, max, numberOfBuckets, normalizedValue);
		log.debug("<<< Exiting hash(element={},min={},max={},numberOfBuckets={})", element, min, max, numberOfBuckets);
        return (int) (normalizedValue * (numberOfBuckets - 1));
    }

    private <T extends Comparable<T>> T findMin(T[] array) {
		log.debug(">>> Entering findMin(array={})", array);
        T min = array[0];
        for (T element : array) {
			log.debug("findMin(array={}): min → {}", array, min);
            if (SortUtils.less(element, min)) {
                min = element;
            }
        }
		log.debug("<<< Exiting findMin(array={})", array);
        return min;
    }

    private <T extends Comparable<T>> T findMax(T[] array) {
		log.debug(">>> Entering findMax(array={})", array);
        T max = array[0];
        for (T element : array) {
			log.debug("findMax(array={}): max → {}", array, max);
            if (SortUtils.greater(element, max)) {
                max = element;
            }
        }
		log.debug("<<< Exiting findMax(array={})", array);
        return max;
    }
}
