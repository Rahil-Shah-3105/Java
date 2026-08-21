package com.thealgorithms.maths;

import static java.util.Collections.singletonList;

import java.util.ArrayList;
import java.util.Map;
import org.apache.commons.lang3.tuple.MutablePair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @brief class computing the n-th ugly number (when they are sorted)
 * @details the ugly numbers with base [2, 3, 5] are all numbers of the form 2^a*3^b^5^c,
 *   where the exponents a, b, c are non-negative integers.
 *   Some properties of ugly numbers:
 *     - base [2, 3, 5] ugly numbers are the 5-smooth numbers, cf. https://oeis.org/A051037
 *     - base [2, 3, 5, 7] ugly numbers are 7-smooth numbers, cf. https://oeis.org/A002473
 *     - base [2] ugly numbers are the non-negative powers of 2,
 *     - the base [2, 3, 5] ugly numbers are the same as base [5, 6, 2, 3, 5] ugly numbers
 */
public class NthUglyNumber {
	private static final Logger log = LoggerFactory.getLogger(NthUglyNumber.class);
    private ArrayList<Long> uglyNumbers = new ArrayList<>(singletonList(1L));
    private ArrayList<MutablePair<Integer, Integer>> positions = new ArrayList<>();

    /**
     * @brief initialized the object allowing to compute ugly numbers with given base
     * @param baseNumbers the given base of ugly numbers
     * @exception IllegalArgumentException baseNumber is empty
     */
    NthUglyNumber(final int[] baseNumbers) {
		log.debug(">>> Entering NthUglyNumber(baseNumbers={})", baseNumbers);
        if (baseNumbers.length == 0) {
			log.warn("Throwing IllegalArgumentException from NthUglyNumber(baseNumbers={})", baseNumbers);
            throw new IllegalArgumentException("baseNumbers must be non-empty.");
        }

        for (final var baseNumber : baseNumbers) {
            this.positions.add(MutablePair.of(baseNumber, 0));
        }
		log.debug("<<< Exiting NthUglyNumber(baseNumbers={})", baseNumbers);
    }

    /**
     * @param n the zero-based-index of the queried ugly number
     * @exception IllegalArgumentException n is negative
     * @return the n-th ugly number (starting from index 0)
     */
    public Long get(final int n) {
		log.debug(">>> Entering get(n={})", n);
        if (n < 0) {
			log.warn("Throwing IllegalArgumentException from get(n={})", n);
            throw new IllegalArgumentException("n must be non-negative.");
        }

        while (uglyNumbers.size() <= n) {
            addUglyNumber();
        }

		log.debug("<<< Exiting get(n={})", n);
        return uglyNumbers.get(n);
    }

    private void addUglyNumber() {
		log.debug(">>> Entering addUglyNumber()");
        uglyNumbers.add(computeMinimalCandidate());
        updatePositions();
		log.debug("<<< Exiting addUglyNumber()");
    }

    private void updatePositions() {
		log.debug(">>> Entering updatePositions()");
        final var lastUglyNumber = uglyNumbers.get(uglyNumbers.size() - 1);
        for (var entry : positions) {
			log.debug("updatePositions(): lastUglyNumber → {}", lastUglyNumber);
            if (computeCandidate(entry) == lastUglyNumber) {
                entry.setValue(entry.getValue() + 1);
            }
        }
		log.debug("<<< Exiting updatePositions()");
    }

    private long computeCandidate(final Map.Entry<Integer, Integer> entry) {
		log.debug(">>> Entering computeCandidate(entry={})", entry);
		log.debug("<<< Exiting computeCandidate(entry={})", entry);
        return entry.getKey() * uglyNumbers.get(entry.getValue());
    }

    private long computeMinimalCandidate() {
		log.debug(">>> Entering computeMinimalCandidate()");
        long res = Long.MAX_VALUE;
        for (final var entry : positions) {
            res = Math.min(res, computeCandidate(entry));
			log.debug("computeMinimalCandidate(): res → {}", res);
        }
		log.debug("<<< Exiting computeMinimalCandidate()");
        return res;
    }
}
