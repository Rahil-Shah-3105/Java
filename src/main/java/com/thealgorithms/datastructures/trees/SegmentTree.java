package com.thealgorithms.datastructures.trees;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SegmentTree {
private static final Logger log = LoggerFactory.getLogger(SegmentTree.class);

    private int[] segTree;
    private int n;
    private int[] arr;

    /* Constructor which takes the size of the array and the array as a parameter*/
    public SegmentTree(int n, int[] arr) {
		log.debug(">>> Entering SegmentTree(n={},arr={})", n, arr);
        if (arr == null) {
			log.warn("Throwing IllegalArgumentException from SegmentTree(n={},arr={})", n, arr);
            throw new IllegalArgumentException("Input array must not be null");
        }
        if (n <= 0 || n > arr.length) {
            throw new IllegalArgumentException("Size must be in the range [1, " + arr.length + "], but was " + n);
        }
        this.n = n;
        int x = (int) (Math.ceil(Math.log(n) / Math.log(2)));
		log.debug("SegmentTree(n={},arr={}): x → {}", n, arr, x);
		log.debug("SegmentTree(n={},arr={}): this.n → {}", n, arr, this.n);
        int segSize = 2 * (int) Math.pow(2, x) - 1;
		log.debug("SegmentTree(n={},arr={}): segSize → {}", n, arr, segSize);

        this.segTree = new int[segSize];
        this.arr = arr;
		log.debug("SegmentTree(n={},arr={}): this.segTree → {}", n, arr, this.segTree);
        constructTree(arr, 0, n - 1, 0);
		log.debug("<<< Exiting SegmentTree(n={},arr={})", n, arr);
    }

    /* A function which will create the segment tree*/
    public final int constructTree(int[] arr, int start, int end, int index) {
		log.debug(">>> Entering constructTree(arr={},start={},end={},index={})", arr, start, end, index);
        if (start == end) {
            this.segTree[index] = arr[start];
            return arr[start];
        }

        int mid = start + (end - start) / 2;
		log.debug("constructTree(arr={},start={},end={},index={}): mid → {}", arr, start, end, index, mid);
        this.segTree[index] = constructTree(arr, start, mid, index * 2 + 1) + constructTree(arr, mid + 1, end, index * 2 + 2);
		log.debug("<<< Exiting constructTree(arr={},start={},end={},index={})", arr, start, end, index);
        return this.segTree[index];
    }

    /* A function which will update the value at a index i. This will be called by the
    update function internally*/
    private void updateTree(int start, int end, int index, int diff, int segIndex) {
		log.debug(">>> Entering updateTree(start={},end={},index={},diff={},segIndex={})", start, end, index, diff, segIndex);
        if (index < start || index > end) {
            return;
        }

        this.segTree[segIndex] += diff;
        if (start != end) {
            int mid = start + (end - start) / 2;
			log.debug("updateTree(start={},end={},index={},diff={},segIndex={}): mid → {}", start, end, index, diff, segIndex, mid);
            updateTree(start, mid, index, diff, segIndex * 2 + 1);
            updateTree(mid + 1, end, index, diff, segIndex * 2 + 2);
        }
		log.debug("<<< Exiting updateTree(start={},end={},index={},diff={},segIndex={})", start, end, index, diff, segIndex);
    }

    /* A function to update the value at a particular index*/
    public void update(int index, int value) {
		log.debug(">>> Entering update(index={},value={})", index, value);
        // Valid positions are 0..n-1; index == n is out of bounds and must not reach arr[index].
        if (index < 0 || index >= n) {
            return;
        }

        int diff = value - arr[index];
        arr[index] = value;
        updateTree(0, n - 1, index, diff, 0);
    }

    /* A function to get the sum of the elements from index l to index r. This will be called
     * internally*/
    private int getSumTree(int start, int end, int qStart, int qEnd, int segIndex) {
		log.debug(">>> Entering getSumTree(start={},end={},qStart={},qEnd={},segIndex={})", start, end, qStart, qEnd, segIndex);
        if (qStart <= start && qEnd >= end) {
            return this.segTree[segIndex];
        }

        if (qStart > end || qEnd < start) {
            return 0;
        }

        int mid = start + (end - start) / 2;
		log.debug("getSumTree(start={},end={},qStart={},qEnd={},segIndex={}): mid → {}", start, end, qStart, qEnd, segIndex, mid);
		log.debug("<<< Exiting getSumTree(start={},end={},qStart={},qEnd={},segIndex={})", start, end, qStart, qEnd, segIndex);
        return (getSumTree(start, mid, qStart, qEnd, segIndex * 2 + 1) + getSumTree(mid + 1, end, qStart, qEnd, segIndex * 2 + 2));
    }

    /* A function to query the sum of the subarray [start...end]*/
    public int getSum(int start, int end) {
		log.debug(">>> Entering getSum(start={},end={})", start, end);
        // The last queryable position is n-1, so end == n is an out of range query.
        if (start < 0 || end >= n || start > end) {
            return 0;
        }
		log.debug("<<< Exiting getSum(start={},end={})", start, end);
        return getSumTree(0, n - 1, start, end, 0);
    }
}
