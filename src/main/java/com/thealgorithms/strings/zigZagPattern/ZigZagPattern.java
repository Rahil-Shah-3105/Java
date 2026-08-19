package com.thealgorithms.strings.zigZagPattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class ZigZagPattern {
private static final Logger log = LoggerFactory.getLogger(ZigZagPattern.class);

    private ZigZagPattern() {
	log.debug(">>> Entering ZigZagPattern()");
    }

    /**
     * Encodes a given string into a zig-zag pattern.
     *
     * @param s       the input string to be encoded
     * @param numRows the number of rows in the zigzag pattern
     * @return the encoded string in zigzag pattern format
     */
    public static String encode(String s, int numRows) {
		log.debug(">>> Entering encode(s={},numRows={})", s, numRows);
        if (numRows < 2 || s.length() < numRows) {
            return s;
        }

        StringBuilder result = new StringBuilder(s.length());
		log.debug("encode(s={},numRows={}): result → {}", s, numRows, result);
        int cycleLength = 2 * numRows - 2;

        for (int row = 0; row < numRows; row++) {
            for (int j = row; j < s.length(); j += cycleLength) {
                result.append(s.charAt(j));

                if (row > 0 && row < numRows - 1) {
                    int diagonal = j + cycleLength - 2 * row;
                    if (diagonal < s.length()) {
                        result.append(s.charAt(diagonal));
                    }
                }
            }
        }

		log.debug("<<< Exiting encode(s={},numRows={})", s, numRows);
        return result.toString();
    }
}
