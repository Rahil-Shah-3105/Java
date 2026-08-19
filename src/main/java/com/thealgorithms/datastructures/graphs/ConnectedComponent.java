package com.thealgorithms.datastructures.graphs;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A class that counts the number of different connected components in a graph
 *
 * @author Lukas Keul, Florian Mercks
 */
class Graph<E extends Comparable<E>> {
private static final Logger log = LoggerFactory.getLogger(ConnectedComponent.class);

    class Node {

        E name;

        Node(E name) {
			log.debug(">>> Entering Node(name={})", name);
            this.name = name;
			log.debug("<<< Exiting Node(name={})", name);
        }
    }

    class Edge {

        Node startNode;
        Node endNode;

        Edge(Node startNode, Node endNode) {
			log.debug(">>> Entering Edge(startNode={},endNode={})", startNode, endNode);
            this.startNode = startNode;
			log.debug("Edge(startNode={},endNode={}): this.startNode → {}", startNode, endNode, this.startNode);
            this.endNode = endNode;
			log.debug("<<< Exiting Edge(startNode={},endNode={})", startNode, endNode);
        }
    }

    ArrayList<Edge> edgeList;
    ArrayList<Node> nodeList;

    Graph() {
		log.debug(">>> Entering Graph()");
        edgeList = new ArrayList<Edge>();
        nodeList = new ArrayList<Node>();
		log.debug("<<< Exiting Graph()");
    }

    /**
     * Adds a new Edge to the graph. If the nodes aren't yet in nodeList, they
     * will be added to it.
     *
     * @param startNode the starting Node from the edge
     * @param endNode the ending Node from the edge
     */
    public void addEdge(E startNode, E endNode) {
		log.debug(">>> Entering addEdge(startNode={},endNode={})", startNode, endNode);
        Node start = null;
        Node end = null;
		log.debug("addEdge(startNode={},endNode={}): end → {}", startNode, endNode, end);
        for (Node node : nodeList) {
            if (startNode.compareTo(node.name) == 0) {
                start = node;
            } else if (endNode.compareTo(node.name) == 0) {
                end = node;
            }
        }
        if (start == null) {
            start = new Node(startNode);
            nodeList.add(start);
        }
        if (end == null) {
            end = new Node(endNode);
            nodeList.add(end);
        }

        edgeList.add(new Edge(start, end));
		log.debug("<<< Exiting addEdge(startNode={},endNode={})", startNode, endNode);
    }

    /**
     * Main method used for counting the connected components. Iterates through
     * the array of nodes to do a depth first search to get all nodes of the
     * graph from the actual node. These nodes are added to the array
     * markedNodes and will be ignored if they are chosen in the nodeList.
     *
     * @return returns the amount of unconnected graphs
     */
    public int countGraphs() {
		log.debug(">>> Entering countGraphs()");
        int count = 0;
        Set<Node> markedNodes = new HashSet<Node>();
		log.debug("countGraphs(): markedNodes → {}", markedNodes);
		log.debug("countGraphs(): count → {}", count);

        for (Node n : nodeList) {
            if (markedNodes.add(n)) {
                markedNodes.addAll(depthFirstSearch(n, new ArrayList<Node>()));
                count++;
            }
        }

		log.debug("<<< Exiting countGraphs()");
        return count;
    }

    /**
     * Implementation of depth first search.
     *
     * @param n the actual visiting node
     * @param visited A list of already visited nodes in the depth first search
     * @return returns a set of visited nodes
     */
    public ArrayList<Node> depthFirstSearch(Node n, ArrayList<Node> visited) {
		log.debug(">>> Entering depthFirstSearch(n={},visited={})", n, visited);
        visited.add(n);
        for (Edge e : edgeList) {
            if (e.startNode.equals(n) && !visited.contains(e.endNode)) {
                depthFirstSearch(e.endNode, visited);
            }
        }
		log.debug("<<< Exiting depthFirstSearch(n={},visited={})", n, visited);
        return visited;
    }
}

public final class ConnectedComponent {
    private ConnectedComponent() {
	log.debug(">>> Entering ConnectedComponent()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        Graph<Character> graphChars = new Graph<>();

		log.debug("main(args={}): graphChars → {}", args, graphChars);
        // Graph 1
        graphChars.addEdge('a', 'b');
        graphChars.addEdge('a', 'e');
        graphChars.addEdge('b', 'e');
        graphChars.addEdge('b', 'c');
        graphChars.addEdge('c', 'd');
        graphChars.addEdge('d', 'a');

        graphChars.addEdge('x', 'y');
        graphChars.addEdge('x', 'z');

        graphChars.addEdge('w', 'w');

        Graph<Integer> graphInts = new Graph<>();
		log.debug("main(args={}): graphInts → {}", args, graphInts);

        // Graph 2
        graphInts.addEdge(1, 2);
        graphInts.addEdge(2, 3);
        graphInts.addEdge(2, 4);
        graphInts.addEdge(3, 5);

        graphInts.addEdge(7, 8);
        graphInts.addEdge(8, 10);
        graphInts.addEdge(10, 8);

        System.out.println("Amount of different char-graphs: " + graphChars.countGraphs());
        System.out.println("Amount of different int-graphs: " + graphInts.countGraphs());
		log.debug("<<< Exiting main(args={})", args);
    }
}
