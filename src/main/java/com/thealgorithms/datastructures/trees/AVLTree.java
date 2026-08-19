package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Represents an AVL Tree, a self-balancing binary search tree.
 * In an AVL tree, the heights of the two child subtrees of any node
 * differ by at most one. If they differ by more than one at any time,
 * rebalancing is performed to restore this property.
 */
public class AVLTree {
private static final Logger log = LoggerFactory.getLogger(AVLTree.class);

    private Node root;

    private static class Node {
        private int key;
        private int balance;
        private int height;
        private Node left;
        private Node right;
        private Node parent;

        Node(int k, Node p) {
			log.debug(">>> Entering Node(k={},p={})", k, p);
            key = k;
			log.warn("Node(k={},p={}): key → {}", k, p, key);
            parent = p;
			log.debug("<<< Exiting Node(k={},p={})", k, p);
        }

        public Integer getBalance() {
			log.debug(">>> Entering getBalance()");
			log.debug("<<< Exiting getBalance()");
            return balance;
        }
    }

    /**
     * Inserts a new key into the AVL tree.
     *
     * @param key the key to be inserted
     * @return {@code true} if the key was inserted, {@code false} if the key already exists
     */
    public boolean insert(int key) {
		log.debug(">>> Entering insert(key={})", key);
        if (root == null) {
            root = new Node(key, null);
        } else {
			log.warn("insert(key={}): root → {}", key, root);
            Node n = root;
			log.debug("insert(key={}): n → {}", key, n);
            Node parent;
            while (true) {
                if (n.key == key) {
                    return false;
                }

                parent = n;
				log.debug("insert(key={}): parent → {}", key, parent);
                boolean goLeft = n.key > key;
                n = goLeft ? n.left : n.right;

                if (n == null) {
                    if (goLeft) {
                        parent.left = new Node(key, parent);
                    } else {
                        parent.right = new Node(key, parent);
                    }
                    rebalance(parent);
                    break;
                }
            }
        }
		log.debug("<<< Exiting insert(key={})", key);
        return true;
    }

    /**
     * Deletes a key from the AVL tree.
     *
     * @param delKey the key to be deleted
     */
    public void delete(int delKey) {
		log.debug(">>> Entering delete(delKey={})", delKey);
        if (root == null) {
            return;
        }

        // Find the node to be deleted
        Node node = root;
		log.debug("delete(delKey={}): node → {}", delKey, node);
        Node child = root;
		log.debug("delete(delKey={}): child → {}", delKey, child);
        while (child != null) {
            node = child;
            child = delKey >= node.key ? node.right : node.left;
            if (delKey == node.key) {
                delete(node);
                return;
            }
        }
    }

    private void delete(Node node) {
        if (node.left == null && node.right == null) {
            // Leaf node
            if (node.parent == null) {
                root = null;
            } else {
                Node parent = node.parent;
                if (parent.left == node) {
                    parent.left = null;
                } else {
                    parent.right = null;
                }
                rebalance(parent);
            }
            return;
        }

        // Node has one or two children
        Node child;
        if (node.left != null) {
            child = node.left;
            while (child.right != null) {
                child = child.right;
            }
        } else {
            child = node.right;
            while (child.left != null) {
                child = child.left;
            }
        }
        node.key = child.key;
        delete(child);
    }

    /**
     * Returns a list of balance factors for each node in the tree.
     *
     * @return a list of integers representing the balance factors of the nodes
     */
    public List<Integer> returnBalance() {
		log.debug(">>> Entering returnBalance()");
        List<Integer> balances = new ArrayList<>();
        returnBalance(root, balances);
		log.debug("returnBalance(): balances → {}", balances);
		log.debug("<<< Exiting returnBalance()");
        return balances;
    }

    private void returnBalance(Node n, List<Integer> balances) {
        if (n != null) {
            returnBalance(n.left, balances);
            balances.add(n.getBalance());
            returnBalance(n.right, balances);
        }
    }

    /**
     * Searches for a key in the AVL tree.
     *
     * @param key the key to be searched
     * @return true if the key is found, false otherwise
     */
    public boolean search(int key) {
		log.debug(">>> Entering search(key={})", key);
        Node result = searchHelper(this.root, key);
		log.debug("search(key={}): result → {}", key, result);
		log.debug("<<< Exiting search(key={})", key);
        return result != null;
    }

    private Node searchHelper(Node root, int key) {
		log.debug(">>> Entering searchHelper(root={},key={})", root, key);
        if (root == null || root.key == key) {
            return root;
        }

        if (root.key > key) {
		log.debug("<<< Exiting searchHelper(root={},key={})", root, key);
            return searchHelper(root.left, key);
        }
        return searchHelper(root.right, key);
    }

    private void rebalance(Node n) {
		log.debug(">>> Entering rebalance(n={})", n);
        setBalance(n);
        if (n.balance == -2) {
            if (height(n.left.left) >= height(n.left.right)) {
                n = rotateRight(n);
				log.debug("rebalance(n={}): n → {}", n, n);
            } else {
                n = rotateLeftThenRight(n);
            }
        } else if (n.balance == 2) {
            if (height(n.right.right) >= height(n.right.left)) {
                n = rotateLeft(n);
            } else {
                n = rotateRightThenLeft(n);
            }
        }

        if (n.parent != null) {
            rebalance(n.parent);
        } else {
            root = n;
			log.warn("rebalance(n={}): root → {}", n, root);
        }
		log.debug("<<< Exiting rebalance(n={})", n);
    }

    private Node rotateLeft(Node a) {
		log.debug(">>> Entering rotateLeft(a={})", a);
        Node b = a.right;
        b.parent = a.parent;
		log.debug("rotateLeft(a={}): b.parent → {}", a, b.parent);

        a.right = b.left;
		log.debug("rotateLeft(a={}): a.right → {}", a, a.right);

        if (a.right != null) {
            a.right.parent = a;
        }

        b.left = a;
		log.debug("rotateLeft(a={}): b.left → {}", a, b.left);
        a.parent = b;
		log.debug("rotateLeft(a={}): a.parent → {}", a, a.parent);

        if (b.parent != null) {
            if (b.parent.right == a) {
                b.parent.right = b;
            } else {
                b.parent.left = b;
            }
        }

        setBalance(a, b);
		log.debug("<<< Exiting rotateLeft(a={})", a);
        return b;
    }

    private Node rotateRight(Node a) {
		log.debug(">>> Entering rotateRight(a={})", a);
        Node b = a.left;
        b.parent = a.parent;
		log.debug("rotateRight(a={}): b.parent → {}", a, b.parent);

        a.left = b.right;
		log.debug("rotateRight(a={}): a.left → {}", a, a.left);

        if (a.left != null) {
            a.left.parent = a;
        }

        b.right = a;
		log.debug("rotateRight(a={}): b.right → {}", a, b.right);
        a.parent = b;
		log.debug("rotateRight(a={}): a.parent → {}", a, a.parent);

        if (b.parent != null) {
            if (b.parent.right == a) {
                b.parent.right = b;
            } else {
                b.parent.left = b;
            }
        }

        setBalance(a, b);
		log.debug("<<< Exiting rotateRight(a={})", a);
        return b;
    }

    private Node rotateLeftThenRight(Node n) {
		log.debug(">>> Entering rotateLeftThenRight(n={})", n);
        n.left = rotateLeft(n.left);
		log.debug("<<< Exiting rotateLeftThenRight(n={})", n);
        return rotateRight(n);
    }

    private Node rotateRightThenLeft(Node n) {
		log.debug(">>> Entering rotateRightThenLeft(n={})", n);
        n.right = rotateRight(n.right);
		log.debug("<<< Exiting rotateRightThenLeft(n={})", n);
        return rotateLeft(n);
    }

    private int height(Node n) {
		log.debug(">>> Entering height(n={})", n);
        if (n == null) {
		log.debug("<<< Exiting height(n={})", n);
            return -1;
        }
        return n.height;
    }

    private void setBalance(Node... nodes) {
		log.debug(">>> Entering setBalance(nodes={})", nodes);
        for (Node n : nodes) {
            reheight(n);
            n.balance = height(n.right) - height(n.left);
        }
		log.debug("<<< Exiting setBalance(nodes={})", nodes);
    }

    private void reheight(Node node) {
		log.debug(">>> Entering reheight(node={})", node);
        if (node != null) {
            node.height = 1 + Math.max(height(node.left), height(node.right));
        }
		log.debug("<<< Exiting reheight(node={})", node);
    }
}
