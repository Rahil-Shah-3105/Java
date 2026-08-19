package com.thealgorithms.datastructures.trees;

import com.thealgorithms.datastructures.trees.BinaryTree.Node;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 *
 * <h1>Binary Search Tree (Recursive)</h1>
 *
 * An implementation of BST recursively. In recursive implementation the checks
 * are down the tree First root is checked if not found then its children are
 * checked Binary Search Tree is a binary tree which satisfies three properties:
 * left child is less than root node, right child is grater than root node, both
 * left and right children must themselves be a BST.
 *
 * <p>
 * I have made public functions as methods and to actually implement recursive
 * approach I have used private methods
 *
 * @author [Lakhan Nad](<a href="https://github.com/Lakhan-Nad">git-Lakhan Nad</a>)
 */
public class BSTRecursive {
private static final Logger log = LoggerFactory.getLogger(BSTRecursive.class);

    /**
     * only data member is root of BST
     */
    private Node root;

    /**
     * Constructor use to initialize node as null
     */
    BSTRecursive() {
		log.debug(">>> Entering BSTRecursive()");
        root = null;
		log.debug("<<< Exiting BSTRecursive()");
    }

    public Node getRoot() {
		log.debug(">>> Entering getRoot()");
		log.debug("<<< Exiting getRoot()");
        return root;
    }

    /**
     * Recursive method to delete a data if present in BST.
     *
     * @param node the current node to search for data
     * @param data the value to be deleted
     * @return Node the updated value of root parameter after delete operation
     */
    private Node delete(Node node, int data) {
		log.debug(">>> Entering delete(node={},data={})", node, data);
        if (node == null) {
            System.out.println("No such data present in BST.");
        } else if (node.data > data) {
            node.left = delete(node.left, data);
        } else if (node.data < data) {
            node.right = delete(node.right, data);
        } else {
            if (node.right == null && node.left == null) { // If it is leaf node
                node = null;
				log.debug("delete(node={},data={}): node → {}", node, data, node);
            } else if (node.left == null) { // If only right node is present
                Node temp = node.right;
                node.right = null;
				log.debug("delete(node={},data={}): node.right → {}", node, data, node.right);
                node = temp;
            } else if (node.right == null) { // Only left node is present
                Node temp = node.left;
                node.left = null;
				log.debug("delete(node={},data={}): node.left → {}", node, data, node.left);
                node = temp;
            } else { // both children are present
                Node temp = node.right;
                // Find leftmost child of right subtree
                while (temp.left != null) {
                    temp = temp.left;
                }
                node.data = temp.data;
				log.debug("delete(node={},data={}): node.data → {}", node, data, node.data);
                node.right = delete(node.right, temp.data);
            }
        }
		log.debug("<<< Exiting delete(node={},data={})", node, data);
        return node;
    }

    /**
     * Recursive insertion of value in BST.
     *
     * @param node to check if the data can be inserted in current node or its
     * subtree
     * @param data the value to be inserted
     * @return the modified value of the root parameter after insertion
     */
    private Node insert(Node node, int data) {
		log.debug(">>> Entering insert(node={},data={})", node, data);
        if (node == null) {
            node = new Node(data);
			log.debug("insert(node={},data={}): node → {}", node, data, node);
        } else if (node.data > data) {
            node.left = insert(node.left, data);
        } else if (node.data < data) {
            node.right = insert(node.right, data);
        }
		log.debug("<<< Exiting insert(node={},data={})", node, data);
        return node;
    }

    /**
     * Search recursively if the given value is present in BST or not.
     *
     * @param node the current node to check
     * @param data the value to be checked
     * @return boolean if data is present or not
     */
    private boolean search(Node node, int data) {
		log.debug(">>> Entering search(node={},data={})", node, data);
        if (node == null) {
            return false;
        } else if (node.data == data) {
            return true;
        } else if (node.data > data) {
            return search(node.left, data);
        } else {
			log.debug("<<< Exiting search(node={},data={})", node, data);
            return search(node.right, data);
        }
    }

    /**
     * add in BST. if the value is not already present it is inserted or else no
     * change takes place.
     *
     * @param data the value to be inserted
     */
    public void add(int data) {
		log.debug(">>> Entering add(data={})", data);
        this.root = insert(this.root, data);
		log.debug("<<< Exiting add(data={})", data);
    }

    /**
     * If data is present in BST delete it else do nothing.
     *
     * @param data the value to be removed
     */
    public void remove(int data) {
		log.debug(">>> Entering remove(data={})", data);
        this.root = delete(this.root, data);
		log.debug("<<< Exiting remove(data={})", data);
    }

    /**
     * To check if given value is present in tree or not.
     *
     * @param data the data to be found for
     */
    public boolean find(int data) {
		log.debug(">>> Entering find(data={})", data);
        if (search(this.root, data)) {
            System.out.println(data + " is present in given BST.");
            return true;
        }
        System.out.println(data + " not found.");
		log.debug("<<< Exiting find(data={})", data);
        return false;
    }
}
