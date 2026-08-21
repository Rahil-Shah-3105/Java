package com.thealgorithms.datastructures.hashmap.hashing;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MainCuckooHashing {
	private static final Logger log = LoggerFactory.getLogger(MainCuckooHashing.class);
    private MainCuckooHashing() {
	log.debug(">>> Entering MainCuckooHashing()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        int choice;
        int key;

        HashMapCuckooHashing h = new HashMapCuckooHashing(7);
		log.debug("main(args={}): h → {}", args, h);
        Scanner scan = new Scanner(System.in);
		log.debug("main(args={}): scan → {}", args, scan);

        while (true) {
            System.out.println("_________________________");
            System.out.println("Enter your Choice :");
            System.out.println("1. Add Key");
            System.out.println("2. Delete Key");
            System.out.println("3. Print Table");
            System.out.println("4. Exit");
            System.out.println("5. Search and print key index");
            System.out.println("6. Check load factor");
            System.out.println("7. Rehash Current Table");

            choice = scan.nextInt();

			log.debug("main(args={}): choice → {}", args, choice);
            switch (choice) {
            case 1:
                System.out.println("Enter the Key: ");
                key = scan.nextInt();
                h.insertKey2HashTable(key);
				log.warn("main(args={}): key → {}", args, key);
                break;

            case 2:
                System.out.println("Enter the Key delete:  ");
                key = scan.nextInt();
                h.deleteKeyFromHashTable(key);
                break;

            case 3:
                System.out.println("Print table:\n");
                h.displayHashtable();
                break;

            case 4:
                scan.close();
                return;

            case 5:
                System.out.println("Enter the Key to find and print:  ");
                key = scan.nextInt();
                System.out.println("Key: " + key + " is at index: " + h.findKeyInTable(key) + "\n");
                break;

            case 6:
                System.out.printf("Load factor is: %.2f%n", h.checkLoadFactor());
                break;

            case 7:
                h.reHashTableIncreasesTableSize();
                break;

            default:
				log.warn("Throwing IllegalArgumentException from main(args={})", args);
                throw new IllegalArgumentException("Unexpected value: " + choice);
            }
        }
		log.debug("<<< Exiting main(args={})", args);
    }
}
