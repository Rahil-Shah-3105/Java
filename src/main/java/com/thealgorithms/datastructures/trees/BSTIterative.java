package com.thealgorithms.datastructures.trees;

import com.thealgorithms.datastructures.trees.BinaryTree.Node;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 *
 * <h1>Binary Search Tree (Iterative)</h1>
 *
 * <p>
 * An implementation of BST iteratively. Binary Search Tree is a binary tree
 * which satisfies three properties: left child is less than root node, right
 * child is grater than root node, both left and right child must themselves be
 * a BST.
 *
 * @author [Lakhan Nad](<a href="https://github.com/Lakhan-Nad">git-Lakhan Nad</a>)
 */

public class BSTIterative {
private static final Logger log = LoggerFactory.getLogger(BSTIterative.class);

    /**
     * Reference for the node of BST.
     */
    private Node root;

    /**
     * Default Constructor Initializes the root of BST with null.
     */
    BSTIterative() {
		log.debug(">>> Entering BSTIterative()");
        root = null;
		log.debug("<<< Exiting BSTIterative()");
    }

    public Node getRoot() {
		log.debug(">>> Entering getRoot()");
		log.debug("<<< Exiting getRoot()");
        return root;
    }

    /**
     * A method to insert a new value in BST. If the given value is already
     * present in BST the insertion is ignored.
     *
     * @param data the value to be inserted
     */
    public void add(int data) {
		log.debug(">>> Entering add(data={})", data);
        Node parent = null;
        Node temp = this.root;
		log.debug("add(data={}): parent → {}", data, parent);
        int rightOrLeft = -1;
		log.debug("add(data={}): rightOrLeft → {}", data, rightOrLeft);
        /* Finds the proper place this node can
         * be placed in according to rules of BST.
         */
        while (temp != null) {
            if (temp.data > data) {
                parent = temp;
                temp = parent.left;
                rightOrLeft = 0;
            } else if (temp.data < data) {
                parent = temp;
                temp = parent.right;
                rightOrLeft = 1;
            } else {
                System.out.println(data + " is already present in BST.");
                return; // if data already present we ignore insertion
            }
        }
        /* Creates a newNode with the value passed
         * Since this data doesn't already exists
         */
        Node newNode = new Node(data);
		log.debug("add(data={}): newNode → {}", data, newNode);
        /* If the parent node is null
         * then the insertion is to be done in
         * root itself.
         */
        if (parent == null) {
            this.root = newNode;
        } else {
			log.debug("add(data={}): this.root → {}", data, this.root);
            /* Check if insertion is to be made in
             * left or right subtree.
             */
            if (rightOrLeft == 0) {
                parent.left = newNode;
				log.debug("add(data={}): parent.left → {}", data, parent.left);
            } else {
                parent.right = newNode;
				log.debug("add(data={}): parent.right → {}", data, parent.right);
            }
        }
		log.debug("<<< Exiting add(data={})", data);
    }

    /**
     * A method to delete the node in BST. If node is present it will be deleted
     *
     * @param data the value that needs to be deleted
     */
    public void remove(int data) {
		log.debug(">>> Entering remove(data={})", data);
        Node parent = null;
        Node temp = this.root;
		log.debug("remove(data={}): parent → {}", data, parent);
        int rightOrLeft = -1;
		log.debug("remove(data={}): rightOrLeft → {}", data, rightOrLeft);
        /* Find the parent of the node and node itself
         * That is to be deleted.
         * parent variable store parent
         * temp stores node itself.
         * rightOrLeft use to keep track weather child
         * is left or right subtree
         */
        while (temp != null) {
            if (temp.data == data) {
                break;
            } else if (temp.data > data) {
                parent = temp;
                temp = parent.left;
                rightOrLeft = 0;
            } else {
                parent = temp;
                temp = parent.right;
                rightOrLeft = 1;
            }
        }
        /* If temp is null than node with given value is not
         * present in our tree.
         */
        if (temp != null) {
            Node replacement; // used to store the new values for replacing nodes
            if (temp.right == null && temp.left == null) { // Leaf node Case
                replacement = null;
            } else if (temp.right == null) { // Node with only right child
                replacement = temp.left;
				log.debug("remove(data={}): replacement → {}", data, replacement);
                temp.left = null;
            } else if (temp.left == null) { // Node with only left child
				log.debug("remove(data={}): temp.left → {}", data, temp.left);
                replacement = temp.right;
                temp.right = null;
            } else {
				log.debug("remove(data={}): temp.right → {}", data, temp.right);
                /* If both left and right child are present
                 * we replace this nodes data with
                 * leftmost node's data in its right subtree
                 * to maintain the balance of BST.
                 * And then delete that node
                 */
                if (temp.right.left == null) {
                    temp.data = temp.right.data;
					log.debug("remove(data={}): temp.data → {}", data, temp.data);
                    replacement = temp;
                    temp.right = temp.right.right;
                } else {
                    Node parent2 = temp.right;
					log.debug("remove(data={}): parent2 → {}", data, parent2);
                    Node child = temp.right.left;
					log.debug("remove(data={}): child → {}", data, child);
                    while (child.left != null) {
                        parent2 = child;
                        child = parent2.left;
                    }
                    temp.data = child.data;
                    parent2.left = child.right;
					log.debug("remove(data={}): parent2.left → {}", data, parent2.left);
                    replacement = temp;
                }
            }
            /* Change references of parent after
             * deleting the child.
             */
            if (parent == null) {
                this.root = replacement;
            } else {
				log.debug("remove(data={}): this.root → {}", data, this.root);
                if (rightOrLeft == 0) {
                    parent.left = replacement;
					log.debug("remove(data={}): parent.left → {}", data, parent.left);
                } else {
                    parent.right = replacement;
					log.debug("remove(data={}): parent.right → {}", data, parent.right);
                }
            }
        }
		log.debug("<<< Exiting remove(data={})", data);
    }

    /**
     * A method to check if given data exists in out Binary Search Tree.
     *
     * @param data the value that needs to be searched for
     * @return boolean representing if the value was find
     */
    public boolean find(int data) {
		log.debug(">>> Entering find(data={})", data);
        Node temp = this.root;
        /* Check if node exists
         */
        while (temp != null) {
            if (temp.data > data) {
                temp = temp.left;
            } else if (temp.data < data) {
                temp = temp.right;
            } else {
                /* If found return true
                 */
                System.out.println(data + " is present in the BST.");
                return true;
            }
        }
        System.out.println(data + " not found.");
		log.debug("<<< Exiting find(data={})", data);
        return false;
    }
}
