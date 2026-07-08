/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.zmicorek.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Swing-based graphical user interface for the Trifid cipher application.
 * Provides a interface with split pane layout, operation history,
 * and accessible controls for encoding and decoding messages.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class TrifidSwingView extends JFrame {

    /** Text area for input message entry */
    private final JTextArea inputTextArea;
    
    /** Text area for displaying output results */
    private final JTextArea outputTextArea;
    
    /** Text field for specifying cipher group size */
    private final JTextField groupSizeField;
    
    /** Button to trigger encoding operation */
    private final JButton encodeButton;
    
    /** Button to trigger decoding operation */
    private final JButton decodeButton;
    
    /** Button to clear all text fields */
    private final JButton clearButton;
    
    /** Button to exit the application */
    private final JButton exitButton;
    
    /** Button to clear operation history */
    private JButton clearHistoryButton;

    /** Label displaying current application status */
    private final JLabel statusLabel;
    
    /** Table displaying operation history */
    private JTable historyTable;
    
    /** Table model for managing history data */
    private DefaultTableModel historyTableModel;
    
    /** Split pane for dividing cipher operations and history */
    private final JSplitPane splitPane;
    
    /** Date-time formatter for history timestamps */
    private final DateTimeFormatter dateTimeFormatter;

    /**
     * Constructs a new TrifidSwingView with all GUI components initialized.
     * Sets up the window, creates all panels, and configures accessibility features.
     */
    public TrifidSwingView() {
        dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        
        setTitle("Trifid Cipher - Encoder/Decoder");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        createMenuBar();
        
        JPanel cipherPanel = new JPanel(new BorderLayout(10, 10));
        cipherPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Message"));
        
        JLabel inputLabel = new JLabel("Enter text (English letters only):");
        inputLabel.setDisplayedMnemonic(KeyEvent.VK_I);
        
        inputTextArea = new JTextArea(5, 40);
        inputTextArea.setLineWrap(true);
        inputTextArea.setWrapStyleWord(true);
        inputTextArea.setToolTipText("Enter the message you want to encode or decode");
        inputTextArea.setFocusTraversalKeysEnabled(true);
        inputTextArea.getAccessibleContext().setAccessibleDescription(
            "Text area for entering the message to be processed by the Trifid cipher. Only English letters are allowed."
        );
        inputLabel.setLabelFor(inputTextArea);
        
        JScrollPane inputScrollPane = new JScrollPane(inputTextArea);
        
        inputPanel.add(inputLabel, BorderLayout.NORTH);
        inputPanel.add(inputScrollPane, BorderLayout.CENTER);

        JPanel settingsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        settingsPanel.setBorder(BorderFactory.createTitledBorder("Cipher Settings"));
        
        JLabel groupSizeLabel = new JLabel("Group Size:");
        groupSizeLabel.setDisplayedMnemonic(KeyEvent.VK_G);
        
        groupSizeField = new JTextField("5", 5);
        groupSizeField.setToolTipText("Enter the group size for cipher operations (default: 5). Must be a positive integer.");
        groupSizeField.getAccessibleContext().setAccessibleDescription(
            "Text field for specifying the group size used in encoding and decoding. Default value is 5."
        );
        groupSizeLabel.setLabelFor(groupSizeField);
        
        settingsPanel.add(groupSizeLabel);
        settingsPanel.add(groupSizeField);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        encodeButton = new JButton("Encode");
        encodeButton.setMnemonic(KeyEvent.VK_E);
        encodeButton.setToolTipText("Encode the input message using Trifid cipher (Alt+E)");
        encodeButton.getAccessibleContext().setAccessibleDescription(
            "Button to encode the input message using the Trifid cipher algorithm"
        );
        
        decodeButton = new JButton("Decode");
        decodeButton.setMnemonic(KeyEvent.VK_D);
        decodeButton.setToolTipText("Decode the input message using Trifid cipher (Alt+D)");
        decodeButton.getAccessibleContext().setAccessibleDescription(
            "Button to decode the input message using the Trifid cipher algorithm"
        );
        
        clearButton = new JButton("Clear");
        clearButton.setMnemonic(KeyEvent.VK_C);
        clearButton.setToolTipText("Clear all text fields (Alt+C)");
        clearButton.getAccessibleContext().setAccessibleDescription(
            "Button to clear input and output text areas"
        );
        
        exitButton = new JButton("Exit");
        exitButton.setMnemonic(KeyEvent.VK_X);
        exitButton.setToolTipText("Exit the application (Alt+X)");
        exitButton.getAccessibleContext().setAccessibleDescription(
            "Button to close and exit the application"
        );
        
        controlPanel.add(encodeButton);
        controlPanel.add(decodeButton);
        controlPanel.add(clearButton);
        controlPanel.add(exitButton);
        
        JPanel outputPanel = new JPanel(new BorderLayout(5, 5));
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output Result"));
        
        JLabel outputLabel = new JLabel("Result:");
        outputLabel.setDisplayedMnemonic(KeyEvent.VK_R);
        
        outputTextArea = new JTextArea(5, 40);
        outputTextArea.setLineWrap(true);
        outputTextArea.setWrapStyleWord(true);
        outputTextArea.setEditable(false);
        outputTextArea.setBackground(new Color(240, 240, 240));
        outputTextArea.setToolTipText("The result of encoding or decoding will appear here");
        outputTextArea.setFocusTraversalKeysEnabled(true);
        outputTextArea.getAccessibleContext().setAccessibleDescription(
            "Read-only text area displaying the result of the cipher operation"
        );
        outputLabel.setLabelFor(outputTextArea);
        
        JScrollPane outputScrollPane = new JScrollPane(outputTextArea);
        
        outputPanel.add(outputLabel, BorderLayout.NORTH);
        outputPanel.add(outputScrollPane, BorderLayout.CENTER);

        JPanel middleSection = new JPanel(new BorderLayout(5, 5));
        middleSection.add(settingsPanel, BorderLayout.NORTH);
        middleSection.add(controlPanel, BorderLayout.CENTER);
        
        cipherPanel.add(inputPanel, BorderLayout.NORTH);
        cipherPanel.add(middleSection, BorderLayout.CENTER);
        cipherPanel.add(outputPanel, BorderLayout.SOUTH);

        JPanel historyPanel = createHistoryPanel();

        splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, cipherPanel, historyPanel);
        splitPane.setDividerLocation(400);
        splitPane.setResizeWeight(0.6);
        splitPane.setToolTipText("Drag divider to resize panels");
        splitPane.getAccessibleContext().setAccessibleDescription(
            "Split pane showing cipher operations in the upper section and history in the lower section"
        );

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusLabel = new JLabel("Ready");
        statusLabel.getAccessibleContext().setAccessibleDescription(
            "Status bar showing current application state and operation messages"
        );
        statusPanel.add(statusLabel);

        setLayout(new BorderLayout());
        add(splitPane, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Creates the menu bar with File and Help menus.
     * Configures all menu items with keyboard shortcuts and accessibility features.
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        fileMenu.getAccessibleContext().setAccessibleDescription("File menu with application operations");
        
        JMenuItem exitMenuItem = new JMenuItem("Exit", KeyEvent.VK_X);
        exitMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK));
        exitMenuItem.setToolTipText("Exit the application (Ctrl+Q)");
        exitMenuItem.getAccessibleContext().setAccessibleDescription("Exit and close the application");
        exitMenuItem.addActionListener(e -> handleExitAction());
        
        fileMenu.addSeparator();
        fileMenu.add(exitMenuItem);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);
        helpMenu.getAccessibleContext().setAccessibleDescription("Help menu with information about the application");
        
        JMenuItem aboutMenuItem = new JMenuItem("About", KeyEvent.VK_A);
        aboutMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F2, 0));
        aboutMenuItem.setToolTipText("Show information about this application (F2)");
        aboutMenuItem.getAccessibleContext().setAccessibleDescription("Display application information and version");
        aboutMenuItem.addActionListener(e -> showAboutDialog());
        
        JMenuItem instructionsMenuItem = new JMenuItem("Instructions", KeyEvent.VK_I);
        instructionsMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        instructionsMenuItem.setToolTipText("Show usage instructions (F1)");
        instructionsMenuItem.getAccessibleContext().setAccessibleDescription("Display instructions on how to use the application");
        instructionsMenuItem.addActionListener(e -> showInstructionsDialog());
        
        helpMenu.add(instructionsMenuItem);
        helpMenu.add(aboutMenuItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    /**
     * Creates the history panel containing the operations table and control buttons.
     * 
     * @return configured JPanel with history table and controls
     */
    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel historyLabel = new JLabel("Operation History:");
        historyLabel.setDisplayedMnemonic(KeyEvent.VK_Y);
        
        String[] columnNames = {"Timestamp", "Operation", "Input", "Output", "Group Size"};
        historyTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        historyTable = new JTable(historyTableModel);
        historyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        historyTable.setAutoCreateRowSorter(true);
        historyTable.setToolTipText("History of all encoding and decoding operations");
        historyTable.getAccessibleContext().setAccessibleDescription(
            "Table displaying the complete history of cipher operations with timestamps, inputs, and outputs"
        );
        historyLabel.setLabelFor(historyTable);
        
        JScrollPane tableScrollPane = new JScrollPane(historyTable);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        clearHistoryButton = new JButton("Clear History");
        clearHistoryButton.setMnemonic(KeyEvent.VK_Y);
        clearHistoryButton.setToolTipText("Clear all operation history (Alt+Y)");
        clearHistoryButton.getAccessibleContext().setAccessibleDescription(
            "Button to clear all entries from the operation history table"
        );
        clearHistoryButton.addActionListener(e -> clearHistory());
       
        buttonPanel.add(clearHistoryButton);
        
        panel.add(historyLabel, BorderLayout.NORTH);
        panel.add(tableScrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Displays the About dialog with application information.
     */
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(
            this,
            "Trifid Cipher Encoder/Decoder\n" +
            "Version 2.0\n\n" +
            "Author: Zuzanna Micorek\n\n" +
            "A cipher application using the Trifid algorithm\n" +
            "for encoding and decoding messages.",
            "About Trifid Cipher",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Displays the Instructions dialog with usage information.
     */
    private void showInstructionsDialog() {
        JOptionPane.showMessageDialog(
            this,
            "How to use the Trifid Cipher:\n\n" +
            "1. Enter your message in the Input field (English letters only)\n" +
            "2. Set the group size (default: 5)\n" +
            "3. Click 'Encode' to encrypt or 'Decode' to decrypt\n" +
            "4. View the result in the Output field\n" +
            "5. View the History section below to see all operations\n\n" +
            "Keyboard Shortcuts:\n" +
            "Alt+E - Encode\n" +
            "Alt+D - Decode\n" +
            "Alt+C - Clear\n" +
            "Alt+Y - Clear History\n" +
            "Ctrl+Q - Exit\n" +
            "F1 - Instructions\n" +
            "F2 - About",        
            "Instructions",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Clears all entries from the operation history.
     */
    private void clearHistory() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to clear all history?",
            "Confirm Clear History",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            historyTableModel.setRowCount(0);
            setStatusMessage("History cleared");
            JOptionPane.showMessageDialog(
                this,
                "Operation history has been cleared successfully.",
                "History Cleared",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    /**
     * Handles the exit button action.
     */
    private void handleExitAction() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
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
     * Gets the input text from the text area.
     * 
     * @return the input text as a String
     */
    public String getInputText() {
        return inputTextArea.getText();
    }

    /**
     * Sets the output text in the output text area.
     * 
     * @param text the text to display in the output area
     */
    public void setOutputText(String text) {
        outputTextArea.setText(text);
    }

    /**
     * Gets the group size from the text field.
     * 
     * @return the group size as a String
     */
    public String getGroupSize() {
        return groupSizeField.getText();
    }

    /**
     * Sets the status message in the status label.
     * 
     * @param message the status message to display
     */
    public void setStatusMessage(String message) {
        statusLabel.setText(message);
    }

    /**
     * Clears the input text area.
     */
    public void clearInput() {
        inputTextArea.setText("");
    }

    /**
     * Clears the output text area.
     */
    public void clearOutput() {
        outputTextArea.setText("");
    }
    
    /**
     * Adds an entry to the operation history table.
     * 
     * @param operation the type of operation (Encode/Decode)
     * @param input the input message
     * @param output the output result
     * @param groupSize the group size used
     */
    public void addHistoryEntry(String operation, String input, String output, int groupSize) {
        String timestamp = LocalDateTime.now().format(dateTimeFormatter);
        historyTableModel.addRow(new Object[]{timestamp, operation, input, output, groupSize});
    }
    
    /**
     * Registers an action listener for the encode button.
     * 
     * @param listener the ActionListener to register
     */
    public void addEncodeListener(ActionListener listener) {
        encodeButton.addActionListener(listener);
    }
    
    /**
     * Registers an action listener for the decode button.
     * 
     * @param listener the ActionListener to register
     */
    public void addDecodeListener(ActionListener listener) {
        decodeButton.addActionListener(listener);
    }
    
    /**
     * Displays an error message dialog.
     * 
     * @param message the error message to display
     */
    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    /**
     * Displays an information message dialog.
     * 
     * @param message the information message to display
     */
    public void showInfoMessage(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Information",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Registers an action listener for the clear button.
     * 
     * @param listener the ActionListener to register
     */
    public void addClearListener(ActionListener listener) {
        clearButton.addActionListener(listener);
    }

    /**
     * Registers an action listener for the exit button.
     * 
     * @param listener the ActionListener to register
     */
    public void addExitListener(ActionListener listener) {
        exitButton.addActionListener(listener);
    }
}