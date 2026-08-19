package com.thealgorithms.datastructures.graphs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * AStar class implements the A* pathfinding algorithm to find the shortest path in a graph.
 * The graph is represented using an adjacency list, and the algorithm uses a heuristic to estimate
 * the cost to reach the destination node.
 * Time Complexity = O(E), where E is equal to the number of edges
 */
public final class AStar {
	private static final Logger log = LoggerFactory.getLogger(AStar.class);
    private AStar() {
	log.debug(">>> Entering AStar()");
    }

    /**
     * Represents a graph using an adjacency list.
     */
    static class Graph {
        private ArrayList<ArrayList<Edge>> graph;

        Graph(int size) {
			log.debug(">>> Entering Graph(size={})", size);
            this.graph = new ArrayList<>();
            for (int i = 0; i < size; i++) {
				log.debug("Graph(size={}): graph → {}", size, graph);
                this.graph.add(new ArrayList<>());
            }
			log.debug("<<< Exiting Graph(size={})", size);
        }

        private ArrayList<Edge> getNeighbours(int from) {
			log.debug(">>> Entering getNeighbours(from={})", from);
			log.debug("<<< Exiting getNeighbours(from={})", from);
            return this.graph.get(from);
        }

        // Add a bidirectional edge to the graph
        private void addEdge(Edge edge) {
			log.debug(">>> Entering addEdge(edge={})", edge);
            this.graph.get(edge.getFrom()).add(new Edge(edge.getFrom(), edge.getTo(), edge.getWeight()));
            this.graph.get(edge.getTo()).add(new Edge(edge.getTo(), edge.getFrom(), edge.getWeight()));
			log.debug("<<< Exiting addEdge(edge={})", edge);
        }
    }

    /**
     * Represents an edge in the graph with a start node, end node, and weight.
     */
    private static class Edge {
        private int from;
        private int to;
        private int weight;

        Edge(int from, int to, int weight) {
			log.debug(">>> Entering Edge(from={},to={},weight={})", from, to, weight);
			log.debug("Edge(from={},to={},weight={}): to → {}", from, to, weight, to);
            this.from = from;
            this.to = to;
			log.debug("Edge(from={},to={},weight={}): this.from → {}", from, to, weight, this.from);
            this.weight = weight;
			log.debug("<<< Exiting Edge(from={},to={},weight={})", from, to, weight);
        }

        public int getFrom() {
			log.debug(">>> Entering getFrom()");
            return from;
        }

        public int getTo() {
			log.debug(">>> Entering getTo()");
			log.debug("<<< Exiting getTo()");
            return to;
        }

        public int getWeight() {
			log.debug(">>> Entering getWeight()");
			log.debug("<<< Exiting getWeight()");
            return weight;
        }
    }

    /**
     * Contains information about the path and its total distance.
     */
    static class PathAndDistance {
        private int distance; // total distance from the start node
        private ArrayList<Integer> path; // list of nodes in the path
        private int estimated; // heuristic estimate for reaching the destination

        PathAndDistance(int distance, ArrayList<Integer> path, int estimated) {
			log.debug(">>> Entering PathAndDistance(distance={},path={},estimated={})", distance, path, estimated);
			log.debug("PathAndDistance(distance={},path={},estimated={}): path → {}", distance, path, estimated, path);
            this.distance = distance;
            this.path = path;
			log.debug("PathAndDistance(distance={},path={},estimated={}): this.distance → {}", distance, path, estimated, this.distance);
            this.estimated = estimated;
			log.debug("<<< Exiting PathAndDistance(distance={},path={},estimated={})", distance, path, estimated);
        }

        public int getDistance() {
			log.debug(">>> Entering getDistance()");
            return distance;
        }

        public ArrayList<Integer> getPath() {
			log.debug(">>> Entering getPath()");
			log.debug("<<< Exiting getPath()");
            return path;
        }

        public int getEstimated() {
			log.debug(">>> Entering getEstimated()");
			log.debug("<<< Exiting getEstimated()");
            return estimated;
        }
    }

    // Initializes the graph with edges defined in the input data
    static void initializeGraph(Graph graph, List<Integer> data) {
		log.debug(">>> Entering initializeGraph(graph={},data={})", graph, data);
        for (int i = 0; i < data.size(); i += 4) {
            graph.addEdge(new Edge(data.get(i), data.get(i + 1), data.get(i + 2)));
        }
		log.debug("<<< Exiting initializeGraph(graph={},data={})", graph, data);
    }

    /**
     * Implements the A* pathfinding algorithm to find the shortest path from a start node to a destination node.
     *
     * @param from     the starting node
     * @param to       the destination node
     * @param graph    the graph representation of the problem
     * @param heuristic the heuristic estimates for each node
     * @return a PathAndDistance object containing the shortest path and its distance
     */
    public static PathAndDistance aStar(int from, int to, Graph graph, int[] heuristic) {
		log.debug(">>> Entering aStar(from={},to={},graph={},heuristic={})", from, to, graph, heuristic);
        // PriorityQueue to explore nodes based on their distance and estimated cost to reach the destination
        PriorityQueue<PathAndDistance> queue = new PriorityQueue<>(Comparator.comparingInt(a -> (a.getDistance() + a.getEstimated())));
		log.debug("aStar(from={},to={},graph={},heuristic={}): queue → {}", from, to, graph, heuristic, queue);

        // Start with the initial node
        queue.add(new PathAndDistance(0, new ArrayList<>(List.of(from)), heuristic[from]));

        boolean solutionFound = false;
		log.debug("aStar(from={},to={},graph={},heuristic={}): solutionFound → {}", from, to, graph, heuristic, solutionFound);
        PathAndDistance currentData = new PathAndDistance(-1, null, -1);
		log.debug("aStar(from={},to={},graph={},heuristic={}): currentData → {}", from, to, graph, heuristic, currentData);

        while (!queue.isEmpty() && !solutionFound) {
            currentData = queue.poll(); // get the best node from the queue
            int currentPosition = currentData.getPath().get(currentData.getPath().size() - 1); // current node
			log.debug("aStar(from={},to={},graph={},heuristic={}): currentPosition → {}", from, to, graph, heuristic, currentPosition);

            // Check if the destination has been reached
            if (currentPosition == to) {
                solutionFound = true;
            } else {
                for (Edge edge : graph.getNeighbours(currentPosition)) {
                    // Avoid cycles by checking if the next node is already in the path
                    if (!currentData.getPath().contains(edge.getTo())) {
                        ArrayList<Integer> updatedPath = new ArrayList<>(currentData.getPath());
						log.debug("aStar(from={},to={},graph={},heuristic={}): updatedPath → {}", from, to, graph, heuristic, updatedPath);
                        updatedPath.add(edge.getTo());

                        // Update the distance and heuristic for the new path
                        queue.add(new PathAndDistance(currentData.getDistance() + edge.getWeight(), updatedPath, heuristic[edge.getTo()]));
                    }
                }
            }
        }
		log.debug("<<< Exiting aStar(from={},to={},graph={},heuristic={})", from, to, graph, heuristic);
        return (solutionFound) ? currentData : new PathAndDistance(-1, null, -1);
    }
}
