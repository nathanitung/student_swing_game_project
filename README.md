# Simple Tic-Tac-Toe Game with Java Swing, Login, and Statistics

## Student Information
Name: Jonathan Itung
Student ID: 5026251110
Class: E

## Project Description
This project is a simple Tic-Tac-Toe game built using Java Swing. The application
requires the user to log in, allows the user to play Tic-Tac-Toe against the computer,
records game statistics (wins, losses, draws, score), and displays the Top 5 scorers
from the database.

## Features
- Login using database (username/password checked against MySQL)
- Play Tic-Tac-Toe using a Swing GUI (3x3 grid of buttons)
- Computer opponent makes a random valid move
- Record wins, losses, draws, and score after every game
- Display personal statistics
- Display Top 5 scorers using JTable, sorted by score then wins

## Database
Database used: MySQL

Single table: `players` (id, username, password, wins, losses, draws, score)

## How to Run
1. Install MySQL and make sure it is running.
2. Open a MySQL client and run `database/schema.sql` to create the database, table,
   and sample users.
3. Open the project in your Java IDE (IntelliJ IDEA / Eclipse / NetBeans).
4. Add the MySQL Connector/J (JDBC driver) `.jar` to the project's classpath/libraries.
5. Open `src/DatabaseManager.java` and update `URL`, `USER`, and `PASSWORD` to match
   your own MySQL configuration if different from the defaults.
6. Run `Main.java`.
7. Log in using one of the sample accounts, e.g. username `student1`, password `12345`.

## Class Explanation
- **Main** — Entry point of the application. Opens the LoginFrame.
- **DatabaseManager** — Handles the JDBC connection to MySQL.
- **Player** — Model class storing player data (id, username, wins, losses, draws, score).
- **PlayerService** — Handles login query, statistics update, and Top 5 scorer query.
- **GameLogic** — Handles move validation, win checking, draw checking, and the
  computer's random move.
- **LoginFrame** — Swing window for username/password input and login handling.
- **MainMenuFrame** — Swing window with navigation buttons (Start Game, My Statistics,
  Top 5 Scorers, Exit).
- **GameFrame** — Swing window with the 3x3 Tic-Tac-Toe board, handles player/computer
  turns and triggers the statistics update when the game ends.
- **StatisticsFrame** — Swing window showing the logged-in player's personal statistics.
- **TopScorersFrame** — Swing window showing the Top 5 scorers using a JTable.

## Screenshots
Drive: https://drive.google.com/drive/folders/1G6MlYbNao8bUfqrASzyqtl3H07TUm1P-?usp=drive_link

## Video Link
YouTube: https://youtu.be/RUdz9QfpytA

## GitHub Repository
Link: https://github.com/nathanitung/student_swing_game_project
