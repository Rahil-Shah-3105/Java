package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LevelOrderTraversal {
	private static final Logger log = LoggerFactory.getLogger(LevelOrderTraversal.class);
    private LevelOrderTraversal() {
	log.debug(">>> Entering LevelOrderTraversal()");
    }

    public static List<List<Integer>> traverse(BinaryTree.Node root) {
		log.debug(">>> Entering traverse(root={})", root);
        if (root == null) {
            return List.of();
        }

        List<List<Integer>> result = new ArrayList<>();

        Queue<BinaryTree.Node> q = new LinkedList<>();
		log.debug("traverse(root={}): q → {}", root, q);
        q.add(root);
        while (!q.isEmpty()) {
            int nodesOnLevel = q.size();
			log.debug("traverse(root={}): nodesOnLevel → {}", root, nodesOnLevel);
            List<Integer> level = new LinkedList<>();
			log.debug("traverse(root={}): level → {}", root, level);
            for (int i = 0; i < nodesOnLevel; i++) {
                BinaryTree.Node tempNode = q.poll();
				log.debug("traverse(root={}): tempNode → {}", root, tempNode);
                level.add(tempNode.data);

                if (tempNode.left != null) {
                    q.add(tempNode.left);
                }

                if (tempNode.right != null) {
                    q.add(tempNode.right);
                }
            }
            result.add(level);
        }
		log.debug("<<< Exiting traverse(root={})", root);
        return result;
    }

    /* Print nodes at the given level */
    public static void printGivenLevel(BinaryTree.Node root, int level) {
		log.debug(">>> Entering printGivenLevel(root={},level={})", root, level);
        if (root == null) {
            System.out.println("Root node must not be null! Exiting.");
            return;
        }
        if (level == 1) {
            System.out.print(root.data + " ");
        } else if (level > 1) {
            printGivenLevel(root.left, level - 1);
            printGivenLevel(root.right, level - 1);
        }
		log.debug("<<< Exiting printGivenLevel(root={},level={})", root, level);
    }
}
