package model;

import java.util.ArrayList;
import java.util.List;

public class Dog {
    private final long dogId;
    private final String name;
    private final String breed;
    private final String color;
    private List<Activity> activity;

    public Dog(long dogId, String name, String breed, String color) {
        this.dogId = dogId;
        this.name = name;
        this.breed = breed;
        this.color = color;
        this.activity = new ArrayList<>();
    }

    public List<Activity> getActivity() {
        return activity;
    }

    public void addActivity(Activity activity) {
        this.activity.add(activity);
    }

    public long getDogId() {
        return dogId;
    }

    public String getName() {
        return name;
    }

    public String getBreed() {
        return breed;
    }

    public String getColor() {
        return color;
    }
    
    @Override
    public String toString() {
        return "model.Dog{id=" + dogId +
               ", name='" + name + '\'' +
               ", breed='" + breed + '\'' +
               ", age=" + color +
               '}';
    }

}
