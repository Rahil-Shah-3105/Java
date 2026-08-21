package com.thealgorithms.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Finds the strongly connected components in a directed graph.
 *
 * @param adjList The adjacency list representation of the graph.
 * @param n The number of nodes in the graph.
 * @return The number of strongly connected components.
 */
public class StronglyConnectedComponentOptimized {
private static final Logger log = LoggerFactory.getLogger(StronglyConnectedComponentOptimized.class);

    public void btrack(HashMap<Integer, List<Integer>> adjList, int[] visited, Stack<Integer> dfsCallsNodes, int currentNode) {
		log.debug(">>> Entering btrack(adjList={},visited={},dfsCallsNodes={},currentNode={})", adjList, visited, dfsCallsNodes, currentNode);
        visited[currentNode] = 1;
        List<Integer> neighbors = adjList.get(currentNode);
		log.debug("btrack(adjList={},visited={},dfsCallsNodes={},currentNode={}): neighbors → {}", adjList, visited, dfsCallsNodes, currentNode, neighbors);
        // Check for null before iterating
        if (neighbors != null) {
            for (int neighbor : neighbors) {
                if (visited[neighbor] == -1) {
                    btrack(adjList, visited, dfsCallsNodes, neighbor);
                }
            }
        }
        dfsCallsNodes.add(currentNode);
		log.debug("<<< Exiting btrack(adjList={},visited={},dfsCallsNodes={},currentNode={})", adjList, visited, dfsCallsNodes, currentNode);
    }

    public void btrack2(HashMap<Integer, List<Integer>> adjRevList, int[] visited, int currentNode, List<Integer> newScc) {
		log.debug(">>> Entering btrack2(adjRevList={},visited={},currentNode={},newScc={})", adjRevList, visited, currentNode, newScc);
        visited[currentNode] = 1;
        newScc.add(currentNode);
        List<Integer> neighbors = adjRevList.get(currentNode);
		log.debug("btrack2(adjRevList={},visited={},currentNode={},newScc={}): neighbors → {}", adjRevList, visited, currentNode, newScc, neighbors);
        // Check for null before iterating
        if (neighbors != null) {
            for (int neighbor : neighbors) {
                if (visited[neighbor] == -1) {
                    btrack2(adjRevList, visited, neighbor, newScc);
                }
            }
        }
		log.debug("<<< Exiting btrack2(adjRevList={},visited={},currentNode={},newScc={})", adjRevList, visited, currentNode, newScc);
    }

    public int getOutput(HashMap<Integer, List<Integer>> adjList, int n) {
		log.debug(">>> Entering getOutput(adjList={},n={})", adjList, n);
        int[] visited = new int[n];
        Arrays.fill(visited, -1);
        Stack<Integer> dfsCallsNodes = new Stack<>();
		log.debug("getOutput(adjList={},n={}): dfsCallsNodes → {}", adjList, n, dfsCallsNodes);

        for (int i = 0; i < n; i++) {
            if (visited[i] == -1) {
                btrack(adjList, visited, dfsCallsNodes, i);
            }
        }

        HashMap<Integer, List<Integer>> adjRevList = new HashMap<>();
        for (int i = 0; i < n; i++) {
            adjRevList.put(i, new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            List<Integer> neighbors = adjList.get(i);
			log.debug("getOutput(adjList={},n={}): neighbors → {}", adjList, n, neighbors);
            // Check for null before iterating
            if (neighbors != null) {
                for (int neighbor : neighbors) {
                    adjRevList.get(neighbor).add(i);
                }
            }
        }

        Arrays.fill(visited, -1);
        int stronglyConnectedComponents = 0;

        while (!dfsCallsNodes.isEmpty()) {
            int node = dfsCallsNodes.pop();
			log.debug("getOutput(adjList={},n={}): node → {}", adjList, n, node);
            if (visited[node] == -1) {
                List<Integer> newScc = new ArrayList<>();
				log.debug("getOutput(adjList={},n={}): newScc → {}", adjList, n, newScc);
                btrack2(adjRevList, visited, node, newScc);
                stronglyConnectedComponents++;
            }
        }

		log.debug("<<< Exiting getOutput(adjList={},n={})", adjList, n);
        return stronglyConnectedComponents;
    }
}
