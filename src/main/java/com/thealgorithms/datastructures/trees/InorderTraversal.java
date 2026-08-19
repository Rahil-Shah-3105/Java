package com.thealgorithms.datastructures.trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Given tree is traversed in an 'inorder' way: LEFT -> ROOT -> RIGHT.
 * Below are given the recursive and iterative implementations.
 *
 * Complexities:
private static final Logger log = LoggerFactory.getLogger(InorderTraversal.class);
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
 * @author Albina Gimaletdinova on 21/02/2023
 */
public final class InorderTraversal {
    private InorderTraversal() {
	log.debug(">>> Entering InorderTraversal()");
    }
    public static List<Integer> recursiveInorder(BinaryTree.Node root) {
		log.debug(">>> Entering recursiveInorder(root={})", root);
        List<Integer> result = new ArrayList<>();
        recursiveInorder(root, result);
		log.debug("recursiveInorder(root={}): result → {}", root, result);
		log.debug("<<< Exiting recursiveInorder(root={})", root);
        return result;
    }

    public static List<Integer> iterativeInorder(BinaryTree.Node root) {
		log.debug(">>> Entering iterativeInorder(root={})", root);
        List<Integer> result = new ArrayList<>();
        if (root == null) {
			log.debug("iterativeInorder(root={}): result → {}", root, result);
            return result;
        }

        Deque<BinaryTree.Node> stack = new ArrayDeque<>();
		log.debug("iterativeInorder(root={}): stack → {}", root, stack);
        while (!stack.isEmpty() || root != null) {
            while (root != null) {
                stack.push(root);
                root = root.left;
				log.warn("iterativeInorder(root={}): root → {}", root, root);
            }
            root = stack.pop();
            result.add(root.data);
            root = root.right;
        }
		log.debug("<<< Exiting iterativeInorder(root={})", root);
        return result;
    }

    private static void recursiveInorder(BinaryTree.Node root, List<Integer> result) {
        if (root == null) {
            return;
        }
        recursiveInorder(root.left, result);
        result.add(root.data);
        recursiveInorder(root.right, result);
    }
}
