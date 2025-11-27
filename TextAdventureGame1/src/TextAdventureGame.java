import java.util.*;

public class TextAdventureGame {

    // Global utilities needed by nearly all files
    public static final Scanner scanner = new Scanner(System.in);
    public static final Random random = new Random();
    private static long lastInputTime = 0;
    private static final long INPUT_COOLDOWN_MS = 1000;
    public static final long TEXT_DELAY = 50; // Public so managers can use it

    public static void main(String[] args) {
        GameData.initializeData();
        MonologueManager.simulateLoadingScreen();
        System.out.println("Press Enter to start your adventure, or type 'skip' to jump ahead to character creation...");
        System.out.print(">");
        String choice = waitForInput();

        if (choice.equals("skip")) {
            GameStatus.skipText = true;
            System.out.println("Skipping introductory monologue...\n");
        } else {
            GameStatus.skipText = false;
        }

        if (!GameStatus.skipText) {
            MonologueManager.runGameIntroMonologue();
        }

        // Main game loop
        while (GameStatus.isPlaying) {
            GameFlowManager.enterName();
            GameFlowManager.startNewGame();
        }
        System.out.println("Thanks for playing!");
    }

    // Updated printSlowly to be a simple, reliable character-by-character printer
    public static void printSlowly(String message, long delay) {
        if (delay == 0) {
            System.out.println(message);
            return;
        }

        for (char ch : message.toCharArray()) {
            System.out.print(ch);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    public static String waitForInput() {
        long currentTime = System.currentTimeMillis();
        long timeSinceLastInput = currentTime - lastInputTime;

        if (timeSinceLastInput < INPUT_COOLDOWN_MS) {
            try {
                Thread.sleep(INPUT_COOLDOWN_MS - timeSinceLastInput);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        lastInputTime = System.currentTimeMillis();
        return scanner.nextLine().toLowerCase();
    }

    // Helper method needed for MonologueManager and ProgressionManager to use printSlowly
    public static void printSlowlyWithDelay(String message, long delay) {
        if (delay == 0) {
            System.out.println(message);
            return;
        }

        for (char ch : message.toCharArray()) {
            System.out.print(ch);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }
}