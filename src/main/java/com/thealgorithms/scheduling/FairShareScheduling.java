package com.thealgorithms.scheduling;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * FairShareScheduling allocates CPU resources equally among users or groups
 * instead of individual tasks. Each group gets a proportional share,
 * preventing resource hogging by a single user's processes.
 *
 * Use Case: Multi-user systems where users submit multiple tasks simultaneously,
 * such as cloud environments.
 *
 * @author Hardvan
 */
public final class FairShareScheduling {
private static final Logger log = LoggerFactory.getLogger(FairShareScheduling.class);

    static class User {
        String name;
        int allocatedResources;
        int totalWeight;

        User(String name) {
			log.debug(">>> Entering User(name={})", name);
            this.name = name;
			log.debug("User(name={}): this.name → {}", name, this.name);
            this.allocatedResources = 0;
            this.totalWeight = 0;
			log.debug("<<< Exiting User(name={})", name);
        }

        void addWeight(int weight) {
			log.debug(">>> Entering addWeight(weight={})", weight);
            this.totalWeight += weight;
			log.debug("<<< Exiting addWeight(weight={})", weight);
        }
    }

    private final Map<String, User> users; // username -> User

    public FairShareScheduling() {
		log.debug(">>> Entering FairShareScheduling()");
        users = new HashMap<>();
		log.debug("<<< Exiting FairShareScheduling()");
    }

    public void addUser(String userName) {
		log.debug(">>> Entering addUser(userName={})", userName);
        users.putIfAbsent(userName, new User(userName));
		log.debug("<<< Exiting addUser(userName={})", userName);
    }

    public void addTask(String userName, int weight) {
		log.debug(">>> Entering addTask(userName={},weight={})", userName, weight);
        User user = users.get(userName);
        if (user != null) {
			log.debug("addTask(userName={},weight={}): user → {}", userName, weight, user);
            user.addWeight(weight);
        }
		log.debug("<<< Exiting addTask(userName={},weight={})", userName, weight);
    }

    public void allocateResources(int totalResources) {
		log.debug(">>> Entering allocateResources(totalResources={})", totalResources);
        int totalWeights = users.values().stream().mapToInt(user -> user.totalWeight).sum();
        for (User user : users.values()) {
			log.debug("allocateResources(totalResources={}): totalWeights → {}", totalResources, totalWeights);
            user.allocatedResources = (int) ((double) user.totalWeight / totalWeights * totalResources);
        }
		log.debug("<<< Exiting allocateResources(totalResources={})", totalResources);
    }

    public Map<String, Integer> getAllocatedResources() {
		log.debug(">>> Entering getAllocatedResources()");
        Map<String, Integer> allocation = new HashMap<>();
        for (User user : users.values()) {
			log.debug("getAllocatedResources(): allocation → {}", allocation);
            allocation.put(user.name, user.allocatedResources);
        }
		log.debug("<<< Exiting getAllocatedResources()");
        return allocation;
    }
}
