package com.thealgorithms.stacks;

import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Converts a prefix expression to an infix expression using a stack.
 *
 * The input prefix expression should consist of
 * valid operands (letters or digits) and operators (+, -, *, /, ^).
 * Parentheses are not required in the prefix string.
 */
public final class PrefixToInfix {
	private static final Logger log = LoggerFactory.getLogger(PrefixToInfix.class);
    private PrefixToInfix() {
	log.debug(">>> Entering PrefixToInfix()");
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
     * Converts a valid prefix expression to an infix expression.
     *
     * @param prefix the prefix expression to convert
     * @return the equivalent infix expression
     * @throws NullPointerException     if the prefix expression is null
     */
    public static String getPrefixToInfix(String prefix) {
		log.debug(">>> Entering getPrefixToInfix(prefix={})", prefix);
        if (prefix == null) {
			log.warn("Throwing NullPointerException from getPrefixToInfix(prefix={})", prefix);
            throw new NullPointerException("Null prefix expression");
        }
        if (prefix.isEmpty()) {
            return "";
        }

        Stack<String> stack = new Stack<>();
		log.debug("getPrefixToInfix(prefix={}): stack → {}", prefix, stack);

        // Iterate over the prefix expression from right to left
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char token = prefix.charAt(i);
			log.warn("getPrefixToInfix(prefix={}): token → {}", prefix, token);

            if (isOperator(token)) {
                // Pop two operands from stack
                String operandA = stack.pop();
				log.debug("getPrefixToInfix(prefix={}): operandA → {}", prefix, operandA);
                String operandB = stack.pop();
				log.debug("getPrefixToInfix(prefix={}): operandB → {}", prefix, operandB);

                // Form the infix expression with parentheses
                String infix = "(" + operandA + token + operandB + ")";
				log.debug("getPrefixToInfix(prefix={}): infix → {}", prefix, infix);

                // Push the resulting infix expression back onto the stack
                stack.push(infix);
            } else {
                // Push operand onto stack
                stack.push(Character.toString(token));
            }
        }

        if (stack.size() != 1) {
			log.warn("Throwing ArithmeticException from getPrefixToInfix(prefix={})", prefix);
		log.debug("<<< Exiting getPrefixToInfix(prefix={})", prefix);
            throw new ArithmeticException("Malformed prefix expression");
        }

        return stack.pop(); // final element on the stack is the full infix expression
    }
}
