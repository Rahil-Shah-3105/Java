package com.thealgorithms.maths.Prime;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PrimeCheck {
	private static final Logger log = LoggerFactory.getLogger(PrimeCheck.class);
    private PrimeCheck() {
	log.debug(">>> Entering PrimeCheck()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        Scanner scanner = new Scanner(System.in);

		log.debug("main(args={}): scanner → {}", args, scanner);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
		log.debug("main(args={}): n → {}", args, n);
        if (isPrime(n)) {
            System.out.println("algo1 verify that " + n + " is a prime number");
        } else {
            System.out.println("algo1 verify that " + n + " is not a prime number");
        }

        if (fermatPrimeChecking(n, 20)) {
            System.out.println("algo2 verify that " + n + " is a prime number");
        } else {
            System.out.println("algo2 verify that " + n + " is not a prime number");
        }
        scanner.close();
		log.debug("<<< Exiting main(args={})", args);
    }

    /**
     * *
     * Checks if a number is prime or not
     *
     * @param n the number
     * @return {@code true} if {@code n} is prime
     */
    public static boolean isPrime(int n) {
		log.debug(">>> Entering isPrime(n={})", n);
        if (n == 2) {
            return true;
        }
        if (n < 2 || n % 2 == 0) {
            return false;
        }
        for (int i = 3, limit = (int) Math.sqrt(n); i <= limit; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
		log.debug("<<< Exiting isPrime(n={})", n);
        return true;
    }

    /**
     * *
     * Checks if a number is prime or not
     *
     * @param n the number
     * @return {@code true} if {@code n} is prime
     */
    public static boolean fermatPrimeChecking(int n, int iteration) {
		log.debug(">>> Entering fermatPrimeChecking(n={},iteration={})", n, iteration);
        long a;
        int up = n - 2;
        int down = 2;
        for (int i = 0; i < iteration; i++) {
            a = (long) Math.floor(Math.random() * (up - down + 1) + down);
			log.debug("fermatPrimeChecking(n={},iteration={}): a → {}", n, iteration, a);
            if (modPow(a, n - 1, n) != 1) {
                return false;
            }
        }
		log.debug("<<< Exiting fermatPrimeChecking(n={},iteration={})", n, iteration);
        return true;
    }

    /**
     * *
     * @param a basis
     * @param b exponent
     * @param c modulo
     * @return (a^b) mod c
     */
    private static long modPow(long a, long b, long c) {
		log.debug(">>> Entering modPow(a={},b={},c={})", a, b, c);
        long res = 1;
        for (int i = 0; i < b; i++) {
            res *= a;
            res %= c;
        }
		log.debug("<<< Exiting modPow(a={},b={},c={})", a, b, c);
        return res % c;
    }
}
