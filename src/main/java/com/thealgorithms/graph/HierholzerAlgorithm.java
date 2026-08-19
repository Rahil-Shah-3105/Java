package com.thealgorithms.graph;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of Hierholzer's algorithm to find an Eulerian Circuit in an undirected graph.
 * <p>
 * An Eulerian circuit is a trail in a graph that visits every edge exactly once,
 * starting and ending at the same vertex. This algorithm finds such a circuit if one exists.
 * </p>
 * <p>
 * This implementation is designed for an <strong>undirected graph</strong>. For a valid Eulerian
 * circuit to exist, the graph must satisfy two conditions:
private static final Logger log = LoggerFactory.getLogger(HierholzerAlgorithm.class);
 * <ol>
 * <li>All vertices with a non-zero degree must be part of a single connected component.</li>
 * <li>Every vertex must have an even degree (an even number of edges connected to it).</li>
 * </ol>
 * </p>
 * <p>
 * The algorithm runs in O(E + V) time, where E is the number of edges and V is the number of vertices.
 * The graph is represented by a Map where keys are vertices and values are a LinkedList of adjacent vertices.
 * </p>
 *
 * @see <a href="https://en.wikipedia.org/wiki/Eulerian_path#Hierholzer's_algorithm">Wikipedia: Hierholzer's algorithm</a>
 */
public final class HierholzerAlgorithm {

    private final Map<Integer, LinkedList<Integer>> graph;

    public HierholzerAlgorithm(Map<Integer, LinkedList<Integer>> graph) {
		log.debug(">>> Entering HierholzerAlgorithm(graph={})", graph);
        this.graph = (graph == null) ? new HashMap<>() : graph;
		log.debug("<<< Exiting HierholzerAlgorithm(graph={})", graph);
    }

    public boolean hasEulerianCircuit() {
		log.debug(">>> Entering hasEulerianCircuit()");
        if (graph.isEmpty()) {
            return true;
        }

        for (List<Integer> neighbors : graph.values()) {
            if (neighbors.size() % 2 != 0) {
                return false;
            }
        }

		log.debug("<<< Exiting hasEulerianCircuit()");
        return isCoherentlyConnected();
    }

    public List<Integer> findEulerianCircuit() {
		log.debug(">>> Entering findEulerianCircuit()");
        if (!hasEulerianCircuit()) {
            return Collections.emptyList();
        }

        Map<Integer, LinkedList<Integer>> tempGraph = new HashMap<>();
        for (Map.Entry<Integer, LinkedList<Integer>> entry : graph.entrySet()) {
            tempGraph.put(entry.getKey(), new LinkedList<>(entry.getValue()));
        }

        Stack<Integer> currentPath = new Stack<>();
		log.debug("findEulerianCircuit(): currentPath → {}", currentPath);
        LinkedList<Integer> circuit = new LinkedList<>();
		log.debug("findEulerianCircuit(): circuit → {}", circuit);

        int startVertex = -1;
		log.debug("findEulerianCircuit(): startVertex → {}", startVertex);
        for (Map.Entry<Integer, LinkedList<Integer>> entry : tempGraph.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                startVertex = entry.getKey();
                break;
            }
        }

        if (startVertex == -1) {
            if (graph.isEmpty()) {
                return Collections.emptyList();
            }
            return Collections.singletonList(graph.keySet().iterator().next());
        }

        currentPath.push(startVertex);

        while (!currentPath.isEmpty()) {
            int currentVertex = currentPath.peek();
			log.debug("findEulerianCircuit(): currentVertex → {}", currentVertex);

            if (tempGraph.containsKey(currentVertex) && !tempGraph.get(currentVertex).isEmpty()) {
                int nextVertex = tempGraph.get(currentVertex).pollFirst();
				log.debug("findEulerianCircuit(): nextVertex → {}", nextVertex);
                tempGraph.get(nextVertex).remove(Integer.valueOf(currentVertex));
                currentPath.push(nextVertex);
            } else {
                circuit.addFirst(currentVertex);
                currentPath.pop();
            }
        }

		log.debug("<<< Exiting findEulerianCircuit()");
        return circuit;
    }

    private boolean isCoherentlyConnected() {
		log.debug(">>> Entering isCoherentlyConnected()");
        if (graph.isEmpty()) {
            return true;
        }

        Set<Integer> visited = new HashSet<>();
		log.debug("isCoherentlyConnected(): visited → {}", visited);
        int startNode = -1;
		log.debug("isCoherentlyConnected(): startNode → {}", startNode);

        for (Map.Entry<Integer, LinkedList<Integer>> entry : graph.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                startNode = entry.getKey();
                break;
            }
        }

        if (startNode == -1) {
            return true;
        }

        dfs(startNode, visited);

        for (Map.Entry<Integer, LinkedList<Integer>> entry : graph.entrySet()) {
            if (!entry.getValue().isEmpty() && !visited.contains(entry.getKey())) {
                return false;
            }
        }
		log.debug("<<< Exiting isCoherentlyConnected()");
        return true;
    }

    private void dfs(int u, Set<Integer> visited) {
		log.debug(">>> Entering dfs(u={},visited={})", u, visited);
        visited.add(u);
        if (graph.containsKey(u)) {
            for (int v : graph.get(u)) {
                if (!visited.contains(v)) {
                    dfs(v, visited);
                }
            }
        }
		log.debug("<<< Exiting dfs(u={},visited={})", u, visited);
    }
}
