package com.thealgorithms.ciphers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * ECC - Elliptic Curve Cryptography
 * Elliptic Curve Cryptography is a public-key cryptography method that uses the algebraic structure of
 * elliptic curves over finite fields. ECC provides a higher level of security with smaller key sizes compared
 * to other public-key methods like RSA, making it particularly suitable for environments where computational
 * resources are limited, such as mobile devices and embedded systems.
 *
 * This class implements elliptic curve cryptography, providing encryption and decryption
 * functionalities based on public and private key pairs.
 *
 * @author xuyang
 */
public class ECC {
private static final Logger log = LoggerFactory.getLogger(ECC.class);

    private BigInteger privateKey; // Private key used for decryption
    private ECPoint publicKey; // Public key used for encryption
    private EllipticCurve curve; // Elliptic curve used in cryptography
    private ECPoint basePoint; // Base point G on the elliptic curve

    public ECC(int bits) {
		log.debug(">>> Entering ECC(bits={})", bits);
        generateKeys(bits); // Generates public-private key pair
		log.debug("<<< Exiting ECC(bits={})", bits);
    }

    public EllipticCurve getCurve() {
		log.debug(">>> Entering getCurve()");
		log.debug("<<< Exiting getCurve()");
        return curve; // Returns the elliptic curve
    }

    public void setCurve(EllipticCurve curve) {
		log.debug(">>> Entering setCurve(curve={})", curve);
        this.curve = curve;
		log.debug("<<< Exiting setCurve(curve={})", curve);
    }

    // Getter and Setter for private key
    public BigInteger getPrivateKey() {
		log.debug(">>> Entering getPrivateKey()");
		log.debug("<<< Exiting getPrivateKey()");
        return privateKey;
    }

    public void setPrivateKey(BigInteger privateKey) {
		log.debug(">>> Entering setPrivateKey(privateKey=<redacted>)");
        this.privateKey = privateKey;
		log.debug("<<< Exiting setPrivateKey(privateKey=<redacted>)");
    }

    /**
     * Encrypts the message using the public key.
     * The message is transformed into an ECPoint and encrypted with elliptic curve operations.
     *
     * @param message The plain message to be encrypted
     * @return The encrypted message as an array of ECPoints (R, S)
     */
    public ECPoint[] encrypt(String message) {
		log.debug(">>> Entering encrypt(message={})", message);
        BigInteger m = new BigInteger(message.getBytes()); // Convert message to BigInteger
        SecureRandom r = new SecureRandom(); // Generate random value for k
		log.debug("encrypt(message={}): r → {}", message, r);
		log.debug("encrypt(message={}): m → {}", message, m);
        BigInteger k = new BigInteger(curve.getFieldSize(), r); // Generate random scalar k

        // Calculate point r = k * G, where G is the base point
        ECPoint rPoint = basePoint.multiply(k, curve.getP(), curve.getA());
		log.debug("encrypt(message={}): rPoint → {}", message, rPoint);

        // Calculate point s = k * publicKey + encodedMessage
        ECPoint sPoint = publicKey.multiply(k, curve.getP(), curve.getA()).add(curve.encodeMessage(m), curve.getP(), curve.getA());
		log.debug("encrypt(message={}): sPoint → {}", message, sPoint);

		log.debug("<<< Exiting encrypt(message={})", message);
        return new ECPoint[] {rPoint, sPoint}; // Return encrypted message as two ECPoints
    }

    /**
     * Decrypts the encrypted message using the private key.
     * The decryption process is the reverse of encryption, recovering the original message.
     *
     * @param encryptedMessage The encrypted message as an array of ECPoints (R, S)
     * @return The decrypted plain message as a String
     */
    public String decrypt(ECPoint[] encryptedMessage) {
		log.debug(">>> Entering decrypt(encryptedMessage={})", encryptedMessage);
        ECPoint rPoint = encryptedMessage[0]; // First part of ciphertext
        ECPoint sPoint = encryptedMessage[1]; // Second part of ciphertext

        // Perform decryption: s - r * privateKey
        ECPoint decodedMessage = sPoint.subtract(rPoint.multiply(privateKey, curve.getP(), curve.getA()), curve.getP(), curve.getA());
		log.debug("decrypt(encryptedMessage={}): decodedMessage → {}", encryptedMessage, decodedMessage);

        BigInteger m = curve.decodeMessage(decodedMessage); // Decode the message from ECPoint
		log.debug("decrypt(encryptedMessage={}): m → {}", encryptedMessage, m);

		log.debug("<<< Exiting decrypt(encryptedMessage={})", encryptedMessage);
        return new String(m.toByteArray()); // Convert BigInteger back to String
    }

    /**
     * Generates a new public-private key pair for encryption and decryption.
     *
     * @param bits The size (in bits) of the keys to generate
     */
    public final void generateKeys(int bits) {
		log.debug(">>> Entering generateKeys(bits={})", bits);
        SecureRandom r = new SecureRandom();
        curve = new EllipticCurve(bits); // Initialize a new elliptic curve
		log.debug("generateKeys(bits={}): curve → {}", bits, curve);
        basePoint = curve.getBasePoint(); // Set the base point G
		log.debug("generateKeys(bits={}): basePoint → {}", bits, basePoint);
		log.debug("generateKeys(bits={}): r → {}", bits, r);

        // Generate private key as a random BigInteger
        privateKey = new BigInteger(bits, r);

		log.debug("generateKeys(bits={}): privateKey → {}", bits, privateKey);
        // Generate public key as the point publicKey = privateKey * G
        publicKey = basePoint.multiply(privateKey, curve.getP(), curve.getA());
		log.debug("generateKeys(bits={}): publicKey → {}", bits, publicKey);
		log.debug("<<< Exiting generateKeys(bits={})", bits);
    }

    /**
     * Class representing an elliptic curve with the form y^2 = x^3 + ax + b.
     */
    public static class EllipticCurve {
        private final BigInteger a; // Coefficient a in the curve equation
        private final BigInteger b; // Coefficient b in the curve equation
        private final BigInteger p; // Prime number p, defining the finite field
        private final ECPoint basePoint; // Base point G on the curve

        // Constructor with explicit parameters for a, b, p, and base point
        public EllipticCurve(BigInteger a, BigInteger b, BigInteger p, ECPoint basePoint) {
			log.debug(">>> Entering EllipticCurve(a={},b={},p={},basePoint={})", a, b, p, basePoint);
            this.a = a;
			log.debug("EllipticCurve(a={},b={},p={},basePoint={}): this.a → {}", a, b, p, basePoint, this.a);
            this.b = b;
            this.p = p;
            this.basePoint = basePoint;
			log.debug("<<< Exiting EllipticCurve(a={},b={},p={},basePoint={})", a, b, p, basePoint);
			log.debug("EllipticCurve(a={},b={},p={},basePoint={}): this.p → {}", a, b, p, basePoint, this.p);
        }

        // Constructor that randomly generates the curve parameters
        public EllipticCurve(int bits) {
            SecureRandom r = new SecureRandom();
            this.p = BigInteger.probablePrime(bits, r); // Random prime p
            this.a = new BigInteger(bits, r); // Random coefficient a
            this.b = new BigInteger(bits, r); // Random coefficient b
            this.basePoint = new ECPoint(BigInteger.valueOf(4), BigInteger.valueOf(8)); // Fixed base point G
        }

        public ECPoint getBasePoint() {
			log.debug(">>> Entering getBasePoint()");
			log.debug("<<< Exiting getBasePoint()");
            return basePoint;
        }

        public BigInteger getP() {
			log.debug(">>> Entering getP()");
			log.debug("<<< Exiting getP()");
            return p;
        }

        public BigInteger getA() {
			log.debug(">>> Entering getA()");
			log.debug("<<< Exiting getA()");
            return a;
        }

        public BigInteger getB() {
			log.debug(">>> Entering getB()");
			log.debug("<<< Exiting getB()");
            return b;
        }

        public int getFieldSize() {
			log.debug(">>> Entering getFieldSize()");
			log.debug("<<< Exiting getFieldSize()");
            return p.bitLength();
        }

        public ECPoint encodeMessage(BigInteger message) {
			log.debug(">>> Entering encodeMessage(message={})", message);
            // Simple encoding of a message as an ECPoint (this is a simplified example)
			log.debug("<<< Exiting encodeMessage(message={})", message);
            return new ECPoint(message, message);
        }

        public BigInteger decodeMessage(ECPoint point) {
			log.debug(">>> Entering decodeMessage(point={})", point);
			log.debug("<<< Exiting decodeMessage(point={})", point);
            return point.getX(); // Decode the message from ECPoint (simplified)
        }
    }

    /**
     * Class representing a point on the elliptic curve.
     */
    public static class ECPoint {
        private final BigInteger x; // X-coordinate of the point
        private final BigInteger y; // Y-coordinate of the point

        public ECPoint(BigInteger x, BigInteger y) {
			log.debug(">>> Entering ECPoint(x={},y={})", x, y);
            this.x = x;
			log.debug("ECPoint(x={},y={}): this.x → {}", x, y, this.x);
            this.y = y;
			log.debug("<<< Exiting ECPoint(x={},y={})", x, y);
        }

        public BigInteger getX() {
			log.debug(">>> Entering getX()");
            return x;
        }

        public BigInteger getY() {
			log.debug(">>> Entering getY()");
			log.debug("<<< Exiting getY()");
            return y;
        }

        @Override
        public String toString() {
			log.debug(">>> Entering toString()");
			log.debug("<<< Exiting toString()");
            return "ECPoint(x=" + x.toString() + ", y=" + y.toString() + ")";
        }

        /**
         * Add two points on the elliptic curve.
         */
        public ECPoint add(ECPoint other, BigInteger p, BigInteger a) {
			log.debug(">>> Entering add(other={},p={},a={})", other, p, a);
            if (this.x.equals(BigInteger.ZERO) && this.y.equals(BigInteger.ZERO)) {
                return other; // If this point is the identity, return the other point
            }
            if (other.x.equals(BigInteger.ZERO) && other.y.equals(BigInteger.ZERO)) {
                return this; // If the other point is the identity, return this point
            }

            BigInteger lambda;
            if (this.equals(other)) {
                // Special case: point doubling
                lambda = this.x.pow(2).multiply(BigInteger.valueOf(3)).add(a).multiply(this.y.multiply(BigInteger.valueOf(2)).modInverse(p)).mod(p);
            } else {
				log.debug("add(other={},p={},a={}): lambda → {}", other, p, a, lambda);
                // General case: adding two different points
                lambda = other.y.subtract(this.y).multiply(other.x.subtract(this.x).modInverse(p)).mod(p);
            }

            BigInteger xr = lambda.pow(2).subtract(this.x).subtract(other.x).mod(p);
			log.debug("add(other={},p={},a={}): xr → {}", other, p, a, xr);
            BigInteger yr = lambda.multiply(this.x.subtract(xr)).subtract(this.y).mod(p);
			log.debug("add(other={},p={},a={}): yr → {}", other, p, a, yr);

			log.debug("<<< Exiting add(other={},p={},a={})", other, p, a);
            return new ECPoint(xr, yr);
        }

        /**
         * Subtract two points on the elliptic curve.
         */
        public ECPoint subtract(ECPoint other, BigInteger p, BigInteger a) {
			log.debug(">>> Entering subtract(other={},p={},a={})", other, p, a);
            ECPoint negOther = new ECPoint(other.x, p.subtract(other.y)); // Negate the Y coordinate
			log.debug("subtract(other={},p={},a={}): negOther → {}", other, p, a, negOther);
			log.debug("<<< Exiting subtract(other={},p={},a={})", other, p, a);
            return this.add(negOther, p, a); // Add the negated point
        }

        /**
         * Multiply a point by a scalar (repeated addition).
         */
        public ECPoint multiply(BigInteger k, BigInteger p, BigInteger a) {
			log.debug(">>> Entering multiply(k={},p={},a={})", k, p, a);
            ECPoint result = new ECPoint(BigInteger.ZERO, BigInteger.ZERO); // Identity point
            ECPoint addend = this;
			log.debug("multiply(k={},p={},a={}): addend → {}", k, p, a, addend);
			log.debug("multiply(k={},p={},a={}): result → {}", k, p, a, result);

            while (k.signum() > 0) {
                if (k.testBit(0)) {
                    result = result.add(addend, p, a); // Add the current point
                }
                addend = addend.add(addend, p, a); // Double the point
                k = k.shiftRight(1); // Divide k by 2
            }

			log.debug("<<< Exiting multiply(k={},p={},a={})", k, p, a);
            return result;
        }
    }
}
