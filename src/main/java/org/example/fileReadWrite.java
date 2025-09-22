package org.example;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class fileReadWrite {
    public static void writeStudentsToFile(Collection<Student> students, Path path) {
        try (BufferedWriter bw = Files.newBufferedWriter(path)) {
            for (Student s : students) {
                bw.write(s.toString());
                bw.newLine();
            }
            System.out.println("Saved " + students.size() + " students to " + path);
        } catch (IOException e) {
            System.err.println("Error writing to file " + path + ": " + e.getMessage());
        }
    }

    public static List<Student> readStudentsFromFile(Path path) {
        List<Student> list = new ArrayList<>();
        if (!Files.exists(path)) {
            System.err.println("File not found: " + path + " — returning empty list");
            return list;
        }
        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                try {
                    Student s = Student.fromLine(line);
                    list.add(s);
                } catch (Exception parseEx) {
                    System.err.println("Skipping invalid line: '" + line + "' (" + parseEx.getMessage() + ")");
                }
            }
            System.out.println("Read " + list.size() + " students from " + path);
        } catch (IOException e) {
            System.err.println("Error reading file " + path + ": " + e.getMessage());
        }
        return list;
    }
}
