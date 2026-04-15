package model;

import java.time.LocalDateTime;

public class Activity {
    private final ActivityType activityType;
    private final LocalDateTime startTimeStamp;
    private LocalDateTime endTimeStamp;
    private String notes;
    private Staff staff;

    public Activity(ActivityType activityType, LocalDateTime startTimeStamp, String notes, Staff staff) {
        this.activityType = activityType;
        this.startTimeStamp = startTimeStamp;
        this.notes = notes;
        this.staff = staff;
    }

    public LocalDateTime getEndTimeStamp() {
        return endTimeStamp;
    }

    public void setEndTimeStamp(LocalDateTime endTimeStamp) {
        this.endTimeStamp = endTimeStamp;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public LocalDateTime getStartTimeStamp() {
        return startTimeStamp;
    }

    public Staff getStaff() { return staff; }

    public void setStaff(Staff staff) { this.staff = staff; }

    @Override
    public String toString() {
        return String.format("[%s] %s (model.Staff: %s)", activityType, notes, staff.getName());
    }
}
