package com.thealgorithms.ciphers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The Autokey Cipher is an interesting and historically significant encryption method,
 * as it improves upon the classic Vigenère Cipher by using the plaintext itself to
 * extend the key. This makes it harder to break using frequency analysis, as it
 * doesn’t rely solely on a repeated key.
 * https://en.wikipedia.org/wiki/Autokey_cipher
 *
 * @author bennybebo
 */
public class Autokey {
private static final Logger log = LoggerFactory.getLogger(Autokey.class);

    // Encrypts the plaintext using the Autokey cipher
    public String encrypt(String plaintext, String keyword) {
		log.debug(">>> Entering encrypt(plaintext={},keyword={})", plaintext, keyword);
        plaintext = plaintext.toUpperCase().replaceAll("[^A-Z]", ""); // Sanitize input
        keyword = keyword.toUpperCase();
		log.debug("encrypt(plaintext={},keyword={}): keyword → {}", plaintext, keyword, keyword);
		log.debug("encrypt(plaintext={},keyword={}): plaintext → {}", plaintext, keyword, plaintext);

        StringBuilder extendedKey = new StringBuilder(keyword);
		log.debug("encrypt(plaintext={},keyword={}): extendedKey → {}", plaintext, keyword, extendedKey);
        extendedKey.append(plaintext); // Extend key with plaintext

        StringBuilder ciphertext = new StringBuilder();
		log.debug("encrypt(plaintext={},keyword={}): ciphertext → {}", plaintext, keyword, ciphertext);

        for (int i = 0; i < plaintext.length(); i++) {
            char plainChar = plaintext.charAt(i);
			log.debug("encrypt(plaintext={},keyword={}): plainChar → {}", plaintext, keyword, plainChar);
            char keyChar = extendedKey.charAt(i);
			log.debug("encrypt(plaintext={},keyword={}): keyChar → {}", plaintext, keyword, keyChar);

            int encryptedChar = (plainChar - 'A' + keyChar - 'A') % 26 + 'A';
			log.debug("encrypt(plaintext={},keyword={}): encryptedChar → {}", plaintext, keyword, encryptedChar);
            ciphertext.append((char) encryptedChar);
        }

		log.debug("<<< Exiting encrypt(plaintext={},keyword={})", plaintext, keyword);
        return ciphertext.toString();
    }

    // Decrypts the ciphertext using the Autokey cipher
    public String decrypt(String ciphertext, String keyword) {
		log.debug(">>> Entering decrypt(ciphertext={},keyword={})", ciphertext, keyword);
        ciphertext = ciphertext.toUpperCase().replaceAll("[^A-Z]", ""); // Sanitize input
        keyword = keyword.toUpperCase();
		log.debug("decrypt(ciphertext={},keyword={}): keyword → {}", ciphertext, keyword, keyword);
		log.debug("decrypt(ciphertext={},keyword={}): ciphertext → {}", ciphertext, keyword, ciphertext);

        StringBuilder plaintext = new StringBuilder();
		log.debug("decrypt(ciphertext={},keyword={}): plaintext → {}", ciphertext, keyword, plaintext);
        StringBuilder extendedKey = new StringBuilder(keyword);
		log.debug("decrypt(ciphertext={},keyword={}): extendedKey → {}", ciphertext, keyword, extendedKey);

        for (int i = 0; i < ciphertext.length(); i++) {
            char cipherChar = ciphertext.charAt(i);
			log.debug("decrypt(ciphertext={},keyword={}): cipherChar → {}", ciphertext, keyword, cipherChar);
            char keyChar = extendedKey.charAt(i);
			log.debug("decrypt(ciphertext={},keyword={}): keyChar → {}", ciphertext, keyword, keyChar);

            int decryptedChar = (cipherChar - 'A' - (keyChar - 'A') + 26) % 26 + 'A';
			log.debug("decrypt(ciphertext={},keyword={}): decryptedChar → {}", ciphertext, keyword, decryptedChar);
            plaintext.append((char) decryptedChar);

            extendedKey.append((char) decryptedChar); // Extend key with each decrypted char
        }

		log.debug("<<< Exiting decrypt(ciphertext={},keyword={})", ciphertext, keyword);
        return plaintext.toString();
    }
}
