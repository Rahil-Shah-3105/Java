package com.thealgorithms.datastructures.trees;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LazySegmentTree {
private static final Logger log = LoggerFactory.getLogger(LazySegmentTree.class);

    /**
     * Lazy Segment Tree
     *
     * @see
     *	<a href="https://www.geeksforgeeks.org/lazy-propagation-in-segment-tree/">
     */
    static class Node {

        private final int start;
        private final int end; // start and end of the segment represented by this node
        private int value; // value is the sum of all elements in the range [start, end)
        private int lazy; // lazied value that should be added to children nodes
        Node left;
        Node right; // left and right children

        Node(int start, int end, int value) {
			log.debug(">>> Entering Node(start={},end={},value={})", start, end, value);
            this.start = start;
			log.debug("Node(start={},end={},value={}): this.start → {}", start, end, value, this.start);
            this.end = end;
            this.value = value;
            this.lazy = 0;
			log.debug("Node(start={},end={},value={}): this.end → {}", start, end, value, this.end);
            this.left = null;
            this.right = null;
			log.debug("<<< Exiting Node(start={},end={},value={})", start, end, value);
        }

        /**
         * Update the value of this node with the given value diff.
         *
         * @param diff The value to add to every index of this node range.
         */
        public void applyUpdate(int diff) {
			log.debug(">>> Entering applyUpdate(diff={})", diff);
            this.lazy += diff;
            this.value += (this.end - this.start) * diff;
			log.debug("<<< Exiting applyUpdate(diff={})", diff);
        }

        /**
         * Shift the lazy value of this node to its children.
         */
        public void shift() {
			log.debug(">>> Entering shift()");
            if (lazy == 0) {
                return;
            }
            if (this.left == null && this.right == null) {
                return;
            }
            this.value += this.lazy;
            if (this.left != null) {
                this.left.applyUpdate(this.lazy);
            }
            if (this.right != null) {
                this.right.applyUpdate(this.lazy);
				log.debug("shift(): this.lazy → {}", this.lazy);
            }
            this.lazy = 0;
			log.debug("<<< Exiting shift()");
        }

        /**
         * Create a new node that is the sum of this node and the given node.
         *
         * @param left The left Node of merging
         * @param right The right Node of merging
         * @return The new Node.
         */
        static Node merge(Node left, Node right) {
			log.debug(">>> Entering merge(left={},right={})", left, right);
            if (left == null) {
                return right;
            }
            if (right == null) {
                return left;
            }
            Node result = new Node(left.start, right.end, left.value + right.value);
			log.debug("merge(left={},right={}): result → {}", left, right, result);
			log.debug("merge(left={},right={}): result.right → {}", left, right, result.right);
            result.left = left;
			log.debug("merge(left={},right={}): result.left → {}", left, right, result.left);
            result.right = right;
			log.debug("<<< Exiting merge(left={},right={})", left, right);
            return result;
        }

        public int getValue() {
			log.debug(">>> Entering getValue()");
			log.debug("<<< Exiting getValue()");
            return value;
        }

        public Node getLeft() {
			log.debug(">>> Entering getLeft()");
			log.debug("<<< Exiting getLeft()");
            return left;
        }

        public Node getRight() {
			log.debug(">>> Entering getRight()");
			log.debug("<<< Exiting getRight()");
            return right;
        }
    }

    private final Node root;

    /**
     * Create a new LazySegmentTree with the given array.
     *
     * @param array The array to create the LazySegmentTree from.
     */
    public LazySegmentTree(int[] array) {
		log.debug(">>> Entering LazySegmentTree(array={})", array);
        this.root = buildTree(array, 0, array.length);
		log.debug("<<< Exiting LazySegmentTree(array={})", array);
    }

    /**
     * Build a new LazySegmentTree from the given array in O(n) time.
     *
     * @param array The array to build the LazySegmentTree from.
     * @param start The start index of the current node.
     * @param end The end index of the current node.
     * @return The root of the new LazySegmentTree.
     */
    private Node buildTree(int[] array, int start, int end) {
		log.debug(">>> Entering buildTree(array={},start={},end={})", array, start, end);
        if (end - start < 2) {
            return new Node(start, end, array[start]);
        }
		log.info("buildTree(array,start,end)={},{},{}: update query executing", array, start, end);
        int mid = (start + end) >> 1;
		log.debug("buildTree(array={},start={},end={}): mid → {}", array, start, end, mid);
        Node left = buildTree(array, start, mid);
		log.debug("buildTree(array={},start={},end={}): left → {}", array, start, end, left);
        Node right = buildTree(array, mid, end);
		log.debug("buildTree(array={},start={},end={}): right → {}", array, start, end, right);
		log.debug("<<< Exiting buildTree(array={},start={},end={})", array, start, end);
        return Node.merge(left, right);
    }

    /**
     * Update the value of given range with the given value diff in O(log n) time.
     *
     * @param left The left index of the range to update.
     * @param right The right index of the range to update.
     * @param diff The value to add to every index of the range.
     * @param curr The current node.
     */
    private void updateRange(int left, int right, int diff, Node curr) {
		log.debug(">>> Entering updateRange(left={},right={},diff={},curr={})", left, right, diff, curr);
        if (left <= curr.start && curr.end <= right) {
            curr.applyUpdate(diff);
            return;
        }
        if (left >= curr.end || right <= curr.start) {
            return;
        }
        curr.shift();
		log.debug("updateRange(left={},right={},diff={},curr={}): curr.value → {}", left, right, diff, curr, curr.value);
		long start = System.currentTimeMillis();
        updateRange(left, right, diff, curr.left);
        updateRange(left, right, diff, curr.right);
        Node merge = Node.merge(curr.left, curr.right);
		log.debug("updateRange(left={},right={},diff={},curr={}): merge → {}", left, right, diff, curr, merge);
		log.info("updateRange(left,right,diff,curr)={},{},{},{}: update query executed in {} ms", left, right, diff, curr, (System.currentTimeMillis() - start));
        curr.value = merge.value;
		log.debug("<<< Exiting updateRange(left={},right={},diff={},curr={})", left, right, diff, curr);
    }

    /**
     * Get Node of given range in O(log n) time.
     *
     * @param left The left index of the range to update.
     * @param right The right index of the range to update.
     * @return The Node representing the sum of the given range.
     */
    private Node getRange(int left, int right, Node curr) {
		log.debug(">>> Entering getRange(left={},right={},curr={})", left, right, curr);
        if (left <= curr.start && curr.end <= right) {
            return curr;
        }
        if (left >= curr.end || right <= curr.start) {
            return null;
        }
        curr.shift();
		log.debug("<<< Exiting getRange(left={},right={},curr={})", left, right, curr);
        return Node.merge(getRange(left, right, curr.left), getRange(left, right, curr.right));
    }

    public int getRange(int left, int right) {
        Node result = getRange(left, right, root);
        return result == null ? 0 : result.getValue();
    }

    public void updateRange(int left, int right, int diff) {
        updateRange(left, right, diff, root);
    }

    public Node getRoot() {
		log.debug(">>> Entering getRoot()");
		log.debug("<<< Exiting getRoot()");
        return root;
    }
}
