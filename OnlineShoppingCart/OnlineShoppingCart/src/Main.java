import ui.ConsoleUI;

/**
 * Entry point for the ShopWise Online Shopping Cart application.
 * OOP Final Project — Java Programming
 * Academic Year 2025–2026
 *
 * Run: javac -d out src/**&#47;*.java && java -cp out Main
 */
public class Main {

    /**
     * Launches the console-based shopping application.
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        ConsoleUI app = new ConsoleUI();
        app.start();
    }
}
