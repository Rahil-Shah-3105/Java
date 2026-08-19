package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * GangScheduling groups related tasks (gangs) to run simultaneously on multiple processors.
 * All tasks in a gang are executed together or not at all.
 *
 * Use Case: Parallel computing environments where multiple threads of a program
 * need to run concurrently for optimal performance.
 *
 * @author Hardvan
 */
public final class GangScheduling {
private static final Logger log = LoggerFactory.getLogger(GangScheduling.class);

    static class Gang {
        String name;
        List<String> tasks;

        Gang(String name) {
			log.debug(">>> Entering Gang(name={})", name);
            this.name = name;
			log.debug("Gang(name={}): this.name → {}", name, this.name);
            this.tasks = new ArrayList<>();
			log.debug("<<< Exiting Gang(name={})", name);
        }

        void addTask(String task) {
			log.debug(">>> Entering addTask(task={})", task);
            tasks.add(task);
			log.debug("<<< Exiting addTask(task={})", task);
        }

        List<String> getTasks() {
			log.debug(">>> Entering getTasks()");
			log.debug("<<< Exiting getTasks()");
            return tasks;
        }
    }

    private final Map<String, Gang> gangs;

    public GangScheduling() {
		log.debug(">>> Entering GangScheduling()");
        gangs = new HashMap<>();
		log.debug("<<< Exiting GangScheduling()");
    }

    public void addGang(String gangName) {
		log.debug(">>> Entering addGang(gangName={})", gangName);
        gangs.putIfAbsent(gangName, new Gang(gangName));
		log.debug("<<< Exiting addGang(gangName={})", gangName);
    }

    public void addTaskToGang(String gangName, String task) {
		log.debug(">>> Entering addTaskToGang(gangName={},task={})", gangName, task);
        Gang gang = gangs.get(gangName);
        if (gang != null) {
			log.debug("addTaskToGang(gangName={},task={}): gang → {}", gangName, task, gang);
            gang.addTask(task);
        }
		log.debug("<<< Exiting addTaskToGang(gangName={},task={})", gangName, task);
    }

    public Map<String, List<String>> getGangSchedules() {
		log.debug(">>> Entering getGangSchedules()");
        Map<String, List<String>> schedules = new HashMap<>();
        for (Gang gang : gangs.values()) {
            schedules.put(gang.name, gang.getTasks());
        }
		log.debug("<<< Exiting getGangSchedules()");
        return schedules;
    }
}
