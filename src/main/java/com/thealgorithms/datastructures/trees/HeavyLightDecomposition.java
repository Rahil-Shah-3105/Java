package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Heavy-Light Decomposition (HLD) implementation in Java.
 * HLD is used to efficiently handle path queries on trees, such as maximum,
 * sum, or updates. It decomposes the tree into heavy and light chains,
 * enabling queries in O(log N) time.
 * Wikipedia Reference: https://en.wikipedia.org/wiki/Heavy-light_decomposition
 * Author: Nithin U.
 * Github: https://github.com/NithinU2802
 */

public class HeavyLightDecomposition {
	private static final Logger log = LoggerFactory.getLogger(HeavyLightDecomposition.class);
    private List<List<Integer>> tree;
    private int[] parent;
    private int[] depth;
    private int[] subtreeSize;
    private int[] chainHead;
    private int[] position;
    private int[] nodeValue;
    private int[] segmentTree;
    private int positionIndex;

    public HeavyLightDecomposition(int n) {
		log.debug(">>> Entering HeavyLightDecomposition(n={})", n);
        tree = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
			log.debug("HeavyLightDecomposition(n={}): tree → {}", n, tree);
            tree.add(new ArrayList<>());
        }
        parent = new int[n + 1];
		log.debug("HeavyLightDecomposition(n={}): parent → {}", n, parent);
        depth = new int[n + 1];
		log.debug("HeavyLightDecomposition(n={}): depth → {}", n, depth);
        subtreeSize = new int[n + 1];
		log.debug("HeavyLightDecomposition(n={}): subtreeSize → {}", n, subtreeSize);
        chainHead = new int[n + 1];
		log.debug("HeavyLightDecomposition(n={}): chainHead → {}", n, chainHead);
        position = new int[n + 1];
		log.debug("HeavyLightDecomposition(n={}): position → {}", n, position);
        nodeValue = new int[n + 1];
		log.debug("HeavyLightDecomposition(n={}): nodeValue → {}", n, nodeValue);
        segmentTree = new int[4 * (n + 1)];
        for (int i = 0; i <= n; i++) {
			log.debug("HeavyLightDecomposition(n={}): segmentTree → {}", n, segmentTree);
            chainHead[i] = -1;
        }
        positionIndex = 0;
		log.debug("<<< Exiting HeavyLightDecomposition(n={})", n);
    }

    public int getPosition(int index) {
		log.debug(">>> Entering getPosition(index={})", index);
		log.debug("<<< Exiting getPosition(index={})", index);
        return position[index];
    }

    public int getPositionIndex() {
		log.debug(">>> Entering getPositionIndex()");
		log.debug("<<< Exiting getPositionIndex()");
        return positionIndex;
    }

    public void addEdge(int u, int v) {
		log.debug(">>> Entering addEdge(u={},v={})", u, v);
        tree.get(u).add(v);
        tree.get(v).add(u);
		log.debug("<<< Exiting addEdge(u={},v={})", u, v);
    }

    private void dfsSize(int node, int parentNode) {
		log.debug(">>> Entering dfsSize(node={},parentNode={})", node, parentNode);
        parent[node] = parentNode;
        subtreeSize[node] = 1;
        for (int child : tree.get(node)) {
            if (child != parentNode) {
                depth[child] = depth[node] + 1;
                dfsSize(child, node);
                subtreeSize[node] += subtreeSize[child];
            }
        }
		log.debug("<<< Exiting dfsSize(node={},parentNode={})", node, parentNode);
    }

    private void decompose(int node, int head) {
		log.debug(">>> Entering decompose(node={},head={})", node, head);
        chainHead[node] = head;
        position[node] = positionIndex++;
        int heavyChild = -1;
		log.debug("decompose(node={},head={}): heavyChild → {}", node, head, heavyChild);
        int maxSubtreeSize = -1;
		log.debug("decompose(node={},head={}): maxSubtreeSize → {}", node, head, maxSubtreeSize);
        for (int child : tree.get(node)) {
            if (child != parent[node] && subtreeSize[child] > maxSubtreeSize) {
                heavyChild = child;
                maxSubtreeSize = subtreeSize[child];
            }
        }
        if (heavyChild != -1) {
            decompose(heavyChild, head);
        }
        for (int child : tree.get(node)) {
            if (child != parent[node] && child != heavyChild) {
                decompose(child, child);
            }
        }
		log.debug("<<< Exiting decompose(node={},head={})", node, head);
    }

    private void buildSegmentTree(int node, int start, int end) {
		log.debug(">>> Entering buildSegmentTree(node={},start={},end={})", node, start, end);
        if (start == end) {
            segmentTree[node] = nodeValue[start];
            return;
        }
        int mid = (start + end) / 2;
		log.debug("buildSegmentTree(node={},start={},end={}): mid → {}", node, start, end, mid);
        buildSegmentTree(2 * node, start, mid);
        buildSegmentTree(2 * node + 1, mid + 1, end);
        segmentTree[node] = Math.max(segmentTree[2 * node], segmentTree[2 * node + 1]);
		log.debug("<<< Exiting buildSegmentTree(node={},start={},end={})", node, start, end);
    }

    public void updateSegmentTree(int node, int start, int end, int index, int value) {
		log.debug(">>> Entering updateSegmentTree(node={},start={},end={},index={},value={})", node, start, end, index, value);
        if (start == end) {
            segmentTree[node] = value;
            return;
        }
        int mid = (start + end) / 2;
		log.debug("updateSegmentTree(node={},start={},end={},index={},value={}): mid → {}", node, start, end, index, value, mid);
        if (index <= mid) {
            updateSegmentTree(2 * node, start, mid, index, value);
        } else {
            updateSegmentTree(2 * node + 1, mid + 1, end, index, value);
        }
        segmentTree[node] = Math.max(segmentTree[2 * node], segmentTree[2 * node + 1]);
		log.debug("<<< Exiting updateSegmentTree(node={},start={},end={},index={},value={})", node, start, end, index, value);
    }

    public int querySegmentTree(int node, int start, int end, int left, int right) {
		log.debug(">>> Entering querySegmentTree(node={},start={},end={},left={},right={})", node, start, end, left, right);
        if (left > end || right < start) {
            return Integer.MIN_VALUE;
        }
        if (left <= start && end <= right) {
            return segmentTree[node];
        }
        int mid = (start + end) / 2;
		log.debug("querySegmentTree(node={},start={},end={},left={},right={}): mid → {}", node, start, end, left, right, mid);
        int leftQuery = querySegmentTree(2 * node, start, mid, left, right);
		log.debug("querySegmentTree(node={},start={},end={},left={},right={}): leftQuery → {}", node, start, end, left, right, leftQuery);
        int rightQuery = querySegmentTree(2 * node + 1, mid + 1, end, left, right);
		log.debug("querySegmentTree(node={},start={},end={},left={},right={}): rightQuery → {}", node, start, end, left, right, rightQuery);
		log.debug("<<< Exiting querySegmentTree(node={},start={},end={},left={},right={})", node, start, end, left, right);
        return Math.max(leftQuery, rightQuery);
    }

    public int queryMaxInPath(int u, int v) {
		log.debug(">>> Entering queryMaxInPath(u={},v={})", u, v);
        int result = Integer.MIN_VALUE;
        while (chainHead[u] != chainHead[v]) {
			log.debug("queryMaxInPath(u={},v={}): result → {}", u, v, result);
            if (depth[chainHead[u]] < depth[chainHead[v]]) {
                int temp = u;
                u = v;
				log.debug("queryMaxInPath(u={},v={}): u → {}", u, v, u);
                v = temp;
				log.debug("queryMaxInPath(u={},v={}): v → {}", u, v, v);
            }
            result = Math.max(result, querySegmentTree(1, 0, positionIndex - 1, position[chainHead[u]], position[u]));
            u = parent[chainHead[u]];
        }
        if (depth[u] > depth[v]) {
            int temp = u;
            u = v;
            v = temp;
        }
        result = Math.max(result, querySegmentTree(1, 0, positionIndex - 1, position[u], position[v]));
		log.debug("<<< Exiting queryMaxInPath(u={},v={})", u, v);
        return result;
    }

    public void initialize(int root, int[] values) {
		log.debug(">>> Entering initialize(root={},values={})", root, values);
        dfsSize(root, -1);
        decompose(root, root);
        for (int i = 0; i < values.length; i++) {
            nodeValue[position[i]] = values[i];
        }
        buildSegmentTree(1, 0, positionIndex - 1);
		log.debug("<<< Exiting initialize(root={},values={})", root, values);
    }
}
