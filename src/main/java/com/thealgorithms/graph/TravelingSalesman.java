package com.thealgorithms.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class provides solutions to the Traveling Salesman Problem (TSP) using both brute-force and dynamic programming approaches.
 * For more information, see <a href="https://en.wikipedia.org/wiki/Travelling_salesman_problem">Wikipedia</a>.
 * @author  <a href="https://github.com/DenizAltunkapan">Deniz Altunkapan</a>
 */

public final class TravelingSalesman {
private static final Logger log = LoggerFactory.getLogger(TravelingSalesman.class);

    // Private constructor to prevent instantiation
    private TravelingSalesman() {
	log.debug(">>> Entering TravelingSalesman()");
    }

    /**
     * Solves the Traveling Salesman Problem (TSP) using brute-force approach.
     * This method generates all possible permutations of cities, calculates the total distance for each route, and returns the shortest distance found.
     *
     * @param distanceMatrix A square matrix where element [i][j] represents the distance from city i to city j.
     * @return The shortest possible route distance visiting all cities exactly once and returning to the starting city.
     */
    public static int bruteForce(int[][] distanceMatrix) {
		log.debug(">>> Entering bruteForce(distanceMatrix={})", distanceMatrix);
        if (distanceMatrix.length <= 1) {
            return 0;
        }

        List<Integer> cities = new ArrayList<>();
		log.debug("bruteForce(distanceMatrix={}): cities → {}", distanceMatrix, cities);
        for (int i = 1; i < distanceMatrix.length; i++) {
            cities.add(i);
        }

        List<List<Integer>> permutations = generatePermutations(cities);
        int minDistance = Integer.MAX_VALUE;
		log.debug("bruteForce(distanceMatrix={}): minDistance → {}", distanceMatrix, minDistance);

        for (List<Integer> permutation : permutations) {
            List<Integer> route = new ArrayList<>();
			log.debug("bruteForce(distanceMatrix={}): route → {}", distanceMatrix, route);
            route.add(0);
            route.addAll(permutation);
            int currentDistance = calculateDistance(distanceMatrix, route);
			log.debug("bruteForce(distanceMatrix={}): currentDistance → {}", distanceMatrix, currentDistance);
            if (currentDistance < minDistance) {
                minDistance = currentDistance;
            }
        }

		log.debug("<<< Exiting bruteForce(distanceMatrix={})", distanceMatrix);
        return minDistance;
    }

    /**
     * Computes the total distance of a given route.
     *
     * @param distanceMatrix A square matrix where element [i][j] represents the
     *                       distance from city i to city j.
     * @param route          A list representing the order in which the cities are visited.
     * @return The total distance of the route, or Integer.MAX_VALUE if the route is invalid.
     */
    public static int calculateDistance(int[][] distanceMatrix, List<Integer> route) {
		log.debug(">>> Entering calculateDistance(distanceMatrix={},route={})", distanceMatrix, route);
        int distance = 0;
        for (int i = 0; i < route.size() - 1; i++) {
            int d = distanceMatrix[route.get(i)][route.get(i + 1)];
			log.debug("calculateDistance(distanceMatrix={},route={}): d → {}", distanceMatrix, route, d);
            if (d == Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            distance += d;
        }
        int returnDist = distanceMatrix[route.get(route.size() - 1)][route.get(0)];
		log.debug("calculateDistance(distanceMatrix={},route={}): returnDist → {}", distanceMatrix, route, returnDist);
		log.debug("<<< Exiting calculateDistance(distanceMatrix={},route={})", distanceMatrix, route);
        return (returnDist == Integer.MAX_VALUE) ? Integer.MAX_VALUE : distance + returnDist;
    }

    /**
     * Generates all permutations of a given list of cities.
     *
     * @param cities A list of cities to permute.
     * @return A list of all possible permutations.
     */
    private static List<List<Integer>> generatePermutations(List<Integer> cities) {
		log.debug(">>> Entering generatePermutations(cities={})", cities);
        List<List<Integer>> permutations = new ArrayList<>();
        permute(cities, 0, permutations);
		log.debug("<<< Exiting generatePermutations(cities={})", cities);
        return permutations;
    }

    /**
     * Recursively generates permutations using backtracking.
     *
     * @param arr     The list of cities.
     * @param k       The current index in the permutation process.
     * @param output  The list to store generated permutations.
     */
    private static void permute(List<Integer> arr, int k, List<List<Integer>> output) {
		log.debug(">>> Entering permute(arr={},k={},output={})", arr, k, output);
        if (k == arr.size()) {
            output.add(new ArrayList<>(arr));
            return;
        }
        for (int i = k; i < arr.size(); i++) {
            Collections.swap(arr, i, k);
            permute(arr, k + 1, output);
            Collections.swap(arr, i, k);
        }
		log.debug("<<< Exiting permute(arr={},k={},output={})", arr, k, output);
    }

    /**
     * Solves the Traveling Salesman Problem (TSP) using dynamic programming with the Held-Karp algorithm.
     *
     * @param distanceMatrix A square matrix where element [i][j] represents the distance from city i to city j.
     * @return The shortest possible route distance visiting all cities exactly once and returning to the starting city.
     * @throws IllegalArgumentException if the input matrix is not square.
     */
    public static int dynamicProgramming(int[][] distanceMatrix) {
		log.debug(">>> Entering dynamicProgramming(distanceMatrix={})", distanceMatrix);
        if (distanceMatrix.length == 0) {
            return 0;
        }
        int n = distanceMatrix.length;

        for (int[] row : distanceMatrix) {
            if (row.length != n) {
				log.warn("Throwing IllegalArgumentException from dynamicProgramming(distanceMatrix={})", distanceMatrix);
                throw new IllegalArgumentException("Matrix must be square");
            }
        }

        int[][] dp = new int[n][1 << n];
        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dp[0][1] = 0;

        for (int mask = 1; mask < (1 << n); mask++) {
			log.debug("dynamicProgramming(distanceMatrix={}): mask → {}", distanceMatrix, mask);
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 || dp[u][mask] == Integer.MAX_VALUE) {
                    continue;
                }
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0 || distanceMatrix[u][v] == Integer.MAX_VALUE) {
                        continue;
                    }
                    int newMask = mask | (1 << v);
					log.debug("dynamicProgramming(distanceMatrix={}): newMask → {}", distanceMatrix, newMask);
                    dp[v][newMask] = Math.min(dp[v][newMask], dp[u][mask] + distanceMatrix[u][v]);
                }
            }
        }

        int minDistance = Integer.MAX_VALUE;
        int fullMask = (1 << n) - 1;
		log.debug("dynamicProgramming(distanceMatrix={}): fullMask → {}", distanceMatrix, fullMask);
        for (int i = 1; i < n; i++) {
            if (dp[i][fullMask] != Integer.MAX_VALUE && distanceMatrix[i][0] != Integer.MAX_VALUE) {
                minDistance = Math.min(minDistance, dp[i][fullMask] + distanceMatrix[i][0]);
            }
        }

		log.debug("<<< Exiting dynamicProgramming(distanceMatrix={})", distanceMatrix);
        return minDistance == Integer.MAX_VALUE ? 0 : minDistance;
    }
}
