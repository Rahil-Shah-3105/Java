/*
 * Aho-Corasick String Matching Algorithm Implementation
 *
 * This code implements the Aho-Corasick algorithm, which is used for efficient
 * string matching in a given text. It can find multiple patterns simultaneously
 * and records their positions in the text.
 *
 * Author: Prabhat-Kumar-42
 * GitHub: https://github.com/Prabhat-Kumar-42
 */

package com.thealgorithms.strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AhoCorasick {
	private static final Logger log = LoggerFactory.getLogger(AhoCorasick.class);
    private AhoCorasick() {
	log.debug(">>> Entering AhoCorasick()");
    }

    // Trie Node Class
    private static class Node {
        // Represents a character in the trie
        private final Map<Character, Node> child = new HashMap<>(); // Child nodes of the current node
        private Node suffixLink; // Suffix link to another node in the trie
        private Node outputLink; // Output link to another node in the trie
        private int patternInd; // Index of the pattern that ends at this node

        Node() {
			log.debug(">>> Entering Node()");
            this.suffixLink = null;
			log.debug("Node(): this.suffixLink → {}", this.suffixLink);
            this.outputLink = null;
            this.patternInd = -1;
			log.debug("<<< Exiting Node()");
        }

        public Map<Character, Node> getChild() {
			log.debug(">>> Entering getChild()");
            return child;
        }

        public Node getSuffixLink() {
			log.debug(">>> Entering getSuffixLink()");
			log.debug("<<< Exiting getSuffixLink()");
            return suffixLink;
        }

        public void setSuffixLink(final Node suffixLink) {
			log.debug(">>> Entering setSuffixLink(suffixLink={})", suffixLink);
            this.suffixLink = suffixLink;
			log.debug("<<< Exiting setSuffixLink(suffixLink={})", suffixLink);
        }

        public Node getOutputLink() {
			log.debug(">>> Entering getOutputLink()");
			log.debug("<<< Exiting getOutputLink()");
            return outputLink;
        }

        public void setOutputLink(final Node outputLink) {
			log.debug(">>> Entering setOutputLink(outputLink={})", outputLink);
            this.outputLink = outputLink;
			log.debug("<<< Exiting setOutputLink(outputLink={})", outputLink);
        }

        public int getPatternInd() {
			log.debug(">>> Entering getPatternInd()");
			log.debug("<<< Exiting getPatternInd()");
            return patternInd;
        }

        public void setPatternInd(final int patternInd) {
			log.debug(">>> Entering setPatternInd(patternInd={})", patternInd);
            this.patternInd = patternInd;
			log.debug("<<< Exiting setPatternInd(patternInd={})", patternInd);
        }
    }

    // Trie Class
    public static class Trie {

        private Node root = null; // Root node of the trie
        private final String[] patterns; // patterns according to which Trie is constructed

        public Trie(final String[] patterns) {
			log.debug(">>> Entering Trie(patterns={})", patterns);
            root = new Node(); // Initialize the root of the trie
			log.warn("Trie(patterns={}): root → {}", patterns, root);
            this.patterns = patterns;
            buildTrie();
			log.debug("Trie(patterns={}): this.patterns → {}", patterns, this.patterns);
            buildSuffixAndOutputLinks();
			log.debug("<<< Exiting Trie(patterns={})", patterns);
        }

        // builds AhoCorasick Trie
        private void buildTrie() {
		log.debug(">>> Entering buildTrie()");

            // Loop through each input pattern and building Trie
            for (int i = 0; i < patterns.length; i++) {
                Node curr = root; // Start at the root of the trie for each pattern

                // Loop through each character in the current pattern
                for (int j = 0; j < patterns[i].length(); j++) {
                    char c = patterns[i].charAt(j); // Get the current character
					log.debug("buildTrie(): c → {}", c);

                    // Check if the current node has a child for the current character
                    if (curr.getChild().containsKey(c)) {
                        curr = curr.getChild().get(c); // Update the current node to the child node
                    } else {
                        // If no child node exists, create a new one and add it to the current node's children
                        Node nn = new Node();
						log.debug("buildTrie(): nn → {}", nn);
                        curr.getChild().put(c, nn);
                        curr = nn; // Update the current node to the new child node
                    }
                }
                curr.setPatternInd(i); // Store the index of the pattern in the current leaf node
				log.debug("buildTrie(): curr → {}", curr);
            }
			log.debug("<<< Exiting buildTrie()");
        }

        private void initializeSuffixLinksForChildNodesOfTheRoot(Queue<Node> q) {
			log.debug(">>> Entering initializeSuffixLinksForChildNodesOfTheRoot(q={})", q);
            for (char rc : root.getChild().keySet()) {
                Node childNode = root.getChild().get(rc);
                q.add(childNode); // Add child node to the queue
                childNode.setSuffixLink(root); // Set suffix link to the root
				log.debug("initializeSuffixLinksForChildNodesOfTheRoot(q={}): childNode → {}", q, childNode);
            }
			log.debug("<<< Exiting initializeSuffixLinksForChildNodesOfTheRoot(q={})", q);
        }

        private void buildSuffixAndOutputLinks() {
			log.debug(">>> Entering buildSuffixAndOutputLinks()");
            root.setSuffixLink(root); // Initialize the suffix link of the root to itself
            Queue<Node> q = new LinkedList<>(); // Initialize a queue for BFS traversal
			log.debug("buildSuffixAndOutputLinks(): q → {}", q);
			log.warn("buildSuffixAndOutputLinks(): root → {}", root);

            initializeSuffixLinksForChildNodesOfTheRoot(q);

            while (!q.isEmpty()) {
                Node currentState = q.poll(); // Get the current node for processing

                // Iterate through child nodes of the current node
                for (char cc : currentState.getChild().keySet()) {
                    Node currentChild = currentState.getChild().get(cc); // Get the child node
                    Node parentSuffix = currentState.getSuffixLink(); // Get the parent's suffix link
					log.debug("buildSuffixAndOutputLinks(): parentSuffix → {}", parentSuffix);

                    // Calculate the suffix link for the child based on the parent's suffix link
                    while (!parentSuffix.getChild().containsKey(cc) && parentSuffix != root) {
                        parentSuffix = parentSuffix.getSuffixLink();
                    }

                    // Set the calculated suffix link or default to root
                    if (parentSuffix.getChild().containsKey(cc)) {
                        currentChild.setSuffixLink(parentSuffix.getChild().get(cc));
						log.debug("buildSuffixAndOutputLinks(): currentChild → {}", currentChild);
                    } else {
                        currentChild.setSuffixLink(root);
                    }

                    q.add(currentChild); // Add the child node to the queue for further processing
                }

                // Establish output links for nodes to efficiently identify patterns within patterns
                if (currentState.getSuffixLink().getPatternInd() >= 0) {
                    currentState.setOutputLink(currentState.getSuffixLink());
					log.debug("buildSuffixAndOutputLinks(): currentState → {}", currentState);
                } else {
                    currentState.setOutputLink(currentState.getSuffixLink().getOutputLink());
                }
            }
			log.debug("<<< Exiting buildSuffixAndOutputLinks()");
        }

        private List<List<Integer>> initializePositionByStringIndexValue() {
			log.debug(">>> Entering initializePositionByStringIndexValue()");
            List<List<Integer>> positionByStringIndexValue = new ArrayList<>(patterns.length); // Stores positions where patterns are found in the text
            for (int i = 0; i < patterns.length; i++) {
                positionByStringIndexValue.add(new ArrayList<>());
            }
			log.debug("<<< Exiting initializePositionByStringIndexValue()");
            return positionByStringIndexValue;
        }

        // Searches for patterns in the input text and records their positions
        public List<List<Integer>> searchIn(final String text) {
			log.debug(">>> Entering searchIn(text={})", text);
            var positionByStringIndexValue = initializePositionByStringIndexValue(); // Initialize a list to store positions of the current pattern
            Node parent = root; // Start searching from the root node
			log.debug("searchIn(text={}): parent → {}", text, parent);
			log.debug("searchIn(text={}): positionByStringIndexValue → {}", text, positionByStringIndexValue);

            PatternPositionRecorder positionRecorder = new PatternPositionRecorder(positionByStringIndexValue);
			log.debug("searchIn(text={}): positionRecorder → {}", text, positionRecorder);

            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i); // Get the current character in the text
				log.debug("searchIn(text={}): ch → {}", text, ch);

                // Check if the current node has a child for the current character
                if (parent.getChild().containsKey(ch)) {
                    parent = parent.getChild().get(ch); // Update the current node to the child node
                    positionRecorder.recordPatternPositions(parent, i); // Use the method in PatternPositionRecorder to record positions
                } else {
                    // If no child node exists for the character, backtrack using suffix links
                    while (parent != root && !parent.getChild().containsKey(ch)) {
                        parent = parent.getSuffixLink();
                    }
                    if (parent.getChild().containsKey(ch)) {
                        i--; // Decrement i to reprocess the same character
                    }
                }
            }

            setUpStartPoints(positionByStringIndexValue);
			log.debug("<<< Exiting searchIn(text={})", text);
            return positionByStringIndexValue;
        }

        // by default positionByStringIndexValue contains end-points. This function converts those
        // endpoints to start points
        private void setUpStartPoints(List<List<Integer>> positionByStringIndexValue) {
			log.debug(">>> Entering setUpStartPoints(positionByStringIndexValue={})", positionByStringIndexValue);
            for (int i = 0; i < patterns.length; i++) {
                for (int j = 0; j < positionByStringIndexValue.get(i).size(); j++) {
                    int endpoint = positionByStringIndexValue.get(i).get(j);
					log.debug("setUpStartPoints(positionByStringIndexValue={}): endpoint → {}", positionByStringIndexValue, endpoint);
                    positionByStringIndexValue.get(i).set(j, endpoint - patterns[i].length() + 1);
                }
            }
			log.debug("<<< Exiting setUpStartPoints(positionByStringIndexValue={})", positionByStringIndexValue);
        }
    }

    // Class to handle pattern position recording
    private record PatternPositionRecorder(List<List<Integer>> positionByStringIndexValue) {
        // Constructor to initialize the recorder with the position list

        /**
         * Records positions for a pattern when it's found in the input text and follows
         * output links to record positions of other patterns.
         *
         * @param parent          The current node representing a character in the pattern trie.
         * @param currentPosition The current position in the input text.
         */
        public void recordPatternPositions(final Node parent, final int currentPosition) {
			log.debug(">>> Entering recordPatternPositions(parent={},currentPosition={})", parent, currentPosition);
            // Check if the current node represents the end of a pattern
            if (parent.getPatternInd() > -1) {
                // Add the current position to the list of positions for the found pattern
                positionByStringIndexValue.get(parent.getPatternInd()).add(currentPosition);
            }

            Node outputLink = parent.getOutputLink();
			log.debug("recordPatternPositions(parent={},currentPosition={}): outputLink → {}", parent, currentPosition, outputLink);
            // Follow output links to find and record positions of other patterns
            while (outputLink != null) {
                // Add the current position to the list of positions for the pattern linked by outputLink
                positionByStringIndexValue.get(outputLink.getPatternInd()).add(currentPosition);
                outputLink = outputLink.getOutputLink();
            }
			log.debug("<<< Exiting recordPatternPositions(parent={},currentPosition={})", parent, currentPosition);
        }
    }

    // method to search for patterns in text
    public static Map<String, List<Integer>> search(final String text, final String[] patterns) {
		log.debug(">>> Entering search(text={},patterns={})", text, patterns);
        final var trie = new Trie(patterns);
		log.debug("search(text={},patterns={}): trie → {}", text, patterns, trie);
        final var positionByStringIndexValue = trie.searchIn(text);
		log.debug("search(text={},patterns={}): positionByStringIndexValue → {}", text, patterns, positionByStringIndexValue);
		log.debug("<<< Exiting search(text={},patterns={})", text, patterns);
        return convert(positionByStringIndexValue, patterns);
    }

    // method for converting results to a map
    private static Map<String, List<Integer>> convert(final List<List<Integer>> positionByStringIndexValue, final String[] patterns) {
		log.debug(">>> Entering convert(positionByStringIndexValue={},patterns={})", positionByStringIndexValue, patterns);
        Map<String, List<Integer>> positionByString = new HashMap<>();
        for (int i = 0; i < patterns.length; i++) {
            String pattern = patterns[i];
            List<Integer> positions = positionByStringIndexValue.get(i);
			log.debug("convert(positionByStringIndexValue={},patterns={}): positions → {}", positionByStringIndexValue, patterns, positions);
            positionByString.put(pattern, new ArrayList<>(positions));
        }
		log.debug("<<< Exiting convert(positionByStringIndexValue={},patterns={})", positionByStringIndexValue, patterns);
        return positionByString;
    }
}
