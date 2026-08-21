package com.thealgorithms.ciphers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlayfairCipher {
private static final Logger log = LoggerFactory.getLogger(PlayfairCipher.class);

    private char[][] matrix;
    private String key;

    public PlayfairCipher(String key) {
		log.debug(">>> Entering PlayfairCipher(key={})", key);
        this.key = key;
		log.debug("PlayfairCipher(key={}): this.key → {}", key, this.key);
        generateMatrix();
		log.debug("<<< Exiting PlayfairCipher(key={})", key);
    }

    public String encrypt(String plaintext) {
		log.debug(">>> Entering encrypt(plaintext={})", plaintext);
        plaintext = prepareText(plaintext.replace("J", "I"));
        StringBuilder ciphertext = new StringBuilder();
		log.debug("encrypt(plaintext={}): ciphertext → {}", plaintext, ciphertext);
		log.debug("encrypt(plaintext={}): plaintext → {}", plaintext, plaintext);
        for (int i = 0; i < plaintext.length(); i += 2) {
            char char1 = plaintext.charAt(i);
			log.debug("encrypt(plaintext={}): char1 → {}", plaintext, char1);
            char char2 = plaintext.charAt(i + 1);
			log.debug("encrypt(plaintext={}): char2 → {}", plaintext, char2);
            int[] pos1 = findPosition(char1);
            int[] pos2 = findPosition(char2);
            int row1 = pos1[0];
            int col1 = pos1[1];
            int row2 = pos2[0];
            int col2 = pos2[1];
            if (row1 == row2) {
                ciphertext.append(matrix[row1][(col1 + 1) % 5]);
                ciphertext.append(matrix[row2][(col2 + 1) % 5]);
            } else if (col1 == col2) {
                ciphertext.append(matrix[(row1 + 1) % 5][col1]);
                ciphertext.append(matrix[(row2 + 1) % 5][col2]);
            } else {
                ciphertext.append(matrix[row1][col2]);
                ciphertext.append(matrix[row2][col1]);
            }
        }
		log.debug("<<< Exiting encrypt(plaintext={})", plaintext);
        return ciphertext.toString();
    }

    public String decrypt(String ciphertext) {
		log.debug(">>> Entering decrypt(ciphertext={})", ciphertext);
        StringBuilder plaintext = new StringBuilder();
        for (int i = 0; i < ciphertext.length(); i += 2) {
			log.debug("decrypt(ciphertext={}): plaintext → {}", ciphertext, plaintext);
            char char1 = ciphertext.charAt(i);
			log.debug("decrypt(ciphertext={}): char1 → {}", ciphertext, char1);
            char char2 = ciphertext.charAt(i + 1);
			log.debug("decrypt(ciphertext={}): char2 → {}", ciphertext, char2);
            int[] pos1 = findPosition(char1);
            int[] pos2 = findPosition(char2);
            int row1 = pos1[0];
            int col1 = pos1[1];
            int row2 = pos2[0];
            int col2 = pos2[1];
            if (row1 == row2) {
                plaintext.append(matrix[row1][(col1 + 4) % 5]);
                plaintext.append(matrix[row2][(col2 + 4) % 5]);
            } else if (col1 == col2) {
                plaintext.append(matrix[(row1 + 4) % 5][col1]);
                plaintext.append(matrix[(row2 + 4) % 5][col2]);
            } else {
                plaintext.append(matrix[row1][col2]);
                plaintext.append(matrix[row2][col1]);
            }
        }
		log.debug("<<< Exiting decrypt(ciphertext={})", ciphertext);
        return plaintext.toString();
    }

    private void generateMatrix() {
		log.debug(">>> Entering generateMatrix()");
        String keyWithoutDuplicates = removeDuplicateChars(key + "ABCDEFGHIKLMNOPQRSTUVWXYZ");
        matrix = new char[5][5];
		log.debug("generateMatrix(): matrix → {}", matrix);
		log.debug("generateMatrix(): keyWithoutDuplicates → {}", keyWithoutDuplicates);
        int index = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matrix[i][j] = keyWithoutDuplicates.charAt(index);
                index++;
            }
        }
		log.debug("<<< Exiting generateMatrix()");
    }

    private String removeDuplicateChars(String str) {
		log.debug(">>> Entering removeDuplicateChars(str={})", str);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
			log.debug("removeDuplicateChars(str={}): result → {}", str, result);
            if (result.indexOf(String.valueOf(str.charAt(i))) == -1) {
                result.append(str.charAt(i));
            }
        }
		log.debug("<<< Exiting removeDuplicateChars(str={})", str);
        return result.toString();
    }

    private String prepareText(String text) {
		log.debug(">>> Entering prepareText(text={})", text);
        text = text.toUpperCase().replaceAll("[^A-Z]", "");
        StringBuilder preparedText = new StringBuilder();
		log.debug("prepareText(text={}): preparedText → {}", text, preparedText);
        char prevChar = '\0';
		log.debug("prepareText(text={}): prevChar → {}", text, prevChar);
		log.debug("prepareText(text={}): text → {}", text, text);
        for (char c : text.toCharArray()) {
            if (c != prevChar) {
                preparedText.append(c);
                prevChar = c;
            } else {
                preparedText.append('X').append(c);
                prevChar = '\0';
            }
        }
        if (preparedText.length() % 2 != 0) {
            preparedText.append('X');
        }
		log.debug("<<< Exiting prepareText(text={})", text);
        return preparedText.toString();
    }

    private int[] findPosition(char c) {
		log.debug(">>> Entering findPosition(c={})", c);
        int[] pos = new int[2];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matrix[i][j] == c) {
                    pos[0] = i;
                    pos[1] = j;
                    return pos;
                }
            }
        }
		log.debug("<<< Exiting findPosition(c={})", c);
        return pos;
    }

    public void printMatrix() {
		log.debug(">>> Entering printMatrix()");
        System.out.println("\nPlayfair Cipher Matrix:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
		log.debug("<<< Exiting printMatrix()");
    }
}
