package com.thealgorithms.randomized;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of Karger's Minimum Cut algorithm.
 *
 * <p>Karger's algorithm is a randomized algorithm to compute the minimum cut of a connected graph.
 * A minimum cut is the smallest set of edges that, if removed, would split the graph into two
 * disconnected components.
 *
 * <p>The algorithm works by repeatedly contracting random edges in the graph until only two
 * nodes remain. The edges between these two nodes represent a cut. By running the algorithm
 * multiple times and keeping track of the smallest cut found, the probability of finding the
 * true minimum cut increases.
 *
 * <p>Key steps of the algorithm:
private static final Logger log = LoggerFactory.getLogger(KargerMinCut.class);
 * <ol>
 *   <li>Randomly select an edge and contract it, merging the two nodes into one.</li>
 *   <li>Repeat the contraction process until only two nodes remain.</li>
 *   <li>Count the edges between the two remaining nodes to determine the cut size.</li>
 *   <li>Repeat the process multiple times to improve the likelihood of finding the true minimum cut.</li>
 * </ol>
 * <p>
 * See more: <a href="https://en.wikipedia.org/wiki/Karger%27s_algorithm">Karger's algorithm</a>
 *
 * @author MuhammadEzzatHBK
 */
public final class KargerMinCut {

    /**
     * Output of the Karger algorithm.
     *
     * @param first  The first set of nodes in the cut.
     * @param second The second set of nodes in the cut.
     * @param minCut The size of the minimum cut.
     */
    public record KargerOutput(Set<Integer> first, Set<Integer> second, int minCut) {
    }

    private KargerMinCut() {
	log.debug(">>> Entering KargerMinCut()");
    }

    public static KargerOutput findMinCut(Collection<Integer> nodeSet, List<int[]> edges) {
		log.debug(">>> Entering findMinCut(nodeSet={},edges={})", nodeSet, edges);
		log.debug("<<< Exiting findMinCut(nodeSet={},edges={})", nodeSet, edges);
        return findMinCut(nodeSet, edges, 100);
    }

    /**
     * Finds the minimum cut of a graph using Karger's algorithm.
     *
     * @param nodeSet:    Input graph nodes
     * @param edges:      Input graph edges
     * @param iterations: Iterations to run the algorithms for, more iterations = more accuracy
     * @return A KargerOutput object containing the two sets of nodes and the size of the minimum cut.
     */
    public static KargerOutput findMinCut(Collection<Integer> nodeSet, List<int[]> edges, int iterations) {
        Graph graph = new Graph(nodeSet, edges);
        KargerOutput minCut = new KargerOutput(new HashSet<>(), new HashSet<>(), Integer.MAX_VALUE);
        KargerOutput output;

        // Run the algorithm multiple times to increase the probability of finding
        for (int i = 0; i < iterations; i++) {
            Graph clone = graph.copy();
            output = clone.findMinCut();
            if (output.minCut < minCut.minCut) {
                minCut = output;
            }
        }
        return minCut;
    }

    private static class DisjointSetUnion {
        private final int[] parent;
        int setCount;

        DisjointSetUnion(int size) {
			log.debug(">>> Entering DisjointSetUnion(size={})", size);
            parent = new int[size];
            for (int i = 0; i < size; i++) {
				log.debug("DisjointSetUnion(size={}): parent → {}", size, parent);
                parent[i] = i;
            }
            setCount = size;
			log.debug("<<< Exiting DisjointSetUnion(size={})", size);
        }

        int find(int i) {
			log.debug(">>> Entering find(i={})", i);
            // If it's not its own parent, then it's not the root of its set
            if (parent[i] != i) {
                // Recursively find the root of its parent
                // and update i's parent to point directly to the root (path compression)
                parent[i] = find(parent[i]);
            }

            // Return the root (representative) of the set
			log.debug("<<< Exiting find(i={})", i);
            return parent[i];
        }

        void union(int u, int v) {
			log.debug(">>> Entering union(u={},v={})", u, v);
            // Find the root of each node
            int rootU = find(u);
			log.debug("union(u={},v={}): rootU → {}", u, v, rootU);
            int rootV = find(v);
			log.debug("union(u={},v={}): rootV → {}", u, v, rootV);

            // If they belong to different sets, merge them
            if (rootU != rootV) {
                // Make rootV point to rootU — merge the two sets
                parent[rootV] = rootU;

                // Reduce the count of disjoint sets by 1
                setCount--;
            }
			log.debug("<<< Exiting union(u={},v={})", u, v);
        }

        boolean inSameSet(int u, int v) {
			log.debug(">>> Entering inSameSet(u={},v={})", u, v);
			log.debug("<<< Exiting inSameSet(u={},v={})", u, v);
            return find(u) == find(v);
        }

        /*
          This is a verbosity method, it's not a part of the core algorithm,
          But it helps us provide more useful output.
        */
        Set<Integer> getAnySet() {
			log.debug(">>> Entering getAnySet()");
            int aRoot = find(0); // Get one of the two roots

			log.debug("getAnySet(): aRoot → {}", aRoot);
            Set<Integer> set = new HashSet<>();
			log.debug("getAnySet(): set → {}", set);
            for (int i = 0; i < parent.length; i++) {
                if (find(i) == aRoot) {
                    set.add(i);
                }
            }

			log.debug("<<< Exiting getAnySet()");
            return set;
        }
    }

    private static class Graph {
        private final List<Integer> nodes;
        private final List<int[]> edges;

        Graph(Collection<Integer> nodeSet, List<int[]> edges) {
			log.debug(">>> Entering Graph(nodeSet={},edges={})", nodeSet, edges);
            this.nodes = new ArrayList<>(nodeSet);
            this.edges = new ArrayList<>();
			log.debug("Graph(nodeSet={},edges={}): nodes → {}", nodeSet, edges, nodes);
            for (int[] e : edges) {
                this.edges.add(new int[] {e[0], e[1]});
            }
			log.debug("<<< Exiting Graph(nodeSet={},edges={})", nodeSet, edges);
        }

        Graph copy() {
			log.debug(">>> Entering copy()");
			log.debug("<<< Exiting copy()");
            return new Graph(this.nodes, this.edges);
        }

        KargerOutput findMinCut() {
            DisjointSetUnion dsu = new DisjointSetUnion(nodes.size());
            List<int[]> workingEdges = new ArrayList<>(edges);

            Random rand = new Random();

            while (dsu.setCount > 2) {
                int[] e = workingEdges.get(rand.nextInt(workingEdges.size()));
                if (!dsu.inSameSet(e[0], e[1])) {
                    dsu.union(e[0], e[1]);
                }
            }

            int cutEdges = 0;
            for (int[] e : edges) {
                if (!dsu.inSameSet(e[0], e[1])) {
                    cutEdges++;
                }
            }

            return collectResult(dsu, cutEdges);
        }

        /*
            This is a verbosity method, it's not a part of the core algorithm,
            But it helps us provide more useful output.
        */
        private KargerOutput collectResult(DisjointSetUnion dsu, int cutEdges) {
			log.debug(">>> Entering collectResult(dsu={},cutEdges={})", dsu, cutEdges);
            Set<Integer> firstIndices = dsu.getAnySet();
            Set<Integer> firstSet = new HashSet<>();
			log.debug("collectResult(dsu={},cutEdges={}): firstSet → {}", dsu, cutEdges, firstSet);
            Set<Integer> secondSet = new HashSet<>();
			log.debug("collectResult(dsu={},cutEdges={}): secondSet → {}", dsu, cutEdges, secondSet);
			log.debug("collectResult(dsu={},cutEdges={}): firstIndices → {}", dsu, cutEdges, firstIndices);
            for (int i = 0; i < nodes.size(); i++) {
                if (firstIndices.contains(i)) {
                    firstSet.add(nodes.get(i));
                } else {
                    secondSet.add(nodes.get(i));
                }
            }
			log.debug("<<< Exiting collectResult(dsu={},cutEdges={})", dsu, cutEdges);
            return new KargerOutput(firstSet, secondSet, cutEdges);
        }
    }
}
