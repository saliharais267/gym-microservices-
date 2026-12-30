package com.gym.coach_service;

public class Coach {
    private Long id;
    private String coachName;
    private String specialty;
    private String schedule;
    private boolean available;

    public Coach() {}

    public Coach(Long id, String coachName, String specialty, String schedule, boolean available) {
        this.id = id;
        this.coachName = coachName;
        this.specialty = specialty;
        this.schedule = schedule;
        this.available = available;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCoachName() { return coachName; }
    public void setCoachName(String coachName) { this.coachName = coachName; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}