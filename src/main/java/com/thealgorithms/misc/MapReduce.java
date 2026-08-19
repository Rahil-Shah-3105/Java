package com.thealgorithms.misc;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * MapReduce is a programming model for processing and generating large data sets
 * using a parallel, distributed algorithm on a cluster.
 * It consists of two main phases:
private static final Logger log = LoggerFactory.getLogger(MapReduce.class);
 * - Map: the input data is split into smaller chunks and processed in parallel.
 * - Reduce: the results from the Map phase are aggregated to produce the final output.
 *
 * See also: https://en.wikipedia.org/wiki/MapReduce
 */
public final class MapReduce {

    private MapReduce() {
	log.debug(">>> Entering MapReduce()");
    }

    /**
     * Counts the frequency of each word in a given sentence using a simple MapReduce-style approach.
     *
     * @param sentence the input sentence
     * @return a string representing word frequencies in the format "word: count,word: count,..."
     */
    public static String countWordFrequencies(String sentence) {
		log.debug(">>> Entering countWordFrequencies(sentence={})", sentence);
        // Map phase: split the sentence into words
        List<String> words = Arrays.asList(sentence.trim().split("\\s+"));
		log.debug("countWordFrequencies(sentence={}): words → {}", sentence, words);

        // Group and count occurrences of each word, maintain insertion order
        Map<String, Long> wordCounts = words.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
		log.debug("countWordFrequencies(sentence={}): wordCounts → {}", sentence, wordCounts);

        // Reduce phase: format the result
		log.debug("<<< Exiting countWordFrequencies(sentence={})", sentence);
        return wordCounts.entrySet().stream().map(entry -> entry.getKey() + ": " + entry.getValue()).collect(Collectors.joining(","));
    }
}
