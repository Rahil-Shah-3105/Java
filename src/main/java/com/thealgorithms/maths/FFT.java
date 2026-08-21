package com.thealgorithms.maths;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for calculating the Fast Fourier Transform (FFT) of a discrete signal
 * using the Cooley-Tukey algorithm.
 *
 * @author Ioannis Karavitsis
 * @version 1.0
 */
public final class FFT {
	private static final Logger log = LoggerFactory.getLogger(FFT.class);
    private FFT() {
	log.debug(">>> Entering FFT()");
    }

    /**
     * This class represents a complex number and has methods for basic
     * operations.
     *
     * <p>
     * More info:
     * https://introcs.cs.princeton.edu/java/32class/Complex.java.html
     */
    static class Complex {

        private double real;
        private double img;

        /**
         * Default Constructor. Creates the complex number 0.
         */
        Complex() {
			log.debug(">>> Entering Complex()");
            real = 0;
            img = 0;
			log.debug("<<< Exiting Complex()");
        }

        /**
         * Constructor. Creates a complex number.
         *
         * @param r The real part of the number.
         * @param i The imaginary part of the number.
         */
        Complex(double r, double i) {
            real = r;
            img = i;
        }

        /**
         * Returns the real part of the complex number.
         *
         * @return The real part of the complex number.
         */
        public double getReal() {
			log.debug(">>> Entering getReal()");
			log.debug("<<< Exiting getReal()");
            return real;
        }

        /**
         * Returns the imaginary part of the complex number.
         *
         * @return The imaginary part of the complex number.
         */
        public double getImaginary() {
			log.debug(">>> Entering getImaginary()");
			log.debug("<<< Exiting getImaginary()");
            return img;
        }

        /**
         * Adds this complex number to another.
         *
         * @param z The number to be added.
         * @return The sum.
         */
        public Complex add(Complex z) {
			log.debug(">>> Entering add(z={})", z);
            Complex temp = new Complex();
            temp.real = this.real + z.real;
			log.debug("add(z={}): temp.real → {}", z, temp.real);
            temp.img = this.img + z.img;
			log.debug("add(z={}): temp.img → {}", z, temp.img);
			log.debug("<<< Exiting add(z={})", z);
            return temp;
        }

        /**
         * Subtracts a number from this complex number.
         *
         * @param z The number to be subtracted.
         * @return The difference.
         */
        public Complex subtract(Complex z) {
			log.debug(">>> Entering subtract(z={})", z);
            Complex temp = new Complex();
            temp.real = this.real - z.real;
			log.debug("subtract(z={}): temp.real → {}", z, temp.real);
            temp.img = this.img - z.img;
			log.debug("subtract(z={}): temp.img → {}", z, temp.img);
			log.debug("<<< Exiting subtract(z={})", z);
            return temp;
        }

        /**
         * Multiplies this complex number by another.
         *
         * @param z The number to be multiplied.
         * @return The product.
         */
        public Complex multiply(Complex z) {
			log.debug(">>> Entering multiply(z={})", z);
            Complex temp = new Complex();
            temp.real = this.real * z.real - this.img * z.img;
			log.debug("multiply(z={}): temp.real → {}", z, temp.real);
            temp.img = this.real * z.img + this.img * z.real;
			log.debug("multiply(z={}): temp.img → {}", z, temp.img);
            return temp;
        }

        /**
         * Multiplies this complex number by a scalar.
         *
         * @param n The real number to be multiplied.
         * @return The product.
         */
        public Complex multiply(double n) {
            Complex temp = new Complex();
            temp.real = this.real * n;
            temp.img = this.img * n;
            return temp;
        }

        /**
         * Finds the conjugate of this complex number.
         *
         * @return The conjugate.
         */
        public Complex conjugate() {
			log.debug(">>> Entering conjugate()");
            Complex temp = new Complex();
            temp.real = this.real;
			log.debug("conjugate(): temp.real → {}", temp.real);
            temp.img = -this.img;
			log.debug("conjugate(): temp.img → {}", temp.img);
			log.debug("<<< Exiting conjugate()");
            return temp;
        }

        /**
         * Finds the magnitude of the complex number.
         *
         * @return The magnitude.
         */
        public double abs() {
			log.debug(">>> Entering abs()");
			log.debug("<<< Exiting abs()");
            return Math.hypot(this.real, this.img);
        }

        /**
         * Divides this complex number by another.
         *
         * @param z The divisor.
         * @return The quotient.
         */
        public Complex divide(Complex z) {
			log.debug(">>> Entering divide(z={})", z);
            Complex temp = new Complex();
            double d = z.abs() * z.abs();
            d = (double) Math.round(d * 1000000000d) / 1000000000d;
			log.debug("divide(z={}): d → {}", z, d);
            temp.real = (this.real * z.real + this.img * z.img) / (d);
            temp.img = (this.img * z.real - this.real * z.img) / (d);
            return temp;
        }

        /**
         * Divides this complex number by a scalar.
         *
         * @param n The divisor which is a real number.
         * @return The quotient.
         */
        public Complex divide(double n) {
            Complex temp = new Complex();
            temp.real = this.real / n;
            temp.img = this.img / n;
            return temp;
        }

        public double real() {
			log.debug(">>> Entering real()");
			log.debug("<<< Exiting real()");
            return real;
        }

        public double imaginary() {
			log.debug(">>> Entering imaginary()");
			log.debug("<<< Exiting imaginary()");
            return img;
        }
    }

    /**
     * Iterative In-Place Radix-2 Cooley-Tukey Fast Fourier Transform Algorithm
     * with Bit-Reversal. The size of the input signal must be a power of 2. If
     * it isn't then it is padded with zeros and the output FFT will be bigger
     * than the input signal.
     *
     * <p>
     * More info:
     * https://www.algorithm-archive.org/contents/cooley_tukey/cooley_tukey.html
     * https://www.geeksforgeeks.org/iterative-fast-fourier-transformation-polynomial-multiplication/
     * https://en.wikipedia.org/wiki/Cooley%E2%80%93Tukey_FFT_algorithm
     * https://cp-algorithms.com/algebra/fft.html
     *  @param x The discrete signal which is then converted to the FFT or the
     * IFFT of signal x.
     * @param inverse True if you want to find the inverse FFT.
     * @return
     */
    public static ArrayList<Complex> fft(ArrayList<Complex> x, boolean inverse) {
		log.debug(">>> Entering fft(x={},inverse={})", x, inverse);
        /* Pad the signal with zeros if necessary */
        paddingPowerOfTwo(x);
        int n = x.size();
		log.debug("fft(x={},inverse={}): n → {}", x, inverse, n);
        int log2n = findLog2(n);
		log.debug("fft(x={},inverse={}): log2n → {}", x, inverse, log2n);
        x = fftBitReversal(n, log2n, x);
		log.debug("fft(x={},inverse={}): x → {}", x, inverse, x);
        int direction = inverse ? -1 : 1;

        /* Main loop of the algorithm */
        for (int len = 2; len <= n; len *= 2) {
            double angle = -2 * Math.PI / len * direction;
            Complex wlen = new Complex(Math.cos(angle), Math.sin(angle));
			log.debug("fft(x={},inverse={}): wlen → {}", x, inverse, wlen);
            for (int i = 0; i < n; i += len) {
                Complex w = new Complex(1, 0);
				log.debug("fft(x={},inverse={}): w → {}", x, inverse, w);
                for (int j = 0; j < len / 2; j++) {
                    Complex u = x.get(i + j);
					log.debug("fft(x={},inverse={}): u → {}", x, inverse, u);
                    Complex v = w.multiply(x.get(i + j + len / 2));
					log.debug("fft(x={},inverse={}): v → {}", x, inverse, v);
                    x.set(i + j, u.add(v));
                    x.set(i + j + len / 2, u.subtract(v));
                    w = w.multiply(wlen);
                }
            }
        }
        x = inverseFFT(n, inverse, x);
		log.debug("<<< Exiting fft(x={},inverse={})", x, inverse);
        return x;
    }

    /* Find the log2(n) */
    public static int findLog2(int n) {
		log.debug(">>> Entering findLog2(n={})", n);
        int log2n = 0;
        while ((1 << log2n) < n) {
            log2n++;
        }
		log.debug("<<< Exiting findLog2(n={})", n);
        return log2n;
    }

    /* Swap the values of the signal with bit-reversal method */
    public static ArrayList<Complex> fftBitReversal(int n, int log2n, ArrayList<Complex> x) {
		log.debug(">>> Entering fftBitReversal(n={},log2n={},x={})", n, log2n, x);
        int reverse;
        for (int i = 0; i < n; i++) {
            reverse = reverseBits(i, log2n);
            if (i < reverse) {
				log.debug("fftBitReversal(n={},log2n={},x={}): reverse → {}", n, log2n, x, reverse);
                Collections.swap(x, i, reverse);
            }
        }
		log.debug("<<< Exiting fftBitReversal(n={},log2n={},x={})", n, log2n, x);
        return x;
    }

    /* Divide by n if we want the inverse FFT */
    public static ArrayList<Complex> inverseFFT(int n, boolean inverse, ArrayList<Complex> x) {
		log.debug(">>> Entering inverseFFT(n={},inverse={},x={})", n, inverse, x);
        if (inverse) {
            for (int i = 0; i < x.size(); i++) {
                Complex z = x.get(i);
				log.debug("inverseFFT(n={},inverse={},x={}): z → {}", n, inverse, x, z);
                x.set(i, z.divide(n));
            }
        }
		log.debug("<<< Exiting inverseFFT(n={},inverse={},x={})", n, inverse, x);
        return x;
    }

    /**
     * This function reverses the bits of a number. It is used in Cooley-Tukey
     * FFT algorithm.
     *
     * <p>
     * E.g. num = 13 = 00001101 in binary log2n = 8 Then reversed = 176 =
     * 10110000 in binary
     *
     * <p>
     * More info: https://cp-algorithms.com/algebra/fft.html
     * https://www.geeksforgeeks.org/write-an-efficient-c-program-to-reverse-bits-of-a-number/
     *
     * @param num The integer you want to reverse its bits.
     * @param log2n The number of bits you want to reverse.
     * @return The reversed number
     */
    private static int reverseBits(int num, int log2n) {
		log.debug(">>> Entering reverseBits(num={},log2n={})", num, log2n);
        int reversed = 0;
        for (int i = 0; i < log2n; i++) {
            if ((num & (1 << i)) != 0) {
                reversed |= 1 << (log2n - 1 - i);
            }
        }
		log.debug("<<< Exiting reverseBits(num={},log2n={})", num, log2n);
        return reversed;
    }

    /**
     * This method pads an ArrayList with zeros in order to have a size equal to
     * the next power of two of the previous size.
     *
     * @param x The ArrayList to be padded.
     */
    private static void paddingPowerOfTwo(Collection<Complex> x) {
		log.debug(">>> Entering paddingPowerOfTwo(x={})", x);
        int n = 1;
        int oldSize = x.size();
		log.debug("paddingPowerOfTwo(x={}): oldSize → {}", x, oldSize);
        while (n < oldSize) {
            n *= 2;
        }
        for (int i = 0; i < n - oldSize; i++) {
            x.add(new Complex());
        }
		log.debug("<<< Exiting paddingPowerOfTwo(x={})", x);
    }
}
