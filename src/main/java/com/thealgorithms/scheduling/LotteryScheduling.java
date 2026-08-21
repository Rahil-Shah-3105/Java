package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The LotteryScheduling class implements the Lottery Scheduling algorithm, which is
 * a probabilistic CPU scheduling algorithm. Processes are assigned tickets, and
 * the CPU is allocated to a randomly selected process based on ticket count.
 * Processes with more tickets have a higher chance of being selected.
 */
public final class LotteryScheduling {
	private static final Logger log = LoggerFactory.getLogger(LotteryScheduling.class);
    private LotteryScheduling() {
	log.debug(">>> Entering LotteryScheduling()");
    }

    private List<Process> processes;
    private Random random;

    /**
     * Constructs a LotteryScheduling object with the provided list of processes.
     *
     * @param processes List of processes to be scheduled using Lottery Scheduling.
     */
    public LotteryScheduling(final List<Process> processes) {
        this.processes = processes;
        this.random = new Random();
    }

    /**
     * Constructs a LotteryScheduling object with the provided list of processes and a Random object.
     *
     * @param processes List of processes to be scheduled using Lottery Scheduling.
     * @param random    Random object used for generating random numbers.
     */
    public LotteryScheduling(final List<Process> processes, Random random) {
        this.processes = processes;
        this.random = random;
    }

    /**
     * Schedules the processes using the Lottery Scheduling algorithm.
     * Each process is assigned a certain number of tickets, and the algorithm randomly
     * selects a process to execute based on ticket count. The method calculates the
     * waiting time and turnaround time for each process and simulates their execution.
     */
    public List<Process> scheduleProcesses() {
		log.debug(">>> Entering scheduleProcesses()");
        int totalTickets = processes.stream().mapToInt(Process::getTickets).sum();
        int currentTime = 0;
		log.debug("scheduleProcesses(): totalTickets → {}", totalTickets);
        List<Process> executedProcesses = new ArrayList<>();
		log.debug("scheduleProcesses(): executedProcesses → {}", executedProcesses);

        while (!processes.isEmpty()) {
            int winningTicket = random.nextInt(totalTickets) + 1;
			log.debug("scheduleProcesses(): winningTicket → {}", winningTicket);
            Process selectedProcess = selectProcessByTicket(winningTicket);

            if (selectedProcess == null) {
                // This should not happen in normal circumstances, but we'll handle it just in case
                System.err.println("Error: No process selected. Recalculating total tickets.");
                totalTickets = processes.stream().mapToInt(Process::getTickets).sum();
                continue;
            }

            selectedProcess.setWaitingTime(currentTime);
			log.debug("scheduleProcesses(): selectedProcess → {}", selectedProcess);
            currentTime += selectedProcess.getBurstTime();
            selectedProcess.setTurnAroundTime(selectedProcess.getWaitingTime() + selectedProcess.getBurstTime());

            executedProcesses.add(selectedProcess);
            processes.remove(selectedProcess);

            totalTickets = processes.stream().mapToInt(Process::getTickets).sum();
        }

		log.debug("<<< Exiting scheduleProcesses()");
        return executedProcesses;
    }

    /**
     * Selects a process based on a winning ticket. The method iterates over the
     * list of processes, and as the ticket sum accumulates, it checks if the
     * current process holds the winning ticket.
     *
     * @param winningTicket The randomly generated ticket number that determines the selected process.
     * @return The process associated with the winning ticket.
     */
    private Process selectProcessByTicket(int winningTicket) {
		log.debug(">>> Entering selectProcessByTicket(winningTicket={})", winningTicket);
        int ticketSum = 0;
        for (Process process : processes) {
            ticketSum += process.getTickets();
            if (ticketSum >= winningTicket) {
                return process;
            }
        }
		log.debug("<<< Exiting selectProcessByTicket(winningTicket={})", winningTicket);
        return null;
    }

    /**
     * The Process class represents a process in the scheduling system. Each process has
     * an ID, burst time (CPU time required for execution), number of tickets (used in
     * lottery selection), waiting time, and turnaround time.
     */
    public static class Process {
        private String processId;
        private int burstTime;
        private int tickets;
        private int waitingTime;
        private int turnAroundTime;

        public Process(String processId, int burstTime, int tickets) {
			log.debug(">>> Entering Process(processId={},burstTime={},tickets={})", processId, burstTime, tickets);
			log.debug("Process(processId={},burstTime={},tickets={}): burstTime → {}", processId, burstTime, tickets, burstTime);
            this.processId = processId;
            this.burstTime = burstTime;
			log.debug("Process(processId={},burstTime={},tickets={}): this.processId → {}", processId, burstTime, tickets, this.processId);
            this.tickets = tickets;
			log.debug("<<< Exiting Process(processId={},burstTime={},tickets={})", processId, burstTime, tickets);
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

        public int getTickets() {
			log.debug(">>> Entering getTickets()");
			log.debug("<<< Exiting getTickets()");
            return tickets;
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
