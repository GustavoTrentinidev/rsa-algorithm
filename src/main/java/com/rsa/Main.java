package com.rsa;

import java.util.Scanner;

public class Main {
    private static final int BIT_LENGTH = 1024;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your message for encryption: ");
        String message = scanner.nextLine();
        System.out.println("Original message: " + message);

        RSA rsa = new RSA(BIT_LENGTH);

        EncryptedMessage encryptedMessage = rsa.encrypt(message);
        System.out.println("Encrypted message: " + encryptedMessage.message);
        String decryptedMessage = rsa.decrypt(encryptedMessage);
        System.out.println("Decrypted message: " +decryptedMessage);
    }
}