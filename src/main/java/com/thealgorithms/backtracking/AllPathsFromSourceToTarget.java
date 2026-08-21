package com.thealgorithms.backtracking;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Finds all possible simple paths from a given source vertex to a destination vertex
 * in a directed graph using backtracking.
 *
 * <p>This algorithm performs a Depth First Search (DFS) traversal while keeping track
 * of visited vertices to avoid cycles. Whenever the destination vertex is reached,
 * the current path is stored as one valid path.</p>
 *
 * <p><b>Key Characteristics:</b></p>
 * <ul>
 *   <li>Works on directed graphs</li>
 *   <li>Does not allow revisiting vertices in the same path</li>
 *   <li>Stores all possible paths from source to destination</li>
 * </ul>
 *
 * <p><b>Time Complexity:</b></p>
 * <ul>
 *   <li>Worst Case: O(V!) — when the graph is fully connected</li>
 * </ul>
 *
 * <p><b>Space Complexity:</b></p>
 * <ul>
 *   <li>O(V) for recursion stack and visited array</li>
 *   <li>Additional space for storing all valid paths</li>
 * </ul>
 *
 * <p>This implementation is intended for educational purposes.</p>
 *
 * @see <a href="https://en.wikipedia.org/wiki/Depth-first_search">Depth First Search</a>
 */

@SuppressWarnings({"rawtypes", "unchecked"})
public class AllPathsFromSourceToTarget {
private static final Logger log = LoggerFactory.getLogger(AllPathsFromSourceToTarget.class);

    // No. of vertices in graph
    private final int v;

    // To store the paths from source to destination
    static List<List<Integer>> nm = new ArrayList<>();
    // adjacency list
    private ArrayList<Integer>[] adjList;

    // Constructor
    public AllPathsFromSourceToTarget(int vertices) {
	log.debug(">>> Entering AllPathsFromSourceToTarget(vertices={})", vertices);

        // initialise vertex count
        this.v = vertices;

		log.debug("AllPathsFromSourceToTarget(vertices={}): this.v → {}", vertices, this.v);
        // initialise adjacency list
        initAdjList();
		log.debug("<<< Exiting AllPathsFromSourceToTarget(vertices={})", vertices);
    }

    // utility method to initialise adjacency list
    private void initAdjList() {
		log.debug(">>> Entering initAdjList()");
        adjList = new ArrayList[v];

		log.debug("initAdjList(): adjList → {}", adjList);
        for (int i = 0; i < v; i++) {
            adjList[i] = new ArrayList<>();
        }
		log.debug("<<< Exiting initAdjList()");
    }

    // add edge from u to v
    public void addEdge(int u, int v) {
		log.debug(">>> Entering addEdge(u={},v={})", u, v);
        // Add v to u's list.
        adjList[u].add(v);
		log.debug("<<< Exiting addEdge(u={},v={})", u, v);
    }

    public void storeAllPaths(int s, int d) {
		log.debug(">>> Entering storeAllPaths(s={},d={})", s, d);
        boolean[] isVisited = new boolean[v];
        ArrayList<Integer> pathList = new ArrayList<>();
		log.debug("storeAllPaths(s={},d={}): pathList → {}", s, d, pathList);

        // add source to path[]
        pathList.add(s);
        // Call recursive utility
        storeAllPathsUtil(s, d, isVisited, pathList);
		log.debug("<<< Exiting storeAllPaths(s={},d={})", s, d);
    }

    // A recursive function to print all paths from 'u' to 'd'.
    // isVisited[] keeps track of vertices in current path.
    // localPathList<> stores actual vertices in the current path
    private void storeAllPathsUtil(Integer u, Integer d, boolean[] isVisited, List<Integer> localPathList) {
	log.debug(">>> Entering storeAllPathsUtil(u={},d={},isVisited={},localPathList={})", u, d, isVisited, localPathList);

        if (u.equals(d)) {
            nm.add(new ArrayList<>(localPathList));
            return;
        }

        // Mark the current node
        isVisited[u] = true;

        // Recursion for all the vertices adjacent to current vertex

        for (Integer i : adjList[u]) {
            if (!isVisited[i]) {
                // store current node in path[]
                localPathList.add(i);
                storeAllPathsUtil(i, d, isVisited, localPathList);

                // remove current node in path[]
                localPathList.remove(i);
            }
        }

        // Mark the current node
        isVisited[u] = false;
		log.debug("<<< Exiting storeAllPathsUtil(u={},d={},isVisited={},localPathList={})", u, d, isVisited, localPathList);
    }

    // Driver program
    public static List<List<Integer>> allPathsFromSourceToTarget(int vertices, int[][] a, int source, int destination) {
		log.debug(">>> Entering allPathsFromSourceToTarget(vertices={},a={},source={},destination={})", vertices, a, source, destination);
        // Create a sample graph
        AllPathsFromSourceToTarget g = new AllPathsFromSourceToTarget(vertices);
		log.debug("allPathsFromSourceToTarget(vertices={},a={},source={},destination={}): g → {}", vertices, a, source, destination, g);
        for (int[] i : a) {
            g.addEdge(i[0], i[1]);
            // edges are added
        }
        g.storeAllPaths(source, destination);
        // method call to store all possible paths
		log.debug("<<< Exiting allPathsFromSourceToTarget(vertices={},a={},source={},destination={})", vertices, a, source, destination);
        return nm;
        // returns all possible paths from source to destination
    }
}
