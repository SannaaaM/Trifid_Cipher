/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.model;

/**
 * Functional interface for handling cipher operations.
 * Provides a method for processing encoded or decoded messages,
 * allowing flexible handling using lambda expressions.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
@FunctionalInterface
public interface CipherOperationHandler {
    
    /**
     * Handles the result of a cipher operation.
     * This method is called after an encoding or decoding operation is completed,
     * allowing custom processing of the operation result.
     * 
     * @param input the original input message that was processed
     * @param output the result of the cipher operation (encoded or decoded message)
     * @param operationType the type of operation performed ("Encode" or "Decode")
     */
    void handleOperation(String input, String output, String operationType);
}