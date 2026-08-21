package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Multiplies two complex numbers represented as strings in the form "a+bi".
 * Supports negative values and validates input format.
 */
public final class ComplexNumberMultiply {
private static final Logger log = LoggerFactory.getLogger(ComplexNumberMultiply.class);

    private ComplexNumberMultiply() {
	log.debug(">>> Entering ComplexNumberMultiply()");
    }

    private static int[] parse(String num) {
		log.debug(">>> Entering parse(num={})", num);
        if (num == null || !num.matches("-?\\d+\\+-?\\d+i")) {
			log.warn("Throwing IllegalArgumentException from parse(num={})", num);
            throw new IllegalArgumentException("Invalid complex number format: " + num);
        }

        String[] parts = num.split("\\+");
        int real = Integer.parseInt(parts[0]);
		log.debug("parse(num={}): real → {}", num, real);
        int imaginary = Integer.parseInt(parts[1].replace("i", ""));
		log.debug("parse(num={}): imaginary → {}", num, imaginary);
		log.debug("<<< Exiting parse(num={})", num);
        return new int[] {real, imaginary};
    }

    public static String multiply(String num1, String num2) {
		log.debug(">>> Entering multiply(num1={},num2={})", num1, num2);
        int[] a = parse(num1);
        int[] b = parse(num2);

        int real = a[0] * b[0] - a[1] * b[1];
        int imaginary = a[0] * b[1] + a[1] * b[0];

		log.debug("<<< Exiting multiply(num1={},num2={})", num1, num2);
        return real + "+" + imaginary + "i";
    }
}
