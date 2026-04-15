package model;

public class Staff{
    private final long staffId;
    private final String name;
    private int age;
    
    public Staff(long staffId, String name, int age) {
        this.staffId = staffId;
        this.name = name;
        this.age = age;
    }

    public long getStaffId() {
        return staffId;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }
}