package com.thealgorithms.datastructures.graphs;

import java.util.Arrays;
import java.util.PriorityQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Dijkstra's algorithm for finding the shortest path from a single source vertex to all other vertices in a graph.
 */
public class DijkstraAlgorithm {
private static final Logger log = LoggerFactory.getLogger(DijkstraAlgorithm.class);

    private final int vertexCount;

    /**
     * Constructs a Dijkstra object with the given number of vertices.
     *
     * @param vertexCount The number of vertices in the graph.
     */
    public DijkstraAlgorithm(int vertexCount) {
		log.debug(">>> Entering DijkstraAlgorithm(vertexCount={})", vertexCount);
        this.vertexCount = vertexCount;
		log.debug("<<< Exiting DijkstraAlgorithm(vertexCount={})", vertexCount);
    }

    private static class Node implements Comparable<Node> {
        int id;
        int distance;

        Node(int id, int distance) {
			log.debug(">>> Entering Node(id={},distance={})", id, distance);
            this.id = id;
			log.debug("Node(id={},distance={}): this.id → {}", id, distance, this.id);
            this.distance = distance;
			log.debug("<<< Exiting Node(id={},distance={})", id, distance);
        }

        @Override
        public int compareTo(Node other) {
			log.debug(">>> Entering compareTo(other={})", other);
			log.debug("<<< Exiting compareTo(other={})", other);
            return Integer.compare(this.distance, other.distance);
        }
    }

    /**
     * Executes Dijkstra's algorithm on the provided graph to find the shortest paths from the source vertex to all other vertices.
     *
     * The graph is represented as an adjacency matrix where {@code graph[i][j]} represents the weight of the edge from vertex {@code i}
     * to vertex {@code j}. A value of 0 indicates no edge exists between the vertices.
     *
     * @param graph The graph represented as an adjacency matrix.
     * @param source The source vertex.
     * @return An array where the value at each index {@code i} represents the shortest distance from the source vertex to vertex {@code i}.
     * @throws IllegalArgumentException if the source vertex is out of range.
     */
    public int[] run(int[][] graph, int source) {
		log.debug(">>> Entering run(graph={},source={})", graph, source);
        if (source < 0 || source >= vertexCount) {
			log.warn("Throwing IllegalArgumentException from run(graph={},source={})", graph, source);
            throw new IllegalArgumentException("Incorrect source");
        }

        int[] distances = new int[vertexCount];
        boolean[] processed = new boolean[vertexCount];
        PriorityQueue<Node> unprocessed = new PriorityQueue<>();
		log.debug("run(graph={},source={}): unprocessed → {}", graph, source, unprocessed);

        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[source] = 0;
        unprocessed.add(new Node(source, 0));

        while (!unprocessed.isEmpty()) {
            Node current = unprocessed.poll();
			log.debug("run(graph={},source={}): current → {}", graph, source, current);
            int u = current.id;

            if (processed[u]) {
                continue;
            }
            processed[u] = true;

            for (int v = 0; v < vertexCount; v++) {
                if (!processed[v] && graph[u][v] != 0 && distances[u] != Integer.MAX_VALUE && distances[u] + graph[u][v] < distances[v]) {
                    distances[v] = distances[u] + graph[u][v];
                    unprocessed.add(new Node(v, distances[v]));
                }
            }
        }

        printDistances(distances);
		log.debug("<<< Exiting run(graph={},source={})", graph, source);
        return distances;
    }

    /**
     * Prints the shortest distances from the source vertex to all other vertices.
     *
     * @param distances The array of shortest distances.
     */
    private void printDistances(int[] distances) {
		log.debug(">>> Entering printDistances(distances={})", distances);
        System.out.println("Vertex \t Distance");
        for (int i = 0; i < vertexCount; i++) {
            System.out.println(i + " \t " + distances[i]);
        }
		log.debug("<<< Exiting printDistances(distances={})", distances);
    }
}
