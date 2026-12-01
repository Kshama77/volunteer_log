# VolunteerLog

A beginner-friendly Java console application to record volunteer activities and track volunteer hours.

## Features

- Add a volunteer activity with a name, activity, date, and number of hours
- View all saved activities
- Search activities by volunteer name
- Calculate total hours for one volunteer or everyone
- Delete an activity using its ID
- Save records automatically in `volunteers.txt` so they are available next time

## Technologies

- Java
- `ArrayList`
- Classes and objects
- Methods
- Loops and `switch`
- `Scanner` for user input
- Basic file handling (`FileReader`, `FileWriter`)

## Requirements

- JDK 8 or newer
- IntelliJ IDEA, Eclipse, or another Java IDE (optional)

## Run from the terminal

1. Open a terminal in the `VolunteerLog` project folder.
2. Compile the Java files:

   ```bash
   javac -d out src/main/java/com/volunteerlog/*.java
   ```

3. Run the application:

   ```bash
   java -cp out com.volunteerlog.VolunteerLogApp
   ```

The application creates `volunteers.txt` in the project folder when you add your first activity. Keep this file if you want to retain your records.

## Example

```text
================================
       VOLUNTEER LOG APP
================================

------------- MENU -------------
1. Add volunteer activity
2. View all activities
3. Search by volunteer name
4. Show total volunteer hours
5. Delete an activity
6. Save and exit
--------------------------------
```

## GitHub upload

Create a new GitHub repository named `VolunteerLog`, then upload the contents of this folder. Do not upload the `out/` folder or personal volunteer records in `volunteers.txt`.

## Project structure

```text
VolunteerLog/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── volunteerlog/
│                   ├── Volunteer.java
│                   ├── VolunteerManager.java
│                   └── VolunteerLogApp.java
├── .gitignore
└── README.md
```
