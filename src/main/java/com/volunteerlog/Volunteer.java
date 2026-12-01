package com.volunteerlog;

public class Volunteer {
    private int id;
    private String volunteerName;
    private String activity;
    private String date;
    private double hours;

    public Volunteer(int id, String volunteerName, String activity, String date, double hours) {
        this.id = id;
        this.volunteerName = volunteerName;
        this.activity = activity;
        this.date = date;
        this.hours = hours;
    }

    public int getId() {
        return id;
    }

    public String getVolunteerName() {
        return volunteerName;
    }

    public String getActivity() {
        return activity;
    }

    public String getDate() {
        return date;
    }

    public double getHours() {
        return hours;
    }

    public String toFileLine() {
        return id + "|" + volunteerName + "|" + activity + "|" + date + "|" + hours;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Volunteer: " + volunteerName
                + " | Activity: " + activity
                + " | Date: " + date
                + " | Hours: " + hours;
    }
}
