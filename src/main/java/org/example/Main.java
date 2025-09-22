package org.example;

import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

import static org.example.addStudent.sampleStudents;
import static org.example.fileReadWrite.*;
import static org.example.functions.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Path file = Paths.get("library.txt");

        List<Student> students = sampleStudents();
        System.out.println("print name & borrowed count");
        functions.printNameAndBorrowCount(students);

        System.out.println("\nSet & Map operations");
        List<String> sampleBookList = Arrays.asList("Maths", "Science", "English", "History");
        Set<String> uniqueBooks = buildUniqueBookSet(students, sampleBookList);
        System.out.println("Unique books in system: " + uniqueBooks);
        Map<Integer, Student> idMap = buildIdMap(students);
        System.out.println("Students with names starting with 'R':");
        studentsWithNameStartingWithR(students).forEach(s -> System.out.println(s.getName()));

        System.out.println("\nIO: write to file");
        writeStudentsToFile(students, file);

        System.out.println("\nIO: read from file and reconstruct");
        List<Student> readBack = fileReadWrite.readStudentsFromFile(file);
        printNameAndBorrowCount(readBack);

        System.out.println("\n");
        String search = "Science";
        System.out.println("Searching for book: " + search);
        List<Student> found = searchByBook(readBack, search);
        System.out.println("Students who borrowed '" + search + "': " + found.stream().map(Student::getName).collect(Collectors.joining(", ")));

        Optional<Student> maxOpt = studentWithMaxBooks(readBack);
        maxOpt.ifPresent(s -> System.out.println("Student with max books: " + s.getName() + " (" + s.getBorrowedBooks().size() + ")"));

        System.out.println("\nAdvanced: remove students with no books and resave");
        List<Student> mutable = new ArrayList<>(readBack);
        removeStudentsWithNoBooks(mutable);
        writeStudentsToFile(mutable, file);

        System.out.println("\nSorted student names");
        Set<String> sortedNames = sortedStudentNames(mutable);
        sortedNames.forEach(System.out::println);

        System.out.println("\nMerge lists without duplicates");
        List<Student> other = Arrays.asList(new Student(106, "Asha", Arrays.asList("Geography")), new Student(102, "Anil", Arrays.asList("English")));
        List<Student> merged = mergeStudentLists(mutable, other);
        System.out.println("Merged list ids: " + merged.stream().map(s -> Integer.toString(s.getId())).collect(Collectors.joining(",")));

        System.out.println("\nSample Transaction");
        updateStudentBorrowing(idMap, 101, "Maths", "add");
        System.out.println("Sample transaction: Add 'Physics' to id 102");
        boolean tx = updateStudentBorrowing(idMap, 102, "Physics", "add");
        if (tx) {
            for (Student s : mutable) if (s.getId() == 102) s.addBook("Physics");
            writeStudentsToFile(mutable, file);
        }
        System.out.println("Welcome to student Library Tracker");
        while(true){
        System.out.println("Enter your choice\n1.Print All Student with their borrowedBookCount\n2.Print all students whose name stars with R.\n3.Sample search\n4.Add Student");
        int choice =sc.nextInt();
        if (choice>4||choice<0){
            break;
        }
        switch(choice) {
            case 1:
                List<Student> students1 = sampleStudents();
                System.out.println("print name & borrowed count");
                functions.printNameAndBorrowCount(students);
                break;
            case 2:
                System.out.println("Students with names starting with 'R':");
                studentsWithNameStartingWithR(students).forEach(s -> System.out.println(s.getName()));
                break;

            case 3:
                String search1 = "Science";
                System.out.println("Searching for book: " + search);
                List<Student> found1 = searchByBook(readBack, search);
                System.out.println("Students who borrowed '" + search + "': " + found.stream().map(Student::getName).collect(Collectors.joining(", ")));
                break;

        }



        }


    }
}
