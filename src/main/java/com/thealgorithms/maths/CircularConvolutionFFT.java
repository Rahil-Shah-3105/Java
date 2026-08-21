package com.thealgorithms.maths;

import java.util.ArrayList;
import java.util.Collection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class for circular convolution of two discrete signals using the convolution
 * theorem.
 *
 * @author Ioannis Karavitsis
 * @version 1.0
 */
public final class CircularConvolutionFFT {
	private static final Logger log = LoggerFactory.getLogger(CircularConvolutionFFT.class);
    private CircularConvolutionFFT() {
	log.debug(">>> Entering CircularConvolutionFFT()");
    }

    /**
     * This method pads the signal with zeros until it reaches the new size.
     *
     * @param x The signal to be padded.
     * @param newSize The new size of the signal.
     */
    private static void padding(Collection<FFT.Complex> x, int newSize) {
		log.debug(">>> Entering padding(x={},newSize={})", x, newSize);
        if (x.size() < newSize) {
            int diff = newSize - x.size();
			log.debug("padding(x={},newSize={}): diff → {}", x, newSize, diff);
            for (int i = 0; i < diff; i++) {
                x.add(new FFT.Complex());
            }
        }
		log.debug("<<< Exiting padding(x={},newSize={})", x, newSize);
    }

    /**
     * Discrete circular convolution function. It uses the convolution theorem
     * for discrete signals: convolved = IDFT(DFT(a)*DFT(b)). Then we use the
     * FFT algorithm for faster calculations of the two DFTs and the final IDFT.
     *
     * <p>
     * More info: https://en.wikipedia.org/wiki/Convolution_theorem
     *
     * @param a The first signal.
     * @param b The other signal.
     * @return The convolved signal.
     */
    public static ArrayList<FFT.Complex> fftCircularConvolution(ArrayList<FFT.Complex> a, ArrayList<FFT.Complex> b) {
		log.debug(">>> Entering fftCircularConvolution(a={},b={})", a, b);
        int convolvedSize = Math.max(a.size(), b.size()); // The two signals must have the same size equal to the bigger one
        padding(a, convolvedSize); // Zero padding the smaller signal
		log.debug("fftCircularConvolution(a={},b={}): convolvedSize → {}", a, b, convolvedSize);
        padding(b, convolvedSize);

        /* Find the FFTs of both signal. Here we use the Bluestein algorithm because we want the FFT
         * to have the same length with the signal and not bigger */
        FFTBluestein.fftBluestein(a, false);
        FFTBluestein.fftBluestein(b, false);
        ArrayList<FFT.Complex> convolved = new ArrayList<>();
		log.debug("fftCircularConvolution(a={},b={}): convolved → {}", a, b, convolved);

        for (int i = 0; i < a.size(); i++) {
            convolved.add(a.get(i).multiply(b.get(i))); // FFT(a)*FFT(b)
        }
        FFTBluestein.fftBluestein(convolved, true); // IFFT

		log.debug("<<< Exiting fftCircularConvolution(a={},b={})", a, b);
        return convolved;
    }
}
