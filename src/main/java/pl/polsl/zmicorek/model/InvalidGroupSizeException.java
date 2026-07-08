/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.model;

/**
 * Exception thrown when an invalid group size is specified for cipher operations.
 * This exception is thrown when the group size is not a positive integer
 * or is otherwise unsuitable for the Trifid cipher algorithm.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class InvalidGroupSizeException extends Exception {

    /**
     * Constructs a new InvalidGroupSizeException with the specified detail message.
     * 
     * @param message the detail message explaining the reason for the exception
     */
    public InvalidGroupSizeException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new InvalidGroupSizeException with the specified detail message
     * and cause.
     * 
     * @param message the detail message explaining the reason for the exception
     * @param cause the cause of this exception (which is saved for later retrieval
     *              by the {@link Throwable#getCause()} method)
     */
    public InvalidGroupSizeException(String message, Throwable cause) {
        super(message, cause);
    }
}
