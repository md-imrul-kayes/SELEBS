# SELEBS

A Java Swing desktop application for managing employees, items, and supplies,
with a login screen and plain-text file storage. Built as a university
object-oriented programming project.

## Features

- **Login** — credentials are checked against a local data file
  (`File/data/users.txt`)
- **Employee management** — add and view employees (ID, name, department,
  NID, blood group, salary)
- **Item management** — add and view items (code, name, quantity, price),
  saved to and loaded from `File/data/items.txt`
- **Supply management** — add and view supplies
- **File-based storage** — no database needed; records are kept in
  semicolon-separated text files under `File/data/`

## Tech Stack

- Java (Swing / AWT for the GUI)
- Plain-text file I/O (`java.io`, `Scanner`, `FileWriter`)
- Object-oriented design: `Entity`, `EntityList`, `GUI`, and `File` packages

## Project Structure

```
GUIMain.java                  Entry point (opens the login page)
Entity/                       Employee, Item, Supply
EntityList/                   In-memory lists for the entities
GUI/                          LoginPage, EmployeeManagementPage, FMP, HMP
File/                         FileIO (login check, item save/load)
File/data/                    Local data files (git-ignored, see below)
lio/                          Earlier/alternate supply-management module
```

## How to Run

1. Install a JDK (8 or later).
2. Create your local login file:
   - Copy `File/data/users.txt.example` to `File/data/users.txt`
   - Edit it to your own `username;password` (one user per line)
   - Also create empty `File/data/items.txt` and
     `File/data/employees.txt` if they do not exist.
3. Compile and run from the project root:

   ```bash
   javac GUIMain.java Entity/*.java EntityList/*.java GUI/*.java File/FileIO.java
   java GUIMain
   ```

   Or open the folder in VS Code / IntelliJ and run `GUIMain`.

> **Note:** The original background images (`image1.jpg`, `pizza.jpeg`) are
> not included in this repository. The app still runs without them; the
> image areas simply appear blank. Drop your own images with those names
> into the project root to restore them.

## Data & Privacy

Real data files (`users.txt`, `employees.txt`, `items.txt`) are **not**
included in this repository and are listed in `.gitignore`. Never commit
them — `users.txt` contains login credentials.

## Author

Md. Imrul Kayes — CSE undergraduate.
