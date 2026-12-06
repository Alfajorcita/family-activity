package console;

public class ConsolePrinter {

    public static void showMainMenu() {
        System.out.println("\n-- Welcome to Family Activities --");
        System.out.println("\n1 - Add activity");
        System.out.println("2 - Find an activity");
        System.out.println("3 - Exit program");
        System.out.print("Choose an option: ");
    }

    public static void showMenuTwo() {
        System.out.println("\n-- Add a new activity.Activity --");
        System.out.println("Answer the following questions.");
    }

    public static void askName() {
        System.out.print("Name: ");
    }

    public static void showIsEmpty() {
        System.out.println("This field cannot be empty");
    }

    public static void askplace() {
        System.out.print("Place: ");
    }




}

