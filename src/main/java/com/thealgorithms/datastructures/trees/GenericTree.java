package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A generic tree is a tree which can have as many children as it can be It
 * might be possible that every node present is directly connected to root node.
 *
 * <p>
 * In this code Every function has two copies: one function is helper function
 * which can be called from main and from that function a private function is
 * called which will do the actual work. I have done this, while calling from
 * main one have to give minimum parameters.
 */
public class GenericTree {
private static final Logger log = LoggerFactory.getLogger(GenericTree.class);

    private static final class Node {

        int data;
        ArrayList<Node> child = new ArrayList<>();
    }

    private final Node root;

    public GenericTree() { // Constructor
		log.debug(">>> Entering GenericTree()");
        Scanner scn = new Scanner(System.in);
        root = createTreeG(null, 0, scn);
		log.debug("<<< Exiting GenericTree()");
    }

    private Node createTreeG(Node node, int childIndex, Scanner scanner) {
		log.debug(">>> Entering createTreeG(node={},childIndex={},scanner={})", node, childIndex, scanner);
        // display
        if (node == null) {
            System.out.println("Enter root's data");
        } else {
            System.out.println("Enter data of parent of index " + node.data + " " + childIndex);
        }
        // input
        node = new Node();
		log.debug("createTreeG(node={},childIndex={},scanner={}): node → {}", node, childIndex, scanner, node);
        node.data = scanner.nextInt();
        System.out.println("number of children");
        int number = scanner.nextInt();
		log.debug("createTreeG(node={},childIndex={},scanner={}): number → {}", node, childIndex, scanner, number);
        for (int i = 0; i < number; i++) {
            Node child = createTreeG(node, i, scanner);
			log.debug("createTreeG(node={},childIndex={},scanner={}): child → {}", node, childIndex, scanner, child);
            node.child.add(child);
        }
		log.debug("<<< Exiting createTreeG(node={},childIndex={},scanner={})", node, childIndex, scanner);
        return node;
    }

    /**
     * Function to display the generic tree
     */
    public void display() { // Helper function
		log.debug(">>> Entering display()");
        display1(root);
		log.debug("<<< Exiting display()");
    }

    private void display1(Node parent) {
		log.debug(">>> Entering display1(parent={})", parent);
        System.out.print(parent.data + "=>");
        for (int i = 0; i < parent.child.size(); i++) {
            System.out.print(parent.child.get(i).data + " ");
        }
        System.out.println(".");
        for (int i = 0; i < parent.child.size(); i++) {
            display1(parent.child.get(i));
        }
		log.debug("<<< Exiting display1(parent={})", parent);
    }

    /**
     * One call store the size directly but if you are asked compute size this
     * function to calculate size goes as follows
     *
     * @return size
     */
    public int size2call() {
		log.debug(">>> Entering size2call()");
		log.debug("<<< Exiting size2call()");
        return size2(root);
    }

    public int size2(Node roott) {
		log.debug(">>> Entering size2(roott={})", roott);
        int sz = 0;
        for (int i = 0; i < roott.child.size(); i++) {
            sz += size2(roott.child.get(i));
        }
		log.debug("<<< Exiting size2(roott={})", roott);
        return sz + 1;
    }

    /**
     * Function to compute maximum value in the generic tree
     *
     * @return maximum value
     */
    public int maxcall() {
		log.debug(">>> Entering maxcall()");
        int maxi = root.data;
		log.debug("<<< Exiting maxcall()");
        return max(root, maxi);
    }

    private int max(Node roott, int maxi) {
		log.debug(">>> Entering max(roott={},maxi={})", roott, maxi);
        if (maxi < roott.data) {
            maxi = roott.data;
			log.debug("max(roott={},maxi={}): maxi → {}", roott, maxi, maxi);
        }
        for (int i = 0; i < roott.child.size(); i++) {
            maxi = max(roott.child.get(i), maxi);
        }

		log.debug("<<< Exiting max(roott={},maxi={})", roott, maxi);
        return maxi;
    }

    /**
     * Function to compute HEIGHT of the generic tree
     *
     * @return height
     */
    public int heightcall() {
		log.debug(">>> Entering heightcall()");
		log.debug("<<< Exiting heightcall()");
        return height(root) - 1;
    }

    private int height(Node node) {
		log.debug(">>> Entering height(node={})", node);
        int h = 0;
        for (int i = 0; i < node.child.size(); i++) {
			log.debug("height(node={}): h → {}", node, h);
            int k = height(node.child.get(i));
            if (k > h) {
                h = k;
            }
        }
		log.debug("<<< Exiting height(node={})", node);
        return h + 1;
    }

    /**
     * Function to find whether a number is present in the generic tree or not
     *
     * @param info number
     * @return present or not
     */
    public boolean findcall(int info) {
		log.debug(">>> Entering findcall(info={})", info);
		log.debug("<<< Exiting findcall(info={})", info);
        return find(root, info);
    }

    private boolean find(Node node, int info) {
		log.debug(">>> Entering find(node={},info={})", node, info);
        if (node.data == info) {
            return true;
        }
        for (int i = 0; i < node.child.size(); i++) {
            if (find(node.child.get(i), info)) {
                return true;
            }
        }
		log.debug("<<< Exiting find(node={},info={})", node, info);
        return false;
    }

    /**
     * Function to calculate depth of generic tree
     *
     * @param dep depth
     */
    public void depthcaller(int dep) {
		log.debug(">>> Entering depthcaller(dep={})", dep);
        depth(root, dep);
		log.debug("<<< Exiting depthcaller(dep={})", dep);
    }

    public void depth(Node node, int dep) {
		log.debug(">>> Entering depth(node={},dep={})", node, dep);
        if (dep == 0) {
            System.out.println(node.data);
            return;
        }
        for (int i = 0; i < node.child.size(); i++) {
            depth(node.child.get(i), dep - 1);
        }
    }

    /**
     * Function to print generic tree in pre-order
     */
    public void preordercall() {
		log.debug(">>> Entering preordercall()");
        preorder(root);
        System.out.println(".");
		log.debug("<<< Exiting preordercall()");
    }

    private void preorder(Node node) {
		log.debug(">>> Entering preorder(node={})", node);
        System.out.print(node.data + " ");
        for (int i = 0; i < node.child.size(); i++) {
            preorder(node.child.get(i));
        }
		log.debug("<<< Exiting preorder(node={})", node);
    }

    /**
     * Function to print generic tree in post-order
     */
    public void postordercall() {
		log.debug(">>> Entering postordercall()");
        postorder(root);
        System.out.println(".");
		log.debug("<<< Exiting postordercall()");
    }

    private void postorder(Node node) {
		log.debug(">>> Entering postorder(node={})", node);
        for (int i = 0; i < node.child.size(); i++) {
            postorder(node.child.get(i));
        }
        System.out.print(node.data + " ");
		log.debug("<<< Exiting postorder(node={})", node);
    }

    /**
     * Function to print generic tree in level-order
     */
    public void levelorder() {
		log.debug(">>> Entering levelorder()");
        LinkedList<Node> q = new LinkedList<>();
        q.addLast(root);
		log.debug("levelorder(): q → {}", q);
        while (!q.isEmpty()) {
            int k = q.getFirst().data;
            System.out.print(k + " ");

            for (int i = 0; i < q.getFirst().child.size(); i++) {
                q.addLast(q.getFirst().child.get(i));
            }
            q.removeFirst();
        }
        System.out.println(".");
		log.debug("<<< Exiting levelorder()");
    }

    /**
     * Function to remove all leaves of generic tree
     */
    public void removeleavescall() {
		log.debug(">>> Entering removeleavescall()");
        removeleaves(root);
		log.debug("<<< Exiting removeleavescall()");
    }

    private void removeleaves(Node node) {
		log.debug(">>> Entering removeleaves(node={})", node);
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < node.child.size(); i++) {
			log.debug("removeleaves(node={}): arr → {}", node, arr);
            if (node.child.get(i).child.size() == 0) {
                arr.add(i);
            } else {
                removeleaves(node.child.get(i));
            }
        }
        for (int i = arr.size() - 1; i >= 0; i--) {
            node.child.remove(arr.get(i) + 0);
        }
		log.debug("<<< Exiting removeleaves(node={})", node);
    }
}
