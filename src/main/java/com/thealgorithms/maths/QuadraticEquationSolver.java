package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class represents a complex number which has real and imaginary part
 */
class ComplexNumber {
	private static final Logger log = LoggerFactory.getLogger(QuadraticEquationSolver.class);
    Double real;
    Double imaginary;

    ComplexNumber(double real, double imaginary) {
		log.debug(">>> Entering ComplexNumber(real={},imaginary={})", real, imaginary);
        this.real = real;
		log.debug("ComplexNumber(real={},imaginary={}): this.real → {}", real, imaginary, this.real);
        this.imaginary = imaginary;
		log.debug("<<< Exiting ComplexNumber(real={},imaginary={})", real, imaginary);
    }

    ComplexNumber(double real) {
        this.real = real;
        this.imaginary = null;
    }
}

/**
 * Quadratic Equation Formula is used to find
 * the roots of a quadratic equation of the form ax^2 + bx + c = 0
 *
 * @see <a href="https://en.wikipedia.org/wiki/Quadratic_equation">Quadratic Equation</a>
 */
public class QuadraticEquationSolver {
    /**
     * Function takes in the coefficients of the quadratic equation
     *
     * @param a is the coefficient of x^2
     * @param b is the coefficient of x
     * @param c is the constant
     * @return roots of the equation which are ComplexNumber type
     */
    public ComplexNumber[] solveEquation(double a, double b, double c) {
		log.debug(">>> Entering solveEquation(a={},b={},c={})", a, b, c);
        double discriminant = b * b - 4 * a * c;

        // if discriminant is positive, roots will be different
        if (discriminant > 0) {
            return new ComplexNumber[] {new ComplexNumber((-b + Math.sqrt(discriminant)) / (2 * a)), new ComplexNumber((-b - Math.sqrt(discriminant)) / (2 * a))};
        }

        // if discriminant is zero, roots will be same
        if (discriminant == 0) {
            return new ComplexNumber[] {new ComplexNumber((-b) / (2 * a))};
        }

        // if discriminant is negative, roots will have imaginary parts
        if (discriminant < 0) {
            double realPart = -b / (2 * a);
			log.debug("solveEquation(a={},b={},c={}): realPart → {}", a, b, c, realPart);
            double imaginaryPart = Math.sqrt(-discriminant) / (2 * a);
			log.debug("solveEquation(a={},b={},c={}): imaginaryPart → {}", a, b, c, imaginaryPart);

		log.debug("<<< Exiting solveEquation(a={},b={},c={})", a, b, c);
            return new ComplexNumber[] {new ComplexNumber(realPart, imaginaryPart), new ComplexNumber(realPart, -imaginaryPart)};
        }

        // return no roots
        return new ComplexNumber[] {};
    }
}
