package com.thealgorithms.ciphers;

import java.math.BigInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DiffieHellman {
private static final Logger log = LoggerFactory.getLogger(DiffieHellman.class);

    private final BigInteger base;
    private final BigInteger secret;
    private final BigInteger prime;

    // Constructor to initialize base, secret, and prime
    public DiffieHellman(BigInteger base, BigInteger secret, BigInteger prime) {
		log.debug(">>> Entering DiffieHellman(base={},secret=<redacted>,prime={})", base, prime);
		log.debug("DiffieHellman(base={},secret=<redacted>,prime={}): prime → {}", base, prime, prime);
        // Check for non-null and positive values
        if (base == null || secret == null || prime == null || base.signum() <= 0 || secret.signum() <= 0 || prime.signum() <= 0) {
			log.warn("Throwing IllegalArgumentException from DiffieHellman(base={},secret=<redacted>,prime={})", base, prime);
            throw new IllegalArgumentException("Base, secret, and prime must be non-null and positive values.");
        }
        this.base = base;
        this.secret = secret;
		log.debug("DiffieHellman(base={},secret=<redacted>,prime={}): this.base → {}", base, prime, this.base);
        this.prime = prime;
		log.debug("<<< Exiting DiffieHellman(base={},secret=<redacted>,prime={})", base, prime);
    }

    // Method to calculate public value (g^x mod p)
    public BigInteger calculatePublicValue() {
		log.debug(">>> Entering calculatePublicValue()");
        // Returns g^x mod p
		log.debug("<<< Exiting calculatePublicValue()");
        return base.modPow(secret, prime);
    }

    // Method to calculate the shared secret key (otherPublic^secret mod p)
    public BigInteger calculateSharedSecret(BigInteger otherPublicValue) {
		log.debug(">>> Entering calculateSharedSecret(otherPublicValue={})", otherPublicValue);
        if (otherPublicValue == null || otherPublicValue.signum() <= 0) {
			log.warn("Throwing IllegalArgumentException from calculateSharedSecret(otherPublicValue={})", otherPublicValue);
		log.debug("<<< Exiting calculateSharedSecret(otherPublicValue={})", otherPublicValue);
            throw new IllegalArgumentException("Other public value must be non-null and positive.");
        }
        // Returns b^x mod p or a^y mod p
        return otherPublicValue.modPow(secret, prime);
    }
}
