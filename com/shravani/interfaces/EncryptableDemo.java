package com.shravani.interfaces;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

// Q10: Encryptable interface with encrypt() and decrypt(); AES and RSA implement it
//      using Java's built-in javax.crypto library.
// AES = symmetric: the SAME key encrypts and decrypts.
// RSA = asymmetric: a PUBLIC key encrypts, a PRIVATE key decrypts.
public class EncryptableDemo {

    interface Encryptable {
        String encrypt(String data) throws Exception;
        String decrypt(String encryptedData) throws Exception;
    }

    static class AES implements Encryptable {
        private SecretKey key;

        AES() throws Exception {
            KeyGenerator generator = KeyGenerator.getInstance("AES");
            generator.init(128);
            key = generator.generateKey();
        }

        public String encrypt(String data) throws Exception {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encrypted = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encrypted);   // turn bytes into readable text
        }

        public String decrypt(String encryptedData) throws Exception {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedData));
            return new String(decrypted);
        }
    }

    static class RSA implements Encryptable {
        private KeyPair keyPair;

        RSA() throws Exception {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);
            keyPair = generator.generateKeyPair();
        }

        public String encrypt(String data) throws Exception {
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, keyPair.getPublic());
            return Base64.getEncoder().encodeToString(cipher.doFinal(data.getBytes()));
        }

        public String decrypt(String encryptedData) throws Exception {
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.DECRYPT_MODE, keyPair.getPrivate());
            return new String(cipher.doFinal(Base64.getDecoder().decode(encryptedData)));
        }
    }

    public static void main(String[] args) throws Exception {
        String message = "Hello Shravani";
        Encryptable[] algorithms = {new AES(), new RSA()};

        for (Encryptable e : algorithms) {
            String encrypted = e.encrypt(message);
            String decrypted = e.decrypt(encrypted);
            System.out.println(e.getClass().getSimpleName() + ":");
            System.out.println("  Original : " + message);
            System.out.println("  Encrypted: " + (encrypted.length() > 50 ? encrypted.substring(0, 50) + "..." : encrypted));
            System.out.println("  Decrypted: " + decrypted);
        }
    }
}
