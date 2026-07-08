/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.model;

/**
 * Enumeration of cipher operation types.
 * Defines the two possible operations that can be performed with the Trifid cipher:
 * encoding and decoding messages.
 * Each operation type has a display name for user interface presentation.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public enum OperationType {
    
    /** Encoding operation - encrypts plaintext to ciphertext */
    ENCODE("Encode"),
    
    /** Decoding operation - decrypts ciphertext to plaintext */
    DECODE("Decode");
    
    /**
     * The human-readable display name for this operation type.
     */
    private final String displayName;
    
    /**
     * Constructs an OperationType with the specified display name.
     * 
     * @param displayName the human-readable name for this operation
     */
    OperationType(String displayName) {
        this.displayName = displayName;
    }
    
    /**
    * Returns the display name of this operation type.
    *
    * @return the display name
    */
    public String getDisplayName() {
        return displayName;
    }
    
    /**
     * Converts a string to the corresponding OperationType.
     * Accepts "e", "encode", "d", or "decode" (case-insensitive).
     * 
     * @param input the string to convert
     * @return the corresponding OperationType
     * @throws IllegalArgumentException if the input doesn't match any operation type
     */
    public static OperationType fromString(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Operation type cannot be null");
        }
        
        String normalized = input.trim().toLowerCase();
        
        return switch (normalized) {
            case "e", "encode" -> ENCODE;
            case "d", "decode" -> DECODE;
            default -> throw new IllegalArgumentException(
                "Invalid operation type: " + input + ". Use 'e'/'encode' or 'd'/'decode'."
            );
        };
    }
}