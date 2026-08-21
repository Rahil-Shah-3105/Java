package com.thealgorithms.datastructures;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Node<T> {
private static final Logger log = LoggerFactory.getLogger(Node.class);

    private final T value;
    private final List<Node<T>> children;

    public Node(final T value) {
		log.debug(">>> Entering Node(value={})", value);
        this.value = value;
		log.debug("Node(value={}): this.value → {}", value, this.value);
        this.children = new ArrayList<>();
		log.debug("<<< Exiting Node(value={})", value);
    }

    public Node(final T value, final List<Node<T>> children) {
        this.value = value;
        this.children = children;
    }

    public T getValue() {
		log.debug(">>> Entering getValue()");
		log.debug("<<< Exiting getValue()");
        return value;
    }

    public void addChild(Node<T> child) {
		log.debug(">>> Entering addChild(child={})", child);
        children.add(child);
		log.debug("<<< Exiting addChild(child={})", child);
    }

    public List<Node<T>> getChildren() {
		log.debug(">>> Entering getChildren()");
		log.debug("<<< Exiting getChildren()");
        return children;
    }
}
