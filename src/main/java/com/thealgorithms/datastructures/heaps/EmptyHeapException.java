package com.thealgorithms.datastructures.heaps;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Nicolas Renard Exception to be thrown if the getElement method is
 * used on an empty heap.
 */
@SuppressWarnings("serial")
public class EmptyHeapException extends Exception {
private static final Logger log = LoggerFactory.getLogger(EmptyHeapException.class);

    public EmptyHeapException(String message) {
        super(message);
		log.debug("<<< Exiting EmptyHeapException(message={})", message);
    }

    public EmptyHeapException(String message, Throwable cause) {
        super(message, cause);
		log.debug("<<< Exiting EmptyHeapException(message={},cause={})", message, cause);
    }
}
