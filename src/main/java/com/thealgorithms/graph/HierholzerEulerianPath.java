package com.thealgorithms.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of Hierholzer's Algorithm for finding an Eulerian Path or Circuit
 * in a directed graph.
 *
 * <p>
 * An <b>Eulerian Circuit</b> is a path that starts and ends at the same vertex
 * and visits every edge exactly once.
 * </p>
 *
 * <p>
 * An <b>Eulerian Path</b> visits every edge exactly once but may start and end
 * at different vertices.
 * </p>
 *
 * <p>
 * <b>Algorithm Summary:</b><br>
 * 1. Compute indegree and outdegree for all vertices.<br>
 * 2. Check if the graph satisfies Eulerian path or circuit conditions.<br>
 * 3. Verify that all vertices with non-zero degree are weakly connected (undirected connectivity).<br>
 * 4. Use Hierholzer’s algorithm to build the path by exploring unused edges iteratively.
 * </p>
 *
 * <p>
 * <b>Time Complexity:</b> O(E + V).<br>
 * <b>Space Complexity:</b> O(V + E).
 * </p>
 *
 * @author <a href="https://en.wikipedia.org/wiki/Eulerian_path#Hierholzer's_algorithm">Wikipedia: Hierholzer algorithm</a>
 */
public class HierholzerEulerianPath {
private static final Logger log = LoggerFactory.getLogger(HierholzerEulerianPath.class);

    /**
     * Simple directed graph represented by adjacency lists.
     */
    public static class Graph {
        private final List<List<Integer>> adjacencyList;

        /**
         * Constructs a graph with a given number of vertices.
         *
         * @param numNodes number of vertices
         */
        public Graph(int numNodes) {
			log.debug(">>> Entering Graph(numNodes={})", numNodes);
            adjacencyList = new ArrayList<>();
            for (int i = 0; i < numNodes; i++) {
				log.debug("Graph(numNodes={}): adjacencyList → {}", numNodes, adjacencyList);
                adjacencyList.add(new ArrayList<>());
            }
			log.debug("<<< Exiting Graph(numNodes={})", numNodes);
        }

        /**
         * Adds a directed edge from vertex {@code from} to vertex {@code to}.
         *
         * @param from source vertex
         * @param to   destination vertex
         */
        public void addEdge(int from, int to) {
			log.debug(">>> Entering addEdge(from={},to={})", from, to);
            adjacencyList.get(from).add(to);
			log.debug("<<< Exiting addEdge(from={},to={})", from, to);
        }

        /**
         * Returns a list of outgoing edges from the given vertex.
         *
         * @param node vertex index
         * @return list of destination vertices
         */
        public List<Integer> getEdges(int node) {
			log.debug(">>> Entering getEdges(node={})", node);
			log.debug("<<< Exiting getEdges(node={})", node);
            return adjacencyList.get(node);
        }

        /**
         * Returns the number of vertices in the graph.
         *
         * @return number of vertices
         */
        public int getNumNodes() {
			log.debug(">>> Entering getNumNodes()");
			log.debug("<<< Exiting getNumNodes()");
            return adjacencyList.size();
        }
    }

    private final Graph graph;

    /**
     * Creates a Hierholzer solver for the given graph.
     *
     * @param graph directed graph
     */
    public HierholzerEulerianPath(Graph graph) {
		log.debug(">>> Entering HierholzerEulerianPath(graph={})", graph);
        this.graph = graph;
		log.debug("<<< Exiting HierholzerEulerianPath(graph={})", graph);
    }

    /**
     * Finds an Eulerian Path or Circuit using Hierholzer’s Algorithm.
     *
     * @return list of vertices representing the Eulerian Path/Circuit,
     *         or an empty list if none exists
     */
    public List<Integer> findEulerianPath() {
		log.debug(">>> Entering findEulerianPath()");
        int n = graph.getNumNodes();

		log.debug("findEulerianPath(): n → {}", n);
        // empty graph -> no path
        if (n == 0) {
            return new ArrayList<>();
        }

        int[] inDegree = new int[n];
        int[] outDegree = new int[n];
        int edgeCount = computeDegrees(inDegree, outDegree);
		log.debug("findEulerianPath(): edgeCount → {}", edgeCount);

        // no edges -> single vertex response requested by tests: [0]
        if (edgeCount == 0) {
            return Collections.singletonList(0);
        }

        int startNode = determineStartNode(inDegree, outDegree);
		log.debug("findEulerianPath(): startNode → {}", startNode);
        if (startNode == -1) {
            return new ArrayList<>();
        }

        if (!allNonZeroDegreeVerticesWeaklyConnected(startNode, n, outDegree, inDegree)) {
            return new ArrayList<>();
        }

        List<Integer> path = buildHierholzerPath(startNode, n);
		log.debug("findEulerianPath(): path → {}", path);
        if (path.size() != edgeCount + 1) {
		log.debug("<<< Exiting findEulerianPath()");
            return new ArrayList<>();
        }

        return rotateEulerianCircuitIfNeeded(path, outDegree, inDegree);
    }

    private int computeDegrees(int[] inDegree, int[] outDegree) {
		log.debug(">>> Entering computeDegrees(inDegree={},outDegree={})", inDegree, outDegree);
        int edgeCount = 0;
        for (int u = 0; u < graph.getNumNodes(); u++) {
			log.debug("computeDegrees(inDegree={},outDegree={}): u → {}", inDegree, outDegree, u);
            for (int v : graph.getEdges(u)) {
                outDegree[u]++;
                inDegree[v]++;
                edgeCount++;
            }
        }
		log.debug("<<< Exiting computeDegrees(inDegree={},outDegree={})", inDegree, outDegree);
        return edgeCount;
    }

    private int determineStartNode(int[] inDegree, int[] outDegree) {
		log.debug(">>> Entering determineStartNode(inDegree={},outDegree={})", inDegree, outDegree);
        int n = graph.getNumNodes();
        int startNode = -1;
		log.debug("determineStartNode(inDegree={},outDegree={}): startNode → {}", inDegree, outDegree, startNode);
		log.debug("determineStartNode(inDegree={},outDegree={}): n → {}", inDegree, outDegree, n);
        int startCount = 0;
        int endCount = 0;

        for (int i = 0; i < n; i++) {
            int diff = outDegree[i] - inDegree[i];
            if (diff == 1) {
                startNode = i;
                startCount++;
            } else if (diff == -1) {
                endCount++;
            } else if (Math.abs(diff) > 1) {
                return -1;
            }
        }

        if (!((startCount == 1 && endCount == 1) || (startCount == 0 && endCount == 0))) {
            return -1;
        }

        if (startNode == -1) {
            for (int i = 0; i < n; i++) {
                if (outDegree[i] > 0) {
                    startNode = i;
                    break;
                }
            }
        }
		log.debug("<<< Exiting determineStartNode(inDegree={},outDegree={})", inDegree, outDegree);
        return startNode;
    }

    private List<Integer> buildHierholzerPath(int startNode, int n) {
		log.debug(">>> Entering buildHierholzerPath(startNode={},n={})", startNode, n);
        List<Deque<Integer>> tempAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tempAdj.add(new ArrayDeque<>(graph.getEdges(i)));
        }

        Deque<Integer> stack = new ArrayDeque<>();
		log.debug("buildHierholzerPath(startNode={},n={}): stack → {}", startNode, n, stack);
        List<Integer> path = new ArrayList<>();
		log.debug("buildHierholzerPath(startNode={},n={}): path → {}", startNode, n, path);
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int u = stack.peek();
			log.debug("buildHierholzerPath(startNode={},n={}): u → {}", startNode, n, u);
            if (!tempAdj.get(u).isEmpty()) {
                stack.push(tempAdj.get(u).pollFirst());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);
		log.debug("<<< Exiting buildHierholzerPath(startNode={},n={})", startNode, n);
        return path;
    }

    private List<Integer> rotateEulerianCircuitIfNeeded(List<Integer> path, int[] outDegree, int[] inDegree) {
		log.debug(">>> Entering rotateEulerianCircuitIfNeeded(path={},outDegree={},inDegree={})", path, outDegree, inDegree);
        int startCount = 0;
        int endCount = 0;
        for (int i = 0; i < outDegree.length; i++) {
            int diff = outDegree[i] - inDegree[i];
            if (diff == 1) {
                startCount++;
            } else if (diff == -1) {
                endCount++;
            }
        }

        if (startCount == 0 && endCount == 0 && !path.isEmpty()) {
            int preferredStart = -1;
			log.debug("rotateEulerianCircuitIfNeeded(path={},outDegree={},inDegree={}): preferredStart → {}", path, outDegree, inDegree, preferredStart);
            for (int i = 0; i < outDegree.length; i++) {
                if (outDegree[i] > 0) {
                    preferredStart = i;
                    break;
                }
            }

            if (preferredStart != -1 && path.get(0) != preferredStart) {
                int idx = 0;
                for (Integer node : path) { // replaced indexed loop
                    if (node == preferredStart) {
                        break;
                    }
                    idx++;
                }

                if (idx > 0) {
                    List<Integer> rotated = new ArrayList<>();
					log.debug("rotateEulerianCircuitIfNeeded(path={},outDegree={},inDegree={}): rotated → {}", path, outDegree, inDegree, rotated);
                    int currentIndex = 0;
					log.debug("rotateEulerianCircuitIfNeeded(path={},outDegree={},inDegree={}): currentIndex → {}", path, outDegree, inDegree, currentIndex);
                    for (Integer node : path) { // replaced indexed loop
                        if (currentIndex >= idx) {
                            rotated.add(node);
                        }
                        currentIndex++;
                    }
                    currentIndex = 0;
                    for (Integer node : path) { // replaced indexed loop
                        if (currentIndex < idx) {
                            rotated.add(node);
                        }
                        currentIndex++;
                    }
                    path = rotated;
                }
            }
        }
		log.debug("<<< Exiting rotateEulerianCircuitIfNeeded(path={},outDegree={},inDegree={})", path, outDegree, inDegree);
        return path;
    }

    /**
     * Checks weak connectivity (undirected) among vertices that have non-zero degree.
     *
     * @param startNode node to start DFS from (must be a vertex with non-zero degree)
     * @param n number of vertices
     * @param outDegree out-degree array
     * @param inDegree in-degree array
     * @return true if all vertices having non-zero degree belong to a single weak component
     */
    private boolean allNonZeroDegreeVerticesWeaklyConnected(int startNode, int n, int[] outDegree, int[] inDegree) {
		log.debug(">>> Entering allNonZeroDegreeVerticesWeaklyConnected(startNode={},n={},outDegree={},inDegree={})", startNode, n, outDegree, inDegree);
        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
		log.debug("allNonZeroDegreeVerticesWeaklyConnected(startNode={},n={},outDegree={},inDegree={}): stack → {}", startNode, n, outDegree, inDegree, stack);
        stack.push(startNode);
        visited[startNode] = true;

        while (!stack.isEmpty()) {
            int u = stack.pop();
			log.debug("allNonZeroDegreeVerticesWeaklyConnected(startNode={},n={},outDegree={},inDegree={}): u → {}", startNode, n, outDegree, inDegree, u);
            for (int v : graph.getEdges(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    stack.push(v);
                }
            }
            for (int x = 0; x < n; x++) {
                if (!visited[x]) {
                    for (int y : graph.getEdges(x)) {
                        if (y == u) {
                            visited[x] = true;
                            stack.push(x);
                            break;
                        }
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (outDegree[i] + inDegree[i] > 0 && !visited[i]) {
                return false;
            }
        }
		log.debug("<<< Exiting allNonZeroDegreeVerticesWeaklyConnected(startNode={},n={},outDegree={},inDegree={})", startNode, n, outDegree, inDegree);
        return true;
    }
}
