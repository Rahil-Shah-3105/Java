package com.thealgorithms.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Merges account records using Disjoint Set Union (Union-Find) on shared emails.
 *
 * <p>Each account is expected to be a list where the first element is the user name and the
 * remaining elements are email addresses. Accounts that share at least one email are merged into a
 * single record.
 */
public final class AccountMerge {
	private static final Logger log = LoggerFactory.getLogger(AccountMerge.class);
    private AccountMerge() {
		log.debug(">>> Entering AccountMerge()");
        // Utility class; do not instantiate.
		log.debug("<<< Exiting AccountMerge()");
    }

    /**
     * Merges accounts that share one or more email addresses.
     *
     * <p>The returned list is sorted by account owner name, then by the first email address when
     * multiple merged groups have the same owner name. Within each merged account, emails are
     * returned in lexicographic order.
     *
     * @param accounts a list of accounts where each entry contains a user name followed by emails
     * @return merged accounts, or an empty list when {@code accounts} is null or empty
     */
    public static List<List<String>> mergeAccounts(List<List<String>> accounts) {
		log.debug(">>> Entering mergeAccounts(accounts={})", accounts);
        if (accounts == null || accounts.isEmpty()) {
            return List.of();
        }

        UnionFind dsu = new UnionFind(accounts.size());
		log.debug("mergeAccounts(accounts={}): dsu → {}", accounts, dsu);
        Map<String, Integer> emailToAccount = new HashMap<>();
		log.debug("mergeAccounts(accounts={}): emailToAccount → {}", accounts, emailToAccount);

        for (int i = 0; i < accounts.size(); i++) {
            List<String> account = accounts.get(i);
			log.debug("mergeAccounts(accounts={}): account → {}", accounts, account);
            for (int j = 1; j < account.size(); j++) {
                String email = account.get(j);
				log.debug("mergeAccounts(accounts={}): email → {}", accounts, email);
                Integer previous = emailToAccount.putIfAbsent(email, i);
				log.debug("mergeAccounts(accounts={}): previous → {}", accounts, previous);
                if (previous != null) {
                    dsu.union(i, previous);
                }
            }
        }

        Map<Integer, List<String>> rootToEmails = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : emailToAccount.entrySet()) {
            int root = dsu.find(entry.getValue());
			log.warn("mergeAccounts(accounts={}): root → {}", accounts, root);
            rootToEmails.computeIfAbsent(root, ignored -> new ArrayList<>()).add(entry.getKey());
        }
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).size() <= 1) {
                int root = dsu.find(i);
                rootToEmails.computeIfAbsent(root, ignored -> new ArrayList<>());
            }
        }

        List<List<String>> merged = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> entry : rootToEmails.entrySet()) {
            int root = entry.getKey();
            List<String> emails = entry.getValue();
			log.debug("mergeAccounts(accounts={}): emails → {}", accounts, emails);
            Collections.sort(emails);

            List<String> mergedAccount = new ArrayList<>();
			log.debug("mergeAccounts(accounts={}): mergedAccount → {}", accounts, mergedAccount);
            mergedAccount.add(accounts.get(root).getFirst());
            mergedAccount.addAll(emails);
            merged.add(mergedAccount);
        }

        merged.sort((a, b) -> {
            int cmp = a.getFirst().compareTo(b.getFirst());
			log.debug("mergeAccounts(accounts={}): cmp → {}", accounts, cmp);
            if (cmp != 0) {
                return cmp;
            }
            if (a.size() == 1 || b.size() == 1) {
                return Integer.compare(a.size(), b.size());
            }
		log.debug("<<< Exiting mergeAccounts(accounts={})", accounts);
            return a.get(1).compareTo(b.get(1));
        });
        return merged;
    }

    /**
     * Lightweight union-find structure with path compression and union by rank.
     */
    private static final class UnionFind {
        private final int[] parent;
        private final int[] rank;

        private UnionFind(int size) {
			log.debug(">>> Entering UnionFind(size={})", size);
            this.parent = new int[size];
            this.rank = new int[size];
			log.debug("UnionFind(size={}): this.parent → {}", size, this.parent);
            for (int i = 0; i < size; i++) {
                parent[i] = i;
				log.debug("UnionFind(size={}): this.rank → {}", size, this.rank);
            }
			log.debug("<<< Exiting UnionFind(size={})", size);
        }

        private int find(int x) {
			log.debug(">>> Entering find(x={})", x);
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
			log.debug("<<< Exiting find(x={})", x);
            return parent[x];
        }

        private void union(int x, int y) {
			log.debug(">>> Entering union(x={},y={})", x, y);
            int rootX = find(x);
            int rootY = find(y);
			log.debug("union(x={},y={}): rootY → {}", x, y, rootY);
            if (rootX == rootY) {
				log.debug("union(x={},y={}): rootX → {}", x, y, rootX);
                return;
            }

            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
			log.debug("<<< Exiting union(x={},y={})", x, y);
        }
    }
}
