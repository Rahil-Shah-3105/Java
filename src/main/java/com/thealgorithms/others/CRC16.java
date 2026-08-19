package com.thealgorithms.others;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Generates a crc16 checksum for a given string
 */
public final class CRC16 {
	private static final Logger log = LoggerFactory.getLogger(CRC16.class);
    private CRC16() {
	log.debug(">>> Entering CRC16()");
    }

    public static void main(String[] args) {
		log.debug(">>> Entering main(args={})", args);
        System.out.println(crc16("Hello World!"));
		log.debug("<<< Exiting main(args={})", args);
    }

    public static String crc16(String message) {
		log.debug(">>> Entering crc16(message={})", message);
        int crc = 0xFFFF; // initial value
        int polynomial = 0x1021; // 0001 0000 0010 0001 (0, 5, 12)
        byte[] bytes = message.getBytes();

        for (byte b : bytes) {
            for (int i = 0; i < 8; i++) {
                boolean bit = ((b >> (7 - i) & 1) == 1);
				log.debug("crc16(message={}): bit → {}", message, bit);
                boolean c15 = ((crc >> 15 & 1) == 1);
				log.debug("crc16(message={}): c15 → {}", message, c15);
                crc <<= 1;
                if (c15 ^ bit) {
                    crc ^= polynomial;
                }
            }
        }
        crc &= 0xffff;
		log.debug("<<< Exiting crc16(message={})", message);
        return Integer.toHexString(crc).toUpperCase();
    }
}
