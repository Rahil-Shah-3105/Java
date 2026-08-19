package com.thealgorithms.datastructures.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A class representing the adjacency list of a directed graph. The adjacency list
 * maintains a mapping of vertices to their adjacent vertices.
 *
 * @param <E> the type of vertices, extending Comparable to ensure that vertices
 * can be compared
 */
class AdjacencyList<E extends Comparable<E>> {
private static final Logger log = LoggerFactory.getLogger(KahnsAlgorithm.class);

    Map<E, ArrayList<E>> adj;

    /**
     * Constructor to initialize the adjacency list.
     */
    AdjacencyList() {
		log.debug(">>> Entering AdjacencyList()");
        adj = new LinkedHashMap<>();
		log.debug("<<< Exiting AdjacencyList()");
    }

    /**
     * Adds a directed edge from one vertex to another in the adjacency list.
     * If the vertex does not exist, it will be added to the list.
     *
     * @param from the starting vertex of the directed edge
     * @param to   the destination vertex of the directed edge
     */
    void addEdge(E from, E to) {
		log.debug(">>> Entering addEdge(from={},to={})", from, to);
        if (!adj.containsKey(from)) {
            adj.put(from, new ArrayList<>());
        }
        adj.get(from).add(to);
        if (!adj.containsKey(to)) {
            adj.put(to, new ArrayList<>());
        }
		log.debug("<<< Exiting addEdge(from={},to={})", from, to);
    }

    /**
     * Retrieves the list of adjacent vertices for a given vertex.
     *
     * @param v the vertex whose adjacent vertices are to be fetched
     * @return an ArrayList of adjacent vertices for vertex v
     */
    ArrayList<E> getAdjacents(E v) {
		log.debug(">>> Entering getAdjacents(v={})", v);
		log.debug("<<< Exiting getAdjacents(v={})", v);
        return adj.get(v);
    }

    /**
     * Retrieves the set of all vertices present in the graph.
     *
     * @return a set containing all vertices in the graph
     */
    Set<E> getVertices() {
		log.debug(">>> Entering getVertices()");
		log.debug("<<< Exiting getVertices()");
        return adj.keySet();
    }
}

/**
 * A class that performs topological sorting on a directed graph using Kahn's algorithm.
 *
 * @param <E> the type of vertices, extending Comparable to ensure that vertices
 * can be compared
 */
class TopologicalSort<E extends Comparable<E>> {

    AdjacencyList<E> graph;
    Map<E, Integer> inDegree;

    /**
     * Constructor to initialize the topological sorting class with a given graph.
     *
     * @param graph the directed graph represented as an adjacency list
     */
    TopologicalSort(AdjacencyList<E> graph) {
		log.debug(">>> Entering TopologicalSort(graph={})", graph);
        this.graph = graph;
		log.debug("<<< Exiting TopologicalSort(graph={})", graph);
    }

    /**
     * Calculates the in-degree of all vertices in the graph. The in-degree is
     * the number of edges directed into a vertex.
     */
    void calculateInDegree() {
		log.debug(">>> Entering calculateInDegree()");
        inDegree = new HashMap<>();
        for (E vertex : graph.getVertices()) {
			log.debug("calculateInDegree(): inDegree → {}", inDegree);
            inDegree.putIfAbsent(vertex, 0);
            for (E adjacent : graph.getAdjacents(vertex)) {
                inDegree.put(adjacent, inDegree.getOrDefault(adjacent, 0) + 1);
            }
        }
		log.debug("<<< Exiting calculateInDegree()");
    }

    /**
     * Returns an ArrayList containing the vertices of the graph arranged in
     * topological order. Topological sorting ensures that for any directed edge
     * (u, v), vertex u appears before vertex v in the ordering.
     *
     * @return an ArrayList of vertices in topological order
     * @throws IllegalStateException if the graph contains a cycle
     */
    ArrayList<E> topSortOrder() {
		log.debug(">>> Entering topSortOrder()");
        calculateInDegree();
        Queue<E> q = new LinkedList<>();
		log.debug("topSortOrder(): q → {}", q);

        for (var entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                q.add(entry.getKey());
            }
        }

        ArrayList<E> answer = new ArrayList<>();
		log.debug("topSortOrder(): answer → {}", answer);
        int processedVertices = 0;

        while (!q.isEmpty()) {
            E current = q.poll();
			log.debug("topSortOrder(): current → {}", current);
            answer.add(current);
            processedVertices++;

            for (E adjacent : graph.getAdjacents(current)) {
                inDegree.put(adjacent, inDegree.get(adjacent) - 1);
                if (inDegree.get(adjacent) == 0) {
                    q.add(adjacent);
                }
            }
        }

        if (processedVertices != graph.getVertices().size()) {
			log.warn("Throwing IllegalStateException from topSortOrder()");
		log.debug("<<< Exiting topSortOrder()");
            throw new IllegalStateException("Graph contains a cycle, topological sort not possible");
        }

        return answer;
    }
}

/**
 * A driver class that sorts a given graph in topological order using Kahn's algorithm.
 */
public final class KahnsAlgorithm {
    private KahnsAlgorithm() {
	log.debug(">>> Entering KahnsAlgorithm()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        // Graph definition and initialization
        AdjacencyList<String> graph = new AdjacencyList<>();
		log.debug("main(args={}): graph → {}", args, graph);
        graph.addEdge("a", "b");
        graph.addEdge("c", "a");
        graph.addEdge("a", "d");
        graph.addEdge("b", "d");
        graph.addEdge("c", "u");
        graph.addEdge("u", "b");

        TopologicalSort<String> topSort = new TopologicalSort<>(graph);
		log.debug("main(args={}): topSort → {}", args, topSort);

        // Printing the topological order
        for (String s : topSort.topSortOrder()) {
            System.out.print(s + " ");
        }
		log.debug("<<< Exiting main(args={})", args);
    }
}
