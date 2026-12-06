
import java.util.Scanner;

import activity.FreeStatus;
import console.ConsolePrinter;
public class Meny {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ActivityService activityService = new ActivityService();
        ActivityFileManager fileManager = new ActivityFileManager();
        String option;

        do {
            ConsolePrinter.showMainMenu();

            option = scanner.nextLine().trim();

            switch (option) {

                case "1":
                    ConsolePrinter.showMenuTwo();

                    String name;
                    do {
                        ConsolePrinter.askName();
                        name = scanner.nextLine().trim();

                        if (name.isEmpty()) {
                           ConsolePrinter.showIsEmpty();
                        }

                    } while (name.isEmpty());

                    String place;
                    do {
                        System.out.print("Place: ");
                        place = scanner.nextLine().trim();

                        if (place.isEmpty()) {
                           ConsolePrinter.showIsEmpty();
                        }

                    } while (place.isEmpty());

                    String isFree;

                    do {
                        System.out.print("Is it free? (Y/N/X - I don't know): ");
                        isFree = scanner.nextLine().trim().toUpperCase();

                        if (!isFree.equals("Y") &&
                                !isFree.equals("N") &&
                                !isFree.equals("X")) {

                            System.out.println("Invalid option. Enter Y, N or X.");
                        }

                    } while (!isFree.equals("Y") &&
                            !isFree.equals("N") &&
                            !isFree.equals("X"));

                    FreeStatus freeStatus = InputHelper.convertFreeStatus(isFree);

                    int participants = 0;

                    CustomActivity activity = new CustomActivity(
                            name,
                            place,
                            freeStatus
                    );

                    activityService.addActivity(activity);
                    fileManager.saveActivity(activity); //

                    System.out.println("Activities saved: " + activityService.activities.size());

                    System.out.println("\n-- activity.Activity added! --");
                    System.out.println("Name: " + name + "---");
                    System.out.print("Place: " + place + "---");
                    System.out.print("Is free: " + isFree + "---");

                    break;

                    case "2":
                    System.out.println("\n-- Available Activities --");
                    activityService.showAllActivities();
                    break;

                case "3":
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please enter 1, 2 or 3.");
            }

        } while (!option.equals("3"));

        scanner.close();
    }
}
