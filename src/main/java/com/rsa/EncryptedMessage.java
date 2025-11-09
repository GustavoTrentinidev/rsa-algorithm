package com.rsa;

import java.math.BigInteger;
import java.util.Arrays;

public class EncryptedMessage {
    String message;
    BigInteger[] value;

    public EncryptedMessage(BigInteger[] value) {
        this.message = Arrays.toString(value);
        this.value = value;
    }
}
