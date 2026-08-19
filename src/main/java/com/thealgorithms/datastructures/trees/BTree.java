package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of a B-Tree, a self-balancing tree data structure that maintains sorted data
 * and allows searches, sequential access, insertions, and deletions in logarithmic time.
 *
 * B-Trees are generalizations of binary search trees in that a node can have more than two children.
 * They're widely used in databases and file systems.
 *
 * For more information: https://en.wikipedia.org/wiki/B-tree
 */

public class BTree {
	private static final Logger log = LoggerFactory.getLogger(BTree.class);
    static class BTreeNode {
        int[] keys;
        int t; // Minimum degree (defines range for number of keys)
        BTreeNode[] children;
        int n; // Current number of keys
        boolean leaf;

        BTreeNode(int t, boolean leaf) {
			log.debug(">>> Entering BTreeNode(t={},leaf={})", t, leaf);
            this.t = t;
			log.debug("BTreeNode(t={},leaf={}): this.t → {}", t, leaf, this.t);
            this.leaf = leaf;
            this.keys = new int[2 * t - 1];
            this.children = new BTreeNode[2 * t];
			log.debug("BTreeNode(t={},leaf={}): this.leaf → {}", t, leaf, this.leaf);
            this.n = 0;
			log.debug("<<< Exiting BTreeNode(t={},leaf={})", t, leaf);
        }

        void traverse(ArrayList<Integer> result) {
			log.debug(">>> Entering traverse(result={})", result);
            for (int i = 0; i < n; i++) {
                if (!leaf) {
                    children[i].traverse(result);
                }
                result.add(keys[i]);
            }
            if (!leaf) {
                children[n].traverse(result);
            }
			log.debug("<<< Exiting traverse(result={})", result);
        }

        BTreeNode search(int key) {
			log.debug(">>> Entering search(key={})", key);
            int i = 0;
            while (i < n && key > keys[i]) {
                i++;
            }
            if (i < n && keys[i] == key) {
                return this;
            }
            if (leaf) {
			log.debug("<<< Exiting search(key={})", key);
                return null;
            }
            return children[i].search(key);
        }

        void insertNonFull(int key) {
			log.debug(">>> Entering insertNonFull(key={})", key);
            int i = n - 1;
            if (leaf) {
                while (i >= 0 && keys[i] > key) {
                    keys[i + 1] = keys[i];
                    i--;
                }
                keys[i + 1] = key;
                n++;
            } else {
                while (i >= 0 && keys[i] > key) {
                    i--;
                }
                if (children[i + 1].n == 2 * t - 1) {
                    splitChild(i + 1, children[i + 1]);
                    if (keys[i + 1] < key) {
                        i++;
                    }
                }
                children[i + 1].insertNonFull(key);
            }
			log.debug("<<< Exiting insertNonFull(key={})", key);
        }

        void splitChild(int i, BTreeNode y) {
			log.debug(">>> Entering splitChild(i={},y={})", i, y);
            BTreeNode z = new BTreeNode(y.t, y.leaf);
            z.n = t - 1;
			log.debug("splitChild(i={},y={}): z.n → {}", i, y, z.n);
			log.debug("splitChild(i={},y={}): z → {}", i, y, z);

            System.arraycopy(y.keys, t, z.keys, 0, t - 1);
            if (!y.leaf) {
                System.arraycopy(y.children, t, z.children, 0, t);
            }
            y.n = t - 1;
			log.debug("splitChild(i={},y={}): y.n → {}", i, y, y.n);

            for (int j = n; j >= i + 1; j--) {
                children[j + 1] = children[j];
            }
            children[i + 1] = z;

            for (int j = n - 1; j >= i; j--) {
                keys[j + 1] = keys[j];
            }
            keys[i] = y.keys[t - 1];
            n++;
			log.debug("<<< Exiting splitChild(i={},y={})", i, y);
        }

        void remove(int key) {
			log.debug(">>> Entering remove(key={})", key);
            int idx = findKey(key);

			log.debug("remove(key={}): idx → {}", key, idx);
            if (idx < n && keys[idx] == key) {
                if (leaf) {
                    removeFromLeaf(idx);
                } else {
                    removeFromNonLeaf(idx);
                }
            } else {
                if (leaf) {
                    return; // Key not found
                }

                boolean flag = idx == n;
                if (children[idx].n < t) {
                    fill(idx);
                }

                if (flag && idx > n) {
                    children[idx - 1].remove(key);
                } else {
                    children[idx].remove(key);
                }
            }
			log.debug("<<< Exiting remove(key={})", key);
        }

        private int findKey(int key) {
			log.debug(">>> Entering findKey(key={})", key);
            int idx = 0;
            while (idx < n && keys[idx] < key) {
                ++idx;
            }
			log.debug("<<< Exiting findKey(key={})", key);
            return idx;
        }

        private void removeFromLeaf(int idx) {
			log.debug(">>> Entering removeFromLeaf(idx={})", idx);
            for (int i = idx + 1; i < n; ++i) {
                keys[i - 1] = keys[i];
            }
            n--;
			log.debug("<<< Exiting removeFromLeaf(idx={})", idx);
        }

        private void removeFromNonLeaf(int idx) {
			log.debug(">>> Entering removeFromNonLeaf(idx={})", idx);
            int key = keys[idx];
            if (children[idx].n >= t) {
				log.warn("removeFromNonLeaf(idx={}): key → {}", idx, key);
                int pred = getPredecessor(idx);
				log.debug("removeFromNonLeaf(idx={}): pred → {}", idx, pred);
                keys[idx] = pred;
                children[idx].remove(pred);
            } else if (children[idx + 1].n >= t) {
                int succ = getSuccessor(idx);
				log.debug("removeFromNonLeaf(idx={}): succ → {}", idx, succ);
                keys[idx] = succ;
                children[idx + 1].remove(succ);
            } else {
                merge(idx);
                children[idx].remove(key);
            }
			log.debug("<<< Exiting removeFromNonLeaf(idx={})", idx);
        }

        private int getPredecessor(int idx) {
			log.debug(">>> Entering getPredecessor(idx={})", idx);
            BTreeNode cur = children[idx];
            while (!cur.leaf) {
                cur = cur.children[cur.n];
				log.debug("getPredecessor(idx={}): cur → {}", idx, cur);
            }
			log.debug("<<< Exiting getPredecessor(idx={})", idx);
            return cur.keys[cur.n - 1];
        }

        private int getSuccessor(int idx) {
			log.debug(">>> Entering getSuccessor(idx={})", idx);
            BTreeNode cur = children[idx + 1];
            while (!cur.leaf) {
                cur = cur.children[0];
				log.debug("getSuccessor(idx={}): cur → {}", idx, cur);
            }
			log.debug("<<< Exiting getSuccessor(idx={})", idx);
            return cur.keys[0];
        }

        private void fill(int idx) {
			log.debug(">>> Entering fill(idx={})", idx);
            if (idx != 0 && children[idx - 1].n >= t) {
                borrowFromPrev(idx);
            } else if (idx != n && children[idx + 1].n >= t) {
                borrowFromNext(idx);
            } else {
                if (idx != n) {
                    merge(idx);
                } else {
                    merge(idx - 1);
                }
            }
			log.debug("<<< Exiting fill(idx={})", idx);
        }

        private void borrowFromPrev(int idx) {
			log.debug(">>> Entering borrowFromPrev(idx={})", idx);
            BTreeNode child = children[idx];
            BTreeNode sibling = children[idx - 1];

            for (int i = child.n - 1; i >= 0; --i) {
                child.keys[i + 1] = child.keys[i];
            }

            if (!child.leaf) {
                for (int i = child.n; i >= 0; --i) {
                    child.children[i + 1] = child.children[i];
                }
            }

            child.keys[0] = keys[idx - 1];

            if (!child.leaf) {
                child.children[0] = sibling.children[sibling.n];
            }

            keys[idx - 1] = sibling.keys[sibling.n - 1];

            child.n += 1;
            sibling.n -= 1;
			log.debug("<<< Exiting borrowFromPrev(idx={})", idx);
        }

        private void borrowFromNext(int idx) {
			log.debug(">>> Entering borrowFromNext(idx={})", idx);
            BTreeNode child = children[idx];
            BTreeNode sibling = children[idx + 1];

            child.keys[child.n] = keys[idx];

            if (!child.leaf) {
                child.children[child.n + 1] = sibling.children[0];
            }

            keys[idx] = sibling.keys[0];

            for (int i = 1; i < sibling.n; ++i) {
                sibling.keys[i - 1] = sibling.keys[i];
            }

            if (!sibling.leaf) {
                for (int i = 1; i <= sibling.n; ++i) {
                    sibling.children[i - 1] = sibling.children[i];
                }
            }

            child.n += 1;
            sibling.n -= 1;
			log.debug("<<< Exiting borrowFromNext(idx={})", idx);
        }

        private void merge(int idx) {
			log.debug(">>> Entering merge(idx={})", idx);
            BTreeNode child = children[idx];
            BTreeNode sibling = children[idx + 1];

            child.keys[t - 1] = keys[idx];

            for (int i = 0; i < sibling.n; ++i) {
                child.keys[i + t] = sibling.keys[i];
            }

            if (!child.leaf) {
                for (int i = 0; i <= sibling.n; ++i) {
                    child.children[i + t] = sibling.children[i];
                }
            }

            for (int i = idx + 1; i < n; ++i) {
                keys[i - 1] = keys[i];
            }

            for (int i = idx + 2; i <= n; ++i) {
                children[i - 1] = children[i];
            }

            child.n += sibling.n + 1;
            n--;
			log.debug("<<< Exiting merge(idx={})", idx);
        }
    }

    private BTreeNode root;
    private final int t;

    public BTree(int t) {
		log.debug(">>> Entering BTree(t={})", t);
        this.root = null;
		log.debug("BTree(t={}): this.root → {}", t, this.root);
        this.t = t;
		log.debug("<<< Exiting BTree(t={})", t);
    }

    public void traverse(ArrayList<Integer> result) {
        if (root != null) {
            root.traverse(result);
        }
    }

    public boolean search(int key) {
        return root != null && root.search(key) != null;
    }

    public void insert(int key) {
		log.debug(">>> Entering insert(key={})", key);
        if (search(key)) {
            return;
        }
        if (root == null) {
            root = new BTreeNode(t, true);
            root.keys[0] = key;
			log.warn("insert(key={}): root → {}", key, root);
            root.n = 1;
			log.debug("insert(key={}): root.n → {}", key, root.n);
        } else {
            if (root.n == 2 * t - 1) {
                BTreeNode s = new BTreeNode(t, false);
				log.debug("insert(key={}): s → {}", key, s);
                s.children[0] = root;
                s.splitChild(0, root);
                int i = 0;
                if (s.keys[0] < key) {
                    i++;
                }
                s.children[i].insertNonFull(key);
                root = s;
            } else {
                root.insertNonFull(key);
            }
        }
    }

    public void delete(int key) {
		log.debug(">>> Entering delete(key={})", key);
        if (root == null) {
            return;
        }
        root.remove(key);
        if (root.n == 0) {
            root = root.leaf ? null : root.children[0];
			log.warn("delete(key={}): root → {}", key, root);
        }
		log.debug("<<< Exiting delete(key={})", key);
    }
}
