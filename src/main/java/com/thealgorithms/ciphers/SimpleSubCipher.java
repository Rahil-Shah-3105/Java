package com.thealgorithms.ciphers;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The simple substitution cipher is a cipher that has been in use for many
 * hundreds of years (an excellent history is given in Simon Singhs 'the Code
 * Book'). It basically consists of substituting every plaintext character for a
 * different ciphertext character. It differs from the Caesar cipher in that the
 * cipher alphabet is not simply the alphabet shifted, it is completely jumbled.
 */
public class SimpleSubCipher {
private static final Logger log = LoggerFactory.getLogger(SimpleSubCipher.class);

    /**
     * Encrypt text by replacing each element with its opposite character.
     *
     * @param message
     * @param cipherSmall
     * @return Encrypted message
     */
    public String encode(String message, String cipherSmall) {
		log.debug(">>> Entering encode(message={},cipherSmall={})", message, cipherSmall);
        StringBuilder encoded = new StringBuilder();

		log.debug("encode(message={},cipherSmall={}): encoded → {}", message, cipherSmall, encoded);
        // This map is used to encode
        Map<Character, Character> cipherMap = new HashMap<>();
		log.debug("encode(message={},cipherSmall={}): cipherMap → {}", message, cipherSmall, cipherMap);

        char beginSmallLetter = 'a';
		log.debug("encode(message={},cipherSmall={}): beginSmallLetter → {}", message, cipherSmall, beginSmallLetter);
        char beginCapitalLetter = 'A';
		log.debug("encode(message={},cipherSmall={}): beginCapitalLetter → {}", message, cipherSmall, beginCapitalLetter);

        cipherSmall = cipherSmall.toLowerCase();
		log.debug("encode(message={},cipherSmall={}): cipherSmall → {}", message, cipherSmall, cipherSmall);
        String cipherCapital = cipherSmall.toUpperCase();
		log.debug("encode(message={},cipherSmall={}): cipherCapital → {}", message, cipherSmall, cipherCapital);

        // To handle Small and Capital letters
        for (int i = 0; i < cipherSmall.length(); i++) {
            cipherMap.put(beginSmallLetter++, cipherSmall.charAt(i));
            cipherMap.put(beginCapitalLetter++, cipherCapital.charAt(i));
        }

        for (int i = 0; i < message.length(); i++) {
            if (Character.isAlphabetic(message.charAt(i))) {
                encoded.append(cipherMap.get(message.charAt(i)));
            } else {
                encoded.append(message.charAt(i));
            }
        }

		log.debug("<<< Exiting encode(message={},cipherSmall={})", message, cipherSmall);
        return encoded.toString();
    }

    /**
     * Decrypt message by replacing each element with its opposite character in
     * cipher.
     *
     * @param encryptedMessage
     * @param cipherSmall
     * @return message
     */
    public String decode(String encryptedMessage, String cipherSmall) {
		log.debug(">>> Entering decode(encryptedMessage={},cipherSmall={})", encryptedMessage, cipherSmall);
        StringBuilder decoded = new StringBuilder();

		log.debug("decode(encryptedMessage={},cipherSmall={}): decoded → {}", encryptedMessage, cipherSmall, decoded);
        Map<Character, Character> cipherMap = new HashMap<>();
		log.debug("decode(encryptedMessage={},cipherSmall={}): cipherMap → {}", encryptedMessage, cipherSmall, cipherMap);

        char beginSmallLetter = 'a';
		log.debug("decode(encryptedMessage={},cipherSmall={}): beginSmallLetter → {}", encryptedMessage, cipherSmall, beginSmallLetter);
        char beginCapitalLetter = 'A';
		log.debug("decode(encryptedMessage={},cipherSmall={}): beginCapitalLetter → {}", encryptedMessage, cipherSmall, beginCapitalLetter);

        cipherSmall = cipherSmall.toLowerCase();
		log.debug("decode(encryptedMessage={},cipherSmall={}): cipherSmall → {}", encryptedMessage, cipherSmall, cipherSmall);
        String cipherCapital = cipherSmall.toUpperCase();
		log.debug("decode(encryptedMessage={},cipherSmall={}): cipherCapital → {}", encryptedMessage, cipherSmall, cipherCapital);

        for (int i = 0; i < cipherSmall.length(); i++) {
            cipherMap.put(cipherSmall.charAt(i), beginSmallLetter++);
            cipherMap.put(cipherCapital.charAt(i), beginCapitalLetter++);
        }

        for (int i = 0; i < encryptedMessage.length(); i++) {
            if (Character.isAlphabetic(encryptedMessage.charAt(i))) {
                decoded.append(cipherMap.get(encryptedMessage.charAt(i)));
            } else {
                decoded.append(encryptedMessage.charAt(i));
            }
        }

		log.debug("<<< Exiting decode(encryptedMessage={},cipherSmall={})", encryptedMessage, cipherSmall);
        return decoded.toString();
    }
}
