# School Library Tracker

A Java console application that manages students and their borrowed books using **Java Collections** and **Java IO**. This project is structured into multiple classes for clarity and modularity.

## Features

* **Student Management**: Store students with IDs, names, and borrowed books.
* **Collections**: Use `ArrayList`, `HashSet`, `HashMap`, and `TreeSet` for data operations.
* **File Handling**: Save and read student records from `library.txt`.
* **Queries**:

    * Print students and borrowed book counts.
    * Search students by borrowed book title.
    * Find the student with the most books.
    * Remove students with no borrowed books.
    * Sort student names alphabetically.
    * Merge two student lists without duplicates.
* **Robustness**:

    * Prevent duplicate book entries per student.
    * Utility to update a student’s borrowing record by ID.

## Project Structure

```
SchoolLibraryTracker/
├── Student.java
├── LibraryIO.java
├── LibraryService.java
├── LibraryTracker.java   # Main class
└── README.md
```

## Prerequisites

* Java Development Kit (JDK) 8 or higher
* Terminal/command prompt for compilation and execution

## How to Compile and Run

1. Clone or download the project files into a folder, e.g., `SchoolLibraryTracker`.
2. Open a terminal/command prompt and navigate to the folder.
3. Compile all `.java` files:

   ```bash
   javac *.java
   ```
4. Run the main program:

   ```bash
   java LibraryTracker
   ```
5. The program will create and update a `library.txt` file in the same directory.

## Example Run

```
--- Basic: print name & borrowed count ---
Neha -> 2
Anil -> 1
Rahul -> 0
Ria -> 1
Sara -> 2
...
```

## Notes

* The file `library.txt` is used for persistence. If it doesn’t exist, it will be created.
* Invalid lines in the file are skipped with an error message.
* Demonstration transactions (e.g., adding "Physics" to student ID 102) are included.

## Author

* Developed as part of a Java Collections & IO assignment.
