package com.thealgorithms.scheduling;

import com.thealgorithms.devutils.entities.ProcessDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Preemptive Priority Scheduling Algorithm
 *
 * @author [Bama Charan Chhandogi](https://www.github.com/BamaCharanChhandogi)
 */
public class PreemptivePriorityScheduling {
	private static final Logger log = LoggerFactory.getLogger(PreemptivePriorityScheduling.class);
    protected final List<ProcessDetails> processes;
    protected final List<String> ganttChart;

    public PreemptivePriorityScheduling(Collection<ProcessDetails> processes) {
		log.debug(">>> Entering PreemptivePriorityScheduling(processes={})", processes);
        this.processes = new ArrayList<>(processes);
        this.ganttChart = new ArrayList<>();
		log.debug("<<< Exiting PreemptivePriorityScheduling(processes={})", processes);
    }

    public void scheduleProcesses() {
		log.debug(">>> Entering scheduleProcesses()");
        PriorityQueue<ProcessDetails> readyQueue = new PriorityQueue<>(Comparator.comparingInt(ProcessDetails::getPriority).reversed().thenComparingInt(ProcessDetails::getArrivalTime));

		log.debug("scheduleProcesses(): readyQueue → {}", readyQueue);
        int currentTime = 0;
        List<ProcessDetails> arrivedProcesses = new ArrayList<>();
		log.debug("scheduleProcesses(): arrivedProcesses → {}", arrivedProcesses);

        while (!processes.isEmpty() || !readyQueue.isEmpty()) {
            updateArrivedProcesses(currentTime, arrivedProcesses);
            readyQueue.addAll(arrivedProcesses);
            arrivedProcesses.clear();

            if (!readyQueue.isEmpty()) {
                ProcessDetails currentProcess = readyQueue.poll();
                ganttChart.add(currentProcess.getProcessId());
                currentProcess.setBurstTime(currentProcess.getBurstTime() - 1);
				log.debug("scheduleProcesses(): currentProcess → {}", currentProcess);

                if (currentProcess.getBurstTime() > 0) {
                    readyQueue.add(currentProcess);
                }
            } else {
                ganttChart.add("Idle");
            }

            currentTime++;
        }
		log.debug("<<< Exiting scheduleProcesses()");
    }

    private void updateArrivedProcesses(int currentTime, List<ProcessDetails> arrivedProcesses) {
		log.debug(">>> Entering updateArrivedProcesses(currentTime={},arrivedProcesses={})", currentTime, arrivedProcesses);
        processes.removeIf(process -> {
            if (process.getArrivalTime() <= currentTime) {
                arrivedProcesses.add(process);
                return true;
            }
		log.debug("<<< Exiting updateArrivedProcesses(currentTime={},arrivedProcesses={})", currentTime, arrivedProcesses);
            return false;
        });
    }
}
