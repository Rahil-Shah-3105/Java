package com.thealgorithms.scheduling;

import com.thealgorithms.devutils.entities.ProcessDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Shortest Job First (SJF) Scheduling Algorithm:
 * Executes processes with the shortest burst time first among the ones that have arrived.
 */
public class SJFScheduling {
	private static final Logger log = LoggerFactory.getLogger(SJFScheduling.class);
    private final List<ProcessDetails> processes;
    private final List<String> schedule;

    public SJFScheduling(final List<ProcessDetails> processes) {
		log.debug(">>> Entering SJFScheduling(processes={})", processes);
        this.processes = new ArrayList<>(processes);
		log.debug("SJFScheduling(processes={}): processes → {}", processes, processes);
        this.schedule = new ArrayList<>();
		log.debug("SJFScheduling(processes={}): schedule → {}", processes, schedule);
        sortProcessesByArrivalTime(this.processes);
		log.debug("<<< Exiting SJFScheduling(processes={})", processes);
    }

    private static void sortProcessesByArrivalTime(List<ProcessDetails> processes) {
		log.debug(">>> Entering sortProcessesByArrivalTime(processes={})", processes);
        processes.sort(Comparator.comparingInt(ProcessDetails::getArrivalTime));
		log.debug("<<< Exiting sortProcessesByArrivalTime(processes={})", processes);
    }

    /**
     * Executes the SJF scheduling algorithm and builds the execution order.
     */
    public void scheduleProcesses() {
		log.debug(">>> Entering scheduleProcesses()");
        List<ProcessDetails> ready = new ArrayList<>();
        int size = processes.size();
		log.debug("scheduleProcesses(): size → {}", size);
		log.debug("scheduleProcesses(): ready → {}", ready);
        int time = 0;
        int executed = 0;

        Iterator<ProcessDetails> processIterator = processes.iterator();
		log.debug("scheduleProcesses(): processIterator → {}", processIterator);

        // This will track the next process to be checked for arrival time
        ProcessDetails nextProcess = null;
		log.debug("scheduleProcesses(): nextProcess → {}", nextProcess);
        if (processIterator.hasNext()) {
            nextProcess = processIterator.next();
        }

        while (executed < size) {
            // Load all processes that have arrived by current time
            while (nextProcess != null && nextProcess.getArrivalTime() <= time) {
                ready.add(nextProcess);
                if (processIterator.hasNext()) {
                    nextProcess = processIterator.next();
                } else {
                    nextProcess = null;
                }
            }

            ProcessDetails running = findShortestJob(ready);
			log.debug("scheduleProcesses(): running → {}", running);
            if (running == null) {
                time++;
            } else {
                time += running.getBurstTime();
                schedule.add(running.getProcessId());
                ready.remove(running);
                executed++;
            }
        }
		log.debug("<<< Exiting scheduleProcesses()");
    }

    /**
     * Finds the process with the shortest job of all the ready processes (based on  a process
     * @param readyProcesses an array list of ready processes
     * @return returns the process' with the shortest burst time OR NULL if there are no ready
     *     processes
     */
    private ProcessDetails findShortestJob(Collection<ProcessDetails> readyProcesses) {
		log.debug(">>> Entering findShortestJob(readyProcesses={})", readyProcesses);
		log.debug("<<< Exiting findShortestJob(readyProcesses={})", readyProcesses);
        return readyProcesses.stream().min(Comparator.comparingInt(ProcessDetails::getBurstTime)).orElse(null);
    }

    /**
     * Returns the computed schedule after calling scheduleProcesses().
     */
    public List<String> getSchedule() {
		log.debug(">>> Entering getSchedule()");
		log.debug("<<< Exiting getSchedule()");
        return schedule;
    }

    public List<ProcessDetails> getProcesses() {
		log.debug(">>> Entering getProcesses()");
		log.debug("<<< Exiting getProcesses()");
        return List.copyOf(processes);
    }
}
