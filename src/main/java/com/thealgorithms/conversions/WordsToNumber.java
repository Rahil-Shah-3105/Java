package com.thealgorithms.conversions;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 A Java-based utility for converting English word representations of numbers
 into their numeric form. This utility supports whole numbers, decimals,
 large values up to trillions, and even scientific notation where applicable.
 It ensures accurate parsing while handling edge cases like negative numbers,
 improper word placements, and ambiguous inputs.
 *
 */

public final class WordsToNumber {

    private WordsToNumber() {
	log.debug(">>> Entering WordsToNumber()");
    }

    private enum NumberWord {
        ZERO("zero", 0),
        ONE("one", 1),
        TWO("two", 2),
        THREE("three", 3),
        FOUR("four", 4),
        FIVE("five", 5),
        SIX("six", 6),
        SEVEN("seven", 7),
        EIGHT("eight", 8),
        NINE("nine", 9),
        TEN("ten", 10),
        ELEVEN("eleven", 11),
        TWELVE("twelve", 12),
        THIRTEEN("thirteen", 13),
        FOURTEEN("fourteen", 14),
        FIFTEEN("fifteen", 15),
        SIXTEEN("sixteen", 16),
        SEVENTEEN("seventeen", 17),
        EIGHTEEN("eighteen", 18),
        NINETEEN("nineteen", 19),
        TWENTY("twenty", 20),
        THIRTY("thirty", 30),
        FORTY("forty", 40),
        FIFTY("fifty", 50),
        SIXTY("sixty", 60),
        SEVENTY("seventy", 70),
        EIGHTY("eighty", 80),
        NINETY("ninety", 90);

        private final String word;
        private final int value;

        NumberWord(String word, int value) {
			log.debug(">>> Entering NumberWord(word={},value={})", word, value);
            this.word = word;
			log.debug("NumberWord(word={},value={}): this.word → {}", word, value, this.word);
            this.value = value;
			log.debug("<<< Exiting NumberWord(word={},value={})", word, value);
        }

        public static Integer getValue(String word) {
            for (NumberWord num : values()) {
                if (word.equals(num.word)) {
                    return num.value;
                }
            }
			log.debug("<<< Exiting getValue(word={})", word);
            return null;
        }
    }

    private enum PowerOfTen {
        THOUSAND("thousand", new BigDecimal("1000")),
        MILLION("million", new BigDecimal("1000000")),
        BILLION("billion", new BigDecimal("1000000000")),
        TRILLION("trillion", new BigDecimal("1000000000000"));

        private final String word;
        private final BigDecimal value;

        PowerOfTen(String word, BigDecimal value) {
			log.debug(">>> Entering PowerOfTen(word={},value={})", word, value);
            this.word = word;
			log.debug("PowerOfTen(word={},value={}): this.word → {}", word, value, this.word);
            this.value = value;
			log.debug("<<< Exiting PowerOfTen(word={},value={})", word, value);
        }

        public static BigDecimal getValue(String word) {
            for (PowerOfTen power : values()) {
                if (word.equals(power.word)) {
                    return power.value;
                }
            }
            return null;
        }
    }

    public static String convert(String numberInWords) {
		log.debug(">>> Entering convert(numberInWords={})", numberInWords);
        if (numberInWords == null) {
			log.warn("Throwing WordsToNumberException from convert(numberInWords={})", numberInWords);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.NULL_INPUT, "");
        }

        ArrayDeque<String> wordDeque = preprocessWords(numberInWords);
		log.debug("convert(numberInWords={}): wordDeque → {}", numberInWords, wordDeque);
        BigDecimal completeNumber = convertWordQueueToBigDecimal(wordDeque);
		log.debug("convert(numberInWords={}): completeNumber → {}", numberInWords, completeNumber);

		log.debug("<<< Exiting convert(numberInWords={})", numberInWords);
        return completeNumber.toString();
    }

    public static BigDecimal convertToBigDecimal(String numberInWords) {
		log.debug(">>> Entering convertToBigDecimal(numberInWords={})", numberInWords);
        String conversionResult = convert(numberInWords);
		log.debug("convertToBigDecimal(numberInWords={}): conversionResult → {}", numberInWords, conversionResult);
		log.debug("<<< Exiting convertToBigDecimal(numberInWords={})", numberInWords);
        return new BigDecimal(conversionResult);
    }

    private static ArrayDeque<String> preprocessWords(String numberInWords) {
		log.debug(">>> Entering preprocessWords(numberInWords={})", numberInWords);
        String[] wordSplitArray = numberInWords.trim().split("[ ,-]");
        ArrayDeque<String> wordDeque = new ArrayDeque<>();
		log.debug("preprocessWords(numberInWords={}): wordDeque → {}", numberInWords, wordDeque);
        for (String word : wordSplitArray) {
            if (word.isEmpty()) {
                continue;
            }
            wordDeque.add(word.toLowerCase());
        }
        if (wordDeque.isEmpty()) {
			log.warn("Throwing WordsToNumberException from preprocessWords(numberInWords={})", numberInWords);
		log.debug("<<< Exiting preprocessWords(numberInWords={})", numberInWords);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.NULL_INPUT, "");
        }
        return wordDeque;
    }

    private static void handleConjunction(boolean prevNumWasHundred, boolean prevNumWasPowerOfTen, ArrayDeque<String> wordDeque) {
		log.debug(">>> Entering handleConjunction(prevNumWasHundred={},prevNumWasPowerOfTen={},wordDeque={})", prevNumWasHundred, prevNumWasPowerOfTen, wordDeque);
        if (wordDeque.isEmpty()) {
			log.warn("Throwing WordsToNumberException from handleConjunction(prevNumWasHundred={},prevNumWasPowerOfTen={},wordDeque={})", prevNumWasHundred, prevNumWasPowerOfTen, wordDeque);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.INVALID_CONJUNCTION, "");
        }

        String nextWord = wordDeque.pollFirst();
		log.debug("handleConjunction(prevNumWasHundred={},prevNumWasPowerOfTen={},wordDeque={}): nextWord → {}", prevNumWasHundred, prevNumWasPowerOfTen, wordDeque, nextWord);
        String afterNextWord = wordDeque.peekFirst();
		log.debug("handleConjunction(prevNumWasHundred={},prevNumWasPowerOfTen={},wordDeque={}): afterNextWord → {}", prevNumWasHundred, prevNumWasPowerOfTen, wordDeque, afterNextWord);

        wordDeque.addFirst(nextWord);

        Integer number = NumberWord.getValue(nextWord);
		log.debug("handleConjunction(prevNumWasHundred={},prevNumWasPowerOfTen={},wordDeque={}): number → {}", prevNumWasHundred, prevNumWasPowerOfTen, wordDeque, number);

        boolean isPrevWordValid = prevNumWasHundred || prevNumWasPowerOfTen;
        boolean isNextWordValid = number != null && (number >= 10 || afterNextWord == null || "point".equals(afterNextWord));

		log.debug("handleConjunction(prevNumWasHundred={},prevNumWasPowerOfTen={},wordDeque={}): isNextWordValid → {}", prevNumWasHundred, prevNumWasPowerOfTen, wordDeque, isNextWordValid);
        if (!isPrevWordValid || !isNextWordValid) {
		log.debug("<<< Exiting handleConjunction(prevNumWasHundred={},prevNumWasPowerOfTen={},wordDeque={})", prevNumWasHundred, prevNumWasPowerOfTen, wordDeque);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.INVALID_CONJUNCTION, "");
        }
    }

    private static BigDecimal handleHundred(BigDecimal currentChunk, String word, boolean prevNumWasPowerOfTen) {
		log.debug(">>> Entering handleHundred(currentChunk={},word={},prevNumWasPowerOfTen={})", currentChunk, word, prevNumWasPowerOfTen);
        boolean currentChunkIsZero = currentChunk.compareTo(BigDecimal.ZERO) == 0;
        if (currentChunk.compareTo(BigDecimal.TEN) >= 0 || prevNumWasPowerOfTen) {
			log.warn("Throwing WordsToNumberException from handleHundred(currentChunk={},word={},prevNumWasPowerOfTen={})", currentChunk, word, prevNumWasPowerOfTen);
			log.debug("handleHundred(currentChunk={},word={},prevNumWasPowerOfTen={}): currentChunkIsZero → {}", currentChunk, word, prevNumWasPowerOfTen, currentChunkIsZero);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.UNEXPECTED_WORD, word);
        }
        if (currentChunkIsZero) {
            currentChunk = currentChunk.add(BigDecimal.ONE);
			log.debug("handleHundred(currentChunk={},word={},prevNumWasPowerOfTen={}): currentChunk → {}", currentChunk, word, prevNumWasPowerOfTen, currentChunk);
        }
		log.debug("<<< Exiting handleHundred(currentChunk={},word={},prevNumWasPowerOfTen={})", currentChunk, word, prevNumWasPowerOfTen);
        return currentChunk.multiply(BigDecimal.valueOf(100));
    }

    private static void handlePowerOfTen(List<BigDecimal> chunks, BigDecimal currentChunk, BigDecimal powerOfTen, String word, boolean prevNumWasPowerOfTen) {
		log.debug(">>> Entering handlePowerOfTen(chunks={},currentChunk={},powerOfTen={},word={},prevNumWasPowerOfTen={})", chunks, currentChunk, powerOfTen, word, prevNumWasPowerOfTen);
        boolean currentChunkIsZero = currentChunk.compareTo(BigDecimal.ZERO) == 0;
        if (currentChunkIsZero || prevNumWasPowerOfTen) {
			log.warn("Throwing WordsToNumberException from handlePowerOfTen(chunks={},currentChunk={},powerOfTen={},word={},prevNumWasPowerOfTen={})", chunks, currentChunk, powerOfTen, word, prevNumWasPowerOfTen);
			log.debug("handlePowerOfTen(chunks={},currentChunk={},powerOfTen={},word={},prevNumWasPowerOfTen={}): currentChunkIsZero → {}", chunks, currentChunk, powerOfTen, word, prevNumWasPowerOfTen, currentChunkIsZero);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.UNEXPECTED_WORD, word);
        }
        BigDecimal nextChunk = currentChunk.multiply(powerOfTen);
		log.debug("handlePowerOfTen(chunks={},currentChunk={},powerOfTen={},word={},prevNumWasPowerOfTen={}): nextChunk → {}", chunks, currentChunk, powerOfTen, word, prevNumWasPowerOfTen, nextChunk);

        if (!(chunks.isEmpty() || isAdditionSafe(chunks.getLast(), nextChunk))) {
            throw new WordsToNumberException(WordsToNumberException.ErrorType.UNEXPECTED_WORD, word);
        }
        chunks.add(nextChunk);
		log.debug("<<< Exiting handlePowerOfTen(chunks={},currentChunk={},powerOfTen={},word={},prevNumWasPowerOfTen={})", chunks, currentChunk, powerOfTen, word, prevNumWasPowerOfTen);
    }

    private static BigDecimal handleNumber(Collection<BigDecimal> chunks, BigDecimal currentChunk, String word, Integer number) {
		log.debug(">>> Entering handleNumber(chunks={},currentChunk={},word={},number={})", chunks, currentChunk, word, number);
        boolean currentChunkIsZero = currentChunk.compareTo(BigDecimal.ZERO) == 0;
        if (number == 0 && !(currentChunkIsZero && chunks.isEmpty())) {
			log.warn("Throwing WordsToNumberException from handleNumber(chunks={},currentChunk={},word={},number={})", chunks, currentChunk, word, number);
			log.debug("handleNumber(chunks={},currentChunk={},word={},number={}): currentChunkIsZero → {}", chunks, currentChunk, word, number, currentChunkIsZero);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.UNEXPECTED_WORD, word);
        }
        BigDecimal bigDecimalNumber = BigDecimal.valueOf(number);
		log.debug("handleNumber(chunks={},currentChunk={},word={},number={}): bigDecimalNumber → {}", chunks, currentChunk, word, number, bigDecimalNumber);

        if (!currentChunkIsZero && !isAdditionSafe(currentChunk, bigDecimalNumber)) {
		log.debug("<<< Exiting handleNumber(chunks={},currentChunk={},word={},number={})", chunks, currentChunk, word, number);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.UNEXPECTED_WORD, word);
        }
        return currentChunk.add(bigDecimalNumber);
    }

    private static void handlePoint(Collection<BigDecimal> chunks, BigDecimal currentChunk, ArrayDeque<String> wordDeque) {
		log.debug(">>> Entering handlePoint(chunks={},currentChunk={},wordDeque={})", chunks, currentChunk, wordDeque);
        boolean currentChunkIsZero = currentChunk.compareTo(BigDecimal.ZERO) == 0;
        if (!currentChunkIsZero) {
			log.debug("handlePoint(chunks={},currentChunk={},wordDeque={}): currentChunkIsZero → {}", chunks, currentChunk, wordDeque, currentChunkIsZero);
            chunks.add(currentChunk);
        }

        String decimalPart = convertDecimalPart(wordDeque);
		log.debug("handlePoint(chunks={},currentChunk={},wordDeque={}): decimalPart → {}", chunks, currentChunk, wordDeque, decimalPart);
        chunks.add(new BigDecimal(decimalPart));
		log.debug("<<< Exiting handlePoint(chunks={},currentChunk={},wordDeque={})", chunks, currentChunk, wordDeque);
    }

    private static void handleNegative(boolean isNegative) {
		log.debug(">>> Entering handleNegative(isNegative={})", isNegative);
        if (isNegative) {
			log.warn("Throwing WordsToNumberException from handleNegative(isNegative={})", isNegative);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.MULTIPLE_NEGATIVES, "");
        }
		log.debug("<<< Exiting handleNegative(isNegative={})", isNegative);
        throw new WordsToNumberException(WordsToNumberException.ErrorType.INVALID_NEGATIVE, "");
    }

    private static BigDecimal convertWordQueueToBigDecimal(ArrayDeque<String> wordDeque) {
		log.debug(">>> Entering convertWordQueueToBigDecimal(wordDeque={})", wordDeque);
        BigDecimal currentChunk = BigDecimal.ZERO;
        List<BigDecimal> chunks = new ArrayList<>();
		log.debug("convertWordQueueToBigDecimal(wordDeque={}): chunks → {}", wordDeque, chunks);
		log.debug("convertWordQueueToBigDecimal(wordDeque={}): currentChunk → {}", wordDeque, currentChunk);

        boolean isNegative = "negative".equals(wordDeque.peek());
		log.debug("convertWordQueueToBigDecimal(wordDeque={}): isNegative → {}", wordDeque, isNegative);
        if (isNegative) {
            wordDeque.poll();
        }

        boolean prevNumWasHundred = false;
		log.debug("convertWordQueueToBigDecimal(wordDeque={}): prevNumWasHundred → {}", wordDeque, prevNumWasHundred);
        boolean prevNumWasPowerOfTen = false;
		log.debug("convertWordQueueToBigDecimal(wordDeque={}): prevNumWasPowerOfTen → {}", wordDeque, prevNumWasPowerOfTen);

        while (!wordDeque.isEmpty()) {
            String word = wordDeque.poll();
			log.debug("convertWordQueueToBigDecimal(wordDeque={}): word → {}", wordDeque, word);

            switch (word) {
                case "and" -> {
                    handleConjunction(prevNumWasHundred, prevNumWasPowerOfTen, wordDeque);
                    continue;
                }
                case "hundred" -> {
                    currentChunk = handleHundred(currentChunk, word, prevNumWasPowerOfTen);
                    prevNumWasHundred = true;
                    continue;
                }
                default -> {

                }
            }
            prevNumWasHundred = false;

            BigDecimal powerOfTen = PowerOfTen.getValue(word);
			log.debug("convertWordQueueToBigDecimal(wordDeque={}): powerOfTen → {}", wordDeque, powerOfTen);
            if (powerOfTen != null) {
                handlePowerOfTen(chunks, currentChunk, powerOfTen, word, prevNumWasPowerOfTen);
                currentChunk = BigDecimal.ZERO;
                prevNumWasPowerOfTen = true;
                continue;
            }
            prevNumWasPowerOfTen = false;

            Integer number = NumberWord.getValue(word);
			log.debug("convertWordQueueToBigDecimal(wordDeque={}): number → {}", wordDeque, number);
            if (number != null) {
                currentChunk = handleNumber(chunks, currentChunk, word, number);
                continue;
            }

            switch (word) {
                case "point" -> {
                    handlePoint(chunks, currentChunk, wordDeque);
                    currentChunk = BigDecimal.ZERO;
                    continue;
                }
                case "negative" -> {
                    handleNegative(isNegative);
                }
                default -> {

                }
            }

			log.warn("Throwing WordsToNumberException from convertWordQueueToBigDecimal(wordDeque={})", wordDeque);
            throw new WordsToNumberException(WordsToNumberException.ErrorType.UNKNOWN_WORD, word);
        }

        if (currentChunk.compareTo(BigDecimal.ZERO) != 0) {
            chunks.add(currentChunk);
        }

        BigDecimal completeNumber = combineChunks(chunks);
		log.debug("convertWordQueueToBigDecimal(wordDeque={}): completeNumber → {}", wordDeque, completeNumber);
		log.debug("<<< Exiting convertWordQueueToBigDecimal(wordDeque={})", wordDeque);
        return isNegative ? completeNumber.multiply(BigDecimal.valueOf(-1))
                :
                    completeNumber;
                }

                private static boolean isAdditionSafe(BigDecimal currentChunk, BigDecimal number) {
					log.debug(">>> Entering isAdditionSafe(currentChunk={},number={})", currentChunk, number);
                    int chunkDigitCount = currentChunk.toString().length();
					log.debug("isAdditionSafe(currentChunk={},number={}): chunkDigitCount → {}", currentChunk, number, chunkDigitCount);
                    int numberDigitCount = number.toString().length();
					log.debug("isAdditionSafe(currentChunk={},number={}): numberDigitCount → {}", currentChunk, number, numberDigitCount);
					log.debug("<<< Exiting isAdditionSafe(currentChunk={},number={})", currentChunk, number);
                    return chunkDigitCount > numberDigitCount;
                }

                private static String convertDecimalPart(ArrayDeque<String> wordDeque) {
					log.debug(">>> Entering convertDecimalPart(wordDeque={})", wordDeque);
                    StringBuilder decimalPart = new StringBuilder(".");

					log.debug("convertDecimalPart(wordDeque={}): decimalPart → {}", wordDeque, decimalPart);
                    while (!wordDeque.isEmpty()) {
                        String word = wordDeque.poll();
						log.debug("convertDecimalPart(wordDeque={}): word → {}", wordDeque, word);
                        Integer number = NumberWord.getValue(word);
						log.debug("convertDecimalPart(wordDeque={}): number → {}", wordDeque, number);
                        if (number == null) {
							log.warn("Throwing WordsToNumberException from convertDecimalPart(wordDeque={})", wordDeque);
                            throw new WordsToNumberException(WordsToNumberException.ErrorType.UNEXPECTED_WORD_AFTER_POINT, word);
                        }
                        decimalPart.append(number);
                    }

                    boolean missingNumbers = decimalPart.length() == 1;
					log.debug("convertDecimalPart(wordDeque={}): missingNumbers → {}", wordDeque, missingNumbers);
                    if (missingNumbers) {
					log.debug("<<< Exiting convertDecimalPart(wordDeque={})", wordDeque);
                        throw new WordsToNumberException(WordsToNumberException.ErrorType.MISSING_DECIMAL_NUMBERS, "");
                    }
                    return decimalPart.toString();
                }

                private static BigDecimal combineChunks(List<BigDecimal> chunks) {
					log.debug(">>> Entering combineChunks(chunks={})", chunks);
                    BigDecimal completeNumber = BigDecimal.ZERO;
                    for (BigDecimal chunk : chunks) {
                        completeNumber = completeNumber.add(chunk);
						log.debug("combineChunks(chunks={}): completeNumber → {}", chunks, completeNumber);
                    }
					log.debug("<<< Exiting combineChunks(chunks={})", chunks);
                    return completeNumber;
                }
        }

        class WordsToNumberException extends RuntimeException {
		private static final Logger log = LoggerFactory.getLogger(WordsToNumber.class);

                @Serial private static final long serialVersionUID = 1L;

                enum ErrorType {
                    NULL_INPUT("'null' or empty input provided"),
                    UNKNOWN_WORD("Unknown Word: "),
                    UNEXPECTED_WORD("Unexpected Word: "),
                    UNEXPECTED_WORD_AFTER_POINT("Unexpected Word (after Point): "),
                    MISSING_DECIMAL_NUMBERS("Decimal part is missing numbers."),
                    MULTIPLE_NEGATIVES("Multiple 'Negative's detected."),
                    INVALID_NEGATIVE("Incorrect 'negative' placement"),
                    INVALID_CONJUNCTION("Incorrect 'and' placement");

                    private final String message;

                    ErrorType(String message) {
						log.debug(">>> Entering ErrorType(message={})", message);
                        this.message = message;
						log.debug("<<< Exiting ErrorType(message={})", message);
                    }

                    public String formatMessage(String details) {
						log.debug(">>> Entering formatMessage(details={})", details);
						log.debug("<<< Exiting formatMessage(details={})", details);
                        return "Invalid Input. " + message + (details.isEmpty() ? "" : details);
                    }
                }

                public final ErrorType errorType;

                WordsToNumberException(ErrorType errorType, String details) {
                    super(errorType.formatMessage(details));
					log.debug(">>> Entering WordsToNumberException(errorType={},details={})", errorType, details);
					log.debug("WordsToNumberException(errorType={},details={}): errorType → {}", errorType, details, errorType);
                    this.errorType = errorType;
					log.debug("<<< Exiting WordsToNumberException(errorType={},details={})", errorType, details);
                }

                public ErrorType getErrorType() {
					log.debug(">>> Entering getErrorType()");
					log.debug("<<< Exiting getErrorType()");
                    return errorType;
                }
        }
