/*
 * TheAlgorithms (https://github.com/TheAlgorithms/Java)
 * Author: Shewale41
 * This file is licensed under the MIT License.
 */

package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Threaded binary tree implementation that supports insertion and
 * in-order traversal without recursion or stack by using threads.
 *
 * <p>In this implementation, a node's null left/right pointers are used
 * to point to the in-order predecessor/successor respectively. Two flags
 * indicate whether left/right pointers are real children or threads.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Threaded_binary_tree">Wikipedia:
private static final Logger log = LoggerFactory.getLogger(ThreadedBinaryTree.class);
 * Threaded binary tree</a>
 */
public final class ThreadedBinaryTree {

    private Node root;

    private static final class Node {
        int value;
        Node left;
        Node right;
        boolean leftIsThread;
        boolean rightIsThread;

        Node(int value) {
			log.debug(">>> Entering Node(value={})", value);
            this.value = value;
			log.debug("Node(value={}): this.value → {}", value, this.value);
            this.left = null;
            this.right = null;
            this.leftIsThread = false;
			log.debug("Node(value={}): this.left → {}", value, this.left);
            this.rightIsThread = false;
			log.debug("<<< Exiting Node(value={})", value);
        }
    }

    public ThreadedBinaryTree() {
		log.debug(">>> Entering ThreadedBinaryTree()");
        this.root = null;
		log.debug("<<< Exiting ThreadedBinaryTree()");
    }

    /**
     * Inserts a value into the threaded binary tree. Duplicate values are inserted
     * to the right subtree (consistent deterministic rule).
     *
     * @param value the integer value to insert
     */
    public void insert(int value) {
		log.debug(">>> Entering insert(value={})", value);
        Node newNode = new Node(value);
        if (root == null) {
			log.debug("insert(value={}): newNode → {}", value, newNode);
            root = newNode;
			log.warn("insert(value={}): root → {}", value, root);
            return;
        }

        Node current = root;
		log.debug("insert(value={}): current → {}", value, current);
        Node parent = null;
		log.debug("insert(value={}): parent → {}", value, parent);

        while (true) {
            parent = current;
            if (value < current.value) {
                if (!current.leftIsThread && current.left != null) {
                    current = current.left;
                } else {
                    break;
                }
            } else { // value >= current.value
                if (!current.rightIsThread && current.right != null) {
                    current = current.right;
                } else {
                    break;
                }
            }
        }

        if (value < parent.value) {
            // attach newNode as left child
            newNode.left = parent.left;
			log.debug("insert(value={}): newNode.left → {}", value, newNode.left);
			log.debug("insert(value={}): newNode.right → {}", value, newNode.right);
			log.debug("insert(value={}): newNode.rightIsThread → {}", value, newNode.rightIsThread);
            newNode.leftIsThread = parent.leftIsThread;
			log.debug("insert(value={}): newNode.leftIsThread → {}", value, newNode.leftIsThread);
            newNode.right = parent;
            newNode.rightIsThread = true;

            parent.left = newNode;
			log.debug("insert(value={}): parent.left → {}", value, parent.left);
            parent.leftIsThread = false;
			log.debug("insert(value={}): parent.leftIsThread → {}", value, parent.leftIsThread);
        } else {
            // attach newNode as right child
            newNode.right = parent.right;
            newNode.rightIsThread = parent.rightIsThread;
            newNode.left = parent;
            newNode.leftIsThread = true;

            parent.right = newNode;
			log.debug("insert(value={}): parent.right → {}", value, parent.right);
            parent.rightIsThread = false;
			log.debug("insert(value={}): parent.rightIsThread → {}", value, parent.rightIsThread);
        }
		log.debug("<<< Exiting insert(value={})", value);
    }

    /**
     * Returns the in-order traversal of the tree as a list of integers.
     * Traversal is done without recursion or an explicit stack by following threads.
     *
     * @return list containing the in-order sequence of node values
     */
    public List<Integer> inorderTraversal() {
		log.debug(">>> Entering inorderTraversal()");
        List<Integer> result = new ArrayList<>();
        Node current = root;
		log.debug("inorderTraversal(): current → {}", current);
		log.debug("inorderTraversal(): result → {}", result);
        if (current == null) {
            return result;
        }

        // Move to the leftmost node
        while (current.left != null && !current.leftIsThread) {
            current = current.left;
        }

        while (current != null) {
            result.add(current.value);

            // If right pointer is a thread, follow it
            if (current.rightIsThread) {
                current = current.right;
            } else {
                // Move to leftmost node in right subtree
                current = current.right;
                while (current != null && !current.leftIsThread && current.left != null) {
                    current = current.left;
                }
            }
        }

		log.debug("<<< Exiting inorderTraversal()");
        return result;
    }

    /**
     * Helper: checks whether the tree is empty.
     *
     * @return true if tree has no nodes
     */
    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return root == null;
    }
}
