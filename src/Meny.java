import java.util.Scanner;

import activity.Activity;
import activity.FreeStatus;
import console.ConsolePrinter;

public class Meny {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ActivityService activityService = new ActivityService();
        ActivityFileManager fileManager = new ActivityFileManager();

        for (Activity activity : fileManager.loadActivities()) {
            activityService.addActivity(activity);
        }
        String option;

        do {
            ConsolePrinter.showMainMenu();
            option = scanner.nextLine().trim();

            switch (option) {

                case "1" -> {
                    ConsolePrinter.showMenuTwo();

                    String name = InputHelper.readRequired(scanner, "Name: ");
                    String place = InputHelper.readRequired(scanner, "Place: ");
                    String isFree = InputHelper.readFreeOption(scanner);

                    FreeStatus freeStatus = InputHelper.convertFreeStatus(isFree);

                    CustomActivity activity = new CustomActivity(
                            name, place, freeStatus);

                    activityService.addActivity(activity);
                    fileManager.saveActivities(activityService.getActivities());

                    System.out.println("Activities saved: "
                            + activityService.getActivities().size());

                    ConsolePrinter.showActivityAdded(name, place, isFree);
                }

                case "2" -> {
                    System.out.println("\n-- Available Activities --");
                    activityService.showAllActivities();
                }

                case "3" -> System.out.println("Goodbye!");

                default -> System.out.println("Invalid option. Please enter 1, 2 or 3.");
            }

        } while (!option.equals("3"));

        scanner.close();
    }
}