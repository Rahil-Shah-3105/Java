package com.thealgorithms.datastructures.hashmap.hashing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides a method to find the majority element(s) in an array of integers.
 * A majority element is defined as an element that appears at least ⌊n/2⌋ times,
 * where n is the length of the array. If multiple elements qualify as majority elements,
 * they are all returned in a list.
 */
public final class MajorityElement {
	private static final Logger log = LoggerFactory.getLogger(MajorityElement.class);
    private MajorityElement() {
	log.debug(">>> Entering MajorityElement()");
    }

    /**
     * Returns a list of majority element(s) from the given array of integers.
     *
     * @param nums an array of integers
     * @return a list containing the majority element(s); returns an empty list if none exist or input is null/empty
     */
    public static List<Integer> majority(int[] nums) {
		log.debug(">>> Entering majority(nums={})", nums);
        if (nums == null || nums.length == 0) {
            return Collections.emptyList();
        }

        Map<Integer, Integer> numToCount = new HashMap<>();
		log.debug("majority(nums={}): numToCount → {}", nums, numToCount);
		long start = System.currentTimeMillis();
        for (final var num : nums) {
            numToCount.merge(num, 1, Integer::sum);
        }
		log.info("majority(nums)={}: update query executed in {} ms", nums, (System.currentTimeMillis() - start));

        List<Integer> majorityElements = new ArrayList<>();
		log.debug("majority(nums={}): majorityElements → {}", nums, majorityElements);
        for (final var entry : numToCount.entrySet()) {
            if (entry.getValue() >= nums.length / 2) {
                majorityElements.add(entry.getKey());
            }
        }
		log.debug("<<< Exiting majority(nums={})", nums);
        return majorityElements;
    }
}
