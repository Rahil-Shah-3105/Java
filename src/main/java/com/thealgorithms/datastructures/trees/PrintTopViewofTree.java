package com.thealgorithms.datastructures.trees; // Java program to print top view of Binary tree

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Class for a tree node
class TreeNode {
private static final Logger log = LoggerFactory.getLogger(PrintTopViewofTree.class);

    // Members

    int key;
    TreeNode left;
    TreeNode right;

    // Constructor
    TreeNode(int key) {
		log.debug(">>> Entering TreeNode(key={})", key);
        this.key = key;
		log.debug("TreeNode(key={}): this.key → {}", key, this.key);
        left = null;
        right = null;
		log.debug("<<< Exiting TreeNode(key={})", key);
    }
}

// A class to represent a queue item. The queue is used to do Level
// order traversal. Every Queue item contains node and horizontal
// distance of node from root
class QItem {

    TreeNode node;
    int hd;

    QItem(TreeNode n, int h) {
		log.debug(">>> Entering QItem(n={},h={})", n, h);
        node = n;
		log.debug("QItem(n={},h={}): node → {}", n, h, node);
        hd = h;
		log.debug("<<< Exiting QItem(n={},h={})", n, h);
    }
}

// Class for a Binary Tree
class Tree {

    TreeNode root;

    // Constructors
    Tree() {
		log.debug(">>> Entering Tree()");
        root = null;
		log.debug("<<< Exiting Tree()");
    }

    Tree(TreeNode n) {
        root = n;
    }

    // This method prints nodes in top view of binary tree
    public void printTopView() {
		log.debug(">>> Entering printTopView()");
        // base case
        if (root == null) {
            return;
        }

        // Creates an empty hashset
        HashSet<Integer> set = new HashSet<>();
		log.debug("printTopView(): set → {}", set);

        // Create a queue and add root to it
        Queue<QItem> queue = new LinkedList<QItem>();
		log.debug("printTopView(): queue → {}", queue);
        queue.add(new QItem(root, 0)); // Horizontal distance of root is 0

        // Standard BFS or level order traversal loop
        while (!queue.isEmpty()) {
            // Remove the front item and get its details
            QItem qi = queue.remove();
			log.debug("printTopView(): qi → {}", qi);
            int hd = qi.hd;
            TreeNode n = qi.node;

            // If this is the first node at its horizontal distance,
            // then this node is in top view
            if (!set.contains(hd)) {
                set.add(hd);
                System.out.print(n.key + " ");
            }

            // Enqueue left and right children of current node
            if (n.left != null) {
                queue.add(new QItem(n.left, hd - 1));
            }
            if (n.right != null) {
                queue.add(new QItem(n.right, hd + 1));
            }
        }
		log.debug("<<< Exiting printTopView()");
    }
}

// Driver class to test above methods
public final class PrintTopViewofTree {
    private PrintTopViewofTree() {
	log.debug(">>> Entering PrintTopViewofTree()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
		log.debug("<<< Exiting main(args={})", args);
        /* Create following Binary Tree
       1
     /  \
    2    3
     \
      4
       \
        5
         \
          6*/
        TreeNode root = new TreeNode(1);
		log.warn("main(args={}): root → {}", args, root);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.left.right.right = new TreeNode(5);
        root.left.right.right.right = new TreeNode(6);
        Tree t = new Tree(root);
		log.debug("main(args={}): t → {}", args, t);
        System.out.println("Following are nodes in top view of Binary Tree");
        t.printTopView();
    }
}
