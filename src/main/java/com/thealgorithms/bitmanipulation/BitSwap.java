package com.thealgorithms.bitmanipulation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for performing bit-swapping operations on integers.
 * This class cannot be instantiated.
 */
public final class BitSwap {
	private static final Logger log = LoggerFactory.getLogger(BitSwap.class);
    private BitSwap() {
	log.debug(">>> Entering BitSwap()");
    }

    /**
     * Swaps two bits at specified positions in an integer.
     *
     * @param data The input integer whose bits need to be swapped
     * @param posA The position of the first bit (0-based, from least significant)
     * @param posB The position of the second bit (0-based, from least significant)
     * @return The modified value with swapped bits
     * @throws IllegalArgumentException if either position is negative or ≥ 32
     */

    public static int bitSwap(int data, final int posA, final int posB) {
		log.debug(">>> Entering bitSwap(data={},posA={},posB={})", data, posA, posB);
        if (posA < 0 || posA >= Integer.SIZE || posB < 0 || posB >= Integer.SIZE) {
			log.warn("Throwing IllegalArgumentException from bitSwap(data={},posA={},posB={})", data, posA, posB);
            throw new IllegalArgumentException("Bit positions must be between 0 and 31");
        }

        boolean bitA = ((data >> posA) & 1) != 0;
		log.debug("bitSwap(data={},posA={},posB={}): bitA → {}", data, posA, posB, bitA);
        boolean bitB = ((data >> posB) & 1) != 0;
		log.debug("bitSwap(data={},posA={},posB={}): bitB → {}", data, posA, posB, bitB);
        if (bitA != bitB) {
            data ^= (1 << posA) ^ (1 << posB);
        }
		log.debug("<<< Exiting bitSwap(data={},posA={},posB={})", data, posA, posB);
        return data;
    }
}
