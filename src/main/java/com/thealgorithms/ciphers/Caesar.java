package com.thealgorithms.ciphers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A Java implementation of Caesar Cipher. /It is a type of substitution cipher
 * in which each letter in the plaintext is replaced by a letter some fixed
 * number of positions down the alphabet. /
 *
 * @author FAHRI YARDIMCI
 * @author khalil2535
 */
public class Caesar {
	private static final Logger log = LoggerFactory.getLogger(Caesar.class);
    private static int normalizeShift(final int shift) {
		log.debug(">>> Entering normalizeShift(shift={})", shift);
		log.debug("<<< Exiting normalizeShift(shift={})", shift);
        return ((shift % 26) + 26) % 26;
    }

    /**
     * Encrypt text by shifting every Latin char by add number shift for ASCII
     * Example : A + 1 -> B
     *
     * @return Encrypted message
     */
    public String encode(String message, int shift) {
		log.debug(">>> Entering encode(message={},shift={})", message, shift);
        StringBuilder encoded = new StringBuilder();

		log.debug("encode(message={},shift={}): encoded → {}", message, shift, encoded);
        final int shiftChar = normalizeShift(shift);
		log.debug("encode(message={},shift={}): shiftChar → {}", message, shift, shiftChar);

        final int length = message.length();
		log.debug("encode(message={},shift={}): length → {}", message, shift, length);
        for (int i = 0; i < length; i++) {
            final char current = message.charAt(i);
			log.debug("encode(message={},shift={}): current → {}", message, shift, current);

            if (isCapitalLatinLetter(current)) {
                final int shifted = current + shiftChar;
                encoded.append((char) (shifted > 'Z' ? shifted - 26 : shifted)); // 26 = number of latin letters
            } else if (isSmallLatinLetter(current)) {
                final int shifted = current + shiftChar;
                encoded.append((char) (shifted > 'z' ? shifted - 26 : shifted)); // 26 = number of latin letters
            } else {
                encoded.append(current);
            }
        }
		log.debug("<<< Exiting encode(message={},shift={})", message, shift);
        return encoded.toString();
    }

    /**
     * Decrypt message by shifting back every Latin char to previous the ASCII
     * Example : B - 1 -> A
     *
     * @return message
     */
    public String decode(String encryptedMessage, int shift) {
		log.debug(">>> Entering decode(encryptedMessage={},shift={})", encryptedMessage, shift);
        StringBuilder decoded = new StringBuilder();

		log.debug("decode(encryptedMessage={},shift={}): decoded → {}", encryptedMessage, shift, decoded);
        final int shiftChar = normalizeShift(shift);
		log.debug("decode(encryptedMessage={},shift={}): shiftChar → {}", encryptedMessage, shift, shiftChar);

        final int length = encryptedMessage.length();
		log.debug("decode(encryptedMessage={},shift={}): length → {}", encryptedMessage, shift, length);
        for (int i = 0; i < length; i++) {
            final char current = encryptedMessage.charAt(i);
			log.debug("decode(encryptedMessage={},shift={}): current → {}", encryptedMessage, shift, current);
            if (isCapitalLatinLetter(current)) {
                final int shifted = current - shiftChar;
                decoded.append((char) (shifted < 'A' ? shifted + 26 : shifted)); // 26 = number of latin letters
            } else if (isSmallLatinLetter(current)) {
                final int shifted = current - shiftChar;
                decoded.append((char) (shifted < 'a' ? shifted + 26 : shifted)); // 26 = number of latin letters
            } else {
                decoded.append(current);
            }
        }
		log.debug("<<< Exiting decode(encryptedMessage={},shift={})", encryptedMessage, shift);
        return decoded.toString();
    }

    /**
     * @return true if character is capital Latin letter or false for others
     */
    private static boolean isCapitalLatinLetter(char c) {
		log.debug(">>> Entering isCapitalLatinLetter(c={})", c);
		log.debug("<<< Exiting isCapitalLatinLetter(c={})", c);
        return c >= 'A' && c <= 'Z';
    }

    /**
     * @return true if character is small Latin letter or false for others
     */
    private static boolean isSmallLatinLetter(char c) {
		log.debug(">>> Entering isSmallLatinLetter(c={})", c);
		log.debug("<<< Exiting isSmallLatinLetter(c={})", c);
        return c >= 'a' && c <= 'z';
    }

    /**
     *  @return string array which contains all the possible decoded combination.
     */
    public String[] bruteforce(String encryptedMessage) {
		log.debug(">>> Entering bruteforce(encryptedMessage={})", encryptedMessage);
        String[] listOfAllTheAnswers = new String[27];
        for (int i = 0; i <= 26; i++) {
            listOfAllTheAnswers[i] = decode(encryptedMessage, i);
        }

		log.debug("<<< Exiting bruteforce(encryptedMessage={})", encryptedMessage);
        return listOfAllTheAnswers;
    }
}
