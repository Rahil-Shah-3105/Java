package com.thealgorithms.devutils.nodes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Simple Node implementation that holds a reference to the next Node.
 *
 * @param <E> The type of the data held in the Node.
 *
 * @author <a href="https://github.com/aitorfi">aitorfi</a>
 */
public class SimpleNode<E> extends Node<E> {
private static final Logger log = LoggerFactory.getLogger(SimpleNode.class);

    /**
     * Reference to the next Node.
     */
    private SimpleNode<E> nextNode;

    /**
     * Empty constructor.
     */
    public SimpleNode() {
        super();
		log.debug("<<< Exiting SimpleNode()");
		log.debug(">>> Entering SimpleNode()");
    }

    /**
     * Initializes the Nodes' data.
     *
     * @param data Value to which data will be initialized.
     * @see Node#Node(Object)
     */
    public SimpleNode(E data) {
        super(data);
		log.debug("<<< Exiting SimpleNode(data={})", data);
    }

    /**
     * Initializes the Nodes' data and next node reference.
     *
     * @param data Value to which data will be initialized.
     * @param nextNode Value to which the next node reference will be set.
     */
    public SimpleNode(E data, SimpleNode<E> nextNode) {
        super(data);
        this.nextNode = nextNode;
    }

    /**
     * @return True if there is a next node, otherwise false.
     */
    public boolean hasNext() {
		log.debug(">>> Entering hasNext()");
		log.debug("<<< Exiting hasNext()");
        return (nextNode != null);
    }

    public SimpleNode<E> getNextNode() {
		log.debug(">>> Entering getNextNode()");
		log.debug("<<< Exiting getNextNode()");
        return nextNode;
    }

    public void setNextNode(SimpleNode<E> nextNode) {
		log.debug(">>> Entering setNextNode(nextNode={})", nextNode);
        this.nextNode = nextNode;
		log.debug("<<< Exiting setNextNode(nextNode={})", nextNode);
    }
}
