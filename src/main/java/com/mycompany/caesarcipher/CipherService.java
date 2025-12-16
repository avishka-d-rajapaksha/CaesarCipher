package com.mycompany.caesarcipher;

/**
 * Handles the core logic for Caesar cipher encryption and decryption.
 * It preserves the case of letters and ignores all other characters.
 */
public class CipherService {

    /**
     * Encrypts a string using a given shift key.
     *
     * @param plainText The text to encrypt.
     * @param key The number of positions to shift (e.g., 3).
     * @return The encrypted ciphertext.
     */
    public String encrypt(String plainText, int key) {
        StringBuilder cipherText = new StringBuilder();

        // Normalize the key to be within the 0-25 range
        int shift = key % 26;
        if (shift < 0) {
            shift += 26; // Handle negative keys for decryption
        }

        for (char ch : plainText.toCharArray()) {
            if (Character.isLetter(ch)) {
                // Determine the base character ('A' for uppercase, 'a' for lowercase)
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                
                // Apply the shift with wrapping
                // 1. (ch - base) gives 0-25
                // 2. (+ shift) applies the key
                // 3. (% 26) handles the wrap-around (e.g., 'Z' + 1)
                // 4. (+ base) converts it back to the correct ASCII range
                char shiftedChar = (char) (((ch - base + shift) % 26) + base);
                
                cipherText.append(shiftedChar);
            } else {
                // Not a letter, so append it unchanged
                cipherText.append(ch);
            }
        }
        return cipherText.toString();
    }

    /**
     * Decrypts a string using a given shift key.
     *
     * @param cipherText The text to decrypt.
     * @param key The key that was used to encrypt (e.g., 3).
     * @return The decrypted plaintext.
     */
    public String decrypt(String cipherText, int key) {
        // Decryption is just encryption with the opposite key
        return encrypt(cipherText, -key);
    }
}