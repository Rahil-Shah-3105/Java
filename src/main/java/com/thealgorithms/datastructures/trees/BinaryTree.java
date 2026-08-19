package com.thealgorithms.datastructures.trees;

import java.util.LinkedList;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
 * This entire class is used to build a Binary Tree data structure. There is the
 * Node Class and the Tree Class, both explained below.
 */
/**
 * A binary tree is a data structure in which an element has two
 * successors(children). The left child is usually smaller than the parent, and
 * the right child is usually bigger.
 *
 * @author Unknown
 */
public class BinaryTree {
private static final Logger log = LoggerFactory.getLogger(BinaryTree.class);

    /**
     * This class implements the nodes that will go on the Binary Tree. They
     * consist of the data in them, the node to the left, the node to the right,
     * and the parent from which they came from.
     *
     * @author Unknown
     */
    static class Node {

        /**
         * Data for the node
         */
        public int data;
        /**
         * The Node to the left of this one
         */
        public Node left;
        /**
         * The Node to the right of this one
         */
        public Node right;
        /**
         * The parent of this node
         */
        public Node parent;

        /**
         * Constructor of Node
         *
         * @param value Value to put in the node
         */
        Node(int value) {
			log.debug(">>> Entering Node(value={})", value);
            data = value;
            left = null;
			log.debug("Node(value={}): left → {}", value, left);
            right = null;
			log.debug("Node(value={}): right → {}", value, right);
            parent = null;
			log.debug("<<< Exiting Node(value={})", value);
        }
    }

    /**
     * The root of the Binary Tree
     */
    private Node root;

    /**
     * Constructor
     */
    public BinaryTree() {
		log.debug(">>> Entering BinaryTree()");
        root = null;
		log.debug("<<< Exiting BinaryTree()");
    }

    /**
     * Parameterized Constructor
     */
    public BinaryTree(Node root) {
        this.root = root;
    }

    /**
     * Method to find a Node with a certain value
     *
     * @param key Value being looked for
     * @return The node if it finds it, otherwise returns the parent
     */
    public Node find(int key) {
		log.debug(">>> Entering find(key={})", key);
        Node current = root;
        while (current != null) {
			log.debug("find(key={}): current → {}", key, current);
            if (key < current.data) {
                if (current.left == null) {
                    return current; // The key isn't exist, returns the parent
                }
                current = current.left;
            } else if (key > current.data) {
                if (current.right == null) {
                    return current;
                }
                current = current.right;
            } else { // If you find the value return it
                return current;
            }
        }
		log.debug("<<< Exiting find(key={})", key);
        return null;
    }

    /**
     * Inserts certain value into the Binary Tree
     *
     * @param value Value to be inserted
     */
    public void put(int value) {
		log.debug(">>> Entering put(value={})", value);
        Node newNode = new Node(value);
        if (root == null) {
			log.debug("put(value={}): newNode → {}", value, newNode);
            root = newNode;
			log.warn("put(value={}): root → {}", value, root);
        } else {
            // This will return the soon to be parent of the value you're inserting
            Node parent = find(value);

			log.debug("put(value={}): parent → {}", value, parent);
            // This if/else assigns the new node to be either the left or right child of the parent
            if (value < parent.data) {
                parent.left = newNode;
				log.debug("put(value={}): parent.left → {}", value, parent.left);
                parent.left.parent = parent;
            } else {
                parent.right = newNode;
				log.debug("put(value={}): parent.right → {}", value, parent.right);
                parent.right.parent = parent;
            }
        }
		log.debug("<<< Exiting put(value={})", value);
    }

    /**
     * Deletes a given value from the Binary Tree
     *
     * @param value Value to be deleted
     * @return If the value was deleted
     */
    public boolean remove(int value) {
		log.debug(">>> Entering remove(value={})", value);
        // temp is the node to be deleted
        Node temp = find(value);

        // If the value doesn't exist
        if (temp.data != value) {
            return false;
        }

        // No children
        if (temp.right == null && temp.left == null) {
            if (temp == root) {
                root = null;
				log.warn("remove(value={}): root → {}", value, root);
            } // This if/else assigns the new node to be either the left or right child of the
            // parent
            else if (temp.parent.data < temp.data) {
                temp.parent.right = null;
            } else {
                temp.parent.left = null;
            }
            return true;
        } // Two children
        else if (temp.left != null && temp.right != null) {
            Node successor = findSuccessor(temp);

            // The left tree of temp is made the left tree of the successor
            successor.left = temp.left;
            successor.left.parent = successor;

            // If the successor has a right child, the child's grandparent is it's new parent
            if (successor.parent != temp) {
                if (successor.right != null) {
                    successor.right.parent = successor.parent;
                    successor.parent.left = successor.right;
                } else {
                    successor.parent.left = null;
                }
                successor.right = temp.right;
                successor.right.parent = successor;
            }

            if (temp == root) {
                successor.parent = null;
                root = successor;
            } // If you're not deleting the root
            else {
                successor.parent = temp.parent;

                // This if/else assigns the new node to be either the left or right child of the
                // parent
                if (temp.parent.data < temp.data) {
                    temp.parent.right = successor;
                } else {
                    temp.parent.left = successor;
                }
            }
            return true;
        } // One child
        else {
            // If it has a right child
            if (temp.right != null) {
                if (temp == root) {
                    root = temp.right;
                    return true;
                }

                temp.right.parent = temp.parent;

                // Assigns temp to left or right child
                if (temp.data < temp.parent.data) {
                    temp.parent.left = temp.right;
                } else {
                    temp.parent.right = temp.right;
                }
            } // If it has a left child
            else {
                if (temp == root) {
                    root = temp.left;
                    return true;
                }

                temp.left.parent = temp.parent;

                // Assigns temp to left or right side
                if (temp.data < temp.parent.data) {
                    temp.parent.left = temp.left;
                } else {
                    temp.parent.right = temp.left;
                }
            }
			log.debug("<<< Exiting remove(value={})", value);
            return true;
        }
    }

    /**
     * This method finds the Successor to the Node given. Move right once and go
     * left down the tree as far as you can
     *
     * @param n Node that you want to find the Successor of
     * @return The Successor of the node
     */
    public Node findSuccessor(Node n) {
		log.debug(">>> Entering findSuccessor(n={})", n);
        if (n.right == null) {
            return n;
        }
        Node current = n.right;
		log.debug("findSuccessor(n={}): current → {}", n, current);
        Node parent = n.right;
		log.debug("findSuccessor(n={}): parent → {}", n, parent);
        while (current != null) {
            parent = current;
            current = current.left;
        }
		log.debug("<<< Exiting findSuccessor(n={})", n);
        return parent;
    }

    /**
     * Returns the root of the Binary Tree
     *
     * @return the root of the Binary Tree
     */
    public Node getRoot() {
		log.debug(">>> Entering getRoot()");
		log.debug("<<< Exiting getRoot()");
        return root;
    }

    /**
     * Prints leftChild - root - rightChild This is the equivalent of a depth
     * first search
     *
     * @param localRoot The local root of the binary tree
     */
    public void inOrder(Node localRoot) {
		log.debug(">>> Entering inOrder(localRoot={})", localRoot);
        if (localRoot != null) {
            inOrder(localRoot.left);
            System.out.print(localRoot.data + " ");
            inOrder(localRoot.right);
        }
		log.debug("<<< Exiting inOrder(localRoot={})", localRoot);
    }

    /**
     * Prints root - leftChild - rightChild
     *
     * @param localRoot The local root of the binary tree
     */
    public void preOrder(Node localRoot) {
		log.debug(">>> Entering preOrder(localRoot={})", localRoot);
        if (localRoot != null) {
            System.out.print(localRoot.data + " ");
            preOrder(localRoot.left);
            preOrder(localRoot.right);
        }
		log.debug("<<< Exiting preOrder(localRoot={})", localRoot);
    }

    /**
     * Prints leftChild - rightChild - root
     *
     * @param localRoot The local root of the binary tree
     */
    public void postOrder(Node localRoot) {
		log.debug(">>> Entering postOrder(localRoot={})", localRoot);
        if (localRoot != null) {
            postOrder(localRoot.left);
            postOrder(localRoot.right);
            System.out.print(localRoot.data + " ");
        }
		log.debug("<<< Exiting postOrder(localRoot={})", localRoot);
    }

    /**
     * Prints the tree in a breadth first search order This is similar to
     * pre-order traversal, but instead of being implemented with a stack (or
     * recursion), it is implemented with a queue
     *
     * @param localRoot The local root of the binary tree
     */
    public void bfs(Node localRoot) {
		log.debug(">>> Entering bfs(localRoot={})", localRoot);
        // Create a queue for the order of the nodes
        Queue<Node> queue = new LinkedList<>();
		log.debug("bfs(localRoot={}): queue → {}", localRoot, queue);

        // If the give root is null, then we don't add to the queue
        // and won't do anything
        if (localRoot != null) {
            queue.add(localRoot);
        }

        // Continue until the queue is empty
        while (!queue.isEmpty()) {
            // Get the next node on the queue to visit
            localRoot = queue.remove();
			log.debug("bfs(localRoot={}): localRoot → {}", localRoot, localRoot);

            // Print the data from the node we are visiting
            System.out.print(localRoot.data + " ");

            // Add the children to the queue if not null
            if (localRoot.right != null) {
                queue.add(localRoot.right);
            }
            if (localRoot.left != null) {
                queue.add(localRoot.left);
            }
        }
		log.debug("<<< Exiting bfs(localRoot={})", localRoot);
    }
}
