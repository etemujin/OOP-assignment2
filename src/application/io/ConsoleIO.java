package application.io;

import java.util.Scanner;

public class ConsoleIO {
    // TODO: your team writes scanner/input validation
	private final Scanner scanner;

    public ConsoleIO() {
        scanner = new Scanner(System.in);
    }

    // Read any string (can be empty)
    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    // Read non-empty string
    public String readNonEmptyString(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    // Read integer with validation
    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    // Read menu choice within range
    public int readIntInRange(String prompt, int min, int max) {
        int value;
        do {
            value = readInt(prompt);
            if (value < min || value > max) {
                System.out.println("Please enter a number between " + min + " and " + max);
            }
        } while (value < min || value > max);
        return value;
    }

    // Read CarID (must be 9 digits)
    public String readCarId(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.matches("\\d{9}")) {
                System.out.println("CarID must be exactly 9 digits.");
            }
        } while (!input.matches("\\d{9}"));
        return input;
    }

    public void close() {
        scanner.close();
    }
}
