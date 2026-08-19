package com.thealgorithms.scheduling;

import java.util.Arrays;
import java.util.Comparator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code HighestResponseRatioNextScheduling} class implements the
 * Highest Response Ratio Next (HRRN) scheduling algorithm.
 * HRRN is a non-preemptive scheduling algorithm that selects the process with
 * the highest response ratio for execution.
 * The response ratio is calculated as:
private static final Logger log = LoggerFactory.getLogger(HighestResponseRatioNextScheduling.class);
 *
 * <pre>
 *     Response Ratio = (waiting time + burst time) / burst time
 * </pre>
 *
 * HRRN is designed to reduce the average waiting time and improve overall
 * system performance by balancing between short and long processes,
 * minimizing process starvation.
 */
public final class HighestResponseRatioNextScheduling {

    private static final int PROCESS_NOT_FOUND = -1;
    private static final double INITIAL_MAX_RESPONSE_RATIO = -1.0;

    private HighestResponseRatioNextScheduling() {
	log.debug(">>> Entering HighestResponseRatioNextScheduling()");
    }

    /**
     * Represents a process in the scheduling algorithm.
     */
    private static class Process {
        String name;
        int arrivalTime;
        int burstTime;
        int turnAroundTime;
        boolean finished;

        Process(String name, int arrivalTime, int burstTime) {
			log.debug(">>> Entering Process(name={},arrivalTime={},burstTime={})", name, arrivalTime, burstTime);
			log.debug("Process(name={},arrivalTime={},burstTime={}): burstTime → {}", name, arrivalTime, burstTime, burstTime);
            this.name = name;
            this.arrivalTime = arrivalTime;
			log.debug("Process(name={},arrivalTime={},burstTime={}): this.name → {}", name, arrivalTime, burstTime, this.name);
            this.burstTime = burstTime;
            this.turnAroundTime = 0;
			log.debug("Process(name={},arrivalTime={},burstTime={}): this.arrivalTime → {}", name, arrivalTime, burstTime, this.arrivalTime);
            this.finished = false;
			log.debug("<<< Exiting Process(name={},arrivalTime={},burstTime={})", name, arrivalTime, burstTime);
        }

        /**
         * Calculates the response ratio for this process.
         *
         * @param currentTime The current time in the scheduling process.
         * @return The response ratio for this process.
         */
        double calculateResponseRatio(int currentTime) {
			log.debug(">>> Entering calculateResponseRatio(currentTime={})", currentTime);
			log.debug("<<< Exiting calculateResponseRatio(currentTime={})", currentTime);
            return (double) (burstTime + currentTime - arrivalTime) / burstTime;
        }
    }

    /**
     * Calculates the Turn Around Time (TAT) for each process.
     *
     * <p>Turn Around Time is calculated as the total time a process spends
     * in the system from arrival to completion. It is the sum of the burst time
     * and the waiting time.</p>
     *
     * @param processNames Array of process names.
     * @param arrivalTimes Array of arrival times corresponding to each process.
     * @param burstTimes Array of burst times for each process.
     * @param noOfProcesses The number of processes.
     * @return An array of Turn Around Times for each process.
     */
    public static int[] calculateTurnAroundTime(final String[] processNames, final int[] arrivalTimes, final int[] burstTimes, final int noOfProcesses) {
		log.debug(">>> Entering calculateTurnAroundTime(processNames=<redacted>,arrivalTimes={},burstTimes={},noOfProcesses={})", arrivalTimes, burstTimes, noOfProcesses);
        int currentTime = 0;
        int[] turnAroundTime = new int[noOfProcesses];
		log.debug("calculateTurnAroundTime(processNames=<redacted>,arrivalTimes={},burstTimes={},noOfProcesses={}): currentTime → {}", arrivalTimes, burstTimes, noOfProcesses, currentTime);
        Process[] processes = new Process[noOfProcesses];

        for (int i = 0; i < noOfProcesses; i++) {
            processes[i] = new Process(processNames[i], arrivalTimes[i], burstTimes[i]);
        }

        Arrays.sort(processes, Comparator.comparingInt(p -> p.arrivalTime));

        int finishedProcessCount = 0;
        while (finishedProcessCount < noOfProcesses) {
            int nextProcessIndex = findNextProcess(processes, currentTime);
			log.debug("calculateTurnAroundTime(processNames=<redacted>,arrivalTimes={},burstTimes={},noOfProcesses={}): nextProcessIndex → {}", arrivalTimes, burstTimes, noOfProcesses, nextProcessIndex);
            if (nextProcessIndex == PROCESS_NOT_FOUND) {
                currentTime++;
                continue;
            }

            Process currentProcess = processes[nextProcessIndex];
            currentTime = Math.max(currentTime, currentProcess.arrivalTime);
            currentProcess.turnAroundTime = currentTime + currentProcess.burstTime - currentProcess.arrivalTime;
			log.debug("calculateTurnAroundTime(processNames=<redacted>,arrivalTimes={},burstTimes={},noOfProcesses={}): currentProcess.turnAroundTime → {}", arrivalTimes, burstTimes, noOfProcesses, currentProcess.turnAroundTime);
            currentTime += currentProcess.burstTime;
            currentProcess.finished = true;
			log.debug("calculateTurnAroundTime(processNames=<redacted>,arrivalTimes={},burstTimes={},noOfProcesses={}): currentProcess.finished → {}", arrivalTimes, burstTimes, noOfProcesses, currentProcess.finished);
            finishedProcessCount++;
        }

        for (int i = 0; i < noOfProcesses; i++) {
            turnAroundTime[i] = processes[i].turnAroundTime;
        }

		log.debug("<<< Exiting calculateTurnAroundTime(processNames=<redacted>,arrivalTimes={},burstTimes={},noOfProcesses={})", arrivalTimes, burstTimes, noOfProcesses);
        return turnAroundTime;
    }

    /**
     * Calculates the Waiting Time (WT) for each process.
     *
     * @param turnAroundTime The Turn Around Times for each process.
     * @param burstTimes The burst times for each process.
     * @return An array of Waiting Times for each process.
     */
    public static int[] calculateWaitingTime(int[] turnAroundTime, int[] burstTimes) {
		log.debug(">>> Entering calculateWaitingTime(turnAroundTime={},burstTimes={})", turnAroundTime, burstTimes);
        int[] waitingTime = new int[turnAroundTime.length];
        for (int i = 0; i < turnAroundTime.length; i++) {
            waitingTime[i] = turnAroundTime[i] - burstTimes[i];
        }
		log.debug("<<< Exiting calculateWaitingTime(turnAroundTime={},burstTimes={})", turnAroundTime, burstTimes);
        return waitingTime;
    }

    /**
     * Finds the next process to be scheduled based on arrival times and the current time.
     *
     * @param processes Array of Process objects.
     * @param currentTime The current time in the scheduling process.
     * @return The index of the next process to be scheduled, or PROCESS_NOT_FOUND if no process is ready.
     */
    private static int findNextProcess(Process[] processes, int currentTime) {
		log.debug(">>> Entering findNextProcess(processes={},currentTime={})", processes, currentTime);
		log.debug("<<< Exiting findNextProcess(processes={},currentTime={})", processes, currentTime);
        return findHighestResponseRatio(processes, currentTime);
    }

    /**
     * Finds the process with the highest response ratio.
     *
     * <p>The response ratio is calculated as:
     * (waiting time + burst time) / burst time
     * where waiting time = current time - arrival time</p>
     *
     * @param processes Array of Process objects.
     * @param currentTime The current time in the scheduling process.
     * @return The index of the process with the highest response ratio, or PROCESS_NOT_FOUND if no process is ready.
     */
    private static int findHighestResponseRatio(Process[] processes, int currentTime) {
		log.debug(">>> Entering findHighestResponseRatio(processes={},currentTime={})", processes, currentTime);
        double maxResponseRatio = INITIAL_MAX_RESPONSE_RATIO;
        int maxIndex = PROCESS_NOT_FOUND;
		log.debug("findHighestResponseRatio(processes={},currentTime={}): maxIndex → {}", processes, currentTime, maxIndex);
		log.debug("findHighestResponseRatio(processes={},currentTime={}): maxResponseRatio → {}", processes, currentTime, maxResponseRatio);

        for (int i = 0; i < processes.length; i++) {
            Process process = processes[i];
            if (!process.finished && process.arrivalTime <= currentTime) {
                double responseRatio = process.calculateResponseRatio(currentTime);
				log.debug("findHighestResponseRatio(processes={},currentTime={}): responseRatio → {}", processes, currentTime, responseRatio);
                if (responseRatio > maxResponseRatio) {
                    maxResponseRatio = responseRatio;
                    maxIndex = i;
                }
            }
        }
		log.debug("<<< Exiting findHighestResponseRatio(processes={},currentTime={})", processes, currentTime);
        return maxIndex;
    }
}
