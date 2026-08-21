package com.thealgorithms.conversions;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Converts any Binary Number to a Hexadecimal Number
 *
 * @author Nishita Aggarwal
 */
public final class BinaryToHexadecimal {
	private static final Logger log = LoggerFactory.getLogger(BinaryToHexadecimal.class);
    private static final int BITS_IN_HEX_DIGIT = 4;
    private static final int BASE_BINARY = 2;
    private static final int BASE_DECIMAL = 10;
    private static final int HEX_START_DECIMAL = 10;
    private static final int HEX_END_DECIMAL = 15;

    private BinaryToHexadecimal() {
	log.debug(">>> Entering BinaryToHexadecimal()");
    }

    /**
     * Converts a binary number to a hexadecimal number.
     *
     * @param binary The binary number to convert.
     * @return The hexadecimal representation of the binary number.
     * @throws IllegalArgumentException If the binary number contains digits other than 0 and 1.
     */
    public static String binToHex(int binary) {
		log.debug(">>> Entering binToHex(binary={})", binary);
        Map<Integer, String> hexMap = initializeHexMap();
        StringBuilder hex = new StringBuilder();
		log.debug("binToHex(binary={}): hex → {}", binary, hex);
		log.debug("binToHex(binary={}): hexMap → {}", binary, hexMap);

        while (binary != 0) {
            int decimalValue = 0;
            for (int i = 0; i < BITS_IN_HEX_DIGIT; i++) {
                int currentBit = binary % BASE_DECIMAL;
                if (currentBit > 1) {
					log.warn("Throwing IllegalArgumentException from binToHex(binary={})", binary);
                    throw new IllegalArgumentException("Incorrect binary digit: " + currentBit);
                }
                binary /= BASE_DECIMAL;
                decimalValue += (int) (currentBit * Math.pow(BASE_BINARY, i));
            }
            hex.insert(0, hexMap.get(decimalValue));
        }

		log.debug("<<< Exiting binToHex(binary={})", binary);
        return !hex.isEmpty() ? hex.toString() : "0";
    }

    /**
     * Initializes the hexadecimal map with decimal to hexadecimal mappings.
     *
     * @return The initialized map containing mappings from decimal numbers to hexadecimal digits.
     */
    private static Map<Integer, String> initializeHexMap() {
		log.debug(">>> Entering initializeHexMap()");
        Map<Integer, String> hexMap = new HashMap<>();
        for (int i = 0; i < BASE_DECIMAL; i++) {
			log.debug("initializeHexMap(): hexMap → {}", hexMap);
            hexMap.put(i, String.valueOf(i));
        }
        for (int i = HEX_START_DECIMAL; i <= HEX_END_DECIMAL; i++) {
            hexMap.put(i, String.valueOf((char) ('A' + i - HEX_START_DECIMAL)));
        }
		log.debug("<<< Exiting initializeHexMap()");
        return hexMap;
    }
}
