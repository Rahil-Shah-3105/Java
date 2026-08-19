package com.thealgorithms.puzzlesandgames;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WordBoggle {

    private WordBoggle() {
	log.debug(">>> Entering WordBoggle()");
    }
    /**
     * O(nm * 8^s + ws) time where n = width of boggle board, m = height of
     * boggle board, s = length of longest word in string array, w = length of
     * string array, 8 is due to 8 explorable neighbours O(nm + ws) space.
     */
    public static List<String> boggleBoard(char[][] board, String[] words) {
		log.debug(">>> Entering boggleBoard(board={},words={})", board, words);
        Trie trie = new Trie();
        for (String word : words) {
			log.debug("boggleBoard(board={},words={}): trie → {}", board, words, trie);
            trie.add(word);
        }
        Set<String> finalWords = new HashSet<>();
		log.debug("boggleBoard(board={},words={}): finalWords → {}", board, words, finalWords);
        boolean[][] visited = new boolean[board.length][board.length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                explore(i, j, board, trie.root, visited, finalWords);
            }
        }
		log.debug("<<< Exiting boggleBoard(board={},words={})", board, words);
        return new ArrayList<>(finalWords);
    }

    public static void explore(int i, int j, char[][] board, TrieNode trieNode, boolean[][] visited, Set<String> finalWords) {
		log.debug(">>> Entering explore(i={},j={},board={},trieNode={},visited={},finalWords={})", i, j, board, trieNode, visited, finalWords);
        if (visited[i][j]) {
            return;
        }

        char letter = board[i][j];
        if (!trieNode.children.containsKey(letter)) {
            return;
        }
        visited[i][j] = true;
        trieNode = trieNode.children.get(letter);
		log.debug("explore(i={},j={},board={},trieNode={},visited={},finalWords={}): trieNode → {}", i, j, board, trieNode, visited, finalWords, trieNode);
        if (trieNode.children.containsKey('*')) {
            finalWords.add(trieNode.word);
        }

        List<Integer[]> neighbors = getNeighbors(i, j, board);
        for (Integer[] neighbor : neighbors) {
            explore(neighbor[0], neighbor[1], board, trieNode, visited, finalWords);
        }

        visited[i][j] = false;
		log.debug("<<< Exiting explore(i={},j={},board={},trieNode={},visited={},finalWords={})", i, j, board, trieNode, visited, finalWords);
    }

    public static List<Integer[]> getNeighbors(int i, int j, char[][] board) {
		log.debug(">>> Entering getNeighbors(i={},j={},board={})", i, j, board);
        List<Integer[]> neighbors = new ArrayList<>();
        if (i > 0 && j > 0) {
            neighbors.add(new Integer[] {i - 1, j - 1});
        }

        if (i > 0 && j < board[0].length - 1) {
            neighbors.add(new Integer[] {i - 1, j + 1});
        }

        if (i < board.length - 1 && j < board[0].length - 1) {
            neighbors.add(new Integer[] {i + 1, j + 1});
        }

        if (i < board.length - 1 && j > 0) {
            neighbors.add(new Integer[] {i + 1, j - 1});
        }

        if (i > 0) {
            neighbors.add(new Integer[] {i - 1, j});
        }

        if (i < board.length - 1) {
            neighbors.add(new Integer[] {i + 1, j});
        }

        if (j > 0) {
            neighbors.add(new Integer[] {i, j - 1});
        }

        if (j < board[0].length - 1) {
            neighbors.add(new Integer[] {i, j + 1});
        }

		log.debug("<<< Exiting getNeighbors(i={},j={},board={})", i, j, board);
        return neighbors;
    }
}

// Trie used to optimize string search
class TrieNode {
private static final Logger log = LoggerFactory.getLogger(WordBoggle.class);

    Map<Character, TrieNode> children = new HashMap<>();
    String word = "";
}

class Trie {

    TrieNode root;
    char endSymbol;

    Trie() {
		log.debug(">>> Entering Trie()");
        this.root = new TrieNode();
        this.endSymbol = '*';
		log.debug("<<< Exiting Trie()");
    }

    public void add(String str) {
		log.debug(">>> Entering add(str={})", str);
        TrieNode node = this.root;
        for (int i = 0; i < str.length(); i++) {
			log.debug("add(str={}): node → {}", str, node);
            char letter = str.charAt(i);
			log.debug("add(str={}): letter → {}", str, letter);
            if (!node.children.containsKey(letter)) {
                TrieNode newNode = new TrieNode();
				log.debug("add(str={}): newNode → {}", str, newNode);
                node.children.put(letter, newNode);
            }
            node = node.children.get(letter);
        }
        node.children.put(this.endSymbol, null);
        node.word = str;
		log.debug("add(str={}): node.word → {}", str, node.word);
		log.debug("<<< Exiting add(str={})", str);
    }
}
