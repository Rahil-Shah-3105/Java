package com.thealgorithms.maths;

import java.text.DecimalFormat;
import java.util.Random;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Author: Sadiul Hakim : https://github.com/sadiul-hakim
 * Profession: Backend Engineer
 * Date: Oct 20, 2024
 */
public final class MathBuilder {
	private static final Logger log = LoggerFactory.getLogger(MathBuilder.class);
    private final double result;

    private MathBuilder(Builder builder) {
		log.debug(">>> Entering MathBuilder(builder={})", builder);
        this.result = builder.number;
		log.debug("<<< Exiting MathBuilder(builder={})", builder);
    }

    // Returns final result
    public double get() {
		log.debug(">>> Entering get()");
		log.debug("<<< Exiting get()");
        return result;
    }

    // Return result in long
    public long toLong() {
		log.debug(">>> Entering toLong()");
        try {
            if (Double.isNaN(result)) {
				log.warn("Throwing IllegalArgumentException from toLong()");
                throw new IllegalArgumentException("Cannot convert NaN to long!");
            }
            if (result == Double.POSITIVE_INFINITY) {
                return Long.MAX_VALUE;
            }
            if (result == Double.NEGATIVE_INFINITY) {
                return Long.MIN_VALUE;
            }
            if (result > Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            if (result < Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return Math.round(result);
        } catch (Exception ex) {
			log.error("Exception in toLong(): {}", ex.getMessage(), ex);
			log.debug("<<< Exiting toLong()");
            return 0;
        }
    }

    public static class Builder {
        private double number;
        private double sideNumber;
        private boolean inParenthesis;
        private double memory = 0;

        public Builder() {
			log.debug(">>> Entering Builder()");
            number = 0;
			log.debug("<<< Exiting Builder()");
        }

        public Builder(double num) {
            number = num;
        }

        public Builder add(double num) {
			log.debug(">>> Entering add(num={})", num);
            if (inParenthesis) {
                sideNumber += num;
            } else {
                number += num;
            }
			log.debug("<<< Exiting add(num={})", num);
            return this;
        }

        // Takes a number and a condition, only does the operation if condition is true.
        public Builder addIf(double num, BiFunction<Double, Double, Boolean> condition) {
			log.debug(">>> Entering addIf(num={},condition={})", num, condition);
            if (!condition.apply(number, num)) {
                return this;
            }
            if (inParenthesis) {
                sideNumber += num;
            } else {
                number += num;
            }
			log.debug("<<< Exiting addIf(num={},condition={})", num, condition);
            return this;
        }

        public Builder minus(double num) {
			log.debug(">>> Entering minus(num={})", num);
            if (inParenthesis) {
                sideNumber -= num;
            } else {
                number -= num;
            }
			log.debug("<<< Exiting minus(num={})", num);
            return this;
        }

        // Takes a number and a condition, only does the operation if condition is true.
        public Builder minusIf(double num, BiFunction<Double, Double, Boolean> condition) {
			log.debug(">>> Entering minusIf(num={},condition={})", num, condition);
            if (!condition.apply(number, num)) {
                return this;
            }
            if (inParenthesis) {
                sideNumber -= num;
            } else {
                number -= num;
            }
			log.debug("<<< Exiting minusIf(num={},condition={})", num, condition);
            return this;
        }

        // Generates a random number and sets to NUMBER
        public Builder rand(long seed) {
			log.debug(">>> Entering rand(seed={})", seed);
            if (number != 0) {
				log.warn("Throwing RuntimeException from rand(seed={})", seed);
				log.debug("rand(seed={}): number → {}", seed, number);
                throw new RuntimeException("Number must be zero for random assignment!");
            }
            Random random = new Random();
			log.debug("rand(seed={}): random → {}", seed, random);
            number = random.nextDouble(seed);
			log.debug("<<< Exiting rand(seed={})", seed);
            return this;
        }

        // Takes PI value and sets to NUMBER
        public Builder pi() {
			log.debug(">>> Entering pi()");
            if (number != 0) {
				log.warn("Throwing RuntimeException from pi()");
                throw new RuntimeException("Number must be zero for PI assignment!");
            }
            number = Math.PI;
			log.debug("pi(): number → {}", number);
			log.debug("<<< Exiting pi()");
            return this;
        }

        // Takes E value and sets to NUMBER
        public Builder e() {
			log.debug(">>> Entering e()");
            if (number != 0) {
				log.warn("Throwing RuntimeException from e()");
                throw new RuntimeException("Number must be zero for E assignment!");
            }
            number = Math.E;
			log.debug("e(): number → {}", number);
			log.debug("<<< Exiting e()");
            return this;
        }

        public Builder randomInRange(double min, double max) {
			log.debug(">>> Entering randomInRange(min={},max={})", min, max);
            if (number != 0) {
				log.warn("Throwing RuntimeException from randomInRange(min={},max={})", min, max);
				log.debug("randomInRange(min={},max={}): number → {}", min, max, number);
                throw new RuntimeException("Number must be zero for random assignment!");
            }
            Random random = new Random();
			log.debug("randomInRange(min={},max={}): random → {}", min, max, random);
            number = min + (max - min) * random.nextDouble();
			log.debug("<<< Exiting randomInRange(min={},max={})", min, max);
            return this;
        }

        public Builder toDegrees() {
			log.debug(">>> Entering toDegrees()");
            if (inParenthesis) {
                sideNumber = Math.toDegrees(sideNumber);
            } else {
				log.debug("toDegrees(): sideNumber → {}", sideNumber);
                number = Math.toDegrees(number);
            }
			log.debug("toDegrees(): number → {}", number);
			log.debug("<<< Exiting toDegrees()");
            return this;
        }

        public Builder max(double num) {
			log.debug(">>> Entering max(num={})", num);
            if (inParenthesis) {
                sideNumber = Math.max(sideNumber, num);
            } else {
				log.debug("max(num={}): sideNumber → {}", num, sideNumber);
                number = Math.max(number, num);
            }
			log.debug("max(num={}): number → {}", num, number);
			log.debug("<<< Exiting max(num={})", num);
            return this;
        }

        public Builder min(double num) {
			log.debug(">>> Entering min(num={})", num);
            if (inParenthesis) {
                sideNumber = Math.min(sideNumber, num);
            } else {
				log.debug("min(num={}): sideNumber → {}", num, sideNumber);
                number = Math.min(number, num);
            }
			log.debug("min(num={}): number → {}", num, number);
			log.debug("<<< Exiting min(num={})", num);
            return this;
        }

        public Builder multiply(double num) {
			log.debug(">>> Entering multiply(num={})", num);
            if (inParenthesis) {
                sideNumber *= num;
            } else {
                number *= num;
            }
			log.debug("<<< Exiting multiply(num={})", num);
            return this;
        }

        // Takes a number and a condition, only does the operation if condition is true.
        public Builder multiplyIf(double num, BiFunction<Double, Double, Boolean> condition) {
			log.debug(">>> Entering multiplyIf(num={},condition={})", num, condition);
            if (!condition.apply(number, num)) {
                return this;
            }
            if (inParenthesis) {
                sideNumber *= num;
            } else {
                number *= num;
            }
			log.debug("<<< Exiting multiplyIf(num={},condition={})", num, condition);
            return this;
        }

        public Builder divide(double num) {
			log.debug(">>> Entering divide(num={})", num);
            if (num == 0) {
                return this;
            }
            if (inParenthesis) {
                sideNumber /= num;
            } else {
                number /= num;
            }
			log.debug("<<< Exiting divide(num={})", num);
            return this;
        }

        // Takes a number and a condition, only does the operation if condition is true.
        public Builder divideIf(double num, BiFunction<Double, Double, Boolean> condition) {
			log.debug(">>> Entering divideIf(num={},condition={})", num, condition);
            if (num == 0) {
                return this;
            }
            if (!condition.apply(number, num)) {
                return this;
            }
            if (inParenthesis) {
                sideNumber /= num;
            } else {
                number /= num;
            }
			log.debug("<<< Exiting divideIf(num={},condition={})", num, condition);
            return this;
        }

        public Builder mod(double num) {
			log.debug(">>> Entering mod(num={})", num);
            if (inParenthesis) {
                sideNumber %= num;
            } else {
                number %= num;
            }
			log.debug("<<< Exiting mod(num={})", num);
            return this;
        }

        // Takes a number and a condition, only does the operation if condition is true.
        public Builder modIf(double num, BiFunction<Double, Double, Boolean> condition) {
			log.debug(">>> Entering modIf(num={},condition={})", num, condition);
            if (!condition.apply(number, num)) {
                return this;
            }
            if (inParenthesis) {
                sideNumber %= num;
            } else {
                number %= num;
            }
			log.debug("<<< Exiting modIf(num={},condition={})", num, condition);
            return this;
        }

        public Builder pow(double num) {
			log.debug(">>> Entering pow(num={})", num);
            if (inParenthesis) {
                sideNumber = Math.pow(sideNumber, num);
            } else {
				log.debug("pow(num={}): sideNumber → {}", num, sideNumber);
                number = Math.pow(number, num);
            }
			log.debug("pow(num={}): number → {}", num, number);
			log.debug("<<< Exiting pow(num={})", num);
            return this;
        }

        public Builder sqrt() {
			log.debug(">>> Entering sqrt()");
            if (inParenthesis) {
                sideNumber = Math.sqrt(sideNumber);
            } else {
				log.debug("sqrt(): sideNumber → {}", sideNumber);
                number = Math.sqrt(number);
            }
			log.debug("sqrt(): number → {}", number);
			log.debug("<<< Exiting sqrt()");
            return this;
        }

        public Builder round() {
			log.debug(">>> Entering round()");
            if (inParenthesis) {
                sideNumber = Math.round(sideNumber);
            } else {
				log.debug("round(): sideNumber → {}", sideNumber);
                number = Math.round(number);
            }
			log.debug("round(): number → {}", number);
			log.debug("<<< Exiting round()");
            return this;
        }

        public Builder floor() {
			log.debug(">>> Entering floor()");
            if (inParenthesis) {
                sideNumber = Math.floor(sideNumber);
            } else {
				log.debug("floor(): sideNumber → {}", sideNumber);
                number = Math.floor(number);
            }
			log.debug("floor(): number → {}", number);
			log.debug("<<< Exiting floor()");
            return this;
        }

        public Builder ceil() {
			log.debug(">>> Entering ceil()");
            if (inParenthesis) {
                sideNumber = Math.ceil(sideNumber);
            } else {
				log.debug("ceil(): sideNumber → {}", sideNumber);
                number = Math.ceil(number);
            }
			log.debug("ceil(): number → {}", number);
			log.debug("<<< Exiting ceil()");
            return this;
        }

        public Builder abs() {
			log.debug(">>> Entering abs()");
            if (inParenthesis) {
                sideNumber = Math.abs(sideNumber);
            } else {
				log.debug("abs(): sideNumber → {}", sideNumber);
                number = Math.abs(number);
            }
			log.debug("abs(): number → {}", number);
			log.debug("<<< Exiting abs()");
            return this;
        }

        public Builder cbrt() {
			log.debug(">>> Entering cbrt()");
            if (inParenthesis) {
                sideNumber = Math.cbrt(sideNumber);
            } else {
				log.debug("cbrt(): sideNumber → {}", sideNumber);
                number = Math.cbrt(number);
            }
			log.debug("cbrt(): number → {}", number);
			log.debug("<<< Exiting cbrt()");
            return this;
        }

        public Builder log() {
			log.debug(">>> Entering log()");
            if (inParenthesis) {
                sideNumber = Math.log(sideNumber);
            } else {
				log.debug("log(): sideNumber → {}", sideNumber);
                number = Math.log(number);
            }
			log.debug("log(): number → {}", number);
			log.debug("<<< Exiting log()");
            return this;
        }

        public Builder log10() {
			log.debug(">>> Entering log10()");
            if (inParenthesis) {
                sideNumber = Math.log10(sideNumber);
            } else {
				log.debug("log10(): sideNumber → {}", sideNumber);
                number = Math.log10(number);
            }
			log.debug("log10(): number → {}", number);
			log.debug("<<< Exiting log10()");
            return this;
        }

        public Builder sin() {
			log.debug(">>> Entering sin()");
            if (inParenthesis) {
                sideNumber = Math.sin(sideNumber);
            } else {
				log.debug("sin(): sideNumber → {}", sideNumber);
                number = Math.sin(number);
            }
			log.debug("sin(): number → {}", number);
			log.debug("<<< Exiting sin()");
            return this;
        }

        public Builder cos() {
			log.debug(">>> Entering cos()");
            if (inParenthesis) {
                sideNumber = Math.cos(sideNumber);
            } else {
				log.debug("cos(): sideNumber → {}", sideNumber);
                number = Math.cos(number);
            }
			log.debug("cos(): number → {}", number);
			log.debug("<<< Exiting cos()");
            return this;
        }

        public Builder tan() {
			log.debug(">>> Entering tan()");
            if (inParenthesis) {
                sideNumber = Math.tan(sideNumber);
            } else {
				log.debug("tan(): sideNumber → {}", sideNumber);
                number = Math.tan(number);
            }
			log.debug("tan(): number → {}", number);
			log.debug("<<< Exiting tan()");
            return this;
        }

        public Builder sinh() {
			log.debug(">>> Entering sinh()");
            if (inParenthesis) {
                sideNumber = Math.sinh(sideNumber);
            } else {
				log.debug("sinh(): sideNumber → {}", sideNumber);
                number = Math.sinh(number);
            }
			log.debug("sinh(): number → {}", number);
			log.debug("<<< Exiting sinh()");
            return this;
        }

        public Builder cosh() {
			log.debug(">>> Entering cosh()");
            if (inParenthesis) {
                sideNumber = Math.cosh(sideNumber);
            } else {
				log.debug("cosh(): sideNumber → {}", sideNumber);
                number = Math.cosh(number);
            }
			log.debug("cosh(): number → {}", number);
			log.debug("<<< Exiting cosh()");
            return this;
        }

        public Builder tanh() {
			log.debug(">>> Entering tanh()");
            if (inParenthesis) {
                sideNumber = Math.tanh(sideNumber);
            } else {
				log.debug("tanh(): sideNumber → {}", sideNumber);
                number = Math.tanh(number);
            }
			log.debug("tanh(): number → {}", number);
			log.debug("<<< Exiting tanh()");
            return this;
        }

        public Builder exp() {
			log.debug(">>> Entering exp()");
            if (inParenthesis) {
                sideNumber = Math.exp(sideNumber);
            } else {
				log.debug("exp(): sideNumber → {}", sideNumber);
                number = Math.exp(number);
            }
			log.debug("exp(): number → {}", number);
			log.debug("<<< Exiting exp()");
            return this;
        }

        public Builder toRadians() {
			log.debug(">>> Entering toRadians()");
            if (inParenthesis) {
                sideNumber = Math.toRadians(sideNumber);
            } else {
				log.debug("toRadians(): sideNumber → {}", sideNumber);
                number = Math.toRadians(number);
            }
			log.debug("toRadians(): number → {}", number);
			log.debug("<<< Exiting toRadians()");
            return this;
        }

        // Remembers the NUMBER
        public Builder remember() {
			log.debug(">>> Entering remember()");
            memory = number;
			log.debug("remember(): memory → {}", memory);
			log.debug("<<< Exiting remember()");
            return this;
        }

        // Recalls the NUMBER
        public Builder recall(boolean cleanMemory) {
			log.debug(">>> Entering recall(cleanMemory={})", cleanMemory);
            number = memory;
            if (cleanMemory) {
				log.debug("recall(cleanMemory={}): number → {}", cleanMemory, number);
                memory = 0;
				log.debug("recall(cleanMemory={}): memory → {}", cleanMemory, memory);
            }
			log.debug("<<< Exiting recall(cleanMemory={})", cleanMemory);
            return this;
        }

        // Recalls the NUMBER on condition
        public Builder recallIf(Function<Double, Boolean> condition, boolean cleanMemory) {
			log.debug(">>> Entering recallIf(condition={},cleanMemory={})", condition, cleanMemory);
            if (!condition.apply(number)) {
                return this;
            }
            number = memory;
			log.debug("recallIf(condition={},cleanMemory={}): number → {}", condition, cleanMemory, number);
            if (cleanMemory) {
                memory = 0;
				log.debug("recallIf(condition={},cleanMemory={}): memory → {}", condition, cleanMemory, memory);
            }
			log.debug("<<< Exiting recallIf(condition={},cleanMemory={})", condition, cleanMemory);
            return this;
        }

        // Replaces NUMBER with given number
        public Builder set(double num) {
			log.debug(">>> Entering set(num={})", num);
            if (number != 0) {
				log.warn("Throwing RuntimeException from set(num={})", num);
                throw new RuntimeException("Number must be zero to set!");
            }
            number = num;
			log.debug("set(num={}): number → {}", num, number);
			log.debug("<<< Exiting set(num={})", num);
            return this;
        }

        // Replaces NUMBER with given number on condition
        public Builder setIf(double num, BiFunction<Double, Double, Boolean> condition) {
			log.debug(">>> Entering setIf(num={},condition={})", num, condition);
            if (number != 0) {
				log.warn("Throwing RuntimeException from setIf(num={},condition={})", num, condition);
                throw new RuntimeException("Number must be zero to set!");
            }
            if (condition.apply(number, num)) {
                number = num;
				log.debug("setIf(num={},condition={}): number → {}", num, condition, number);
            }
			log.debug("<<< Exiting setIf(num={},condition={})", num, condition);
            return this;
        }

        // Prints current NUMBER
        public Builder print() {
			log.debug(">>> Entering print()");
            System.out.println("MathBuilder Result :: " + number);
			log.debug("<<< Exiting print()");
            return this;
        }

        public Builder openParenthesis(double num) {
			log.debug(">>> Entering openParenthesis(num={})", num);
            sideNumber = num;
			log.debug("openParenthesis(num={}): sideNumber → {}", num, sideNumber);
            inParenthesis = true;
			log.debug("openParenthesis(num={}): inParenthesis → {}", num, inParenthesis);
			log.debug("<<< Exiting openParenthesis(num={})", num);
            return this;
        }

        public Builder closeParenthesisAndPlus() {
			log.debug(">>> Entering closeParenthesisAndPlus()");
            number += sideNumber;
            inParenthesis = false;
			log.debug("closeParenthesisAndPlus(): inParenthesis → {}", inParenthesis);
            sideNumber = 0;
			log.debug("closeParenthesisAndPlus(): sideNumber → {}", sideNumber);
			log.debug("<<< Exiting closeParenthesisAndPlus()");
            return this;
        }

        public Builder closeParenthesisAndMinus() {
			log.debug(">>> Entering closeParenthesisAndMinus()");
            number -= sideNumber;
            inParenthesis = false;
			log.debug("closeParenthesisAndMinus(): inParenthesis → {}", inParenthesis);
            sideNumber = 0;
			log.debug("closeParenthesisAndMinus(): sideNumber → {}", sideNumber);
			log.debug("<<< Exiting closeParenthesisAndMinus()");
            return this;
        }

        public Builder closeParenthesisAndMultiply() {
			log.debug(">>> Entering closeParenthesisAndMultiply()");
            number *= sideNumber;
            inParenthesis = false;
			log.debug("closeParenthesisAndMultiply(): inParenthesis → {}", inParenthesis);
            sideNumber = 0;
			log.debug("closeParenthesisAndMultiply(): sideNumber → {}", sideNumber);
			log.debug("<<< Exiting closeParenthesisAndMultiply()");
            return this;
        }

        public Builder closeParenthesisAndDivide() {
			log.debug(">>> Entering closeParenthesisAndDivide()");
            number /= sideNumber;
            inParenthesis = false;
			log.debug("closeParenthesisAndDivide(): inParenthesis → {}", inParenthesis);
            sideNumber = 0;
			log.debug("closeParenthesisAndDivide(): sideNumber → {}", sideNumber);
			log.debug("<<< Exiting closeParenthesisAndDivide()");
            return this;
        }

        public Builder format(String format) {
			log.debug(">>> Entering format(format={})", format);
			log.debug("format(format={}): number → {}", format, number);
            DecimalFormat formater = new DecimalFormat(format);
            String num = formater.format(number);
			log.debug("format(format={}): num → {}", format, num);
            number = Double.parseDouble(num);
			log.debug("<<< Exiting format(format={})", format);
            return this;
        }

        public Builder format(int decimalPlace) {
            String pattern = "."
                + "#".repeat(decimalPlace);
            DecimalFormat formater = new DecimalFormat(pattern);
            String num = formater.format(number);
            number = Double.parseDouble(num);
            return this;
        }

        public MathBuilder build() {
			log.debug(">>> Entering build()");
			log.debug("<<< Exiting build()");
            return new MathBuilder(this);
        }
    }
}
