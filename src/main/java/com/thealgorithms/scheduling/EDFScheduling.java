package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The Earliest Deadline First (EDF) Scheduling class implements a dynamic scheduling algorithm.
 * It assigns the CPU to processes with the earliest deadlines, ensuring that deadlines are met if possible.
 * This scheduling algorithm is ideal for real-time systems where meeting deadlines is critical.
 */
public final class EDFScheduling {
	private static final Logger log = LoggerFactory.getLogger(EDFScheduling.class);
    private EDFScheduling() {
	log.debug(">>> Entering EDFScheduling()");
    }

    private List<Process> processes;

    /**
     * Constructs an EDFScheduling object with a list of processes.
     *
     * @param processes List of processes to be scheduled.
     */
    public EDFScheduling(final List<Process> processes) {
        this.processes = processes;
    }

    /**
     * Schedules the processes using Earliest Deadline First (EDF) scheduling.
     * Processes are sorted by their deadlines, and the method simulates their execution.
     * It calculates the waiting time and turnaround time for each process.
     *
     * @return List of processes after they have been executed in order of earliest deadline first.
     */
    public List<Process> scheduleProcesses() {
		log.debug(">>> Entering scheduleProcesses()");
        processes.sort(Comparator.comparingInt(Process::getDeadline));

        int currentTime = 0;
        List<Process> executedProcesses = new ArrayList<>();
		log.debug("scheduleProcesses(): executedProcesses → {}", executedProcesses);

        for (Process process : processes) {
            process.setWaitingTime(currentTime);
            currentTime += process.getBurstTime();
            process.setTurnAroundTime(process.getWaitingTime() + process.getBurstTime());

            if (currentTime > process.getDeadline()) {
                System.out.println("Warning: Process " + process.getProcessId() + " missed its deadline.");
            }

            executedProcesses.add(process);
        }

		log.debug("<<< Exiting scheduleProcesses()");
        return executedProcesses;
    }

    /**
     * The Process class represents a process with an ID, burst time, deadline, waiting time, and turnaround time.
     */
    public static class Process {
        private String processId;
        private int burstTime;
        private int deadline;
        private int waitingTime;
        private int turnAroundTime;

        public Process(String processId, int burstTime, int deadline) {
			log.debug(">>> Entering Process(processId={},burstTime={},deadline={})", processId, burstTime, deadline);
			log.debug("Process(processId={},burstTime={},deadline={}): burstTime → {}", processId, burstTime, deadline, burstTime);
            this.processId = processId;
            this.burstTime = burstTime;
			log.debug("Process(processId={},burstTime={},deadline={}): this.processId → {}", processId, burstTime, deadline, this.processId);
            this.deadline = deadline;
			log.debug("<<< Exiting Process(processId={},burstTime={},deadline={})", processId, burstTime, deadline);
        }

        public String getProcessId() {
			log.debug(">>> Entering getProcessId()");
            return processId;
        }

        public int getBurstTime() {
			log.debug(">>> Entering getBurstTime()");
			log.debug("<<< Exiting getBurstTime()");
            return burstTime;
        }

        public int getDeadline() {
			log.debug(">>> Entering getDeadline()");
			log.debug("<<< Exiting getDeadline()");
            return deadline;
        }

        public int getWaitingTime() {
			log.debug(">>> Entering getWaitingTime()");
			log.debug("<<< Exiting getWaitingTime()");
            return waitingTime;
        }

        public void setWaitingTime(int waitingTime) {
			log.debug(">>> Entering setWaitingTime(waitingTime={})", waitingTime);
            this.waitingTime = waitingTime;
			log.debug("<<< Exiting setWaitingTime(waitingTime={})", waitingTime);
        }

        public int getTurnAroundTime() {
			log.debug(">>> Entering getTurnAroundTime()");
			log.debug("<<< Exiting getTurnAroundTime()");
            return turnAroundTime;
        }

        public void setTurnAroundTime(int turnAroundTime) {
			log.debug(">>> Entering setTurnAroundTime(turnAroundTime={})", turnAroundTime);
            this.turnAroundTime = turnAroundTime;
			log.debug("<<< Exiting setTurnAroundTime(turnAroundTime={})", turnAroundTime);
        }
    }
}
