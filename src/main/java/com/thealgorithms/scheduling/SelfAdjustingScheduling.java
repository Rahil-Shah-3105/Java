package com.thealgorithms.scheduling;

import java.util.PriorityQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * SelfAdjustingScheduling is an algorithm where tasks dynamically adjust
 * their priority based on real-time feedback, such as wait time and CPU usage.
 * Tasks that wait longer will automatically increase their priority,
 * allowing for better responsiveness and fairness in task handling.
 *
 * Use Case: Real-time systems that require dynamic prioritization
 * of tasks to maintain system responsiveness and fairness.
 *
 * @author Hardvan
 */
public final class SelfAdjustingScheduling {
private static final Logger log = LoggerFactory.getLogger(SelfAdjustingScheduling.class);

    private static class Task implements Comparable<Task> {
        String name;
        int waitTime;
        int priority;

        Task(String name, int priority) {
			log.debug(">>> Entering Task(name={},priority={})", name, priority);
            this.name = name;
			log.debug("Task(name={},priority={}): this.name → {}", name, priority, this.name);
            this.waitTime = 0;
            this.priority = priority;
			log.debug("<<< Exiting Task(name={},priority={})", name, priority);
        }

        void incrementWaitTime() {
			log.debug(">>> Entering incrementWaitTime()");
			log.debug("incrementWaitTime(): priority → {}", priority);
            waitTime++;
            priority = priority + waitTime;
			log.debug("<<< Exiting incrementWaitTime()");
        }

        @Override
        public int compareTo(Task other) {
			log.debug(">>> Entering compareTo(other={})", other);
			log.debug("<<< Exiting compareTo(other={})", other);
            return Integer.compare(this.priority, other.priority);
        }
    }

    private final PriorityQueue<Task> taskQueue;

    public SelfAdjustingScheduling() {
		log.debug(">>> Entering SelfAdjustingScheduling()");
        taskQueue = new PriorityQueue<>();
		log.debug("<<< Exiting SelfAdjustingScheduling()");
    }

    public void addTask(String name, int priority) {
		log.debug(">>> Entering addTask(name={},priority={})", name, priority);
        taskQueue.offer(new Task(name, priority));
		log.debug("<<< Exiting addTask(name={},priority={})", name, priority);
    }

    public String scheduleNext() {
		log.debug(">>> Entering scheduleNext()");
        if (taskQueue.isEmpty()) {
            return null;
        }
        Task nextTask = taskQueue.poll();
		log.debug("scheduleNext(): nextTask → {}", nextTask);
        nextTask.incrementWaitTime();
        taskQueue.offer(nextTask);
		log.debug("<<< Exiting scheduleNext()");
        return nextTask.name;
    }

    public boolean isEmpty() {
		log.debug(">>> Entering isEmpty()");
		log.debug("<<< Exiting isEmpty()");
        return taskQueue.isEmpty();
    }
}
