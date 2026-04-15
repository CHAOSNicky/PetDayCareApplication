package service;

import exception.DogAlreadyCheckedInException;
import exception.DogNotCheckedInException;
import exception.DogNotFoundException;
import model.*;


import java.time.LocalDateTime;

public class DayCareService {
    private final DayCare dayCare;

    public DayCareService(DayCare dayCare) {
        this.dayCare = dayCare;
    }

    public String checkIn(long dogId) {
        if (dayCare.isDogCheckedIn(dogId)) {
            throw new DogAlreadyCheckedInException("model.Dog already checked in");
        }

        Dog dog = dayCare.findRegisteredDog(dogId);
        if (dog == null) {
            throw new DogNotFoundException("model.Dog Not Registered in the system");
        }
        dayCare.addToCheckin(dog);
        return "model.Dog CheckedIn Successfully";
    }

    public String checkOut(long dogId) {
        if (dayCare.findRegisteredDog(dogId) == null) {
            throw new DogNotFoundException("model.Dog Not Registered in the system");
        }
        Dog dog = dayCare.processCheckOut(dogId);
        if (dog == null) {
            throw new DogNotCheckedInException("model.Dog was not checked in");
        }
        StringBuilder sb = new StringBuilder("\n--- " + dog.getName() + "'S DAILY REPORT ---\n");
        for(Activity a : dog.getActivity()){
            sb.append(a.toString()).append("\n");
        }
        dog.getActivity().clear();
        return sb.append("---------------------------------").toString();
    }

    public String logActivity(long dogId, ActivityType type, long staffId, String notes) {
        Dog dog = dayCare.getCheckedInDogs().get(dogId);
        Staff staff = dayCare.findStaff(staffId);
        if (dog == null) throw new DogNotCheckedInException("model.Dog was not checked in");
        if (staff == null) throw new RuntimeException("model.Staff ID invalid!");
        dog.addActivity(new Activity(type, LocalDateTime.now(), notes, staff));
        return "Logged " + type + " for " + dog.getName();
    }

    public void generateReport(Dog dog) {

    }
}