/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.model;

import java.time.LocalDateTime;

/**
 * Represents a single cipher operation in the application's history.
 * This immutable record stores the timestamp, operation type, input and output
 * messages, and the group size used. It also validates all provided data to
 * ensure consistency.
 *
 * @param timestamp the date and time when the operation occurred
 * @param operation the type of operation performed (ENCODE or DECODE)
 * @param input the original message
 * @param output the resulting message after processing
 * @param groupSize the group size applied during the operation
 *
 * @author Zuzanna Micorek
 * @version 3.0
 */
public record CipherOperation(
    LocalDateTime timestamp,
    OperationType operation,
    String input,
    String output,
    int groupSize
) {
    
    /**
     * Compact constructor that validates all record parameters.
     * Ensures that the cipher operation record contains valid and consistent data.
     * 
     * @throws IllegalArgumentException if timestamp is null, operation is null,
     * input or output is null, or groupSize is not positive
     */
    public CipherOperation {
        if (timestamp == null) {
            throw new IllegalArgumentException("Timestamp cannot be null");
        }
        if (operation == null) {
            throw new IllegalArgumentException("Operation cannot be null");
        }
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        if (output == null) {
            throw new IllegalArgumentException("Output cannot be null");
        }
        if (groupSize <= 0) {
            throw new IllegalArgumentException("Group size must be positive");
        }
    }
}