package com.thealgorithms.backtracking;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class generates all subsequences for a given list of elements using backtracking
 */
public final class SubsequenceFinder {
	private static final Logger log = LoggerFactory.getLogger(SubsequenceFinder.class);
    private SubsequenceFinder() {
	log.debug(">>> Entering SubsequenceFinder()");
    }

    /**
     * Find all subsequences of given list using backtracking
     *
     * @param sequence a list of items on the basis of which we need to generate all subsequences
     * @param <T> the type of elements in the array
     * @return a list of all subsequences
     */
    public static <T> List<List<T>> generateAll(List<T> sequence) {
		log.debug(">>> Entering generateAll(sequence={})", sequence);
        List<List<T>> allSubSequences = new ArrayList<>();
        if (sequence.isEmpty()) {
            allSubSequences.add(new ArrayList<>());
            return allSubSequences;
        }
        List<T> currentSubsequence = new ArrayList<>();
		log.debug("generateAll(sequence={}): currentSubsequence → {}", sequence, currentSubsequence);
        backtrack(sequence, currentSubsequence, 0, allSubSequences);
		log.debug("<<< Exiting generateAll(sequence={})", sequence);
        return allSubSequences;
    }

    /**
     * Iterate through each branch of states
     * We know that each state has exactly two branching
     * It terminates when it reaches the end of the given sequence
     *
     * @param sequence all elements
     * @param currentSubsequence current subsequence
     * @param index current index
     * @param allSubSequences contains all sequences
     * @param <T> the type of elements which we generate
     */
    private static <T> void backtrack(List<T> sequence, List<T> currentSubsequence, final int index, List<List<T>> allSubSequences) {
		log.debug(">>> Entering backtrack(sequence={},currentSubsequence={},index={},allSubSequences={})", sequence, currentSubsequence, index, allSubSequences);
        assert index <= sequence.size();
        if (index == sequence.size()) {
            allSubSequences.add(new ArrayList<>(currentSubsequence));
            return;
        }

        backtrack(sequence, currentSubsequence, index + 1, allSubSequences);
        currentSubsequence.add(sequence.get(index));
        backtrack(sequence, currentSubsequence, index + 1, allSubSequences);
        currentSubsequence.removeLast();
		log.debug("<<< Exiting backtrack(sequence={},currentSubsequence={},index={},allSubSequences={})", sequence, currentSubsequence, index, allSubSequences);
    }
}
