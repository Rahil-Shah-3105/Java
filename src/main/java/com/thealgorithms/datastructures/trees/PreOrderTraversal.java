package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Given tree is traversed in a 'pre-order' way: ROOT -> LEFT -> RIGHT.
 * Below are given the recursive and iterative implementations.
 *
 * Complexities:
private static final Logger log = LoggerFactory.getLogger(PreOrderTraversal.class);
 * Recursive: O(n) - time, O(n) - space, where 'n' is the number of nodes in a tree.
 *
 * Iterative: O(n) - time, O(h) - space, where 'n' is the number of nodes in a tree
 * and 'h' is the height of a binary tree.
 * In the worst case 'h' can be O(n) if tree is completely unbalanced, for instance:
 * 5
 *  \
 *   6
 *    \
 *     7
 *      \
 *       8
 *
 * @author Albina Gimaletdinova on 17/02/2023
 */
public final class PreOrderTraversal {
    private PreOrderTraversal() {
	log.debug(">>> Entering PreOrderTraversal()");
    }
    public static List<Integer> recursivePreOrder(BinaryTree.Node root) {
		log.debug(">>> Entering recursivePreOrder(root={})", root);
        List<Integer> result = new ArrayList<>();
        recursivePreOrder(root, result);
		log.debug("recursivePreOrder(root={}): result → {}", root, result);
		log.debug("<<< Exiting recursivePreOrder(root={})", root);
        return result;
    }

    public static List<Integer> iterativePreOrder(BinaryTree.Node root) {
		log.debug(">>> Entering iterativePreOrder(root={})", root);
        List<Integer> result = new ArrayList<>();
        if (root == null) {
			log.debug("iterativePreOrder(root={}): result → {}", root, result);
            return result;
        }

        Deque<BinaryTree.Node> stack = new LinkedList<>();
		log.debug("iterativePreOrder(root={}): stack → {}", root, stack);
        stack.push(root);
        while (!stack.isEmpty()) {
            BinaryTree.Node node = stack.pop();
			log.debug("iterativePreOrder(root={}): node → {}", root, node);
            result.add(node.data);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }

		log.debug("<<< Exiting iterativePreOrder(root={})", root);
        return result;
    }

    private static void recursivePreOrder(BinaryTree.Node root, List<Integer> result) {
        if (root == null) {
            return;
        }
        result.add(root.data);
        recursivePreOrder(root.left, result);
        recursivePreOrder(root.right, result);
    }
}
