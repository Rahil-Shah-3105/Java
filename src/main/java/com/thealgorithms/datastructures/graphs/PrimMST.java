package com.thealgorithms.datastructures.graphs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A Java program for Prim's Minimum Spanning Tree (MST) algorithm.
 * Adjacency matrix representation of the graph.
 */
public class PrimMST {
private static final Logger log = LoggerFactory.getLogger(PrimMST.class);

    // Number of vertices in the graph
    private static final int V = 5;

    // A utility function to find the vertex with the minimum key
    // value, from the set of vertices not yet included in the MST
    int minKey(int[] key, Boolean[] mstSet) {
		log.debug(">>> Entering minKey(key={},mstSet={})", key, mstSet);
        int min = Integer.MAX_VALUE;
        int minIndex = -1;
		log.debug("minKey(key={},mstSet={}): minIndex → {}", key, mstSet, minIndex);
		log.debug("minKey(key={},mstSet={}): min → {}", key, mstSet, min);

        for (int v = 0; v < V; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }

		log.debug("<<< Exiting minKey(key={},mstSet={})", key, mstSet);
        return minIndex;
    }

    // Function to construct MST for a graph using adjacency matrix representation
    public int[] primMST(int[][] graph) {
		log.debug(">>> Entering primMST(graph={})", graph);
        int[] parent = new int[V]; // Array to store constructed MST
        int[] key = new int[V]; // Key values to pick minimum weight edge
        Boolean[] mstSet = new Boolean[V]; // Vertices not yet included in MST

        // Initialize all keys as INFINITE and mstSet[] as false
        for (int i = 0; i < V; i++) {
            key[i] = Integer.MAX_VALUE;
            mstSet[i] = Boolean.FALSE;
        }

        // Always include the first vertex in MST
        key[0] = 0; // Make key 0 to pick the first vertex
        parent[0] = -1; // First node is always root of MST

        // The MST will have V vertices
        for (int count = 0; count < V - 1; count++) {
			log.debug("primMST(graph={}): count → {}", graph, count);
            // Pick the minimum key vertex not yet included in MST
            int u = minKey(key, mstSet);
			log.debug("primMST(graph={}): u → {}", graph, u);
            mstSet[u] = Boolean.TRUE;

            // Update key value and parent index of adjacent vertices of the picked vertex
            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

		log.debug("<<< Exiting primMST(graph={})", graph);
        return parent; // Return the MST parent array
    }
}
