package com.rsa;

import java.math.BigInteger;
import java.util.Random;

public class Prime {

    static BigInteger getPrime(int bitLength) {
        Random random = new Random();

        return BigInteger.probablePrime(bitLength, random);
    }

    static BigInteger getCoprime(BigInteger number) {
        BigInteger[] commonExponents = {
                BigInteger.valueOf(3),
                BigInteger.valueOf(5),
                BigInteger.valueOf(17),
                BigInteger.valueOf(257),
                BigInteger.valueOf(65537)
        };

        for (BigInteger e : commonExponents) {
            if (e.gcd(number).equals(BigInteger.ONE)) {
                return e;
            }
        }

        Random random = new Random();
        BigInteger coprime;

        do {
            coprime = new BigInteger(number.bitLength() - 1, random);
            if (coprime.compareTo(BigInteger.ONE) <= 0) {
                coprime = BigInteger.valueOf(3);
            }
        } while (!coprime.gcd(number).equals(BigInteger.ONE) ||
                coprime.compareTo(number) >= 0);

        return coprime;
    }
}
