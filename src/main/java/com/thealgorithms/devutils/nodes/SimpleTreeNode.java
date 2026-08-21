package com.thealgorithms.devutils.nodes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Simple TreeNode extension that holds references to two child Nodes (left and
 * right).
 *
 * @param <E> The type of the data held in the Node.
 *
 * @author <a href="https://github.com/aitorfi">aitorfi</a>
 */
public class SimpleTreeNode<E> extends TreeNode<E> {
private static final Logger log = LoggerFactory.getLogger(SimpleTreeNode.class);

    /**
     * Reference to the child Node on the left.
     */
    private SimpleTreeNode<E> leftNode;
    /**
     * Reference to the child Node on the right.
     */
    private SimpleTreeNode<E> rightNode;

    /**
     * Empty constructor.
     */
    public SimpleTreeNode() {
        super();
		log.debug("<<< Exiting SimpleTreeNode()");
		log.debug(">>> Entering SimpleTreeNode()");
    }

    /**
     * Initializes the Nodes' data.
     *
     * @param data Value to which data will be initialized.
     * @see TreeNode#TreeNode(Object)
     */
    public SimpleTreeNode(E data) {
        super(data);
		log.debug("<<< Exiting SimpleTreeNode(data={})", data);
    }

    /**
     * Initializes the Nodes' data and parent node reference.
     *
     * @param data Value to which data will be initialized.
     * @param parentNode Value to which the nodes' parent reference will be set.
     * @see TreeNode#TreeNode(Object, Node)
     */
    public SimpleTreeNode(E data, SimpleTreeNode<E> parentNode) {
        super(data, parentNode);
    }

    /**
     * Initializes the Nodes' data and parent and child nodes references.
     *
     * @param data Value to which data will be initialized.
     * @param parentNode Value to which the nodes' parent reference will be set.
     * @param leftNode Value to which the nodes' left child reference will be
     * set.
     * @param rightNode Value to which the nodes' right child reference will be
     * set.
     */
    public SimpleTreeNode(E data, SimpleTreeNode<E> parentNode, SimpleTreeNode<E> leftNode, SimpleTreeNode<E> rightNode) {
        super(data, parentNode);
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }

    /**
     * @return True if the node is a leaf node, otherwise false.
     * @see TreeNode#isLeafNode()
     */
    @Override
    public boolean isLeafNode() {
		log.debug(">>> Entering isLeafNode()");
		log.debug("<<< Exiting isLeafNode()");
        return (leftNode == null && rightNode == null);
    }

    public SimpleTreeNode<E> getLeftNode() {
		log.debug(">>> Entering getLeftNode()");
		log.debug("<<< Exiting getLeftNode()");
        return leftNode;
    }

    public void setLeftNode(SimpleTreeNode<E> leftNode) {
		log.debug(">>> Entering setLeftNode(leftNode={})", leftNode);
        this.leftNode = leftNode;
		log.debug("<<< Exiting setLeftNode(leftNode={})", leftNode);
    }

    public SimpleTreeNode<E> getRightNode() {
		log.debug(">>> Entering getRightNode()");
		log.debug("<<< Exiting getRightNode()");
        return rightNode;
    }

    public void setRightNode(SimpleTreeNode<E> rightNode) {
		log.debug(">>> Entering setRightNode(rightNode={})", rightNode);
        this.rightNode = rightNode;
		log.debug("<<< Exiting setRightNode(rightNode={})", rightNode);
    }
}
