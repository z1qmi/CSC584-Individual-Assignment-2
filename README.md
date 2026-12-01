# CSC584 Individual Assignment 2

Hi, I'm Raziq Rahimi bin Sofian (2026129983) from CS2404C!

This Profile Management System builds on the Assignment 1 profile form. It stores student profiles in Java DB (Apache Derby) and displays the saved records with JSP and JSTL.

## Features

- Save name, student ID, programme, email, hobbies, and a short self-introduction.
- Confirm a successful save and list the profiles stored in Derby.
- Search by a full student ID or part of a name, regardless of case (Option A).
- Prevent duplicate student IDs and enforce the database's field lengths.

## Setup and run

1. Install JDK 8 and register GlassFish 4.1.1 in NetBeans 8.2. Use the Java DB (Derby) bundled with GlassFish.
2. Start the Java DB network server on port `1527`, using **Services → Databases → Java DB → Start Server** in NetBeans or `asadmin start-database` from the GlassFish `bin` folder.
3. Ensure GlassFish has the Derby JDBC driver. If `derbyclient.jar` is missing from the `lib` folder of the domain registered in NetBeans, copy it there from the GlassFish installation's `javadb/lib` folder and restart GlassFish.
4. From the project folder, run [database.sql](database.sql) once with Derby's `ij` tool. It creates `StudentProfilesDB` and its `Profile` table. For example, in PowerShell with JDK 8 on your `PATH`, run the command below and adjust the GlassFish installation path if needed.

   ```powershell
   java -jar "C:/Program Files/glassfish-4.1.1/javadb/lib/derbyrun.jar" ij database.sql
   ```

5. Select **File → Open Project** in NetBeans and open this folder. If prompted, select your GlassFish server. Right-click the project and choose **Clean and Build**, then run `index.html` from **Web Pages**.
6. Open [the profile form](http://localhost:8080/CSC584IndividualAssignment2/index.html). Enter a sample profile, choose **Save Profile**, and then open **View Saved Profiles** to find it by student ID or name.

## How it works

`ProfileServlet` reads the form and populates `ProfileBean`. `ProfileDAO` uses JDBC prepared statements to insert and retrieve records from the `Profile` table. `profile.jsp` displays the saved profile, and `viewProfiles.jsp` lists the records and search results. Both JSPs use JSTL `c:out` when displaying submitted values.

## Screenshots

### Save confirmation

![Save confirmation using a demo profile](screenshots/assignment2-confirmation.jpg)

### Saved profiles and search

![Saved profiles page with the search form and a demo profile](screenshots/assignment2-profiles.jpg)
