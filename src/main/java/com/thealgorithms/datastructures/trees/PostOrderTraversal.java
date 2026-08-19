package com.thealgorithms.datastructures.trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Given tree is traversed in a 'post-order' way: LEFT -> RIGHT -> ROOT.
 * Below are given the recursive and iterative implementations.
 * <p>
 * Complexities:
private static final Logger log = LoggerFactory.getLogger(PostOrderTraversal.class);
 * Recursive: O(n) - time, O(n) - space, where 'n' is the number of nodes in a tree.
 * <p>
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
public final class PostOrderTraversal {
    private PostOrderTraversal() {
	log.debug(">>> Entering PostOrderTraversal()");
    }
    public static List<Integer> recursivePostOrder(BinaryTree.Node root) {
		log.debug(">>> Entering recursivePostOrder(root={})", root);
        List<Integer> result = new ArrayList<>();
        recursivePostOrder(root, result);
		log.debug("recursivePostOrder(root={}): result → {}", root, result);
		log.debug("<<< Exiting recursivePostOrder(root={})", root);
        return result;
    }

    public static List<Integer> iterativePostOrder(BinaryTree.Node root) {
		log.debug(">>> Entering iterativePostOrder(root={})", root);
        LinkedList<Integer> result = new LinkedList<>();
        if (root == null) {
			log.debug("iterativePostOrder(root={}): result → {}", root, result);
            return result;
        }

        Deque<BinaryTree.Node> stack = new ArrayDeque<>();
		log.debug("iterativePostOrder(root={}): stack → {}", root, stack);
        stack.push(root);
        while (!stack.isEmpty()) {
            BinaryTree.Node node = stack.pop();
			log.debug("iterativePostOrder(root={}): node → {}", root, node);
            result.addFirst(node.data);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }

		log.debug("<<< Exiting iterativePostOrder(root={})", root);
        return result;
    }

    private static void recursivePostOrder(BinaryTree.Node root, List<Integer> result) {
        if (root == null) {
            return;
        }
        recursivePostOrder(root.left, result);
        recursivePostOrder(root.right, result);
        result.add(root.data);
    }
}
