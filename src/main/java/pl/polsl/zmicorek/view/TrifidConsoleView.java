/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.view;

import java.util.Scanner;

/**
 * Console-based user interface for the Trifid cipher application.
 * Provides methods for displaying messages and getting user input from the console.
 * Handles all console input/output operations for the application.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class TrifidConsoleView {
    
    /** Scanner for reading user input from console */
    private final Scanner scanner;
    
    /**
     * Constructs a new TrifidConsoleView.
     * Initializes the scanner for reading console input.
     */
    public TrifidConsoleView() {
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Displays the application header with title and version information.
     */
    public void displayHeader() {
        System.out.println("=================================");
        System.out.println("Trifid Cipher Console Application");
        System.out.println("Version 3.0");
        System.out.println("=================================\n");
    }
    
    /**
     * Prompts the user to enter the operation mode (encode or decode).
     * 
     * @return the mode entered by the user as a String
     */
    public String promptForMode() {
        System.out.print("Enter mode (e[ncode]/d[ecode]): ");
        return scanner.nextLine().trim().toLowerCase();
    }
    
    /**
     * Prompts the user to enter the group size for cipher operations.
     * 
     * @return the group size input as a String
     */
    public String promptForGroupSize() {
        System.out.print("Enter group size (press Enter for default 5): ");
        return scanner.nextLine().trim();
    }
    
    /**
     * Prompts the user to enter the message to be processed.
     * 
     * @return the message entered by the user
     */
    public String promptForMessage() {
        System.out.print("Enter text: ");
        return scanner.nextLine();
    }
    
    /**
     * Displays the encoded result to the console.
     * 
     * @param result the encoded message to display
     */
    public void displayEncodedResult(String result) {
        System.out.println("\n[ENCODED] Result: " + result);
    }
    
    /**
     * Displays the decoded result to the console.
     * 
     * @param result the decoded message to display
     */
    public void displayDecodedResult(String result) {
        System.out.println("\n[DECODED] Result: " + result);
    }
    
    /**
     * Displays an error message to the console.
     * 
     * @param message the error message to display
     */
    public void displayError(String message) {
        System.out.println("Error: " + message);
    }
    
    /**
     * Displays information about command-line processing.
     * 
     * @param mode the operation mode being used
     * @param message the message being processed
     */
    public void displayCommandLineInfo(String mode, String message) {
        System.out.println("Processing from command line - Mode: " + 
                         (mode.equals("e") ? "encode" : "decode") + 
                         ", Message: " + message);
    }
    
    /**
     * Displays a generic informational message.
     * 
     * @param message the message to display
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }
    
    /**
     * Prompts the user whether to continue with another operation.
     * 
     * @return true if the user wants to continue, false otherwise
     */
    public boolean promptForContinue() {
        System.out.print("\nDo you want to process another message? (y/n): ");
        String response = scanner.nextLine();
        return response.equalsIgnoreCase("y");
    }
    
    /**
     * Displays the exit message with operation statistics.
     * 
     * @param operationCount the total number of operations performed
     */
    public void displayExitMessage(int operationCount) {
        System.out.println("\nThank you for using Trifid Cipher. Program ended.");
        System.out.println("Total operations performed: " + operationCount);
    }
    
    /**
     * Closes the scanner and releases resources.
     */
    public void close() {
        scanner.close();
    }
}
