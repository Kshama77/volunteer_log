package com.volunteerlog;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class VolunteerManager {
    private final ArrayList<Volunteer> volunteers = new ArrayList<>();
    private int nextId = 1;
    private static final String FILE_NAME = "volunteers.txt";

    public void addVolunteer(String name, String activity, String date, double hours) {
        Volunteer volunteer = new Volunteer(nextId, name, activity, date, hours);
        volunteers.add(volunteer);
        nextId++;
        saveVolunteers();
    }

    public void displayVolunteers() {
        if (volunteers.isEmpty()) {
            System.out.println("No volunteer activities have been added yet.");
            return;
        }

        System.out.println("\n--------- VOLUNTEER ACTIVITIES ---------");
        for (Volunteer volunteer : volunteers) {
            System.out.println(volunteer);
        }
    }

    public ArrayList<Volunteer> searchByName(String name) {
        ArrayList<Volunteer> results = new ArrayList<>();
        for (Volunteer volunteer : volunteers) {
            if (volunteer.getVolunteerName().equalsIgnoreCase(name)) {
                results.add(volunteer);
            }
        }
        return results;
    }

    public double getTotalHours() {
        double total = 0;
        for (Volunteer volunteer : volunteers) {
            total += volunteer.getHours();
        }
        return total;
    }

    public double getTotalHoursFor(String name) {
        double total = 0;
        for (Volunteer volunteer : volunteers) {
            if (volunteer.getVolunteerName().equalsIgnoreCase(name)) {
                total += volunteer.getHours();
            }
        }
        return total;
    }

    public boolean deleteVolunteer(int id) {
        for (int i = 0; i < volunteers.size(); i++) {
            if (volunteers.get(i).getId() == id) {
                volunteers.remove(i);
                saveVolunteers();
                return true;
            }
        }
        return false;
    }

    public void saveVolunteers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Volunteer volunteer : volunteers) {
                writer.println(volunteer.toFileLine());
            }
        } catch (IOException e) {
            System.out.println("Could not save volunteer records: " + e.getMessage());
        }
    }

    public void loadVolunteers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\\\|", -1);
                if (parts.length == 5) {
                    try {
                        int id = Integer.parseInt(parts[0]);
                        double hours = Double.parseDouble(parts[4]);
                        volunteers.add(new Volunteer(id, parts[1], parts[2], parts[3], hours));
                        if (id >= nextId) {
                            nextId = id + 1;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping an invalid saved record.");
                    }
                }
            }
        } catch (IOException e) {
            // The file is created automatically when the first record is saved.
        }
    }
}
