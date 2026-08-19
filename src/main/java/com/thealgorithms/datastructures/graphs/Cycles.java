package com.thealgorithms.datastructures.graphs;

import java.util.ArrayList;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class Cycle {
private static final Logger log = LoggerFactory.getLogger(Cycles.class);

    private final int nodes;
    private int[][] adjacencyMatrix;
    private boolean[] visited;
    ArrayList<ArrayList<Integer>> cycles = new ArrayList<ArrayList<Integer>>();

    Cycle() {
		log.debug(">>> Entering Cycle()");
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the no. of nodes: ");
		log.debug("Cycle(): in → {}", in);
        nodes = in.nextInt();
        System.out.print("Enter the no. of Edges: ");
		log.debug("Cycle(): nodes → {}", nodes);
        final int edges = in.nextInt();
		log.debug("Cycle(): edges → {}", edges);

        adjacencyMatrix = new int[nodes][nodes];
		log.debug("Cycle(): adjacencyMatrix → {}", adjacencyMatrix);
        visited = new boolean[nodes];
		log.debug("Cycle(): visited → {}", visited);

        for (int i = 0; i < nodes; i++) {
            visited[i] = false;
        }

        System.out.println("Enter the details of each edges <Start Node> <End Node>");

        for (int i = 0; i < edges; i++) {
            int start;
            int end;
            start = in.nextInt();
			log.debug("Cycle(): start → {}", start);
            end = in.nextInt();
            adjacencyMatrix[start][end] = 1;
			log.debug("Cycle(): end → {}", end);
        }
        in.close();
		log.debug("<<< Exiting Cycle()");
    }

    public void start() {
		log.debug(">>> Entering start()");
        for (int i = 0; i < nodes; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            dfs(i, i, temp);
            for (int j = 0; j < nodes; j++) {
                adjacencyMatrix[i][j] = 0;
                adjacencyMatrix[j][i] = 0;
            }
        }
		log.debug("<<< Exiting start()");
    }

    private void dfs(Integer start, Integer curr, ArrayList<Integer> temp) {
		log.debug(">>> Entering dfs(start={},curr={},temp={})", start, curr, temp);
        temp.add(curr);
        visited[curr] = true;
        for (int i = 0; i < nodes; i++) {
            if (adjacencyMatrix[curr][i] == 1) {
                if (i == start) {
                    cycles.add(new ArrayList<Integer>(temp));
                } else {
                    if (!visited[i]) {
                        dfs(start, i, temp);
                    }
                }
            }
        }

        if (temp.size() > 0) {
            temp.remove(temp.size() - 1);
        }
        visited[curr] = false;
		log.debug("<<< Exiting dfs(start={},curr={},temp={})", start, curr, temp);
    }

    public void printAll() {
		log.debug(">>> Entering printAll()");
        for (int i = 0; i < cycles.size(); i++) {
            for (int j = 0; j < cycles.get(i).size(); j++) {
                System.out.print(cycles.get(i).get(j) + " -> ");
            }
            System.out.println(cycles.get(i).get(0));
            System.out.println();
        }
		log.debug("<<< Exiting printAll()");
    }
}

public final class Cycles {
    private Cycles() {
	log.debug(">>> Entering Cycles()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        Cycle c = new Cycle();
        c.start();
		log.debug("main(args={}): c → {}", args, c);
        c.printAll();
		log.debug("<<< Exiting main(args={})", args);
    }
}
