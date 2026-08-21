package com.thealgorithms.ciphers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HillCipher {
private static final Logger log = LoggerFactory.getLogger(HillCipher.class);

    // Encrypts the message using the key matrix
    public String encrypt(String message, int[][] keyMatrix) {
		log.debug(">>> Entering encrypt(message={},keyMatrix={})", message, keyMatrix);
        message = message.toUpperCase().replaceAll("[^A-Z]", "");
        int matrixSize = keyMatrix.length;
		log.debug("encrypt(message={},keyMatrix={}): message → {}", message, keyMatrix, message);
        validateDeterminant(keyMatrix, matrixSize);

        StringBuilder cipherText = new StringBuilder();
		log.debug("encrypt(message={},keyMatrix={}): cipherText → {}", message, keyMatrix, cipherText);
        int[] messageVector = new int[matrixSize];
        int[] cipherVector = new int[matrixSize];
        int index = 0;

        while (index < message.length()) {
            for (int i = 0; i < matrixSize; i++) {
                if (index < message.length()) {
                    messageVector[i] = message.charAt(index++) - 'A';
                } else {
                    messageVector[i] = 'X' - 'A'; // Padding with 'X' if needed
                }
            }

            for (int i = 0; i < matrixSize; i++) {
                cipherVector[i] = 0;
                for (int j = 0; j < matrixSize; j++) {
                    cipherVector[i] += keyMatrix[i][j] * messageVector[j];
                }
                cipherVector[i] = cipherVector[i] % 26;
                cipherText.append((char) (cipherVector[i] + 'A'));
            }
        }

		log.debug("<<< Exiting encrypt(message={},keyMatrix={})", message, keyMatrix);
        return cipherText.toString();
    }

    // Decrypts the message using the inverse key matrix
    public String decrypt(String message, int[][] inverseKeyMatrix) {
		log.debug(">>> Entering decrypt(message={},inverseKeyMatrix={})", message, inverseKeyMatrix);
        message = message.toUpperCase().replaceAll("[^A-Z]", "");
        int matrixSize = inverseKeyMatrix.length;
		log.debug("decrypt(message={},inverseKeyMatrix={}): message → {}", message, inverseKeyMatrix, message);
        validateDeterminant(inverseKeyMatrix, matrixSize);

        StringBuilder plainText = new StringBuilder();
		log.debug("decrypt(message={},inverseKeyMatrix={}): plainText → {}", message, inverseKeyMatrix, plainText);
        int[] messageVector = new int[matrixSize];
        int[] plainVector = new int[matrixSize];
        int index = 0;

        while (index < message.length()) {
            for (int i = 0; i < matrixSize; i++) {
                if (index < message.length()) {
                    messageVector[i] = message.charAt(index++) - 'A';
                } else {
                    messageVector[i] = 'X' - 'A'; // Padding with 'X' if needed
                }
            }

            for (int i = 0; i < matrixSize; i++) {
                plainVector[i] = 0;
                for (int j = 0; j < matrixSize; j++) {
                    plainVector[i] += inverseKeyMatrix[i][j] * messageVector[j];
                }
                plainVector[i] = plainVector[i] % 26;
                plainText.append((char) (plainVector[i] + 'A'));
            }
        }

		log.debug("<<< Exiting decrypt(message={},inverseKeyMatrix={})", message, inverseKeyMatrix);
        return plainText.toString();
    }

    // Validates that the determinant of the key matrix is not zero modulo 26
    private void validateDeterminant(int[][] keyMatrix, int n) {
		log.debug(">>> Entering validateDeterminant(keyMatrix={},n={})", keyMatrix, n);
        int det = determinant(keyMatrix, n) % 26;
        if (det == 0) {
			log.warn("Throwing IllegalArgumentException from validateDeterminant(keyMatrix={},n={})", keyMatrix, n);
			log.debug("validateDeterminant(keyMatrix={},n={}): det → {}", keyMatrix, n, det);
		log.debug("<<< Exiting validateDeterminant(keyMatrix={},n={})", keyMatrix, n);
            throw new IllegalArgumentException("Invalid key matrix. Determinant is zero modulo 26.");
        }
    }

    // Computes the determinant of a matrix recursively
    private int determinant(int[][] matrix, int n) {
		log.debug(">>> Entering determinant(matrix={},n={})", matrix, n);
        int det = 0;
        if (n == 1) {
            return matrix[0][0];
        }
        int sign = 1;
		log.debug("determinant(matrix={},n={}): sign → {}", matrix, n, sign);
        int[][] subMatrix = new int[n - 1][n - 1];
        for (int x = 0; x < n; x++) {
            int subI = 0;
            for (int i = 1; i < n; i++) {
                int subJ = 0;
                for (int j = 0; j < n; j++) {
                    if (j != x) {
                        subMatrix[subI][subJ++] = matrix[i][j];
                    }
                }
                subI++;
            }
            det += sign * matrix[0][x] * determinant(subMatrix, n - 1);
            sign = -sign;
        }
		log.debug("<<< Exiting determinant(matrix={},n={})", matrix, n);
        return det;
    }
}
