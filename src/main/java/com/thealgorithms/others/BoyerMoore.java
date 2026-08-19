package com.thealgorithms.others;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class implementing Boyer-Moore's Voting Algorithm to find the majority element
 * in an array. The majority element is defined as the element that appears more than n/2 times
 * in the array, where n is the length of the array.
 *
 * For more information on the algorithm, refer to:
private static final Logger log = LoggerFactory.getLogger(BoyerMoore.class);
 * https://en.wikipedia.org/wiki/Boyer%E2%80%93Moore_majority_vote_algorithm
 */
public final class BoyerMoore {
    private BoyerMoore() {
	log.debug(">>> Entering BoyerMoore()");
    }

    /**
     * Finds the majority element in the given array if it exists.
     *
     * @param array the input array
     * @return an Optional containing the majority element if it exists, otherwise an empty Optional
     */
    public static Optional<Integer> findMajorityElement(int[] array) {
		log.debug(">>> Entering findMajorityElement(array={})", array);
        if (array == null || array.length == 0) {
            return Optional.empty();
        }

        int candidate = findCandidate(array);
		log.debug("findMajorityElement(array={}): candidate → {}", array, candidate);
        int count = countOccurrences(candidate, array);
		log.debug("findMajorityElement(array={}): count → {}", array, count);

        if (isMajority(count, array.length)) {
		log.debug("<<< Exiting findMajorityElement(array={})", array);
            return Optional.of(candidate);
        }
        return Optional.empty();
    }

    /**
     * Identifies the potential majority candidate using Boyer-Moore's Voting Algorithm.
     *
     * @param array the input array
     * @return the candidate for the majority element
     */
    private static int findCandidate(final int[] array) {
		log.debug(">>> Entering findCandidate(array={})", array);
        int count = 0;
        int candidate = -1;
		log.debug("findCandidate(array={}): candidate → {}", array, candidate);
		log.debug("findCandidate(array={}): count → {}", array, count);
        for (int value : array) {
            if (count == 0) {
                candidate = value;
            }
            count += (value == candidate) ? 1 : -1;
        }
		log.debug("<<< Exiting findCandidate(array={})", array);
        return candidate;
    }

    /**
     * Counts the occurrences of the candidate element in the array.
     *
     * @param candidate the candidate element
     * @param array the input array
     * @return the number of times the candidate appears in the array
     */
    private static int countOccurrences(final int candidate, final int[] array) {
		log.debug(">>> Entering countOccurrences(candidate={},array={})", candidate, array);
        int count = 0;
        for (int value : array) {
			log.debug("countOccurrences(candidate={},array={}): count → {}", candidate, array, count);
            if (value == candidate) {
                count++;
            }
        }
		log.debug("<<< Exiting countOccurrences(candidate={},array={})", candidate, array);
        return count;
    }

    /**
     * Determines if the count of the candidate element is more than n/2, where n is the length of the array.
     *
     * @param count the number of occurrences of the candidate
     * @param totalCount the total number of elements in the array
     * @return true if the candidate is the majority element, false otherwise
     */
    private static boolean isMajority(int count, int totalCount) {
		log.debug(">>> Entering isMajority(count={},totalCount={})", count, totalCount);
		log.debug("<<< Exiting isMajority(count={},totalCount={})", count, totalCount);
        return 2 * count > totalCount;
    }
}
