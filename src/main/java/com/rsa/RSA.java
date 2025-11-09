package com.rsa;

import java.math.BigInteger;

public class RSA {
    int bitLength;
    private BigInteger[] encrypted;
    private BigInteger p = BigInteger.ONE;
    private BigInteger q = BigInteger.ONE;
    private BigInteger n = BigInteger.ONE;
    private BigInteger pn = BigInteger.ONE;
    private BigInteger e = BigInteger.ONE;
    private BigInteger d = BigInteger.ONE;

    /*
     * A greater bitLength ensure more security but take more time to generate the keys
     */
    public RSA(int bitLength) {
        this.bitLength = bitLength;
    }

    private int[] getAsciiValues(String message) {
        int [] asciiValues = new int[message.length()];

        int index = 0;

        for(char c : message.toCharArray()) {
            asciiValues[index] = (int) c;
            index++;
        }

        return asciiValues;
    }

    private void generatePrimes() {
        p = Prime.getPrime(bitLength);
        q = Prime.getPrime(bitLength);
    }

    private void generateKeys() {
        generatePrimes();
        n = p.multiply(q);
        pn = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));

        e = Prime.getCoprime(pn);
        d = e.modInverse(pn);
        System.out.println("Public key: " + e);
        System.out.println("Private key: " + d);
    }

    private BigInteger getEncryptedKey(BigInteger value) {
        return value.modPow(e, n);
    }

    private BigInteger getDecryptedKey(BigInteger value) {
        return value.modPow(d, n);
    }

    public EncryptedMessage encrypt(String message) {
        int[] ascii = getAsciiValues(message);
        encrypted = new BigInteger[ascii.length];
        generateKeys();

        for(int i = 0; i < ascii.length; i++) {
            encrypted[i] = getEncryptedKey(BigInteger.valueOf(ascii[i]));
        }

        return new EncryptedMessage(encrypted);
    }

    public String decrypt(EncryptedMessage encryptedMessage) {
        String decryptedMessage = "";

        for (BigInteger encryptedKey : encryptedMessage.value) {
            decryptedMessage += (char) getDecryptedKey(encryptedKey).intValue();
        }

        return decryptedMessage;
    }

}
