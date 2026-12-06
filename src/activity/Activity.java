package activity;

public abstract class Activity {

    private String name;
    private String place;
    private FreeStatus isFree;

    public Activity(String name, String place, FreeStatus isFree
                    ) {
        this.name = name;
        this.place = place;
        this.isFree = isFree;

    }

    public String getName() {
        return name;
    }

    public String getPlace() {
        return place;
    }

    public FreeStatus getIsFree() {
        return isFree;
    }

}
