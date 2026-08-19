package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * ProportionalFairScheduling allocates resources to processes based on their
 * proportional weight or importance. It aims to balance fairness with
 * priority, ensuring that higher-weight processes receive a larger share of resources.
 *
 * Use Case: Network bandwidth allocation in cellular networks (4G/5G),
 * where devices receive a proportional share of bandwidth.
 *
 * @author Hardvan
 */
public final class ProportionalFairScheduling {
private static final Logger log = LoggerFactory.getLogger(ProportionalFairScheduling.class);

    static class Process {
        String name;
        int weight;
        int allocatedResources;

        Process(String name, int weight) {
			log.debug(">>> Entering Process(name={},weight={})", name, weight);
			log.debug("Process(name={},weight={}): weight → {}", name, weight, weight);
            this.name = name;
            this.weight = weight;
			log.debug("Process(name={},weight={}): this.name → {}", name, weight, this.name);
            this.allocatedResources = 0;
			log.debug("<<< Exiting Process(name={},weight={})", name, weight);
        }
    }

    private final List<Process> processes;

    public ProportionalFairScheduling() {
		log.debug(">>> Entering ProportionalFairScheduling()");
        processes = new ArrayList<>();
		log.debug("<<< Exiting ProportionalFairScheduling()");
    }

    public void addProcess(String name, int weight) {
		log.debug(">>> Entering addProcess(name={},weight={})", name, weight);
        processes.add(new Process(name, weight));
		log.debug("<<< Exiting addProcess(name={},weight={})", name, weight);
    }

    public void allocateResources(int totalResources) {
		log.debug(">>> Entering allocateResources(totalResources={})", totalResources);
        int totalWeight = processes.stream().mapToInt(p -> p.weight).sum();
        for (Process process : processes) {
			log.debug("allocateResources(totalResources={}): totalWeight → {}", totalResources, totalWeight);
            process.allocatedResources = (int) ((double) process.weight / totalWeight * totalResources);
        }
		log.debug("<<< Exiting allocateResources(totalResources={})", totalResources);
    }

    public List<String> getAllocatedResources() {
		log.debug(">>> Entering getAllocatedResources()");
        List<String> allocation = new ArrayList<>();
        for (Process process : processes) {
			log.debug("getAllocatedResources(): allocation → {}", allocation);
            allocation.add(process.name + ": " + process.allocatedResources);
        }
		log.debug("<<< Exiting getAllocatedResources()");
        return allocation;
    }
}
