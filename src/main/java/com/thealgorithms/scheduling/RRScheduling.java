package com.thealgorithms.scheduling;

import com.thealgorithms.devutils.entities.ProcessDetails;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Md Asif Joardar
 * The Round-robin scheduling algorithm is a kind of preemptive First come, First Serve CPU
 * Scheduling algorithm. This can be understood here -
 * https://www.scaler.com/topics/round-robin-scheduling-in-os/
 */

public class RRScheduling {
	private static final Logger log = LoggerFactory.getLogger(RRScheduling.class);
    private List<ProcessDetails> processes;
    private int quantumTime;

    RRScheduling(final List<ProcessDetails> processes, int quantumTime) {
		log.debug(">>> Entering RRScheduling(processes={},quantumTime={})", processes, quantumTime);
        this.processes = processes;
		log.debug("RRScheduling(processes={},quantumTime={}): this.processes → {}", processes, quantumTime, this.processes);
        this.quantumTime = quantumTime;
		log.debug("<<< Exiting RRScheduling(processes={},quantumTime={})", processes, quantumTime);
    }

    public void scheduleProcesses() {
		log.debug(">>> Entering scheduleProcesses()");
        evaluateTurnAroundTime();
        evaluateWaitingTime();
		log.debug("<<< Exiting scheduleProcesses()");
    }

    private void evaluateTurnAroundTime() {
		log.debug(">>> Entering evaluateTurnAroundTime()");
        int processesNumber = processes.size();

		log.debug("evaluateTurnAroundTime(): processesNumber → {}", processesNumber);
        if (processesNumber == 0) {
            return;
        }

        Queue<Integer> queue = new LinkedList<>();
		log.debug("evaluateTurnAroundTime(): queue → {}", queue);
        queue.add(0);
        int currentTime = 0; // keep track of the time
		log.debug("evaluateTurnAroundTime(): currentTime → {}", currentTime);
        int completed = 0;
        int[] mark = new int[processesNumber];
        Arrays.fill(mark, 0);
        mark[0] = 1;

        // a copy of burst time to store the remaining burst time
        int[] remainingBurstTime = new int[processesNumber];
        for (int i = 0; i < processesNumber; i++) {
            remainingBurstTime[i] = processes.get(i).getBurstTime();
        }

        while (completed != processesNumber) {
            int index = queue.poll();

            if (remainingBurstTime[index] == processes.get(index).getBurstTime()) {
                currentTime = Math.max(currentTime, processes.get(index).getArrivalTime());
            }

            if (remainingBurstTime[index] - quantumTime > 0) {
                remainingBurstTime[index] -= quantumTime;
                currentTime += quantumTime;
            } else {
                currentTime += remainingBurstTime[index];
                processes.get(index).setTurnAroundTimeTime(currentTime - processes.get(index).getArrivalTime());
                completed++;
                remainingBurstTime[index] = 0;
            }

            // If some process has arrived when this process was executing, insert them into the
            // queue.
            for (int i = 1; i < processesNumber; i++) {
                if (remainingBurstTime[i] > 0 && processes.get(i).getArrivalTime() <= currentTime && mark[i] == 0) {
                    mark[i] = 1;
                    queue.add(i);
                }
            }

            // If the current process has burst time remaining, push the process into the queue
            // again.
            if (remainingBurstTime[index] > 0) {
                queue.add(index);
            }

            // If the queue is empty, pick the first process from the list that is not completed.
            if (queue.isEmpty()) {
                for (int i = 1; i < processesNumber; i++) {
                    if (remainingBurstTime[i] > 0) {
                        mark[i] = 1;
                        queue.add(i);
                        break;
                    }
                }
            }
        }
		log.debug("<<< Exiting evaluateTurnAroundTime()");
    }

    private void evaluateWaitingTime() {
		log.debug(">>> Entering evaluateWaitingTime()");
        for (final var process : processes) {
            process.setWaitingTime(process.getTurnAroundTimeTime() - process.getBurstTime());
        }
		log.debug("<<< Exiting evaluateWaitingTime()");
    }
}
