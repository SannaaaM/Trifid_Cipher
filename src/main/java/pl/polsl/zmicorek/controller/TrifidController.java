/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.controller;

import pl.polsl.zmicorek.model.TrifidCipher;
import pl.polsl.zmicorek.model.InvalidCharacterException;
import pl.polsl.zmicorek.model.InvalidGroupSizeException;
import pl.polsl.zmicorek.model.CipherOperation;
import pl.polsl.zmicorek.model.CipherOperationHandler;
import pl.polsl.zmicorek.model.OperationType;
import pl.polsl.zmicorek.view.TrifidSwingView;
import pl.polsl.zmicorek.view.TrifidConsoleView;
import lombok.Getter;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;



/**
 * Controller class for the Trifid cipher application.
 * Manages the interaction between the model and view,
 * handles user input and manages encoding/decoding operations.
 * Connects the TrifidCipher model with both console and GUI views.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class TrifidController {
    
    /**
     * The model component handling cipher operations.
     */
    @Getter
    private final TrifidCipher model;
    
    /**
     * The Swing view component handling GUI.
     */
    private TrifidSwingView guiView;
    
    /**
     * The console view component handling console I/O.
     */
    private TrifidConsoleView consoleView;
    
    /**
     * List storing the history of all cipher operations performed.
     */
    @Getter
    private final List<CipherOperation> operationHistory;
    
    /**
     * Custom functional interface handler for processing operation results.
     * Uses lambda expression to handle cipher operation outcomes.
     */
    private CipherOperationHandler operationHandler;
    
    /**
     * Constructs a new TrifidController with initialized model.
     * Creates a new TrifidCipher instance for performing cipher operations
     * and initializes an empty operation history list.
     * Sets up a custom operation handler using a lambda expression that logs
     * operation details to the console with timestamps.
     */
    public TrifidController() {
        model = new TrifidCipher();
        operationHistory = new ArrayList<>();
        
        operationHandler = (input, output, type) -> {
            String timestamp = LocalDateTime.now().format(
                java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")
            );
            System.out.println("[" + timestamp + "] " + type + 
                              " - Input: " + input.length() + 
                              " chars; Output: " + output.length() + " chars");
        };
    }
    
    /**
    * Sets a custom handler for cipher operations.
    * Allows providing a custom implementation or lambda.
    *
    * @param handler the operation handler to use
    */
    public void setOperationHandler(CipherOperationHandler handler) {
        this.operationHandler = handler;
    }
    
    /**
     * Runs the console application loop.
     * Processes command-line arguments first (if provided), then continues with interactive mode.
     * Command-line format: [mode] [message]
     * Example: e test
     *
     * @param args command-line arguments where the first argument is the mode 
     *             (e for encode or d for decode) and the remaining arguments 
     *             form the message to process
     */
     public void runConsole(String[] args) {
        consoleView = new TrifidConsoleView();
        boolean firstRun = true;
        boolean running = true;
        
        consoleView.displayHeader();
        
        while (running) {
            try {
                String modeInput;
                String inputMessage;
                int groupSize = 5;
                OperationType operationType;
                
                if (firstRun && args.length > 0) {
                    List<String> argsList = Arrays.asList(args);
                    modeInput = argsList.get(0).trim().toLowerCase();
                    
                    try {
                        operationType = OperationType.fromString(modeInput);
                    } catch (IllegalArgumentException e) {
                        consoleView.displayError(e.getMessage());
                        firstRun = false;
                        continue;
                    }
                    
                    if (argsList.size() < 2) {
                        consoleView.displayError("No message provided in command-line arguments.");
                        firstRun = false;
                        continue;
                    }

                    inputMessage = String.join(" ", argsList.subList(1, argsList.size()));
                    consoleView.displayCommandLineInfo(modeInput, inputMessage);
                    firstRun = false;
                } else {
                    modeInput = consoleView.promptForMode();
                    
                    try {
                        operationType = OperationType.fromString(modeInput);
                    } catch (IllegalArgumentException e) {
                        consoleView.displayError(e.getMessage());
                        continue;
                    }
                    
                    String groupSizeInput = consoleView.promptForGroupSize();
                    
                    if (!groupSizeInput.isEmpty()) {
                        try {
                            groupSize = Integer.parseInt(groupSizeInput);
                            if (groupSize <= 0) {
                                consoleView.displayMessage("Group size must be positive. Using default value 5.");
                                groupSize = 5;
                            }
                        } catch (NumberFormatException e) {
                            consoleView.displayMessage("Invalid group size. Using default value 5.");
                            groupSize = 5;
                        }
                    }
                    
                    inputMessage = consoleView.promptForMessage();
                }

                model.setMessage(inputMessage);
                model.setGroupSize(groupSize);
        
                String result;
                
                if (operationType == OperationType.ENCODE) {
                    result = model.encode();
                    consoleView.displayEncodedResult(result);
                } else {
                    result = model.decode();
                    consoleView.displayDecodedResult(result);
                }
                
                CipherOperation operation = new CipherOperation(
                    LocalDateTime.now(),
                    operationType,
                    inputMessage,
                    result,
                    groupSize
                );
                operationHistory.add(operation);
                
                operationHandler.handleOperation(inputMessage, result, operationType.getDisplayName());
                
            } catch (InvalidCharacterException e) {
                consoleView.displayError(e.getMessage());
            } catch (InvalidGroupSizeException e) {
                consoleView.displayError(e.getMessage());
            } catch (IllegalStateException e) {
                consoleView.displayError("Operation failed: " + e.getMessage());
            }

            running = consoleView.promptForContinue();
        }

        consoleView.displayExitMessage(operationHistory.size());
        consoleView.close();
    }
    
    /**
     * Runs the Swing GUI application.
     * Creates and displays the graphical user interface.
     * Sets up action listeners for encode, decode, clear, and exit operations.
     */
    public void runGUI() {
            SwingUtilities.invokeLater(() -> {
            guiView = new TrifidSwingView();
            
            guiView.addEncodeListener(e -> handleGuiEncode());
            guiView.addDecodeListener(e -> handleGuiDecode());
            guiView.addClearListener(e -> handleGuiClear());
            guiView.addExitListener(e -> handleGuiExit());
            
            guiView.setVisible(true);
            guiView.setStatusMessage("Application started - Ready to encode or decode");
        });
    }
    
    /**
     * Handles the encode operation from the GUI.
     * Validates input, performs encoding, and updates the view with results.
     * Displays error messages for invalid input and logs the operation in history.
     */
    private void handleGuiEncode() {
        try {
            String input = guiView.getInputText().trim();
            
            if (input.isEmpty()) {
                guiView.showErrorMessage("Please enter a message to encode.");
                guiView.setStatusMessage("Error: Empty input");
                return;
            }
            
            int groupSize = validateAndGetGroupSize();
            
            model.setGroupSize(groupSize);
            model.setMessage(input);
            
            String result = model.encode();
            
            guiView.setOutputText(result);
            guiView.setStatusMessage("Encoding completed successfully");
            guiView.addHistoryEntry(OperationType.ENCODE.getDisplayName(), input, result, groupSize);
          
            CipherOperation operation = new CipherOperation(
                LocalDateTime.now(),
                OperationType.ENCODE,
                input,
                result,
                groupSize
            );
            operationHistory.add(operation);

            operationHandler.handleOperation(input, result, OperationType.ENCODE.getDisplayName());
            
        } catch (InvalidCharacterException e) {
            guiView.showErrorMessage(e.getMessage());
            guiView.setStatusMessage("Error: " + e.getMessage());
        } catch (InvalidGroupSizeException e) {
            guiView.showErrorMessage(e.getMessage());
            guiView.setStatusMessage("Error: Invalid group size");
        } catch (IllegalStateException e) {
            guiView.showErrorMessage("Encoding failed: " + e.getMessage());
            guiView.setStatusMessage("Error during encoding");
        }
    }
    
    /**
     * Handles the decode operation from the GUI.
     * Validates input, performs decoding, and updates the view with results.
     * Displays error messages for invalid input and logs the operation in history.
     */
    private void handleGuiDecode() {
        try {
            String input = guiView.getInputText().trim();
            
            if (input.isEmpty()) {
                guiView.showErrorMessage("Please enter a message to decode.");
                guiView.setStatusMessage("Error: Empty input");
                return;
            }
            
            int groupSize = validateAndGetGroupSize();
            
            model.setGroupSize(groupSize);
            model.setMessage(input);
            
            String result = model.decode();
            
            guiView.setOutputText(result);
            guiView.setStatusMessage("Decoding completed successfully");
            guiView.addHistoryEntry(OperationType.DECODE.getDisplayName(), input, result, groupSize);
            
            CipherOperation operation = new CipherOperation(
                LocalDateTime.now(),
                OperationType.DECODE,
                input,
                result,
                groupSize
            );
            operationHistory.add(operation);
            
            operationHandler.handleOperation(input, result, OperationType.DECODE.getDisplayName());
            
        } catch (InvalidCharacterException e) {
            guiView.showErrorMessage(e.getMessage());
            guiView.setStatusMessage("Error: " + e.getMessage());
        } catch (InvalidGroupSizeException e) {
            guiView.showErrorMessage(e.getMessage());
            guiView.setStatusMessage("Error: Invalid group size");
        } catch (IllegalStateException e) {
            guiView.showErrorMessage("Decoding failed: " + e.getMessage());
            guiView.setStatusMessage("Error during decoding");
        }
    }
    
    /**
     * Handles the clear button action from the GUI.
     * Clears all input and output fields and updates the status message.
     */
    private void handleGuiClear() {
        guiView.clearInput();
        guiView.clearOutput();
        guiView.setStatusMessage("All fields cleared - Ready");
    }

    /**
     * Handles the exit button action from the GUI.
     * Displays a confirmation dialog and exits the application if confirmed.
     */
    private void handleGuiExit() {
        int confirm = JOptionPane.showConfirmDialog(
            guiView,
            "Are you sure you want to exit?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    
    /**
     * Validates and retrieves the group size from the GUI input field.
     * Parses the input string and ensures it represents a positive integer.
     * 
     * @return the validated group size as an integer
     * @throws InvalidGroupSizeException if the group size is not a valid positive integer
     */
    private int validateAndGetGroupSize() throws InvalidGroupSizeException {
        String groupSizeText = guiView.getGroupSize().trim();
        
        if (groupSizeText.isEmpty()) {
            throw new InvalidGroupSizeException("Group size cannot be empty. Please enter a positive integer.");
        }
        
        try {
            int groupSize = Integer.parseInt(groupSizeText);
            if (groupSize <= 0) {
                throw new InvalidGroupSizeException("Group size must be a positive integer greater than 0.");
            }
            return groupSize;
        } catch (NumberFormatException e) {
            throw new InvalidGroupSizeException("Invalid group size format. Please enter a valid positive integer.");
        }
    }
    
    /**
     * Returns an unmodifiable view of the operation history.
     * This method provides read-only access to the list of all cipher operations
     * performed during the application session.
     * 
     * @return an unmodifiable list containing all cipher operations
     */
    public List<CipherOperation> getOperationHistoryView() {
        return List.copyOf(operationHistory);
    }
    
    /**
     * Clears all entries from the operation history.
     * Removes all recorded cipher operations from the history list.
     */
    public void clearOperationHistory() {
        operationHistory.clear();
    }
}