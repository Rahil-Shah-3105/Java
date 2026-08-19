package com.thealgorithms.ciphers.a5;

import java.util.BitSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LFSR implements BaseLFSR {
private static final Logger log = LoggerFactory.getLogger(LFSR.class);

    private final BitSet register;
    private final int length;
    private final int clockBitIndex;
    private final int[] tappingBitsIndices;

    public LFSR(int length, int clockBitIndex, int[] tappingBitsIndices) {
		log.debug(">>> Entering LFSR(length={},clockBitIndex={},tappingBitsIndices=<redacted>)", length, clockBitIndex);
		log.debug("LFSR(length={},clockBitIndex={},tappingBitsIndices=<redacted>): clockBitIndex → {}", length, clockBitIndex, clockBitIndex);
        this.length = length;
		log.debug("LFSR(length={},clockBitIndex={},tappingBitsIndices=<redacted>): this.length → {}", length, clockBitIndex, this.length);
        this.clockBitIndex = clockBitIndex;
        this.tappingBitsIndices = tappingBitsIndices;
        register = new BitSet(length);
		log.debug("<<< Exiting LFSR(length={},clockBitIndex={},tappingBitsIndices=<redacted>)", length, clockBitIndex);
    }

    @Override
    public void initialize(BitSet sessionKey, BitSet frameCounter) {
		log.debug(">>> Entering initialize(sessionKey=<redacted>,frameCounter={})", frameCounter);
        register.clear();
        clock(sessionKey, SESSION_KEY_LENGTH);
        clock(frameCounter, FRAME_COUNTER_LENGTH);
		log.debug("<<< Exiting initialize(sessionKey=<redacted>,frameCounter={})", frameCounter);
    }

    private void clock(BitSet key, int keyLength) {
		log.debug(">>> Entering clock(key={},keyLength={})", key, keyLength);
        // We start from reverse because LFSR 0 index is the left most bit
        // while key 0 index is right most bit, so we reverse it
        for (int i = keyLength - 1; i >= 0; --i) {
            var newBit = key.get(i) ^ xorTappingBits();
			log.debug("clock(key={},keyLength={}): newBit → {}", key, keyLength, newBit);
            pushBit(newBit);
        }
		log.debug("<<< Exiting clock(key={},keyLength={})", key, keyLength);
    }

    @Override
    public boolean clock() {
        return pushBit(xorTappingBits());
    }

    public boolean getClockBit() {
		log.debug(">>> Entering getClockBit()");
		log.debug("<<< Exiting getClockBit()");
        return register.get(clockBitIndex);
    }

    public boolean get(int bitIndex) {
		log.debug(">>> Entering get(bitIndex={})", bitIndex);
		log.debug("<<< Exiting get(bitIndex={})", bitIndex);
        return register.get(bitIndex);
    }

    public boolean getLastBit() {
		log.debug(">>> Entering getLastBit()");
		log.debug("<<< Exiting getLastBit()");
        return register.get(length - 1);
    }

    private boolean xorTappingBits() {
		log.debug(">>> Entering xorTappingBits()");
        boolean result = false;
        for (int i : tappingBitsIndices) {
			log.debug("xorTappingBits(): result → {}", result);
            result ^= register.get(i);
        }
		log.debug("<<< Exiting xorTappingBits()");
        return result;
    }

    private boolean pushBit(boolean bit) {
		log.debug(">>> Entering pushBit(bit={})", bit);
        boolean discardedBit = rightShift();
        register.set(0, bit);
		log.debug("pushBit(bit={}): discardedBit → {}", bit, discardedBit);
		log.debug("<<< Exiting pushBit(bit={})", bit);
        return discardedBit;
    }

    private boolean rightShift() {
		log.debug(">>> Entering rightShift()");
        boolean discardedBit = get(length - 1);
        for (int i = length - 1; i > 0; --i) {
			log.debug("rightShift(): discardedBit → {}", discardedBit);
            register.set(i, get(i - 1));
        }
        register.set(0, false);
		log.debug("<<< Exiting rightShift()");
        return discardedBit;
    }

    @Override
    public String toString() {
		log.debug(">>> Entering toString()");
		log.debug("<<< Exiting toString()");
        return register.toString();
    }
}
