package com.thealgorithms.stacks;

import java.util.Set;
import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Evaluate a postfix (Reverse Polish) expression using a stack.
 *
 * <p>Example: Expression "5 6 + 2 *" results in 22.
 * <p>Applications: Used in calculators and expression evaluation in compilers.
 *
 * @author Hardvan
 */
public final class PostfixEvaluator {
	private static final Logger log = LoggerFactory.getLogger(PostfixEvaluator.class);
    private PostfixEvaluator() {
	log.debug(">>> Entering PostfixEvaluator()");
    }

    private static final Set<String> OPERATORS = Set.of("+", "-", "*", "/");

    /**
     * Evaluates the given postfix expression and returns the result.
     *
     * @param expression The postfix expression as a string with operands and operators separated by spaces.
     * @return The result of evaluating the postfix expression.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public static int evaluatePostfix(String expression) {
		log.debug(">>> Entering evaluatePostfix(expression={})", expression);
        Stack<Integer> stack = new Stack<>();

		log.debug("evaluatePostfix(expression={}): stack → {}", expression, stack);
        for (String token : expression.split("\\s+")) {
            if (isOperator(token)) {
                int operand2 = stack.pop();
				log.debug("evaluatePostfix(expression={}): operand2 → {}", expression, operand2);
                int operand1 = stack.pop();
				log.debug("evaluatePostfix(expression={}): operand1 → {}", expression, operand1);
                stack.push(applyOperator(token, operand1, operand2));
            } else {
                stack.push(Integer.valueOf(token));
            }
        }

        if (stack.size() != 1) {
			log.warn("Throwing IllegalArgumentException from evaluatePostfix(expression={})", expression);
		log.debug("<<< Exiting evaluatePostfix(expression={})", expression);
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    /**
     * Checks if the given token is an operator.
     *
     * @param token The token to check.
     * @return true if the token is an operator, false otherwise.
     */
    private static boolean isOperator(String token) {
		log.debug(">>> Entering isOperator(token=<redacted>)");
		log.debug("<<< Exiting isOperator(token=<redacted>)");
        return OPERATORS.contains(token);
    }

    /**
     * Applies the given operator to the two operands.
     *
     * @param operator The operator to apply.
     * @param a The first operand.
     * @param b The second operand.
     * @return The result of applying the operator to the operands.
     */
    private static int applyOperator(String operator, int a, int b) {
		log.debug(">>> Entering applyOperator(operator={},a={},b={})", operator, a, b);
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> throw new IllegalArgumentException("Invalid operator");
        };
		log.debug("<<< Exiting applyOperator(operator={},a={},b={})", operator, a, b);
    }
}
