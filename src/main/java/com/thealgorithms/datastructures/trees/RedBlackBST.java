package com.thealgorithms.datastructures.trees;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author jack870131
 */
public class RedBlackBST {
private static final Logger log = LoggerFactory.getLogger(RedBlackBST.class);

    private static final int RED = 0;
    private static final int BLACK = 1;

    private class Node {

        int key = -1;
        int color = BLACK;
        Node left = nil;
        Node right = nil;
        Node p = nil;

        Node(int key) {
			log.debug(">>> Entering Node(key={})", key);
            this.key = key;
			log.debug("<<< Exiting Node(key={})", key);
        }
    }

    private final Node nil = new Node(-1);
    private Node root = nil;

    public void printTree(Node node) {
		log.debug(">>> Entering printTree(node={})", node);
        if (node == nil) {
            return;
        }
        printTree(node.left);
        System.out.print(((node.color == RED) ? " R " : " B ") + "Key: " + node.key + " Parent: " + node.p.key + "\n");
        printTree(node.right);
		log.debug("<<< Exiting printTree(node={})", node);
    }

    public void printTreepre(Node node) {
		log.debug(">>> Entering printTreepre(node={})", node);
        if (node == nil) {
            return;
        }
        System.out.print(((node.color == RED) ? " R " : " B ") + "Key: " + node.key + " Parent: " + node.p.key + "\n");
        printTreepre(node.left);
        printTreepre(node.right);
		log.debug("<<< Exiting printTreepre(node={})", node);
    }

    private Node findNode(Node findNode, Node node) {
		log.debug(">>> Entering findNode(findNode={},node={})", findNode, node);
        if (root == nil) {
            return null;
        }
        if (findNode.key < node.key) {
            if (node.left != nil) {
                return findNode(findNode, node.left);
            }
        } else if (findNode.key > node.key) {
            if (node.right != nil) {
                return findNode(findNode, node.right);
            }
        } else if (findNode.key == node.key) {
		log.debug("<<< Exiting findNode(findNode={},node={})", findNode, node);
            return node;
        }
        return null;
    }

    private void insert(Node node) {
		log.debug(">>> Entering insert(node={})", node);
        Node temp = root;
        if (root == nil) {
            root = node;
			log.warn("insert(node={}): root → {}", node, root);
			log.debug("insert(node={}): node.p → {}", node, node.p);
            node.color = BLACK;
			log.debug("insert(node={}): node.color → {}", node, node.color);
            node.p = nil;
        } else {
            node.color = RED;
            while (true) {
                if (node.key < temp.key) {
                    if (temp.left == nil) {
                        temp.left = node;
						log.debug("insert(node={}): temp.left → {}", node, temp.left);
                        node.p = temp;
                        break;
                    } else {
                        temp = temp.left;
                    }
                } else if (node.key >= temp.key) {
                    if (temp.right == nil) {
                        temp.right = node;
						log.debug("insert(node={}): temp.right → {}", node, temp.right);
                        node.p = temp;
                        break;
                    } else {
                        temp = temp.right;
                    }
                }
            }
            fixTree(node);
        }
		log.debug("<<< Exiting insert(node={})", node);
    }

    private void fixTree(Node node) {
		log.debug(">>> Entering fixTree(node={})", node);
        while (node.p.color == RED) {
            Node y = nil;
			log.debug("fixTree(node={}): y → {}", node, y);
            if (node.p == node.p.p.left) {
                y = node.p.p.right;

                if (y != nil && y.color == RED) {
                    node.p.color = BLACK;
                    y.color = BLACK;
					log.debug("fixTree(node={}): y.color → {}", node, y.color);
                    node.p.p.color = RED;
                    node = node.p.p;
					log.debug("fixTree(node={}): node → {}", node, node);
                    continue;
                }
                if (node == node.p.right) {
                    node = node.p;
                    rotateLeft(node);
                }
                node.p.color = BLACK;
                node.p.p.color = RED;
                rotateRight(node.p.p);
            } else {
                y = node.p.p.left;
                if (y != nil && y.color == RED) {
                    node.p.color = BLACK;
                    y.color = BLACK;
                    node.p.p.color = RED;
                    node = node.p.p;
                    continue;
                }
                if (node == node.p.left) {
                    node = node.p;
                    rotateRight(node);
                }
                node.p.color = BLACK;
                node.p.p.color = RED;
                rotateLeft(node.p.p);
            }
        }
        root.color = BLACK;
		log.debug("fixTree(node={}): root.color → {}", node, root.color);
		log.debug("<<< Exiting fixTree(node={})", node);
    }

    void rotateLeft(Node node) {
		log.debug(">>> Entering rotateLeft(node={})", node);
        if (node.p != nil) {
            if (node == node.p.left) {
                node.p.left = node.right;
            } else {
                node.p.right = node.right;
            }
            node.right.p = node.p;
            node.p = node.right;
			log.debug("rotateLeft(node={}): node.p → {}", node, node.p);
            if (node.right.left != nil) {
                node.right.left.p = node;
            }
            node.right = node.right.left;
			log.debug("rotateLeft(node={}): node.right → {}", node, node.right);
            node.p.left = node;
        } else {
            Node right = root.right;
            root.right = right.left;
			log.debug("rotateLeft(node={}): root.right → {}", node, root.right);
            right.left.p = root;
            root.p = right;
			log.debug("rotateLeft(node={}): root.p → {}", node, root.p);
			log.debug("rotateLeft(node={}): right.p → {}", node, right.p);
			log.warn("rotateLeft(node={}): root → {}", node, root);
            right.left = root;
			log.debug("rotateLeft(node={}): right.left → {}", node, right.left);
            right.p = nil;
            root = right;
        }
		log.debug("<<< Exiting rotateLeft(node={})", node);
    }

    void rotateRight(Node node) {
		log.debug(">>> Entering rotateRight(node={})", node);
        if (node.p != nil) {
            if (node == node.p.left) {
                node.p.left = node.left;
            } else {
                node.p.right = node.left;
            }

            node.left.p = node.p;
            node.p = node.left;
			log.debug("rotateRight(node={}): node.p → {}", node, node.p);
            if (node.left.right != nil) {
                node.left.right.p = node;
            }
            node.left = node.left.right;
			log.debug("rotateRight(node={}): node.left → {}", node, node.left);
            node.p.right = node;
        } else {
            Node left = root.left;
            root.left = root.left.right;
			log.debug("rotateRight(node={}): root.left → {}", node, root.left);
            left.right.p = root;
            root.p = left;
			log.debug("rotateRight(node={}): root.p → {}", node, root.p);
			log.debug("rotateRight(node={}): left.p → {}", node, left.p);
			log.warn("rotateRight(node={}): root → {}", node, root);
            left.right = root;
			log.debug("rotateRight(node={}): left.right → {}", node, left.right);
            left.p = nil;
            root = left;
        }
		log.debug("<<< Exiting rotateRight(node={})", node);
    }

    void transplant(Node target, Node with) {
		log.debug(">>> Entering transplant(target={},with={})", target, with);
        if (target.p == nil) {
            root = with;
			log.warn("transplant(target={},with={}): root → {}", target, with, root);
        } else if (target == target.p.left) {
            target.p.left = with;
        } else {
            target.p.right = with;
			log.error("Exception in transplant(target={},with={}): {}", target, with, e.getMessage(), e);
			log.debug("transplant(target={},with={}): with.p → {}", target, with, with.p);
        }
        with.p = target.p;
		log.debug("<<< Exiting transplant(target={},with={})", target, with);
    }

    Node treeMinimum(Node subTreeRoot) {
		log.debug(">>> Entering treeMinimum(subTreeRoot={})", subTreeRoot);
        while (subTreeRoot.left != nil) {
            subTreeRoot = subTreeRoot.left;
        }
		log.debug("<<< Exiting treeMinimum(subTreeRoot={})", subTreeRoot);
        return subTreeRoot;
    }

    boolean delete(Node z) {
		log.debug(">>> Entering delete(z={})", z);
        Node result = findNode(z, root);
        if (result == null) {
			log.debug("delete(z={}): result → {}", z, result);
            return false;
        }
        Node x;
        Node y = z;
		log.debug("delete(z={}): y → {}", z, y);
        int yorigcolor = y.color;
		log.debug("delete(z={}): yorigcolor → {}", z, yorigcolor);

        if (z.left == nil) {
            x = z.right;
			log.debug("delete(z={}): x → {}", z, x);
            transplant(z, z.right);
        } else if (z.right == nil) {
            x = z.left;
            transplant(z, z.left);
        } else {
            y = treeMinimum(z.right);
            yorigcolor = y.color;
            x = y.right;
            if (y.p == z) {
                x.p = y;
				log.debug("delete(z={}): x.p → {}", z, x.p);
            } else {
                transplant(y, y.right);
                y.right = z.right;
				log.debug("delete(z={}): y.right → {}", z, y.right);
                y.right.p = y;
            }
            transplant(z, y);
            y.left = z.left;
			log.debug("delete(z={}): y.left → {}", z, y.left);
            y.left.p = y;
            y.color = z.color;
			log.debug("delete(z={}): y.color → {}", z, y.color);
        }
        if (yorigcolor == BLACK) {
            deleteFixup(x);
        }
		log.debug("<<< Exiting delete(z={})", z);
        return true;
    }

    void deleteFixup(Node x) {
		log.debug(">>> Entering deleteFixup(x={})", x);
        while (x != root && x.color == BLACK) {
            if (x == x.p.left) {
                Node w = x.p.right;
				log.debug("deleteFixup(x={}): w → {}", x, w);
                if (w.color == RED) {
                    w.color = BLACK;
					log.debug("deleteFixup(x={}): w.color → {}", x, w.color);
                    x.p.color = RED;
                    rotateLeft(x.p);
                    w = x.p.right;
                }
                if (w.left.color == BLACK && w.right.color == BLACK) {
                    w.color = RED;
                    x = x.p;
					log.debug("deleteFixup(x={}): x → {}", x, x);
                    continue;
                } else if (w.right.color == BLACK) {
                    w.left.color = BLACK;
                    w.color = RED;
                    rotateRight(w);
                    w = x.p.right;
                }
                if (w.right.color == RED) {
                    w.color = x.p.color;
                    x.p.color = BLACK;
                    w.right.color = BLACK;
                    rotateLeft(x.p);
                    x = root;
                }
            } else {
                Node w = x.p.left;
                if (w.color == RED) {
                    w.color = BLACK;
                    x.p.color = RED;
                    rotateRight(x.p);
                    w = x.p.left;
                }
                if (w.right.color == BLACK && w.left.color == BLACK) {
                    w.color = RED;
                    x = x.p;
                    continue;
                } else if (w.left.color == BLACK) {
                    w.right.color = BLACK;
                    w.color = RED;
                    rotateLeft(w);
                    w = x.p.left;
                }
                if (w.left.color == RED) {
                    w.color = x.p.color;
                    x.p.color = BLACK;
                    w.left.color = BLACK;
                    rotateRight(x.p);
                    x = root;
                }
            }
        }
        x.color = BLACK;
		log.debug("deleteFixup(x={}): x.color → {}", x, x.color);
		log.debug("<<< Exiting deleteFixup(x={})", x);
    }

    public void insertDemo() {
		log.debug(">>> Entering insertDemo()");
        Scanner scan = new Scanner(System.in);
        System.out.println("Add items");
		log.debug("insertDemo(): scan → {}", scan);

        int item;
        Node node;

        item = scan.nextInt();
        while (item != -999) {
			log.debug("insertDemo(): item → {}", item);
            node = new Node(item);
            insert(node);
			log.debug("insertDemo(): node → {}", node);
            item = scan.nextInt();
        }
        printTree(root);
        System.out.println("Pre order");
        printTreepre(root);
        scan.close();
		log.debug("<<< Exiting insertDemo()");
    }

    public void deleteDemo() {
		log.debug(">>> Entering deleteDemo()");
        Scanner scan = new Scanner(System.in);
        System.out.println("Delete items");
		log.debug("deleteDemo(): scan → {}", scan);
        int item;
        Node node;
        item = scan.nextInt();
        node = new Node(item);
        System.out.print("Deleting item " + item);
		log.debug("deleteDemo(): item → {}", item);
		log.debug("deleteDemo(): node → {}", node);
        if (delete(node)) {
            System.out.print(": deleted!");
        } else {
            System.out.print(": does not exist!");
        }

        System.out.println();
        printTree(root);
        System.out.println("Pre order");
        printTreepre(root);
        scan.close();
		log.debug("<<< Exiting deleteDemo()");
    }
}
