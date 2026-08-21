package com.thealgorithms.strings;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class to find the shortest transformation sequence from a beginWord to an endWord using a dictionary of words.
 * A transformation sequence is a sequence of words where each adjacent pair differs by exactly one letter.
 */
public final class WordLadder {
	private static final Logger log = LoggerFactory.getLogger(WordLadder.class);
    private WordLadder() {
	log.debug(">>> Entering WordLadder()");
    }

    /**
     * Finds the shortest transformation sequence from beginWord to endWord.
     *
     * @param beginWord the starting word of the transformation sequence
     * @param endWord the target word of the transformation sequence
     * @param wordList a list of words that can be used in the transformation sequence
     * @return the number of words in the shortest transformation sequence, or 0 if no such sequence exists
     */
    public static int ladderLength(String beginWord, String endWord, Collection<String> wordList) {
		log.debug(">>> Entering ladderLength(beginWord={},endWord={},wordList={})", beginWord, endWord, wordList);
        Set<String> wordSet = new HashSet<>(wordList);

		log.debug("ladderLength(beginWord={},endWord={},wordList={}): wordSet → {}", beginWord, endWord, wordList, wordSet);
        if (!wordSet.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
		log.debug("ladderLength(beginWord={},endWord={},wordList={}): queue → {}", beginWord, endWord, wordList, queue);
        queue.offer(beginWord);
        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
			log.debug("ladderLength(beginWord={},endWord={},wordList={}): size → {}", beginWord, endWord, wordList, size);
            for (int i = 0; i < size; i++) {
                String currentWord = queue.poll();
				log.debug("ladderLength(beginWord={},endWord={},wordList={}): currentWord → {}", beginWord, endWord, wordList, currentWord);
                char[] currentWordChars = currentWord.toCharArray();
                for (int j = 0; j < currentWordChars.length; j++) {
                    char originalChar = currentWordChars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
						log.debug("ladderLength(beginWord={},endWord={},wordList={}): c → {}", beginWord, endWord, wordList, c);
                        if (currentWordChars[j] == c) {
                            continue;
                        }
                        currentWordChars[j] = c;
                        String newWord = new String(currentWordChars);
						log.debug("ladderLength(beginWord={},endWord={},wordList={}): newWord → {}", beginWord, endWord, wordList, newWord);

                        if (newWord.equals(endWord)) {
                            return level + 1;
                        }
                        if (wordSet.remove(newWord)) {
                            queue.offer(newWord);
                        }
                    }
                    currentWordChars[j] = originalChar;
                }
            }
            level++;
        }
		log.debug("<<< Exiting ladderLength(beginWord={},endWord={},wordList={})", beginWord, endWord, wordList);
        return 0;
    }
}
