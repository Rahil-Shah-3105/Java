package com.thealgorithms.scheduling;

import java.util.LinkedList;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * AgingScheduling is an algorithm designed to prevent starvation
 * by gradually increasing the priority of waiting tasks.
 * The longer a process waits, the higher its priority becomes.
 *
 * Use Case: Useful in systems with mixed workloads to avoid
 * lower-priority tasks being starved by higher-priority tasks.
 *
 * @author Hardvan
 */
public final class AgingScheduling {
private static final Logger log = LoggerFactory.getLogger(AgingScheduling.class);

    static class Task {
        String name;
        int waitTime;
        int priority;

        Task(String name, int priority) {
			log.debug(">>> Entering Task(name={},priority={})", name, priority);
			log.debug("Task(name={},priority={}): priority → {}", name, priority, priority);
            this.name = name;
            this.priority = priority;
			log.debug("Task(name={},priority={}): this.name → {}", name, priority, this.name);
            this.waitTime = 0;
			log.debug("<<< Exiting Task(name={},priority={})", name, priority);
        }
    }

    private final Queue<Task> taskQueue;

    public AgingScheduling() {
		log.debug(">>> Entering AgingScheduling()");
        taskQueue = new LinkedList<>();
		log.debug("<<< Exiting AgingScheduling()");
    }

    /**
     * Adds a task to the scheduler with a given priority.
     *
     * @param name name of the task
     * @param priority priority of the task
     */
    public void addTask(String name, int priority) {
		log.debug(">>> Entering addTask(name={},priority={})", name, priority);
        taskQueue.offer(new Task(name, priority));
		log.debug("<<< Exiting addTask(name={},priority={})", name, priority);
    }

    /**
     * Schedules the next task based on the priority and wait time.
     * The priority of a task increases with the time it spends waiting.
     *
     * @return name of the next task to be executed
     */
    public String scheduleNext() {
		log.debug(">>> Entering scheduleNext()");
        if (taskQueue.isEmpty()) {
            return null;
        }
        Task nextTask = taskQueue.poll();
		log.debug("scheduleNext(): nextTask → {}", nextTask);
        nextTask.waitTime++;
        nextTask.priority += nextTask.waitTime;
        taskQueue.offer(nextTask);
		log.debug("<<< Exiting scheduleNext()");
        return nextTask.name;
    }
}
