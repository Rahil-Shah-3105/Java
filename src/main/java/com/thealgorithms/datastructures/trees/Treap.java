package com.thealgorithms.datastructures.trees;

import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Treap -> Tree + Heap
 * Also called as cartesian tree
 *
 * @see
 * <a href = "https://cp-algorithms.com/data_structures/treap.html" />
 */

public class Treap {
private static final Logger log = LoggerFactory.getLogger(Treap.class);

    public static class TreapNode {
        /**
         * TreapNode class defines the individual nodes in the Treap
         *
         * value -> holds the value of the node.
         * Binary Search Tree is built based on value.
         *
         * priority -> holds the priority of the node.
         * Heaps are maintained based on priority.
         * It is randomly assigned
         *
         * size -> holds the size of the subtree with current node as root
         *
         * left -> holds the left subtree
         * right -> holds the right subtree
         */
        public int value;
        private int priority;
        private int size;
        public TreapNode left;
        public TreapNode right;

        public TreapNode(int valueParam, int priorityParam) {
			log.debug(">>> Entering TreapNode(valueParam={},priorityParam={})", valueParam, priorityParam);
            value = valueParam;
            priority = priorityParam;
			log.debug("TreapNode(valueParam={},priorityParam={}): priority → {}", valueParam, priorityParam, priority);
            size = 1;
			log.debug("TreapNode(valueParam={},priorityParam={}): size → {}", valueParam, priorityParam, size);
            left = null;
			log.debug("TreapNode(valueParam={},priorityParam={}): left → {}", valueParam, priorityParam, left);
            right = null;
			log.debug("<<< Exiting TreapNode(valueParam={},priorityParam={})", valueParam, priorityParam);
        }

        /**
         * updateSize -> updates the subtree size of the current node
         */
        private void updateSize() {
			log.debug(">>> Entering updateSize()");
            size = 1;
            if (left != null) {
				log.debug("updateSize(): size → {}", size);
                size += left.size;
            }
            if (right != null) {
                size += right.size;
            }
			log.debug("<<< Exiting updateSize()");
        }
    }

    /**
     * root -> holds the root node in the Treap
     * random -> to generate random priority for the nodes in the Treap
     */
    private TreapNode root;
    private Random random = new Random();

    /**
     * Constructors
     *
     * Treap() -> create an empty Treap
     * Treap(int[] nodeValues) -> add the elements given in the array to the Treap
     */
    public Treap() {
		log.debug(">>> Entering Treap()");
        root = null;
		log.debug("<<< Exiting Treap()");
    }

    /**
     * merges two Treaps left and right into a single Treap
     *
     * @param left left Treap
     * @param right right Treap
     * @return root of merged Treap
     */
    private TreapNode merge(TreapNode left, TreapNode right) {
		log.debug(">>> Entering merge(left={},right={})", left, right);
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }

        if (left.priority > right.priority) {
            left.right = merge(left.right, right);
            left.updateSize();
            return left;
        } else {
            right.left = merge(left, right.left);
            right.updateSize();
			log.debug("<<< Exiting merge(left={},right={})", left, right);
            return right;
        }
    }

    /**
     * split the Treap into two Treaps where left Treap has nodes <= key and right Treap has nodes > key
     *
     * @param node root node to be split
     * @param key key to compare the nodes
     * @return TreapNode array of size 2.
     * TreapNode[0] contains the root of left Treap after split
     * TreapNode[1] contains the root of right Treap after split
     */
    private TreapNode[] split(TreapNode node, int key) {
		log.debug(">>> Entering split(node={},key={})", node, key);
        if (node == null) {
            return new TreapNode[] {null, null};
        }

        TreapNode[] result;

        if (node.value <= key) {
            result = split(node.right, key);
			log.debug("split(node={},key={}): result → {}", node, key, result);
            node.right = result[0];
			log.debug("split(node={},key={}): node.right → {}", node, key, node.right);
            node.updateSize();
            result[0] = node;
        } else {
            result = split(node.left, key);
            node.left = result[1];
			log.debug("split(node={},key={}): node.left → {}", node, key, node.left);
            node.updateSize();
            result[1] = node;
        }

		log.debug("<<< Exiting split(node={},key={})", node, key);
        return result;
    }

    /**
     * insert a node into the Treap
     *
     * @param value value to be inserted into the Treap
     * @return root of the Treap where the value is inserted
     */
    public TreapNode insert(int value) {
		log.debug(">>> Entering insert(value={})", value);
        if (root == null) {
            root = new TreapNode(value, random.nextInt());
			log.warn("insert(value={}): root → {}", value, root);
            return root;
        }

        TreapNode[] splitted = split(root, value);

        TreapNode node = new TreapNode(value, random.nextInt());
		log.debug("insert(value={}): node → {}", value, node);

        TreapNode tempMerged = merge(splitted[0], node);
		log.debug("insert(value={}): tempMerged → {}", value, tempMerged);
        tempMerged.updateSize();

        TreapNode merged = merge(tempMerged, splitted[1]);
		log.debug("insert(value={}): merged → {}", value, merged);
        merged.updateSize();

        root = merged;

		log.debug("<<< Exiting insert(value={})", value);
        return root;
    }

    /**
     * delete a value from root if present
     *
     * @param value value to be deleted from the Treap
     * @return root of the Treap where delete has been performed
     */
    public TreapNode delete(int value) {
		log.debug(">>> Entering delete(value={})", value);
        root = deleteNode(root, value);
		log.warn("delete(value={}): root → {}", value, root);
		log.debug("<<< Exiting delete(value={})", value);
        return root;
    }

    private TreapNode deleteNode(TreapNode root, int value) {
		log.debug(">>> Entering deleteNode(root={},value={})", root, value);
        if (root == null) {
            return null;
        }

        if (value < root.value) {
            root.left = deleteNode(root.left, value);
        } else if (value > root.value) {
            root.right = deleteNode(root.right, value);
        } else {
            root = merge(root.left, root.right);
			log.warn("deleteNode(root={},value={}): root → {}", root, value, root);
        }

        if (root != null) {
            root.updateSize();
        }
		log.debug("<<< Exiting deleteNode(root={},value={})", root, value);
        return root;
    }

    /**
     * print inorder traversal of the Treap
     */
    public void inOrder() {
		log.debug(">>> Entering inOrder()");
        System.out.print("{");
        printInorder(root);
        System.out.print("}");
		log.debug("<<< Exiting inOrder()");
    }

    private void printInorder(TreapNode root) {
		log.debug(">>> Entering printInorder(root={})", root);
        if (root == null) {
            return;
        }
        printInorder(root.left);
        System.out.print(root.value + ",");
        printInorder(root.right);
		log.debug("<<< Exiting printInorder(root={})", root);
    }

    /**
     * print preOrder traversal of the Treap
     */
    public void preOrder() {
		log.debug(">>> Entering preOrder()");
        System.out.print("{");
        printPreOrder(root);
        System.out.print("}");
		log.debug("<<< Exiting preOrder()");
    }

    private void printPreOrder(TreapNode root) {
		log.debug(">>> Entering printPreOrder(root={})", root);
        if (root == null) {
            return;
        }
        System.out.print(root.value + ",");
        printPreOrder(root.left);
        printPreOrder(root.right);
		log.debug("<<< Exiting printPreOrder(root={})", root);
    }

    /**
     * print postOrder traversal of the Treap
     */
    public void postOrder() {
		log.debug(">>> Entering postOrder()");
        System.out.print("{");
        printPostOrder(root);
        System.out.print("}");
		log.debug("<<< Exiting postOrder()");
    }

    private void printPostOrder(TreapNode root) {
		log.debug(">>> Entering printPostOrder(root={})", root);
        if (root == null) {
            return;
        }
        printPostOrder(root.left);
        printPostOrder(root.right);
        System.out.print(root.value + ",");
		log.debug("<<< Exiting printPostOrder(root={})", root);
    }

    /**
     * Search a value in the Treap
     *
     * @param value value to be searched for
     * @return node containing the value
     * null if not found
     */
    public TreapNode search(int value) {
		log.debug(">>> Entering search(value={})", value);
		log.debug("<<< Exiting search(value={})", value);
        return searchVal(root, value);
    }

    private TreapNode searchVal(TreapNode root, int value) {
		log.debug(">>> Entering searchVal(root={},value={})", root, value);
        if (root == null) {
            return null;
        }

        if (root.value == value) {
            return root;
        } else if (root.value < value) {
            return searchVal(root.right, value);
        } else {
			log.debug("<<< Exiting searchVal(root={},value={})", root, value);
            return searchVal(root.left, value);
        }
    }

    /**
     * find the lowerBound of a value in the Treap
     *
     * @param value value for which lowerBound is to be found
     * @return node which is the lowerBound of the value passed
     */
    public TreapNode lowerBound(int value) {
		log.debug(">>> Entering lowerBound(value={})", value);
        TreapNode lowerBoundNode = null;
        TreapNode current = root;
		log.debug("lowerBound(value={}): current → {}", value, current);
		log.debug("lowerBound(value={}): lowerBoundNode → {}", value, lowerBoundNode);

        while (current != null) {
            if (current.value >= value) {
                lowerBoundNode = current;
                current = current.left;
            } else {
                current = current.right;
            }
        }

		log.debug("<<< Exiting lowerBound(value={})", value);
        return lowerBoundNode;
    }

    /**
     * find the upperBound of a value in the Treap
     *
     * @param value value for which upperBound is to be found
     * @return node which is the upperBound of the value passed
     */
    public TreapNode upperBound(int value) {
		log.debug(">>> Entering upperBound(value={})", value);
        TreapNode upperBoundNode = null;
        TreapNode current = root;
		log.debug("upperBound(value={}): current → {}", value, current);
		log.debug("upperBound(value={}): upperBoundNode → {}", value, upperBoundNode);

        while (current != null) {
            if (current.value > value) {
                upperBoundNode = current;
                current = current.left;
            } else {
                current = current.right;
            }
        }

		log.debug("<<< Exiting upperBound(value={})", value);
        return upperBoundNode;
    }

    /**
     * returns size of the Treap
     */
    public int size() {
		log.debug(">>> Entering size()");
        if (root == null) {
		log.debug("<<< Exiting size()");
            return 0;
        }
        return root.size;
    }

    /**
     * returns if Treap is empty
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return root == null;
    }

    /**
     * returns root node of the Treap
     */
    public TreapNode getRoot() {
		log.debug(">>> Entering getRoot()");
		log.debug("<<< Exiting getRoot()");
        return root;
    }

    /**
     * returns left node of the TreapNode
     */
    public TreapNode getLeft(TreapNode node) {
		log.debug(">>> Entering getLeft(node={})", node);
		log.debug("<<< Exiting getLeft(node={})", node);
        return node.left;
    }

    /**
     * returns the right node of the TreapNode
     */
    public TreapNode getRight(TreapNode node) {
		log.debug(">>> Entering getRight(node={})", node);
		log.debug("<<< Exiting getRight(node={})", node);
        return node.right;
    }

    /**
     * prints the value, priority, size of the subtree of the TreapNode, left TreapNode and right TreapNode of the node
     */
    public String toString(TreapNode node) {
		log.debug(">>> Entering toString(node={})", node);
		log.debug("<<< Exiting toString(node={})", node);
        return "{value : " + node.value + ", priority : " + node.priority + ", subTreeSize = " + node.size + ", left = " + node.left + ", right = " + node.right + "}";
    }
}
