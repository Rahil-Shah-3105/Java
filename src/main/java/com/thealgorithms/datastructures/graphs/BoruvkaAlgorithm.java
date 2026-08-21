package com.thealgorithms.datastructures.graphs;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Boruvka's algorithm to find Minimum Spanning Tree
 * (https://en.wikipedia.org/wiki/Bor%C5%AFvka%27s_algorithm)
 *
 * @author itakurah (https://github.com/itakurah)
 */

final class BoruvkaAlgorithm {
	private static final Logger log = LoggerFactory.getLogger(BoruvkaAlgorithm.class);
    private BoruvkaAlgorithm() {
	log.debug(">>> Entering BoruvkaAlgorithm()");
    }

    /**
     * Represents an edge in the graph
     */
    static class Edge {
        final int src;
        final int dest;
        final int weight;

        Edge(final int src, final int dest, final int weight) {
			log.debug(">>> Entering Edge(src={},dest={},weight={})", src, dest, weight);
			log.debug("Edge(src={},dest={},weight={}): dest → {}", src, dest, weight, dest);
            this.src = src;
            this.dest = dest;
			log.debug("Edge(src={},dest={},weight={}): this.src → {}", src, dest, weight, this.src);
            this.weight = weight;
			log.debug("<<< Exiting Edge(src={},dest={},weight={})", src, dest, weight);
        }
    }

    /**
     * Represents the graph
     */
    static class Graph {
        final int vertex;
        final List<Edge> edges;

        /**
         * Constructor for the graph
         *
         * @param vertex number of vertices
         * @param edges  list of edges
         */
        Graph(final int vertex, final List<Edge> edges) {
			log.debug(">>> Entering Graph(vertex={},edges={})", vertex, edges);
            if (vertex < 0) {
				log.warn("Throwing IllegalArgumentException from Graph(vertex={},edges={})", vertex, edges);
                throw new IllegalArgumentException("Number of vertices must be positive");
            }
            if (edges == null || edges.isEmpty()) {
                throw new IllegalArgumentException("Edges list must not be null or empty");
            }
            for (final var edge : edges) {
                checkEdgeVertices(edge.src, vertex);
                checkEdgeVertices(edge.dest, vertex);
            }

            this.vertex = vertex;
            this.edges = edges;
			log.debug("<<< Exiting Graph(vertex={},edges={})", vertex, edges);
        }
    }

    /**
     * Represents a subset for Union-Find operations
     */
    private static class Component {
        int parent;
        int rank;

        Component(final int parent, final int rank) {
			log.debug(">>> Entering Component(parent={},rank={})", parent, rank);
            this.parent = parent;
			log.debug("Component(parent={},rank={}): this.parent → {}", parent, rank, this.parent);
            this.rank = rank;
			log.debug("<<< Exiting Component(parent={},rank={})", parent, rank);
        }
    }

    /**
     * Represents the state of Union-Find components and the result list
     */
    private static class BoruvkaState {
        List<Edge> result;
        Component[] components;
        final Graph graph;

        BoruvkaState(final Graph graph) {
			log.debug(">>> Entering BoruvkaState(graph={})", graph);
			log.debug("BoruvkaState(graph={}): graph → {}", graph, graph);
            this.result = new ArrayList<>();
            this.components = initializeComponents(graph);
            this.graph = graph;
			log.debug("<<< Exiting BoruvkaState(graph={})", graph);
        }

        /**
         * Adds the cheapest edges to the result list and performs Union operation on the subsets.
         *
         * @param cheapest Array containing the cheapest edge for each subset.
         */
        void merge(final Edge[] cheapest) {
			log.debug(">>> Entering merge(cheapest={})", cheapest);
            for (int i = 0; i < graph.vertex; ++i) {
                if (cheapest[i] != null) {
                    final var component1 = find(components, cheapest[i].src);
					log.debug("merge(cheapest={}): component1 → {}", cheapest, component1);
                    final var component2 = find(components, cheapest[i].dest);
					log.debug("merge(cheapest={}): component2 → {}", cheapest, component2);

                    if (component1 != component2) {
                        result.add(cheapest[i]);
                        union(components, component1, component2);
                    }
                }
            }
			log.debug("<<< Exiting merge(cheapest={})", cheapest);
        }

        /**
         * Checks if there are more edges to add to the result list
         *
         * @return true if there are more edges to add, false otherwise
         */
        boolean hasMoreEdgesToAdd() {
			log.debug(">>> Entering hasMoreEdgesToAdd()");
			log.debug("<<< Exiting hasMoreEdgesToAdd()");
            return result.size() < graph.vertex - 1;
        }

        /**
         * Computes the cheapest edges for each subset in the Union-Find structure.
         *
         * @return an array containing the cheapest edge for each subset.
         */
        private Edge[] computeCheapestEdges() {
			log.debug(">>> Entering computeCheapestEdges()");
            Edge[] cheapest = new Edge[graph.vertex];
            for (final var edge : graph.edges) {
                final var set1 = find(components, edge.src);
				log.debug("computeCheapestEdges(): set1 → {}", set1);
                final var set2 = find(components, edge.dest);
				log.debug("computeCheapestEdges(): set2 → {}", set2);

                if (set1 != set2) {
                    if (cheapest[set1] == null || edge.weight < cheapest[set1].weight) {
                        cheapest[set1] = edge;
                    }
                    if (cheapest[set2] == null || edge.weight < cheapest[set2].weight) {
                        cheapest[set2] = edge;
                    }
                }
            }
			log.debug("<<< Exiting computeCheapestEdges()");
            return cheapest;
        }

        /**
         * Initializes subsets for Union-Find
         *
         * @param graph the graph
         * @return the initialized subsets
         */
        private static Component[] initializeComponents(final Graph graph) {
			log.debug(">>> Entering initializeComponents(graph={})", graph);
            Component[] components = new Component[graph.vertex];
            for (int v = 0; v < graph.vertex; ++v) {
                components[v] = new Component(v, 0);
            }
			log.debug("<<< Exiting initializeComponents(graph={})", graph);
            return components;
        }
    }

    /**
     * Finds the parent of the subset using path compression
     *
     * @param components array of subsets
     * @param i          index of the subset
     * @return the parent of the subset
     */
    static int find(final Component[] components, final int i) {
		log.debug(">>> Entering find(components={},i={})", components, i);
        if (components[i].parent != i) {
            components[i].parent = find(components, components[i].parent);
        }
		log.debug("<<< Exiting find(components={},i={})", components, i);
        return components[i].parent;
    }

    /**
     * Performs the Union operation for Union-Find
     *
     * @param components array of subsets
     * @param x          index of the first subset
     * @param y          index of the second subset
     */
    static void union(Component[] components, final int x, final int y) {
		log.debug(">>> Entering union(components={},x={},y={})", components, x, y);
        final int xroot = find(components, x);
        final int yroot = find(components, y);
		log.debug("union(components={},x={},y={}): yroot → {}", components, x, y, yroot);
		log.debug("union(components={},x={},y={}): xroot → {}", components, x, y, xroot);

        if (components[xroot].rank < components[yroot].rank) {
            components[xroot].parent = yroot;
        } else if (components[xroot].rank > components[yroot].rank) {
            components[yroot].parent = xroot;
        } else {
            components[yroot].parent = xroot;
            components[xroot].rank++;
        }
		log.debug("<<< Exiting union(components={},x={},y={})", components, x, y);
    }

    /**
     * Boruvka's algorithm to find the Minimum Spanning Tree
     *
     * @param graph the graph
     * @return list of edges in the Minimum Spanning Tree
     */
    static List<Edge> boruvkaMST(final Graph graph) {
		log.debug(">>> Entering boruvkaMST(graph={})", graph);
        var boruvkaState = new BoruvkaState(graph);

		log.debug("boruvkaMST(graph={}): boruvkaState → {}", graph, boruvkaState);
        while (boruvkaState.hasMoreEdgesToAdd()) {
            final var cheapest = boruvkaState.computeCheapestEdges();
			log.debug("boruvkaMST(graph={}): cheapest → {}", graph, cheapest);
            boruvkaState.merge(cheapest);
        }
		log.debug("<<< Exiting boruvkaMST(graph={})", graph);
        return boruvkaState.result;
    }

    /**
     * Checks if the edge vertices are in a valid range
     *
     * @param vertex     the vertex to check
     * @param upperBound the upper bound for the vertex range
     */
    private static void checkEdgeVertices(final int vertex, final int upperBound) {
		log.debug(">>> Entering checkEdgeVertices(vertex={},upperBound={})", vertex, upperBound);
        if (vertex < 0 || vertex >= upperBound) {
			log.warn("Throwing IllegalArgumentException from checkEdgeVertices(vertex={},upperBound={})", vertex, upperBound);
		log.debug("<<< Exiting checkEdgeVertices(vertex={},upperBound={})", vertex, upperBound);
            throw new IllegalArgumentException("Edge vertex out of range");
        }
    }
}
