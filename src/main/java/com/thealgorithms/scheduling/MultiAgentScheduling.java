package com.thealgorithms.scheduling;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * MultiAgentScheduling assigns tasks to different autonomous agents
 * who independently decide the execution order of their assigned tasks.
 * The focus is on collaboration between agents to optimize the overall schedule.
 *
 * Use Case: Distributed scheduling in decentralized systems like IoT networks.
 *
 * @author Hardvan
 */
public class MultiAgentScheduling {
private static final Logger log = LoggerFactory.getLogger(MultiAgentScheduling.class);

    static class Agent {
        String name;
        List<String> tasks;

        Agent(String name) {
			log.debug(">>> Entering Agent(name={})", name);
            this.name = name;
			log.debug("Agent(name={}): this.name → {}", name, this.name);
            this.tasks = new ArrayList<>();
			log.debug("<<< Exiting Agent(name={})", name);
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

    private final Map<String, Agent> agents;

    public MultiAgentScheduling() {
		log.debug(">>> Entering MultiAgentScheduling()");
        agents = new HashMap<>();
		log.debug("<<< Exiting MultiAgentScheduling()");
    }

    public void addAgent(String agentName) {
		log.debug(">>> Entering addAgent(agentName={})", agentName);
        agents.putIfAbsent(agentName, new Agent(agentName));
		log.debug("<<< Exiting addAgent(agentName={})", agentName);
    }

    /**
     * Assign a task to a specific agent.
     *
     * @param agentName the name of the agent
     * @param task      the task to be assigned
     */
    public void assignTask(String agentName, String task) {
		log.debug(">>> Entering assignTask(agentName={},task={})", agentName, task);
        Agent agent = agents.get(agentName);
        if (agent != null) {
			log.debug("assignTask(agentName={},task={}): agent → {}", agentName, task, agent);
            agent.addTask(task);
        }
		log.debug("<<< Exiting assignTask(agentName={},task={})", agentName, task);
    }

    /**
     * Get the scheduled tasks for each agent.
     *
     * @return a map of agent names to their scheduled tasks
     */
    public Map<String, List<String>> getScheduledTasks() {
		log.debug(">>> Entering getScheduledTasks()");
        Map<String, List<String>> schedule = new HashMap<>();
        for (Agent agent : agents.values()) {
            schedule.put(agent.name, agent.getTasks());
        }
		log.debug("<<< Exiting getScheduledTasks()");
        return schedule;
    }
}
