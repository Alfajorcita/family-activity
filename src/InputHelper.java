import activity.FreeStatus;
import console.ConsolePrinter;

import java.util.Scanner;

public class InputHelper {

    public static FreeStatus convertFreeStatus(String answer) {

        return switch (answer.trim().toUpperCase()) {
            case "Y" -> FreeStatus.YES;
            case "N" -> FreeStatus.NO;
            case "X" -> FreeStatus.UNKNOWN;
            default -> throw new IllegalArgumentException("Invalid option");
        };
    }
    public static String readRequired(Scanner scanner, String message) {
        String input;

        do {
            System.out.print(message);
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                ConsolePrinter.showIsEmpty();
            }

        } while (input.isEmpty());

        return input;
    }

    public static String readFreeOption(Scanner scanner) {
        String input;

        while (true) {
            System.out.print("Is it free? (Y/N/X - I don't know): ");
            input = scanner.nextLine().trim().toUpperCase();

            if (input.matches("[YNX]")) {
                return input;
            }

            System.out.println("Invalid option. Enter Y, N or X.");
        }
    }
}

