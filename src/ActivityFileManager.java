import activity.Activity;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonParseException;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;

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
    public List<Activity> loadActivities() {

        File file = new File("activities.json");

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(file)) {

            Type type = new TypeToken<List<CustomActivity>>() {}.getType();

            List<CustomActivity> activities = gson.fromJson(reader, type);

            return activities == null
                    ? new ArrayList<>()
                    : new ArrayList<>(activities);

        } catch (IOException | JsonParseException e) {
            throw new IllegalStateException("Error loading activities", e);
        }
    }
}



