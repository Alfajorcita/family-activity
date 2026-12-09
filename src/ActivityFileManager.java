import activity.Activity;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ActivityFileManager {

    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public void saveActivities(List<Activity> activities) {

        try (FileWriter writer = new FileWriter("activities.json")) {

            gson.toJson(activities, writer);

            System.out.println("Activities saved to file!");

        } catch (IOException e) {
            System.out.println("Error saving activities: " + e.getMessage());
        }
    }
}



