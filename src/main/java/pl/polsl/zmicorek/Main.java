/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pl.polsl.zmicorek;
import pl.polsl.zmicorek.controller.TrifidController;

/** 
 * Main class for the Trifid cipher program.
 * This class serves as the entry point for 
 * the Trifid cipher encoder and decoder application.
 * 
 * @author Zuzanna Micorek
 * @version 3.0
 */
public class Main {
    
    /**
     * Main entry point for the Trifid cipher application.
     * Launches the application in either console or GUI mode based on command-line arguments.
     * If the first argument is "--console", the application runs in console mode.
     * Otherwise, it launches the graphical user interface.
     * 
     * @param args command-line arguments. Use "--console" as the first argument 
     * to run in console mode, followed by optional cipher operation arguments.
     * Without "--console", the GUI mode is launched.
     */
    public static void main(String[] args) {
        TrifidController controller = new TrifidController();
        
        if (args.length > 0 && args[0].equals("--console")) {
            String[] consoleArgs = new String[args.length - 1];
            System.arraycopy(args, 1, consoleArgs, 0, args.length - 1);
            controller.runConsole(consoleArgs);
        } else {
            controller.runGUI();
        }
    }
}