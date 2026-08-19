package com.thealgorithms.stacks;

import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Postfix to Infix implementation via Stack
 *
 * Function: String getPostfixToInfix(String postfix)
 * Returns the Infix Expression for the given postfix parameter.
 *
 * Avoid using parentheses/brackets/braces for the postfix string.
 * Postfix Expressions don't require these.
 *
 *
 * @author nikslyon19 (Nikhil Bisht)
 *
 */

public final class PostfixToInfix {
	private static final Logger log = LoggerFactory.getLogger(PostfixToInfix.class);
    private PostfixToInfix() {
	log.debug(">>> Entering PostfixToInfix()");
    }

    /**
     * Determines if a given character is a valid arithmetic operator.
     *
     * @param token the character to check
     * @return true if the character is an operator, false otherwise
     */
    public static boolean isOperator(char token) {
		log.debug(">>> Entering isOperator(token=<redacted>)");
		log.debug("<<< Exiting isOperator(token=<redacted>)");
        return token == '+' || token == '-' || token == '/' || token == '*' || token == '^';
    }

    /**
     * Validates whether a given string is a valid postfix expression.
     *
     * A valid postfix expression must meet these criteria:
     * 1. It should have at least one operator and two operands.
     * 2. The number of operands should always be greater than the number of operators at any point in the traversal.
     *
     * @param postfix the postfix expression string to validate
     * @return true if the expression is valid, false otherwise
     */
    public static boolean isValidPostfixExpression(String postfix) {
		log.debug(">>> Entering isValidPostfixExpression(postfix={})", postfix);
        if (postfix.length() == 1 && (Character.isAlphabetic(postfix.charAt(0)))) {
            return true;
        }

        if (postfix.length() < 3) {
            return false; // Postfix expression should have at least one operator and two operands
        }

        int operandCount = 0;
        int operatorCount = 0;

        for (char token : postfix.toCharArray()) {
            if (isOperator(token)) {
                operatorCount++;
                if (operatorCount >= operandCount) {
                    return false; // Invalid: more operators than operands at any point
                }
            } else {
                operandCount++;
            }
        }

		log.debug("<<< Exiting isValidPostfixExpression(postfix={})", postfix);
        return operandCount == operatorCount + 1;
    }

    /**
     * Converts a valid postfix expression to an infix expression.
     *
     * @param postfix the postfix expression to convert
     * @return the equivalent infix expression
     * @throws IllegalArgumentException if the postfix expression is invalid
     */
    public static String getPostfixToInfix(String postfix) {
		log.debug(">>> Entering getPostfixToInfix(postfix={})", postfix);
        if (postfix.isEmpty()) {
            return "";
        }

        if (!isValidPostfixExpression(postfix)) {
			log.warn("Throwing IllegalArgumentException from getPostfixToInfix(postfix={})", postfix);
            throw new IllegalArgumentException("Invalid Postfix Expression");
        }

        Stack<String> stack = new Stack<>();
		log.debug("getPostfixToInfix(postfix={}): stack → {}", postfix, stack);
        StringBuilder valueString = new StringBuilder();

        for (char token : postfix.toCharArray()) {
            if (!isOperator(token)) {
                stack.push(Character.toString(token));
            } else {
                String operandB = stack.pop();
				log.debug("getPostfixToInfix(postfix={}): operandB → {}", postfix, operandB);
                String operandA = stack.pop();
				log.debug("getPostfixToInfix(postfix={}): operandA → {}", postfix, operandA);
                valueString.append('(').append(operandA).append(token).append(operandB).append(')');
                stack.push(valueString.toString());
                valueString.setLength(0);
				log.debug("getPostfixToInfix(postfix={}): valueString → {}", postfix, valueString);
            }
        }

		log.debug("<<< Exiting getPostfixToInfix(postfix={})", postfix);
        return stack.pop();
    }
}
