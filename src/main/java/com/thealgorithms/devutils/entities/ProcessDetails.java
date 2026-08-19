package com.thealgorithms.devutils.entities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProcessDetails {
	private static final Logger log = LoggerFactory.getLogger(ProcessDetails.class);
    private String processId;
    private int arrivalTime;
    private int burstTime;
    private int waitingTime;
    private int turnAroundTime;
    private int priority;

    public ProcessDetails(final String processId, final int arrivalTime, final int burstTime, int priority) {
		log.debug(">>> Entering ProcessDetails(processId={},arrivalTime={},burstTime={},priority={})", processId, arrivalTime, burstTime, priority);
        this.processId = processId;
		log.debug("ProcessDetails(processId={},arrivalTime={},burstTime={},priority={}): this.processId → {}", processId, arrivalTime, burstTime, priority, this.processId);
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
		log.debug("<<< Exiting ProcessDetails(processId={},arrivalTime={},burstTime={},priority={})", processId, arrivalTime, burstTime, priority);
    }

    public ProcessDetails(final String processId, final int arrivalTime, final int burstTime) {
        this.processId = processId;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
    }

    public String getProcessId() {
		log.debug(">>> Entering getProcessId()");
        return processId;
    }

    public int getArrivalTime() {
		log.debug(">>> Entering getArrivalTime()");
		log.debug("<<< Exiting getArrivalTime()");
        return arrivalTime;
    }

    public int getBurstTime() {
		log.debug(">>> Entering getBurstTime()");
		log.debug("<<< Exiting getBurstTime()");
        return burstTime;
    }

    public int getWaitingTime() {
		log.debug(">>> Entering getWaitingTime()");
		log.debug("<<< Exiting getWaitingTime()");
        return waitingTime;
    }

    public int getTurnAroundTimeTime() {
		log.debug(">>> Entering getTurnAroundTimeTime()");
		log.debug("<<< Exiting getTurnAroundTimeTime()");
        return turnAroundTime;
    }

    public int getPriority() {
		log.debug(">>> Entering getPriority()");
		log.debug("<<< Exiting getPriority()");
        return priority;
    }

    public void setProcessId(final String processId) {
		log.debug(">>> Entering setProcessId(processId={})", processId);
        this.processId = processId;
		log.debug("<<< Exiting setProcessId(processId={})", processId);
    }

    public void setArrivalTime(final int arrivalTime) {
		log.debug(">>> Entering setArrivalTime(arrivalTime={})", arrivalTime);
        this.arrivalTime = arrivalTime;
		log.debug("<<< Exiting setArrivalTime(arrivalTime={})", arrivalTime);
    }

    public void setBurstTime(final int burstTime) {
		log.debug(">>> Entering setBurstTime(burstTime={})", burstTime);
        this.burstTime = burstTime;
		log.debug("<<< Exiting setBurstTime(burstTime={})", burstTime);
    }

    public void setWaitingTime(final int waitingTime) {
		log.debug(">>> Entering setWaitingTime(waitingTime={})", waitingTime);
        this.waitingTime = waitingTime;
		log.debug("<<< Exiting setWaitingTime(waitingTime={})", waitingTime);
    }

    public void setTurnAroundTimeTime(final int turnAroundTime) {
		log.debug(">>> Entering setTurnAroundTimeTime(turnAroundTime={})", turnAroundTime);
        this.turnAroundTime = turnAroundTime;
		log.debug("<<< Exiting setTurnAroundTimeTime(turnAroundTime={})", turnAroundTime);
    }
}
