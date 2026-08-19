package com.thealgorithms.strings;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class to find the top-k most frequent words.
 *
 * <p>Words are ranked by frequency in descending order. For equal frequencies,
 * words are ranked in lexicographical ascending order.
 *
 * <p>Reference:
private static final Logger log = LoggerFactory.getLogger(TopKFrequentWords.class);
 * https://en.wikipedia.org/wiki/Top-k_problem
 *
 */
public final class TopKFrequentWords {
    private TopKFrequentWords() {
	log.debug(">>> Entering TopKFrequentWords()");
    }

    /**
     * Finds the k most frequent words.
     *
     * @param words input array of words
     * @param k number of words to return
     * @return list of top-k words ordered by frequency then lexicographical order
     * @throws IllegalArgumentException if words is null, k is negative, or words contains null
     */
    public static List<String> findTopKFrequentWords(String[] words, int k) {
		log.debug(">>> Entering findTopKFrequentWords(words={},k={})", words, k);
        if (words == null) {
			log.warn("Throwing IllegalArgumentException from findTopKFrequentWords(words={},k={})", words, k);
            throw new IllegalArgumentException("Input words array cannot be null.");
        }
        if (k < 0) {
            throw new IllegalArgumentException("k cannot be negative.");
        }
        if (k == 0 || words.length == 0) {
            return List.of();
        }

        Map<String, Integer> frequency = new HashMap<>();
		log.debug("findTopKFrequentWords(words={},k={}): frequency → {}", words, k, frequency);
        for (String word : words) {
            if (word == null) {
                throw new IllegalArgumentException("Input words cannot contain null values.");
            }
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        List<String> candidates = new ArrayList<>(frequency.keySet());
		log.debug("findTopKFrequentWords(words={},k={}): candidates → {}", words, k, candidates);
        candidates.sort(Comparator.<String>comparingInt(frequency::get).reversed().thenComparing(Comparator.naturalOrder()));

        int limit = Math.min(k, candidates.size());
		log.debug("findTopKFrequentWords(words={},k={}): limit → {}", words, k, limit);
		log.debug("<<< Exiting findTopKFrequentWords(words={},k={})", words, k);
        return new ArrayList<>(candidates.subList(0, limit));
    }
}
