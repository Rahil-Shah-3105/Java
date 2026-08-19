package com.thealgorithms.datastructures.disjointsetunion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Node<T> {
private static final Logger log = LoggerFactory.getLogger(Node.class);

    /**
     * The rank of the node, used for optimizing union operations.
     */
    public int rank;

    /**
     * Reference to the parent node in the set.
     * Initially, a node is its own parent (represents a singleton set).
     */
    public Node<T> parent;

    /**
     * The data element associated with the node.
     */
    public T data;

    public Node(final T data) {
		log.debug(">>> Entering Node(data={})", data);
        this.data = data;
		log.debug("Node(data={}): this.data → {}", data, this.data);
        parent = this; // Initially, a node is its own parent.
		log.debug("<<< Exiting Node(data={})", data);
    }
}
