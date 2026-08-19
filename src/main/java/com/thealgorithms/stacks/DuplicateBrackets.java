package com.thealgorithms.stacks;

import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for detecting unnecessary or redundant brackets in a mathematical expression.
 * Assumes the expression is balanced (i.e., all opening brackets have matching closing brackets).
 */
public final class DuplicateBrackets {
	private static final Logger log = LoggerFactory.getLogger(DuplicateBrackets.class);
    private DuplicateBrackets() {
	log.debug(">>> Entering DuplicateBrackets()");
    }

    /**
     * Checks for extra or redundant brackets in a given expression.
     *
     * @param expression the string representing the expression to be checked
     * @return true if there are extra or redundant brackets, false otherwise
     * @throws IllegalArgumentException if the input string is null
     */
    public static boolean check(String expression) {
		log.debug(">>> Entering check(expression={})", expression);
        if (expression == null) {
			log.warn("Throwing IllegalArgumentException from check(expression={})", expression);
            throw new IllegalArgumentException("Input expression cannot be null.");
        }

        Stack<Character> stack = new Stack<>();
		log.debug("check(expression={}): stack → {}", expression, stack);
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
			log.debug("check(expression={}): ch → {}", expression, ch);
            if (ch == ')') {
                if (stack.isEmpty() || stack.peek() == '(') {
                    return true;
                }
                while (!stack.isEmpty() && stack.peek() != '(') {
                    stack.pop();
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(ch);
            }
        }
		log.debug("<<< Exiting check(expression={})", expression);
        return false;
    }
}
