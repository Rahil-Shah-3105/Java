package com.thealgorithms.maths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SquareRootWithBabylonianMethod {
	private static final Logger log = LoggerFactory.getLogger(SquareRootWithBabylonianMethod.class);
    private SquareRootWithBabylonianMethod() {
	log.debug(">>> Entering SquareRootWithBabylonianMethod()");
    }

    /**
     * get the value, return the square root
     *
     * @param num contains elements
     * @return the square root of num
     */
    public static float squareRoot(float num) {
		log.debug(">>> Entering squareRoot(num={})", num);
        float a = num;
        float b = 1;
		log.debug("squareRoot(num={}): b → {}", num, b);
		log.debug("squareRoot(num={}): a → {}", num, a);
        double e = 0.000001;
        while (a - b > e) {
            a = (a + b) / 2;
            b = num / a;
        }
		log.debug("<<< Exiting squareRoot(num={})", num);
        return a;
    }
}
