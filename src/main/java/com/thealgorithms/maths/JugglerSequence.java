package com.thealgorithms.maths;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
 * Java program for printing juggler sequence
 * Wikipedia: https://en.wikipedia.org/wiki/Juggler_sequence
 *
 * Author: Akshay Dubey (https://github.com/itsAkshayDubey)
 *
 * */

public final class JugglerSequence {
	private static final Logger log = LoggerFactory.getLogger(JugglerSequence.class);
    private JugglerSequence() {
	log.debug(">>> Entering JugglerSequence()");
    }

    /**
     * This method prints juggler sequence starting with the number in the parameter
     *
     * @param inputNumber Number from which juggler sequence is to be started
     */
    public static void jugglerSequence(int inputNumber) {
		log.debug(">>> Entering jugglerSequence(inputNumber={})", inputNumber);
        // Copy method argument to a local variable
        int n = inputNumber;
		log.debug("jugglerSequence(inputNumber={}): n → {}", inputNumber, n);
        List<String> seq = new ArrayList<>();
		log.debug("jugglerSequence(inputNumber={}): seq → {}", inputNumber, seq);
        seq.add(n + "");
        // Looping till n reaches 1
        while (n != 1) {
            int temp;
            // if previous term is even then
            // next term in the sequence is square root of previous term
            // if previous term is odd then
            // next term is floor value of 3 time the square root of previous term

            // Check if previous term is even or odd
            if (n % 2 == 0) {
                temp = (int) Math.floor(Math.sqrt(n));
            } else {
                temp = (int) Math.floor(Math.sqrt(n) * Math.sqrt(n) * Math.sqrt(n));
            }
            n = temp;
            seq.add(n + "");
        }
        String res = String.join(",", seq);
		log.debug("jugglerSequence(inputNumber={}): res → {}", inputNumber, res);
        System.out.print(res + "\n");
		log.debug("<<< Exiting jugglerSequence(inputNumber={})", inputNumber);
    }

    // Driver code
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        jugglerSequence(3);
        // Output: 3,5,11,36,6,2,1
		log.debug("<<< Exiting main(args={})", args);
    }
}
