package com.thealgorithms.greedyalgorithms;

import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MinimizingLateness {
	private static final Logger log = LoggerFactory.getLogger(MinimizingLateness.class);
    private MinimizingLateness() {
	log.debug(">>> Entering MinimizingLateness()");
    }

    public static class Job {
        String jobName;
        int startTime = 0;
        int lateness = 0;
        int processingTime;
        int deadline;

        public Job(String jobName, int processingTime, int deadline) {
			log.debug(">>> Entering Job(jobName={},processingTime={},deadline={})", jobName, processingTime, deadline);
			log.debug("Job(jobName={},processingTime={},deadline={}): processingTime → {}", jobName, processingTime, deadline, processingTime);
            this.jobName = jobName;
            this.processingTime = processingTime;
			log.debug("Job(jobName={},processingTime={},deadline={}): this.jobName → {}", jobName, processingTime, deadline, this.jobName);
            this.deadline = deadline;
			log.debug("<<< Exiting Job(jobName={},processingTime={},deadline={})", jobName, processingTime, deadline);
        }

        public static Job of(String jobName, int processingTime, int deadline) {
			log.debug(">>> Entering of(jobName={},processingTime={},deadline={})", jobName, processingTime, deadline);
            return new Job(jobName, processingTime, deadline);
        }

        @Override
        public String toString() {
			log.debug(">>> Entering toString()");
			log.debug("<<< Exiting toString()");
            return String.format("%s, startTime: %d, endTime: %d, lateness: %d", jobName, startTime, processingTime + startTime, lateness);
        }
    }

    static void calculateLateness(Job... jobs) {
	log.debug(">>> Entering calculateLateness(jobs={})", jobs);

        // sort the jobs based on their deadline
        Arrays.sort(jobs, (a, b) -> a.deadline - b.deadline);

        int startTime = 0;

        for (Job job : jobs) {
            job.startTime = startTime;
			log.debug("calculateLateness(jobs={}): job.startTime → {}", jobs, job.startTime);
            startTime += job.processingTime;
            job.lateness = Math.max(0, startTime - job.deadline); // if the job finishes before deadline the lateness is 0
        }
		log.debug("<<< Exiting calculateLateness(jobs={})", jobs);
    }
}
