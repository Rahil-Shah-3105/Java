package com.thealgorithms.others;

import java.util.BitSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Generates a crc32 checksum for a given string or byte array
 */
public final class CRC32 {
	private static final Logger log = LoggerFactory.getLogger(CRC32.class);
    private CRC32() {
	log.debug(">>> Entering CRC32()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        System.out.println(Integer.toHexString(crc32("Hello World")));
		log.debug("<<< Exiting main(args={})", args);
    }

    public static int crc32(String str) {
		log.debug(">>> Entering crc32(str={})", str);
        return crc32(str.getBytes());
    }

    public static int crc32(byte[] data) {
        BitSet bitSet = BitSet.valueOf(data);
        int crc32 = 0xFFFFFFFF; // initial value
        for (int i = 0; i < data.length * 8; i++) {
            if (((crc32 >>> 31) & 1) != (bitSet.get(i) ? 1 : 0)) {
                crc32 = (crc32 << 1) ^ 0x04C11DB7; // xor with polynomial
            } else {
                crc32 = (crc32 << 1);
            }
        }
        crc32 = Integer.reverse(crc32); // result reflect
        return crc32 ^ 0xFFFFFFFF; // final xor value
    }
}
