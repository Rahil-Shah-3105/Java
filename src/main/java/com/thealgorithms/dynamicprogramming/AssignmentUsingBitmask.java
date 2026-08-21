package com.thealgorithms.dynamicprogramming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The AssignmentUsingBitmask class is used to calculate the total number of ways
 * tasks can be distributed among people, given specific constraints on who can perform which tasks.
 * The approach uses bitmasking and dynamic programming to efficiently solve the problem.
 *
 * @author Hardvan
 */
public final class AssignmentUsingBitmask {
private static final Logger log = LoggerFactory.getLogger(AssignmentUsingBitmask.class);

    private final int totalTasks;
    private final int[][] dp;
    private final List<List<Integer>> task;
    private final int finalMask;

    /**
     * Constructor for the AssignmentUsingBitmask class.
     *
     * @param taskPerformed a list of lists, where each inner list contains the tasks that a person can perform.
     * @param total        the total number of tasks.
     */
    public AssignmentUsingBitmask(List<List<Integer>> taskPerformed, int total) {
		log.debug(">>> Entering AssignmentUsingBitmask(taskPerformed={},total={})", taskPerformed, total);
        this.totalTasks = total;
        this.dp = new int[1 << taskPerformed.size()][total + 1];
		log.debug("AssignmentUsingBitmask(taskPerformed={},total={}): this.totalTasks → {}", taskPerformed, total, this.totalTasks);
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        this.task = new ArrayList<>(totalTasks + 1);
		log.debug("AssignmentUsingBitmask(taskPerformed={},total={}): task → {}", taskPerformed, total, task);
        for (int i = 0; i <= totalTasks; i++) {
            this.task.add(new ArrayList<>());
        }

        // Final mask to check if all persons are included
        this.finalMask = (1 << taskPerformed.size()) - 1;
		log.debug("AssignmentUsingBitmask(taskPerformed={},total={}): finalMask → {}", taskPerformed, total, finalMask);

        // Fill the task list
        for (int i = 0; i < taskPerformed.size(); i++) {
            for (int j : taskPerformed.get(i)) {
                this.task.get(j).add(i);
            }
        }
		log.debug("<<< Exiting AssignmentUsingBitmask(taskPerformed={},total={})", taskPerformed, total);
    }

    /**
     * Counts the ways to assign tasks until the given task number with the specified mask.
     *
     * @param mask     the bitmask representing the current state of assignments.
     * @param taskNo   the current task number being processed.
     * @return the number of ways to assign tasks.
     */
    private int countWaysUntil(int mask, int taskNo) {
		log.debug(">>> Entering countWaysUntil(mask={},taskNo={})", mask, taskNo);
        if (mask == finalMask) {
            return 1;
        }
        if (taskNo > totalTasks) {
            return 0;
        }
        if (dp[mask][taskNo] != -1) {
            return dp[mask][taskNo];
        }

        int totalWays = countWaysUntil(mask, taskNo + 1);
		log.debug("countWaysUntil(mask={},taskNo={}): totalWays → {}", mask, taskNo, totalWays);

        // Assign tasks to all possible persons
        for (int p : task.get(taskNo)) {
            // If the person is already assigned a task
            if ((mask & (1 << p)) != 0) {
                continue;
            }
            totalWays += countWaysUntil(mask | (1 << p), taskNo + 1);
        }

        dp[mask][taskNo] = totalWays;
		log.debug("<<< Exiting countWaysUntil(mask={},taskNo={})", mask, taskNo);
        return dp[mask][taskNo];
    }

    /**
     * Counts the total number of ways to distribute tasks among persons.
     *
     * @return the total number of ways to distribute tasks.
     */
    public int countNoOfWays() {
		log.debug(">>> Entering countNoOfWays()");
		log.debug("<<< Exiting countNoOfWays()");
        return countWaysUntil(0, 1);
    }
}
