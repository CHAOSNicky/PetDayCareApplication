package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DayCare{
    private Map<Long, Dog> dogs;
    private List<Staff> staff;
    private Map<Long, Dog> checkedInDogs;

    public DayCare(List<Dog> dogs, List<Staff> staff) {
        this.dogs = new HashMap<>();
        this.staff = new ArrayList<>();
        this.checkedInDogs = new HashMap<>();
        for(Dog d : dogs){

            this.dogs.put(d.getDogId(), d);
        }
        this.staff = staff;
    }

    public Dog findRegisteredDog(long dogId){
        return this.dogs.get(dogId);
    }

    public Dog findCheckedInDog(long dogId){ return this.getCheckedInDogs().get(dogId); }

    public void addToCheckin(Dog dog){
        this.checkedInDogs.put(dog.getDogId(), dog);
    }

    public Dog processCheckOut(long dogId){
        return this.getCheckedInDogs().remove(dogId);
    }

    public boolean isDogCheckedIn(long dogId){
        return this.checkedInDogs.containsKey(dogId);
    }

    public void setDog(List<Dog> dogs) {
        for(Dog d : dogs){
            this.dogs.put(d.getDogId(), d);
        }
    }

    public Map<Long, Dog> getCheckedInDogs() {
        return this.checkedInDogs;
    }

    public Staff findStaff(long staffId) {
        return staff.stream()
                .filter(s -> s.getStaffId() == staffId)
                .findFirst().orElse(null);
    }

    public void setStaff(Staff staff) {
        this.staff.add(staff);
    }
}