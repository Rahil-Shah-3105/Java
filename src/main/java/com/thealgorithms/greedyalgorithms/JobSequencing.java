package com.thealgorithms.greedyalgorithms;

import java.util.ArrayList;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Problem Link: https://en.wikipedia.org/wiki/Job-shop_scheduling

public final class JobSequencing {
	private static final Logger log = LoggerFactory.getLogger(JobSequencing.class);
    private JobSequencing() {
	log.debug(">>> Entering JobSequencing()");
    }

    // Define a Job class that implements Comparable for sorting by profit in descending order
    static class Job implements Comparable<Job> {
        char id;
        int deadline;
        int profit;

        // Compare jobs by profit in descending order
        @Override
        public int compareTo(Job otherJob) {
			log.debug(">>> Entering compareTo(otherJob={})", otherJob);
			log.debug("<<< Exiting compareTo(otherJob={})", otherJob);
            return otherJob.profit - this.profit;
        }

        Job(char id, int deadline, int profit) {
			log.debug(">>> Entering Job(id={},deadline={},profit={})", id, deadline, profit);
			log.debug("Job(id={},deadline={},profit={}): deadline → {}", id, deadline, profit, deadline);
            this.id = id;
            this.deadline = deadline;
			log.debug("Job(id={},deadline={},profit={}): this.id → {}", id, deadline, profit, this.id);
            this.profit = profit;
			log.debug("<<< Exiting Job(id={},deadline={},profit={})", id, deadline, profit);
        }
    }

    // Function to print the job sequence
    public static String findJobSequence(ArrayList<Job> jobs, int size) {
		log.debug(">>> Entering findJobSequence(jobs={},size={})", jobs, size);
        Boolean[] slots = new Boolean[size];
        Arrays.fill(slots, Boolean.FALSE);

        int[] result = new int[size];

        // Iterate through jobs to find the optimal job sequence
        for (int i = 0; i < size; i++) {
            for (int j = jobs.get(i).deadline - 1; j >= 0; j--) {
                if (!slots[j]) {
                    result[j] = i;
                    slots[j] = Boolean.TRUE;
                    break;
                }
            }
        }

        // Create a StringBuilder to build the job sequence string
        StringBuilder jobSequenceBuilder = new StringBuilder();
        jobSequenceBuilder.append("Job Sequence: ");
        for (int i = 0; i < jobs.size(); i++) {
            if (slots[i]) {
                jobSequenceBuilder.append(jobs.get(result[i]).id).append(" -> ");
            }
        }

        // Remove the trailing " -> " from the job sequence
        if (jobSequenceBuilder.length() >= 4) {
            jobSequenceBuilder.setLength(jobSequenceBuilder.length() - 4);
			log.debug("findJobSequence(jobs={},size={}): jobSequenceBuilder → {}", jobs, size, jobSequenceBuilder);
        }

        // Return the job sequence as a string
		log.debug("<<< Exiting findJobSequence(jobs={},size={})", jobs, size);
        return jobSequenceBuilder.toString();
    }
}
