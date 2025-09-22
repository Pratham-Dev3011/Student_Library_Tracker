package org.example;
import java.util.*;
import java.util.stream.Collectors;

public class Student {
    private final int id;
    private String name;
    private final List<String> borrowedBooks;

    public Student(int id, String name, List<String> borrowedBooks) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>(borrowedBooks);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }

    public boolean addBook(String book) {
        Objects.requireNonNull(book);
        if (!borrowedBooks.contains(book)) {
            borrowedBooks.add(book);
            return true;
        }
        return false;
    }

    public boolean removeBook(String book) { return borrowedBooks.remove(book); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return id == s.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return id + "|" + name + "|" + String.join(",", borrowedBooks);
    }

    public static Student fromLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 2) throw new IllegalArgumentException("Invalid line: " + line);
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        List<String> books = new ArrayList<>();
        if (parts.length >= 3 && !parts[2].trim().isEmpty()) {
            books = Arrays.stream(parts[2].split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
        }
        return new Student(id, name, books);
    }

}