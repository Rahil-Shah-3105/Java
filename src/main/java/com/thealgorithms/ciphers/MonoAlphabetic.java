package com.thealgorithms.ciphers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MonoAlphabetic {
private static final Logger log = LoggerFactory.getLogger(MonoAlphabetic.class);

    private MonoAlphabetic() {
		log.debug(">>> Entering MonoAlphabetic()");
		log.debug("<<< Exiting MonoAlphabetic()");
        throw new UnsupportedOperationException("Utility class");
    }

    // Encryption method
    public static String encrypt(String data, String key) {
		log.debug(">>> Entering encrypt(data={},key={})", data, key);
        if (!data.matches("[A-Z]+")) {
			log.warn("Throwing IllegalArgumentException from encrypt(data={},key={})", data, key);
            throw new IllegalArgumentException("Input data contains invalid characters. Only uppercase A-Z are allowed.");
        }
        StringBuilder sb = new StringBuilder();
		log.debug("encrypt(data={},key={}): sb → {}", data, key, sb);

        // Encrypt each character
        for (char c : data.toCharArray()) {
            int idx = charToPos(c); // Get the index of the character
			log.debug("encrypt(data={},key={}): idx → {}", data, key, idx);
            sb.append(key.charAt(idx)); // Map to the corresponding character in the key
        }
		log.debug("<<< Exiting encrypt(data={},key={})", data, key);
        return sb.toString();
    }

    // Decryption method
    public static String decrypt(String data, String key) {
		log.debug(">>> Entering decrypt(data={},key={})", data, key);
        StringBuilder sb = new StringBuilder();

		log.debug("decrypt(data={},key={}): sb → {}", data, key, sb);
        // Decrypt each character
        for (char c : data.toCharArray()) {
            int idx = key.indexOf(c); // Find the index of the character in the key
			log.debug("decrypt(data={},key={}): idx → {}", data, key, idx);
            if (idx == -1) {
				log.warn("Throwing IllegalArgumentException from decrypt(data={},key={})", data, key);
                throw new IllegalArgumentException("Input data contains invalid characters.");
            }
            sb.append(posToChar(idx)); // Convert the index back to the original character
        }
		log.debug("<<< Exiting decrypt(data={},key={})", data, key);
        return sb.toString();
    }

    // Helper method: Convert a character to its position in the alphabet
    private static int charToPos(char c) {
		log.debug(">>> Entering charToPos(c={})", c);
		log.debug("<<< Exiting charToPos(c={})", c);
        return c - 'A'; // Subtract 'A' to get position (0 for A, 1 for B, etc.)
    }

    // Helper method: Convert a position in the alphabet to a character
    private static char posToChar(int pos) {
		log.debug(">>> Entering posToChar(pos={})", pos);
		log.debug("<<< Exiting posToChar(pos={})", pos);
        return (char) (pos + 'A'); // Add 'A' to convert position back to character
    }
}
