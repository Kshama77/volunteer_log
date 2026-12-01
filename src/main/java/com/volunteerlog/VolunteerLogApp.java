package com.volunteerlog;

import java.util.ArrayList;
import java.util.Scanner;

public class VolunteerLogApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final VolunteerManager manager = new VolunteerManager();

    public static void main(String[] args) {
        manager.loadVolunteers();

        boolean running = true;
        System.out.println("================================");
        System.out.println("       VOLUNTEER LOG APP");
        System.out.println("================================");

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addVolunteer();
                    break;
                case 2:
                    manager.displayVolunteers();
                    break;
                case 3:
                    searchVolunteer();
                    break;
                case 4:
                    showTotalHours();
                    break;
                case 5:
                    deleteVolunteer();
                    break;
                case 6:
                    manager.saveVolunteers();
                    running = false;
                    System.out.println("Your volunteer records have been saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n------------- MENU -------------");
        System.out.println("1. Add volunteer activity");
        System.out.println("2. View all activities");
        System.out.println("3. Search by volunteer name");
        System.out.println("4. Show total volunteer hours");
        System.out.println("5. Delete an activity");
        System.out.println("6. Save and exit");
        System.out.println("--------------------------------");
    }

    private static void addVolunteer() {
        System.out.print("Volunteer name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Activity: ");
        String activity = scanner.nextLine().trim();

        System.out.print("Date (example: 2026-12-01): ");
        String date = scanner.nextLine().trim();

        double hours = readDouble("Hours volunteered: ");

        if (name.isEmpty() || activity.isEmpty() || date.isEmpty() || hours <= 0) {
            System.out.println("Please enter all details and a number of hours greater than 0.");
            return;
        }

        manager.addVolunteer(name, activity, date, hours);
        System.out.println("Volunteer activity added successfully!");
    }

    private static void searchVolunteer() {
        System.out.print("Enter volunteer name to search: ");
        String name = scanner.nextLine().trim();
        ArrayList<Volunteer> results = manager.searchByName(name);

        if (results.isEmpty()) {
            System.out.println("No activities found for " + name + ".");
        } else {
            System.out.println("\nSearch results:");
            for (Volunteer volunteer : results) {
                System.out.println(volunteer);
            }
        }
    }

    private static void showTotalHours() {
        System.out.print("Enter volunteer name (or press Enter for everyone): ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Total volunteer hours: " + manager.getTotalHours());
        } else {
            System.out.println("Total hours for " + name + ": " + manager.getTotalHoursFor(name));
        }
    }

    private static void deleteVolunteer() {
        int id = readInt("Enter the activity ID to delete: ");
        if (manager.deleteVolunteer(id)) {
            System.out.println("Activity deleted.");
        } else {
            System.out.println("No activity found with ID " + id + ".");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number, such as 2 or 2.5.");
            }
        }
    }
}
