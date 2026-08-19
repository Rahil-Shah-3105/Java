package com.thealgorithms.datastructures.trees;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class NearestRightKey {
    private NearestRightKey() {
	log.debug(">>> Entering NearestRightKey()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        NRKTree root = buildTree();
        Scanner sc = new Scanner(System.in);
		log.debug("main(args={}): sc → {}", args, sc);
		log.warn("main(args={}): root → {}", args, root);
        System.out.print("Enter first number: ");
        int inputX0 = sc.nextInt();
		log.debug("main(args={}): inputX0 → {}", args, inputX0);
        int toPrint = nearestRightKey(root, inputX0);
		log.debug("main(args={}): toPrint → {}", args, toPrint);
        System.out.println("Key: " + toPrint);
        sc.close();
		log.debug("<<< Exiting main(args={})", args);
    }

    public static NRKTree buildTree() {
		log.debug(">>> Entering buildTree()");
        int randomX = ThreadLocalRandom.current().nextInt(0, 100 + 1);
        NRKTree root = new NRKTree(null, null, randomX);
		log.warn("buildTree(): root → {}", root);
		log.debug("buildTree(): randomX → {}", randomX);

        for (int i = 0; i < 1000; i++) {
            randomX = ThreadLocalRandom.current().nextInt(0, 100 + 1);
            root = root.insertKey(root, randomX);
        }

		log.debug("<<< Exiting buildTree()");
        return root;
    }

    public static int nearestRightKey(NRKTree root, int x0) {
		log.debug(">>> Entering nearestRightKey(root={},x0={})", root, x0);
        // Check whether tree is empty
        if (root == null) {
            return 0;
        } else {
            if (root.data - x0 > 0) {
                // Go left
                int temp = nearestRightKey(root.left, x0);
                if (temp == 0) {
                    return root.data;
                }
                return temp;
            } else {
                // Go right
				log.debug("<<< Exiting nearestRightKey(root={},x0={})", root, x0);
                return nearestRightKey(root.right, x0);
            }
        }
    }
}

class NRKTree {
private static final Logger log = LoggerFactory.getLogger(nearestRightKey.class);

    public NRKTree left;
    public NRKTree right;
    public int data;

    NRKTree(int x) {
		log.debug(">>> Entering NRKTree(x={})", x);
        this.left = null;
		log.debug("NRKTree(x={}): this.left → {}", x, this.left);
        this.right = null;
        this.data = x;
		log.debug("<<< Exiting NRKTree(x={})", x);
    }

    NRKTree(NRKTree right, NRKTree left, int x) {
        this.left = left;
        this.right = right;
        this.data = x;
    }

    public NRKTree insertKey(NRKTree current, int value) {
		log.debug(">>> Entering insertKey(current={},value={})", current, value);
        if (current == null) {
            return new NRKTree(value);
        }

        if (value < current.data) {
            current.left = insertKey(current.left, value);
        } else if (value > current.data) {
            current.right = insertKey(current.right, value);
        }

		log.debug("<<< Exiting insertKey(current={},value={})", current, value);
        return current;
    }
}
