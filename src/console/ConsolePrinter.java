package console;

public class ConsolePrinter {

    public static void showMainMenu() {
        System.out.print("""

            -- Welcome to Family Activities --
            
            1 - Add activity
            2 - Find an activity
            3 - Exit program
            Choose an option: """);
    }

    public static void showMenuTwo() {
        System.out.print("""

            -- Add a new activity --
            Answer the following questions.
            """);
    }

    public static void showActivityAdded(String name, String place,
                                         String isFree) {
        System.out.printf("""

            -- Activity added! --
            Name: %s
            Place: %s
            Is free: %s
            """, name, place, isFree);
    }

    public static void askName() {
        System.out.print("Name: ");
    }

    public static void showIsEmpty() {
        System.out.println("This field cannot be empty");
    }

    public static void askPlace() {
        System.out.print("Place: ");
    }




}

