package com.thealgorithms.sorts;

import static com.thealgorithms.sorts.SortUtils.print;

import com.thealgorithms.datastructures.trees.BSTRecursiveGeneric;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <h1> Implementation of the Tree Sort algorithm</h1>
 *
 * <p>
 * Tree Sort: A sorting algorithm which constructs a Binary Search Tree using
 * the unsorted data and then outputs the data by inorder traversal of the tree.
 *
 * Reference: https://en.wikipedia.org/wiki/Tree_sort
 * </p>
 *
 * @author Madhur Panwar (https://github.com/mdrpanwar)
 */
public class TreeSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(TreeSort.class);

    @Override
    public <T extends Comparable<T>> T[] sort(T[] unsortedArray) {
		log.debug(">>> Entering sort(unsortedArray={})", unsortedArray);
		log.debug("<<< Exiting sort(unsortedArray={})", unsortedArray);
        return doTreeSortArray(unsortedArray);
    }

    @Override
    public <T extends Comparable<T>> List<T> sort(List<T> unsortedList) {
        return doTreeSortList(unsortedList);
    }

    private <T extends Comparable<T>> T[] doTreeSortArray(T[] unsortedArray) {
		log.debug(">>> Entering doTreeSortArray(unsortedArray={})", unsortedArray);
        // create a generic BST tree
        BSTRecursiveGeneric<T> tree = new BSTRecursiveGeneric<T>();
		log.debug("doTreeSortArray(unsortedArray={}): tree → {}", unsortedArray, tree);

        // add all elements to the tree
        for (T element : unsortedArray) {
            tree.add(element);
        }

        // get the sorted list by inorder traversal of the tree
        List<T> sortedList = tree.inorderSort();
		log.debug("doTreeSortArray(unsortedArray={}): sortedList → {}", unsortedArray, sortedList);

        // add the elements back to the initial array
        int i = 0;
        for (T element : sortedList) {
            unsortedArray[i++] = element;
        }

        // return the array
		log.debug("<<< Exiting doTreeSortArray(unsortedArray={})", unsortedArray);
        return unsortedArray;
    }

    private <T extends Comparable<T>> List<T> doTreeSortList(Iterable<T> unsortedList) {
		log.debug(">>> Entering doTreeSortList(unsortedList={})", unsortedList);
        // create a generic BST tree
        BSTRecursiveGeneric<T> tree = new BSTRecursiveGeneric<T>();
		log.debug("doTreeSortList(unsortedList={}): tree → {}", unsortedList, tree);

        // add all elements to the tree
        for (T element : unsortedList) {
            tree.add(element);
        }

        // get the sorted list by inorder traversal of the tree and return it
		log.debug("<<< Exiting doTreeSortList(unsortedList={})", unsortedList);
        return tree.inorderSort();
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        TreeSort treeSort = new TreeSort();

		log.debug("main(args={}): treeSort → {}", args, treeSort);
        // ==== Integer Array =======
        System.out.println("Testing for Integer Array....");
        Integer[] a = {3, -7, 45, 1, 343, -5, 2, 9};
		log.debug("main(args={}): a → {}", args, a);
        System.out.printf("%-10s", "unsorted: ");
        print(a);
        a = treeSort.sort(a);
        System.out.printf("%-10s", "sorted: ");
        print(a);
        System.out.println();

        // ==== Integer List =======
        System.out.println("Testing for Integer List....");
        List<Integer> intList = List.of(3, -7, 45, 1, 343, -5, 2, 9);
		log.debug("main(args={}): intList → {}", args, intList);
        System.out.printf("%-10s", "unsorted: ");
        print(intList);
        intList = treeSort.sort(intList);
        System.out.printf("%-10s", "sorted: ");
        print(intList);
        System.out.println();

        // ==== String Array =======
        System.out.println("Testing for String Array....");
        String[] b = {
            "banana",
            "berry",
            "orange",
            "grape",
            "peach",
            "cherry",
            "apple",
            "pineapple",
        };
        System.out.printf("%-10s", "unsorted: ");
        print(b);
        b = treeSort.sort(b);
		log.debug("main(args={}): b → {}", args, b);
        System.out.printf("%-10s", "sorted: ");
        print(b);
        System.out.println();

        // ==== String List =======
        System.out.println("Testing for String List....");
        List<String> stringList = List.of("banana", "berry", "orange", "grape", "peach", "cherry", "apple", "pineapple");
		log.debug("main(args={}): stringList → {}", args, stringList);
        System.out.printf("%-10s", "unsorted: ");
        print(stringList);
        stringList = treeSort.sort(stringList);
        System.out.printf("%-10s", "sorted: ");
        print(stringList);
		log.debug("<<< Exiting main(args={})", args);
    }
}
