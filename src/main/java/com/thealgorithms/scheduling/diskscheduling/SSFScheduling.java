package com.thealgorithms.scheduling.diskscheduling;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *https://en.wikipedia.org/wiki/Shortest_seek_first
 * Shortest Seek First (SFF) Scheduling algorithm implementation.
 * The SFF algorithm selects the next request to be serviced based on the shortest distance
 * from the current position of the disk arm. It continuously evaluates all pending requests
 * and chooses the one that requires the least amount of movement to service.
 *
 * This approach minimizes the average seek time, making it efficient in terms of response
 * time for individual requests. However, it may lead to starvation for requests located
 * further away from the current position of the disk arm.
 *
 * The SFF algorithm is particularly effective in systems where quick response time
 * is crucial, as it ensures that the most accessible requests are prioritized for servicing.
 */
public class SSFScheduling {
	private static final Logger log = LoggerFactory.getLogger(SSFScheduling.class);
    private int currentPosition;

    public SSFScheduling(int currentPosition) {
		log.debug(">>> Entering SSFScheduling(currentPosition={})", currentPosition);
        this.currentPosition = currentPosition;
		log.debug("<<< Exiting SSFScheduling(currentPosition={})", currentPosition);
    }

    public List<Integer> execute(Collection<Integer> requests) {
		log.debug(">>> Entering execute(requests={})", requests);
        List<Integer> result = new ArrayList<>(requests);
        List<Integer> orderedRequests = new ArrayList<>();
		log.debug("execute(requests={}): orderedRequests → {}", requests, orderedRequests);
		log.debug("execute(requests={}): result → {}", requests, result);

        while (!result.isEmpty()) {
            int closest = findClosest(result);
			log.debug("execute(requests={}): closest → {}", requests, closest);
            orderedRequests.add(closest);
            result.remove(Integer.valueOf(closest));
            currentPosition = closest;
			log.debug("execute(requests={}): currentPosition → {}", requests, currentPosition);
        }
		log.debug("<<< Exiting execute(requests={})", requests);
        return orderedRequests;
    }

    private int findClosest(List<Integer> requests) {
		log.debug(">>> Entering findClosest(requests={})", requests);
        int minDistance = Integer.MAX_VALUE;
        int closest = -1;
		log.debug("findClosest(requests={}): closest → {}", requests, closest);
		log.debug("findClosest(requests={}): minDistance → {}", requests, minDistance);
        for (int request : requests) {
            int distance = Math.abs(currentPosition - request);
			log.debug("findClosest(requests={}): distance → {}", requests, distance);
            if (distance < minDistance) {
                minDistance = distance;
                closest = request;
            }
        }
		log.debug("<<< Exiting findClosest(requests={})", requests);
        return closest;
    }

    public int getCurrentPosition() {
		log.debug(">>> Entering getCurrentPosition()");
		log.debug("<<< Exiting getCurrentPosition()");
        return currentPosition;
    }
}
