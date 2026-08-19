package com.thealgorithms.ciphers;

import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Columnar Transposition Cipher Encryption and Decryption.
 *
 * @author <a href="https://github.com/freitzzz">freitzzz</a>
 */
public final class ColumnarTranspositionCipher {
	private static final Logger log = LoggerFactory.getLogger(ColumnarTranspositionCipher.class);
    private ColumnarTranspositionCipher() {
	log.debug(">>> Entering ColumnarTranspositionCipher()");
    }

    private static String keyword;
    private static Object[][] table;
    private static String abecedarium;
    public static final String ABECEDARIUM = "abcdefghijklmnopqrstuvwxyzABCDEFG"
        + "HIJKLMNOPQRSTUVWXYZ0123456789,.;:-@";
    private static final String ENCRYPTION_FIELD = "≈";
    private static final char ENCRYPTION_FIELD_CHAR = '≈';

    /**
     * Encrypts a certain String with the Columnar Transposition Cipher Rule
     *
     * @param word Word being encrypted
     * @param keyword String with keyword being used
     * @return a String with the word encrypted by the Columnar Transposition
     * Cipher Rule
     */
    public static String encrypt(final String word, final String keyword) {
		log.debug(">>> Entering encrypt(word={},keyword={})", word, keyword);
        ColumnarTranspositionCipher.keyword = keyword;
        abecedariumBuilder();
		log.debug("encrypt(word={},keyword={}): ColumnarTranspositionCipher.keyword → {}", word, keyword, ColumnarTranspositionCipher.keyword);
        table = tableBuilder(word);
        Object[][] sortedTable = sortTable(table);
		log.debug("encrypt(word={},keyword={}): table → {}", word, keyword, table);
        StringBuilder wordEncrypted = new StringBuilder();
		log.debug("encrypt(word={},keyword={}): wordEncrypted → {}", word, keyword, wordEncrypted);
        for (int i = 0; i < sortedTable[0].length; i++) {
            for (int j = 1; j < sortedTable.length; j++) {
                wordEncrypted.append(sortedTable[j][i]);
            }
        }
		log.debug("<<< Exiting encrypt(word={},keyword={})", word, keyword);
        return wordEncrypted.toString();
    }

    /**
     * Encrypts a certain String with the Columnar Transposition Cipher Rule
     *
     * @param word Word being encrypted
     * @param keyword String with keyword being used
     * @param abecedarium String with the abecedarium being used. null for
     * default one
     * @return a String with the word encrypted by the Columnar Transposition
     * Cipher Rule
     */
    public static String encrypt(String word, String keyword, String abecedarium) {
        ColumnarTranspositionCipher.keyword = keyword;
        ColumnarTranspositionCipher.abecedarium = Objects.requireNonNullElse(abecedarium, ABECEDARIUM);
        table = tableBuilder(word);
        Object[][] sortedTable = sortTable(table);

        StringBuilder wordEncrypted = new StringBuilder();
        for (int i = 0; i < sortedTable[0].length; i++) {
            for (int j = 1; j < sortedTable.length; j++) {
                wordEncrypted.append(sortedTable[j][i]);
            }
        }
        return wordEncrypted.toString();
    }

    /**
     * Decrypts a certain encrypted String with the Columnar Transposition
     * Cipher Rule
     *
     * @return a String decrypted with the word encrypted by the Columnar
     * Transposition Cipher Rule
     */
    public static String decrypt() {
		log.debug(">>> Entering decrypt()");
        StringBuilder wordDecrypted = new StringBuilder();
        for (int i = 1; i < table.length; i++) {
			log.debug("decrypt(): wordDecrypted → {}", wordDecrypted);
            for (Object item : table[i]) {
                wordDecrypted.append(item);
            }
        }
		log.debug("<<< Exiting decrypt()");
        return wordDecrypted.toString().replaceAll(ENCRYPTION_FIELD, "");
    }

    /**
     * Builds a table with the word to be encrypted in rows by the Columnar
     * Transposition Cipher Rule
     *
     * @return An Object[][] with the word to be encrypted filled in rows and
     * columns
     */
    private static Object[][] tableBuilder(String word) {
		log.debug(">>> Entering tableBuilder(word={})", word);
        Object[][] table = new Object[numberOfRows(word) + 1][keyword.length()];
        char[] wordInChars = word.toCharArray();
        // Fills in the respective numbers for the column
        table[0] = findElements();
        int charElement = 0;
        for (int i = 1; i < table.length; i++) {
            for (int j = 0; j < table[i].length; j++) {
                if (charElement < wordInChars.length) {
                    table[i][j] = wordInChars[charElement];
                    charElement++;
                } else {
                    table[i][j] = ENCRYPTION_FIELD_CHAR;
                }
            }
        }
		log.debug("<<< Exiting tableBuilder(word={})", word);
        return table;
    }

    /**
     * Determines the number of rows the table should have regarding the
     * Columnar Transposition Cipher Rule
     *
     * @return an int with the number of rows that the table should have in
     * order to respect the Columnar Transposition Cipher Rule.
     */
    private static int numberOfRows(String word) {
		log.debug(">>> Entering numberOfRows(word={})", word);
        if (word.length() % keyword.length() != 0) {
            return (word.length() / keyword.length()) + 1;
        } else {
			log.debug("<<< Exiting numberOfRows(word={})", word);
            return word.length() / keyword.length();
        }
    }

    /**
     * @return charValues
     */
    private static Object[] findElements() {
		log.debug(">>> Entering findElements()");
        Object[] charValues = new Object[keyword.length()];
        for (int i = 0; i < charValues.length; i++) {
            int charValueIndex = abecedarium.indexOf(keyword.charAt(i));
			log.debug("findElements(): charValueIndex → {}", charValueIndex);
            charValues[i] = charValueIndex > -1 ? charValueIndex : null;
        }
		log.debug("<<< Exiting findElements()");
        return charValues;
    }

    /**
     * @return tableSorted
     */
    private static Object[][] sortTable(Object[][] table) {
		log.debug(">>> Entering sortTable(table={})", table);
        Object[][] tableSorted = new Object[table.length][table[0].length];
        for (int i = 0; i < tableSorted.length; i++) {
            System.arraycopy(table[i], 0, tableSorted[i], 0, tableSorted[i].length);
        }
        for (int i = 0; i < tableSorted[0].length; i++) {
            for (int j = i + 1; j < tableSorted[0].length; j++) {
                if ((int) tableSorted[0][i] > (int) table[0][j]) {
                    Object[] column = getColumn(tableSorted, tableSorted.length, i);
                    switchColumns(tableSorted, j, i, column);
                }
            }
        }
		log.debug("<<< Exiting sortTable(table={})", table);
        return tableSorted;
    }

    /**
     * @return columnArray
     */
    private static Object[] getColumn(Object[][] table, int rows, int column) {
		log.debug(">>> Entering getColumn(table={},rows={},column={})", table, rows, column);
        Object[] columnArray = new Object[rows];
        for (int i = 0; i < rows; i++) {
            columnArray[i] = table[i][column];
        }
		log.debug("<<< Exiting getColumn(table={},rows={},column={})", table, rows, column);
        return columnArray;
    }

    private static void switchColumns(Object[][] table, int firstColumnIndex, int secondColumnIndex, Object[] columnToSwitch) {
		log.debug(">>> Entering switchColumns(table={},firstColumnIndex={},secondColumnIndex={},columnToSwitch={})", table, firstColumnIndex, secondColumnIndex, columnToSwitch);
        for (int i = 0; i < table.length; i++) {
            table[i][secondColumnIndex] = table[i][firstColumnIndex];
            table[i][firstColumnIndex] = columnToSwitch[i];
        }
		log.debug("<<< Exiting switchColumns(table={},firstColumnIndex={},secondColumnIndex={},columnToSwitch={})", table, firstColumnIndex, secondColumnIndex, columnToSwitch);
    }

    /**
     * Creates an abecedarium with all available ascii values.
     */
    private static void abecedariumBuilder() {
		log.debug(">>> Entering abecedariumBuilder()");
        StringBuilder t = new StringBuilder();
        for (int i = 0; i < 256; i++) {
			log.debug("abecedariumBuilder(): t → {}", t);
            t.append((char) i);
        }
        abecedarium = t.toString();
		log.debug("abecedariumBuilder(): abecedarium → {}", abecedarium);
		log.debug("<<< Exiting abecedariumBuilder()");
    }
}
