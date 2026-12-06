import activity.FreeStatus;

public class InputHelper {

    public static FreeStatus convertFreeStatus(String answer) {

        return switch (answer.trim().toUpperCase()) {
            case "Y" -> FreeStatus.YES;
            case "N" -> FreeStatus.NO;
            case "X" -> FreeStatus.UNKNOWN;
            default -> throw new IllegalArgumentException("Invalid option");
        };
    }
}

