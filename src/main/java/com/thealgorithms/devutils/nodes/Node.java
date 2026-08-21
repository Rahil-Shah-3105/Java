package com.thealgorithms.devutils.nodes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base class for any node implementation which contains a generic type
 * variable.
 *
 * All known subclasses: {@link TreeNode}, {@link SimpleNode}.
 *
 * @param <E> The type of the data held in the Node.
 *
 * @author <a href="https://github.com/aitorfi">aitorfi</a>
 */
public abstract class Node<E> {
private static final Logger log = LoggerFactory.getLogger(Node.class);

    /**
     * Generic type data stored in the Node.
     */
    private E data;

    /**
     * Empty constructor.
     */
    public Node() {
	log.debug(">>> Entering Node()");
    }

    /**
     * Initializes the Nodes' data.
     *
     * @param data Value to which data will be initialized.
     */
    public Node(E data) {
        this.data = data;
    }

    public E getData() {
		log.debug(">>> Entering getData()");
		log.debug("<<< Exiting getData()");
        return data;
    }

    public void setData(E data) {
		log.debug(">>> Entering setData(data={})", data);
        this.data = data;
		log.debug("<<< Exiting setData(data={})", data);
    }
}
