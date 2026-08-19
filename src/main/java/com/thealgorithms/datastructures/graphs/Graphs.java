package com.thealgorithms.datastructures.graphs;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class AdjacencyListGraph<E extends Comparable<E>> {
private static final Logger log = LoggerFactory.getLogger(Graphs.class);

    ArrayList<Vertex> vertices;

    AdjacencyListGraph() {
		log.debug(">>> Entering AdjacencyListGraph()");
        vertices = new ArrayList<>();
		log.debug("<<< Exiting AdjacencyListGraph()");
    }

    private class Vertex {

        E data;
        ArrayList<Vertex> adjacentVertices;

        Vertex(E data) {
			log.debug(">>> Entering Vertex(data={})", data);
            adjacentVertices = new ArrayList<>();
			log.debug("Vertex(data={}): adjacentVertices → {}", data, adjacentVertices);
            this.data = data;
			log.debug("<<< Exiting Vertex(data={})", data);
        }

        public boolean addAdjacentVertex(Vertex to) {
			log.debug(">>> Entering addAdjacentVertex(to={})", to);
            for (Vertex v : adjacentVertices) {
                if (v.data.compareTo(to.data) == 0) {
                    return false; // the edge already exists
                }
            }
			log.debug("<<< Exiting addAdjacentVertex(to={})", to);
            return adjacentVertices.add(to); // this will return true;
        }

        public boolean removeAdjacentVertex(E to) {
			log.debug(">>> Entering removeAdjacentVertex(to={})", to);
            // use indexes here so it is possible to
            // remove easily without implementing
            // equals method that ArrayList.remove(Object o) uses
            for (int i = 0; i < adjacentVertices.size(); i++) {
                if (adjacentVertices.get(i).data.compareTo(to) == 0) {
                    adjacentVertices.remove(i);
                    return true;
                }
            }
			log.debug("<<< Exiting removeAdjacentVertex(to={})", to);
            return false;
        }
    }

    /**
     * this method removes an edge from the graph between two specified
     * vertices
     *
     * @param from the data of the vertex the edge is from
     * @param to the data of the vertex the edge is going to
     * @return returns false if the edge doesn't exist, returns true if the edge
     * exists and is removed
     */
    public boolean removeEdge(E from, E to) {
		log.debug(">>> Entering removeEdge(from={},to={})", from, to);
        Vertex fromV = null;
        for (Vertex v : vertices) {
			log.debug("removeEdge(from={},to={}): fromV → {}", from, to, fromV);
            if (from.compareTo(v.data) == 0) {
                fromV = v;
                break;
            }
        }
        if (fromV == null) {
		log.debug("<<< Exiting removeEdge(from={},to={})", from, to);
            return false;
        }
        return fromV.removeAdjacentVertex(to);
    }

    /**
     * this method adds an edge to the graph between two specified vertices
     *
     * @param from the data of the vertex the edge is from
     * @param to the data of the vertex the edge is going to
     * @return returns true if the edge did not exist, return false if it
     * already did
     */
    public boolean addEdge(E from, E to) {
		log.debug(">>> Entering addEdge(from={},to={})", from, to);
        Vertex fromV = null;
        Vertex toV = null;
		log.debug("addEdge(from={},to={}): toV → {}", from, to, toV);
		log.debug("addEdge(from={},to={}): fromV → {}", from, to, fromV);
        for (Vertex v : vertices) {
            if (from.compareTo(v.data) == 0) { // see if from vertex already exists
                fromV = v;
            } else if (to.compareTo(v.data) == 0) { // see if to vertex already exists
                toV = v;
            }
            if (fromV != null && toV != null) {
                break; // both nodes exist so stop searching
            }
        }
        if (fromV == null) {
            fromV = new Vertex(from);
            vertices.add(fromV);
        }
        if (toV == null) {
            toV = new Vertex(to);
            vertices.add(toV);
        }
		log.debug("<<< Exiting addEdge(from={},to={})", from, to);
        return fromV.addAdjacentVertex(toV);
    }

    /**
     * this gives a list of vertices in the graph and their adjacencies
     *
     * @return returns a string describing this graph
     */
    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
        StringBuilder sb = new StringBuilder();
        for (Vertex v : vertices) {
			log.debug("toString(): sb → {}", sb);
            sb.append("Vertex: ");
            sb.append(v.data);
            sb.append("\n");
            sb.append("Adjacent vertices: ");
            for (Vertex v2 : v.adjacentVertices) {
                sb.append(v2.data);
                sb.append(" ");
            }
            sb.append("\n");
        }
		log.debug("<<< Exiting toString()");
        return sb.toString();
    }
}

public final class Graphs {
    private Graphs() {
	log.debug(">>> Entering Graphs()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();
        assert graph.addEdge(1, 2);
		log.debug("main(args={}): graph → {}", args, graph);
        assert graph.addEdge(1, 5);
        assert graph.addEdge(2, 5);
        assert !graph.addEdge(1, 2);
        assert graph.addEdge(2, 3);
        assert graph.addEdge(3, 4);
        assert graph.addEdge(4, 1);
        assert !graph.addEdge(2, 3);
        System.out.println(graph);
		log.debug("<<< Exiting main(args={})", args);
    }
}
