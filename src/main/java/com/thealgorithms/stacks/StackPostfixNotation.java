package com.thealgorithms.stacks;

import java.util.Scanner;
import java.util.Stack;
import java.util.function.BiFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for evaluating postfix expressions using integer arithmetic.
 * <p>
 * Postfix notation, also known as Reverse Polish Notation (RPN), is a mathematical notation in which operators follow their operands.
 * This class provides a method to evaluate expressions written in postfix notation.
 * </p>
 * <p>
 * For more information on postfix notation, refer to
 * <a href="https://en.wikipedia.org/wiki/Reverse_Polish_notation">Reverse Polish Notation (RPN) on Wikipedia</a>.
 * </p>
 */
public final class StackPostfixNotation {
	private static final Logger log = LoggerFactory.getLogger(StackPostfixNotation.class);
    private StackPostfixNotation() {
	log.debug(">>> Entering StackPostfixNotation()");
    }

    private static BiFunction<Integer, Integer, Integer> getOperator(final String operationSymbol) {
		log.debug(">>> Entering getOperator(operationSymbol={})", operationSymbol);
        // note the order of operands
        switch (operationSymbol) {
        case "+":
            return (a, b) -> b + a;
        case "-":
            return (a, b) -> b - a;
        case "*":
            return (a, b) -> b * a;
        case "/":
			log.debug("<<< Exiting getOperator(operationSymbol={})", operationSymbol);
            return (a, b) -> b / a;
        default:
            throw new IllegalArgumentException("exp contains an unknown operation.");
        }
    }

    private static void performOperation(Stack<Integer> s, final String operationSymbol) {
		log.debug(">>> Entering performOperation(s={},operationSymbol={})", s, operationSymbol);
        if (s.size() < 2) {
			log.warn("Throwing IllegalArgumentException from performOperation(s={},operationSymbol={})", s, operationSymbol);
            throw new IllegalArgumentException("exp is not a proper postfix expression (too few arguments).");
        }
        s.push(getOperator(operationSymbol).apply(s.pop(), s.pop()));
		log.debug("<<< Exiting performOperation(s={},operationSymbol={})", s, operationSymbol);
    }

    private static void consumeExpression(Stack<Integer> s, final String exp) {
		log.debug(">>> Entering consumeExpression(s={},exp={})", s, exp);
        Scanner tokens = new Scanner(exp);

		log.debug("consumeExpression(s={},exp={}): tokens → {}", s, exp, tokens);
        while (tokens.hasNext()) {
            if (tokens.hasNextInt()) {
                s.push(tokens.nextInt());
            } else {
                performOperation(s, tokens.next());
            }
        }
        tokens.close();
		log.debug("<<< Exiting consumeExpression(s={},exp={})", s, exp);
    }

    /**
     * @brief Evaluates the given postfix expression.
     * @param exp the expression to evaluate.
     * @return the value of the given expression.
     * @exception IllegalArgumentException exp is not a valid postix expression.
     */
    public static int postfixEvaluate(final String exp) {
		log.debug(">>> Entering postfixEvaluate(exp={})", exp);
        Stack<Integer> s = new Stack<>();
        consumeExpression(s, exp);
		log.debug("postfixEvaluate(exp={}): s → {}", exp, s);
        if (s.size() != 1) {
			log.warn("Throwing IllegalArgumentException from postfixEvaluate(exp={})", exp);
		log.debug("<<< Exiting postfixEvaluate(exp={})", exp);
            throw new IllegalArgumentException("exp is not a proper postfix expression.");
        }
        return s.pop();
    }
}
