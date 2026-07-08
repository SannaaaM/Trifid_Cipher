/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.model;

/**
 * Exception for invalid characters in the input message.
 * Thrown when the message contains characters that are not English letters.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class InvalidCharacterException extends Exception {

    /**
     * Constructs the exception with a message.
     * 
     * @param message description of the error
     */
    public InvalidCharacterException(String message) {
        super(message);
    }
}
