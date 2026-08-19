package com.thealgorithms.sorts;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MergeSortRecursive {
private static final Logger log = LoggerFactory.getLogger(MergeSortRecursive.class);

    List<Integer> arr;

    public MergeSortRecursive(List<Integer> arr) {
		log.debug(">>> Entering MergeSortRecursive(arr={})", arr);
        this.arr = arr;
		log.debug("<<< Exiting MergeSortRecursive(arr={})", arr);
    }

    public List<Integer> mergeSort() {
		log.debug(">>> Entering mergeSort()");
		log.debug("<<< Exiting mergeSort()");
        return merge(arr);
    }

    private static List<Integer> merge(List<Integer> arr) {
		log.debug(">>> Entering merge(arr={})", arr);
        // base condition
        if (arr.size() <= 1) {
            return arr;
        }

        int arrLength = arr.size();
		log.debug("merge(arr={}): arrLength → {}", arr, arrLength);
        int half = arrLength / 2;
        List<Integer> arrA = arr.subList(0, half);
		log.debug("merge(arr={}): arrA → {}", arr, arrA);
        List<Integer> arrB = arr.subList(half, arr.size());
		log.debug("merge(arr={}): arrB → {}", arr, arrB);

        // recursion
        arrA = merge(arrA);
        arrB = merge(arrB);

		log.debug("<<< Exiting merge(arr={})", arr);
        return sort(arrA, arrB);
    }

    private static List<Integer> sort(List<Integer> unsortedA, List<Integer> unsortedB) {
		log.debug(">>> Entering sort(unsortedA={},unsortedB={})", unsortedA, unsortedB);
        if (unsortedA.isEmpty() && unsortedB.isEmpty()) {
            return new ArrayList<>();
        }
        if (unsortedA.isEmpty()) {
            return unsortedB;
        }
        if (unsortedB.isEmpty()) {
            return unsortedA;
        }
        if (unsortedA.get(0) <= unsortedB.get(0)) {
            List<Integer> newAl = new ArrayList<Integer>() {
                { add(unsortedA.get(0)); }
            };
            newAl.addAll(sort(unsortedA.subList(1, unsortedA.size()), unsortedB));
            return newAl;
        } else {
            List<Integer> newAl = new ArrayList<Integer>() {
                { add(unsortedB.get(0)); }
            };
            newAl.addAll(sort(unsortedA, unsortedB.subList(1, unsortedB.size())));
			log.debug("<<< Exiting sort(unsortedA={},unsortedB={})", unsortedA, unsortedB);
            return newAl;
        }
    }
}
