package com.thealgorithms.scheduling;

import com.thealgorithms.devutils.entities.ProcessDetails;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Non-pre-emptive First Come First Serve scheduling. This can be understood here -
 * https://www.scaler.com/topics/first-come-first-serve/
 */
public class FCFSScheduling {
private static final Logger log = LoggerFactory.getLogger(FCFSScheduling.class);

    private List<ProcessDetails> processes;

    FCFSScheduling(final List<ProcessDetails> processes) {
		log.debug(">>> Entering FCFSScheduling(processes={})", processes);
        this.processes = processes;
		log.debug("<<< Exiting FCFSScheduling(processes={})", processes);
    }

    public void scheduleProcesses() {
		log.debug(">>> Entering scheduleProcesses()");
        evaluateWaitingTime();
        evaluateTurnAroundTime();
		log.debug("<<< Exiting scheduleProcesses()");
    }

    private void evaluateWaitingTime() {
		log.debug(">>> Entering evaluateWaitingTime()");
        int processesNumber = processes.size();

		log.debug("evaluateWaitingTime(): processesNumber → {}", processesNumber);
        if (processesNumber == 0) {
            return;
        }

        int waitingTime = 0;
		log.debug("evaluateWaitingTime(): waitingTime → {}", waitingTime);
        int burstTime = processes.get(0).getBurstTime();
		log.debug("evaluateWaitingTime(): burstTime → {}", burstTime);

        processes.get(0).setWaitingTime(waitingTime); // for the first process, waiting time will be 0.

        for (int i = 1; i < processesNumber; i++) {
            processes.get(i).setWaitingTime(waitingTime + burstTime);
            waitingTime = processes.get(i).getWaitingTime();
            burstTime = processes.get(i).getBurstTime();
        }
		log.debug("<<< Exiting evaluateWaitingTime()");
    }

    private void evaluateTurnAroundTime() {
		log.debug(">>> Entering evaluateTurnAroundTime()");
        for (final var process : processes) {
            process.setTurnAroundTimeTime(process.getBurstTime() + process.getWaitingTime());
        }
		log.debug("<<< Exiting evaluateTurnAroundTime()");
    }
}
