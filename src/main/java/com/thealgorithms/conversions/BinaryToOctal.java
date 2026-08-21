package com.thealgorithms.conversions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BinaryToOctal {
	private static final Logger log = LoggerFactory.getLogger(BinaryToOctal.class);
    private static final int BITS_PER_OCTAL_DIGIT = 3;
    private static final int BINARY_BASE = 2;
    private static final int DECIMAL_BASE = 10;

    private BinaryToOctal() {
	log.debug(">>> Entering BinaryToOctal()");
    }

    /**
     * This method converts a binary number to an octal number.
     *
     * @param binary The binary number
     * @return The octal number
     * @throws IllegalArgumentException if the input is not a valid binary number
     */
    public static String convertBinaryToOctal(int binary) {
		log.debug(">>> Entering convertBinaryToOctal(binary={})", binary);
        if (binary == 0) {
            return "0";
        }

        if (!String.valueOf(binary).matches("[01]+")) {
			log.warn("Throwing IllegalArgumentException from convertBinaryToOctal(binary={})", binary);
            throw new IllegalArgumentException("Input is not a valid binary number.");
        }

        StringBuilder octal = new StringBuilder();
		log.debug("convertBinaryToOctal(binary={}): octal → {}", binary, octal);
        int currentBit;
        int bitValueMultiplier = 1;
		log.debug("convertBinaryToOctal(binary={}): bitValueMultiplier → {}", binary, bitValueMultiplier);

        while (binary != 0) {
            int octalDigit = 0;
            for (int i = 0; i < BITS_PER_OCTAL_DIGIT && binary != 0; i++) {
                currentBit = binary % DECIMAL_BASE;
				log.debug("convertBinaryToOctal(binary={}): currentBit → {}", binary, currentBit);
                binary /= DECIMAL_BASE;
                octalDigit += currentBit * bitValueMultiplier;
                bitValueMultiplier *= BINARY_BASE;
            }
            octal.insert(0, octalDigit);
            bitValueMultiplier = 1; // Reset multiplier for the next group
        }

		log.debug("<<< Exiting convertBinaryToOctal(binary={})", binary);
        return octal.toString();
    }
}
