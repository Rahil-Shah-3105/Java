package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * SlackTimeScheduling is an algorithm that prioritizes tasks based on their
 * slack time, which is defined as the difference between the task's deadline
 * and the time required to execute it. Tasks with less slack time are prioritized.
 *
 * Use Case: Real-time systems with hard deadlines, such as robotics or embedded systems.
 *
 * @author Hardvan
 */
public class SlackTimeScheduling {
private static final Logger log = LoggerFactory.getLogger(SlackTimeScheduling.class);

    static class Task {
        String name;
        int executionTime;
        int deadline;

        Task(String name, int executionTime, int deadline) {
			log.debug(">>> Entering Task(name={},executionTime={},deadline={})", name, executionTime, deadline);
			log.debug("Task(name={},executionTime={},deadline={}): executionTime → {}", name, executionTime, deadline, executionTime);
            this.name = name;
            this.executionTime = executionTime;
			log.debug("Task(name={},executionTime={},deadline={}): this.name → {}", name, executionTime, deadline, this.name);
            this.deadline = deadline;
			log.debug("<<< Exiting Task(name={},executionTime={},deadline={})", name, executionTime, deadline);
        }

        int getSlackTime() {
			log.debug(">>> Entering getSlackTime()");
            return deadline - executionTime;
        }
    }

    private final List<Task> tasks;

    public SlackTimeScheduling() {
		log.debug(">>> Entering SlackTimeScheduling()");
        tasks = new ArrayList<>();
		log.debug("<<< Exiting SlackTimeScheduling()");
    }

    /**
     * Adds a task to the scheduler.
     *
     * @param name          the name of the task
     * @param executionTime the time required to execute the task
     * @param deadline      the deadline by which the task must be completed
     */
    public void addTask(String name, int executionTime, int deadline) {
		log.debug(">>> Entering addTask(name={},executionTime={},deadline={})", name, executionTime, deadline);
        tasks.add(new Task(name, executionTime, deadline));
		log.debug("<<< Exiting addTask(name={},executionTime={},deadline={})", name, executionTime, deadline);
    }

    /**
     * Schedules the tasks based on their slack time.
     *
     * @return the order in which the tasks should be executed
     */
    public List<String> scheduleTasks() {
		log.debug(">>> Entering scheduleTasks()");
        tasks.sort(Comparator.comparingInt(Task::getSlackTime));
        List<String> scheduledOrder = new ArrayList<>();
		log.debug("scheduleTasks(): scheduledOrder → {}", scheduledOrder);
        for (Task task : tasks) {
            scheduledOrder.add(task.name);
        }
		log.debug("<<< Exiting scheduleTasks()");
        return scheduledOrder;
    }
}
