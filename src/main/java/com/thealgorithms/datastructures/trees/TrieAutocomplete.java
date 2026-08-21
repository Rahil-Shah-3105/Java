package com.thealgorithms.datastructures.trees;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Java Program to implement Auto-Complete
// Feature using Trie
class TrieAutocomplete {
private static final Logger log = LoggerFactory.getLogger(TrieAutocomplete.class);

    // Alphabet size (# of symbols)
    public static final int ALPHABET_SIZE = 26;

    // Trie node
    static class TrieNode {

        TrieNode[] children = new TrieNode[ALPHABET_SIZE];

        // isWordEnd is true if the node represents
        // end of a word
        boolean isWordEnd;
    }

    // Returns new trie node (initialized to NULLs)
    static TrieNode getNode() {
		log.debug(">>> Entering getNode()");
        TrieNode pNode = new TrieNode();
        pNode.isWordEnd = false;
		log.debug("getNode(): pNode.isWordEnd → {}", pNode.isWordEnd);
		log.debug("getNode(): pNode → {}", pNode);

        for (int i = 0; i < ALPHABET_SIZE; i++) {
            pNode.children[i] = null;
        }

		log.debug("<<< Exiting getNode()");
        return pNode;
    }

    // If not present, inserts key into trie. If the
    // key is prefix of trie node, just marks leaf node
    static void insert(TrieNode root, final String key) {
		log.debug(">>> Entering insert(root={},key={})", root, key);
        TrieNode pCrawl = root;

		log.debug("insert(root={},key={}): pCrawl → {}", root, key, pCrawl);
        for (int level = 0; level < key.length(); level++) {
			log.debug("insert(root={},key={}): level → {}", root, key, level);
            int index = (key.charAt(level) - 'a');
            if (pCrawl.children[index] == null) {
                pCrawl.children[index] = getNode();
            }
            pCrawl = pCrawl.children[index];
        }

        // mark last node as leaf
        pCrawl.isWordEnd = true;
		log.debug("insert(root={},key={}): pCrawl.isWordEnd → {}", root, key, pCrawl.isWordEnd);
		log.debug("<<< Exiting insert(root={},key={})", root, key);
    }

    // Returns true if key presents in trie, else false
    boolean search(TrieNode root, final String key) {
		log.debug(">>> Entering search(root={},key={})", root, key);
        int length = key.length();
        TrieNode pCrawl = root;
		log.debug("search(root={},key={}): pCrawl → {}", root, key, pCrawl);
		log.debug("search(root={},key={}): length → {}", root, key, length);

        for (int level = 0; level < length; level++) {
            int index = (key.charAt(level) - 'a');

            if (pCrawl.children[index] == null) {
                pCrawl = pCrawl.children[index];
            }
        }

		log.debug("<<< Exiting search(root={},key={})", root, key);
        return (pCrawl != null && pCrawl.isWordEnd);
    }

    // Returns 0 if current node has a child
    // If all children are NULL, return 1.
    static boolean isLastNode(TrieNode root) {
		log.debug(">>> Entering isLastNode(root={})", root);
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (root.children[i] != null) {
                return false;
            }
        }
		log.debug("<<< Exiting isLastNode(root={})", root);
        return true;
    }

    // Recursive function to print auto-suggestions
    // for given node.
    static void suggestionsRec(TrieNode root, String currPrefix) {
		log.debug(">>> Entering suggestionsRec(root={},currPrefix={})", root, currPrefix);
        // found a string in Trie with the given prefix
        if (root.isWordEnd) {
            System.out.println(currPrefix);
        }

        // All children struct node pointers are NULL
        if (isLastNode(root)) {
            return;
        }

        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (root.children[i] != null) {
                // append current character to currPrefix string
                currPrefix += (char) (97 + i);

                // recur over the rest
                suggestionsRec(root.children[i], currPrefix);
            }
        }
		log.debug("<<< Exiting suggestionsRec(root={},currPrefix={})", root, currPrefix);
    }

    // Function  to print suggestions for
    // given query prefix.
    static int printAutoSuggestions(TrieNode root, final String query) {
		log.debug(">>> Entering printAutoSuggestions(root={},query={})", root);
        TrieNode pCrawl = root;

		log.debug("printAutoSuggestions(root={},query={}): pCrawl → {}", root, pCrawl);
        // Check if prefix is present and find the
        // the node (of last level) with last character
        // of given string.
        int level;
        int n = query.length();
		log.debug("printAutoSuggestions(root={},query={}): n → {}", root, n);

        for (level = 0; level < n; level++) {
            int index = (query.charAt(level) - 'a');

            // no string in the Trie has this prefix
            if (pCrawl.children[index] == null) {
                return 0;
            }

            pCrawl = pCrawl.children[index];
        }

        // If prefix is present as a word.
        boolean isWord = (pCrawl.isWordEnd);
		log.debug("printAutoSuggestions(root={},query={}): isWord → {}", root, isWord);

        // If prefix is last node of tree (has no
        // children)
        boolean isLast = isLastNode(pCrawl);
		log.debug("printAutoSuggestions(root={},query={}): isLast → {}", root, isLast);

        // If prefix is present as a word, but
        // there is no subtree below the last
        // matching node.
        if (isWord && isLast) {
            System.out.println(query);
            return -1;
        }

        // If there are nodes below the last
        // matching character.
        if (!isLast) {
            String prefix = query;
            suggestionsRec(pCrawl, prefix);
		log.debug("<<< Exiting printAutoSuggestions(root={},query={})", root);
            return 1;
        }

        return 0;
    }

    // Driver code
    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        TrieNode root = getNode();
        insert(root, "hello");
		log.warn("main(args={}): root → {}", args, root);
        insert(root, "dog");
        insert(root, "hell");
        insert(root, "cat");
        insert(root, "a");
        insert(root, "hel");
        insert(root, "help");
        insert(root, "helps");
        insert(root, "helping");
        int comp = printAutoSuggestions(root, "hel");
		log.debug("main(args={}): comp → {}", args, comp);

        if (comp == -1) {
            System.out.println("No other strings found "
                + "with this prefix\n");
        } else if (comp == 0) {
            System.out.println("No string found with"
                + " this prefix\n");
        }
		log.debug("<<< Exiting main(args={})", args);
    }
}
