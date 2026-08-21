package com.thealgorithms.graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of the Bron–Kerbosch algorithm with pivoting for enumerating all maximal cliques
 * in an undirected graph.
 *
 * <p>The input graph is represented as an adjacency list where {@code adjacency.get(u)} returns the
 * set of vertices adjacent to {@code u}. The algorithm runs in time proportional to the number of
 * maximal cliques produced and is widely used for clique enumeration problems.</p>
 *
 * @author <a href="https://en.wikipedia.org/wiki/Bron%E2%80%93Kerbosch_algorithm">Wikipedia: Bron–Kerbosch algorithm</a>
 */
public final class BronKerbosch {
private static final Logger log = LoggerFactory.getLogger(BronKerbosch.class);

    private BronKerbosch() {
	log.debug(">>> Entering BronKerbosch()");
    }

    /**
     * Finds all maximal cliques of the provided graph.
     *
     * @param adjacency adjacency list where {@code adjacency.size()} equals the number of vertices
     * @return a list containing every maximal clique, each represented as a {@link Set} of vertices
     * @throws IllegalArgumentException if the adjacency list is {@code null}, contains {@code null}
     *         entries, or references invalid vertices
     */
    public static List<Set<Integer>> findMaximalCliques(List<Set<Integer>> adjacency) {
		log.debug(">>> Entering findMaximalCliques(adjacency={})", adjacency);
        if (adjacency == null) {
			log.warn("Throwing IllegalArgumentException from findMaximalCliques(adjacency={})", adjacency);
            throw new IllegalArgumentException("Adjacency list must not be null");
        }

        int n = adjacency.size();
		log.debug("findMaximalCliques(adjacency={}): n → {}", adjacency, n);
        List<Set<Integer>> graph = new ArrayList<>(n);
        for (int u = 0; u < n; u++) {
            Set<Integer> neighbors = adjacency.get(u);
			log.debug("findMaximalCliques(adjacency={}): neighbors → {}", adjacency, neighbors);
            if (neighbors == null) {
                throw new IllegalArgumentException("Adjacency list must not contain null sets");
            }
            Set<Integer> copy = new HashSet<>();
			log.debug("findMaximalCliques(adjacency={}): copy → {}", adjacency, copy);
            for (int v : neighbors) {
                if (v < 0 || v >= n) {
                    throw new IllegalArgumentException("Neighbor index out of bounds: " + v);
                }
                if (v != u) {
                    copy.add(v);
                }
            }
            graph.add(copy);
        }

        Set<Integer> r = new HashSet<>();
		log.debug("findMaximalCliques(adjacency={}): r → {}", adjacency, r);
        Set<Integer> p = new HashSet<>();
		log.debug("findMaximalCliques(adjacency={}): p → {}", adjacency, p);
        Set<Integer> x = new HashSet<>();
		log.debug("findMaximalCliques(adjacency={}): x → {}", adjacency, x);
        for (int v = 0; v < n; v++) {
            p.add(v);
        }

        List<Set<Integer>> cliques = new ArrayList<>();
        bronKerboschPivot(r, p, x, graph, cliques);
		log.debug("<<< Exiting findMaximalCliques(adjacency={})", adjacency);
        return cliques;
    }

    private static void bronKerboschPivot(Set<Integer> r, Set<Integer> p, Set<Integer> x, List<Set<Integer>> graph, List<Set<Integer>> cliques) {
		log.debug(">>> Entering bronKerboschPivot(r={},p={},x={},graph={},cliques={})", r, p, x, graph, cliques);
        if (p.isEmpty() && x.isEmpty()) {
            cliques.add(new HashSet<>(r));
            return;
        }

        int pivot = choosePivot(p, x, graph);
		log.debug("bronKerboschPivot(r={},p={},x={},graph={},cliques={}): pivot → {}", r, p, x, graph, cliques, pivot);
        Set<Integer> candidates = new HashSet<>(p);
		log.debug("bronKerboschPivot(r={},p={},x={},graph={},cliques={}): candidates → {}", r, p, x, graph, cliques, candidates);
        if (pivot != -1) {
            candidates.removeAll(graph.get(pivot));
        }

        for (Integer v : candidates) {
            r.add(v);
            Set<Integer> newP = intersection(p, graph.get(v));
			log.debug("bronKerboschPivot(r={},p={},x={},graph={},cliques={}): newP → {}", r, p, x, graph, cliques, newP);
            Set<Integer> newX = intersection(x, graph.get(v));
			log.debug("bronKerboschPivot(r={},p={},x={},graph={},cliques={}): newX → {}", r, p, x, graph, cliques, newX);
            bronKerboschPivot(r, newP, newX, graph, cliques);
            r.remove(v);
            p.remove(v);
            x.add(v);
        }
		log.debug("<<< Exiting bronKerboschPivot(r={},p={},x={},graph={},cliques={})", r, p, x, graph, cliques);
    }

    private static int choosePivot(Set<Integer> p, Set<Integer> x, List<Set<Integer>> graph) {
		log.debug(">>> Entering choosePivot(p={},x={},graph={})", p, x, graph);
        int pivot = -1;
        int maxDegree = -1;
		log.debug("choosePivot(p={},x={},graph={}): maxDegree → {}", p, x, graph, maxDegree);
        Set<Integer> union = new HashSet<>(p);
		log.debug("choosePivot(p={},x={},graph={}): union → {}", p, x, graph, union);
		log.debug("choosePivot(p={},x={},graph={}): pivot → {}", p, x, graph, pivot);
        union.addAll(x);
        for (Integer v : union) {
            int degree = graph.get(v).size();
			log.debug("choosePivot(p={},x={},graph={}): degree → {}", p, x, graph, degree);
            if (degree > maxDegree) {
                maxDegree = degree;
                pivot = v;
            }
        }
		log.debug("<<< Exiting choosePivot(p={},x={},graph={})", p, x, graph);
        return pivot;
    }

    private static Set<Integer> intersection(Set<Integer> base, Set<Integer> neighbors) {
		log.debug(">>> Entering intersection(base={},neighbors={})", base, neighbors);
        Set<Integer> result = new HashSet<>();
        for (Integer v : base) {
			log.debug("intersection(base={},neighbors={}): result → {}", base, neighbors, result);
            if (neighbors.contains(v)) {
                result.add(v);
            }
        }
		log.debug("<<< Exiting intersection(base={},neighbors={})", base, neighbors);
        return result;
    }
}
