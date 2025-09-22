package org.example;
import java.util.*;
import java.util.stream.Collectors;

public class functions {

    public static void printNameAndBorrowCount(Collection<Student> students) {
        System.out.println("Name -> BorrowedCount");
        students.forEach(s -> System.out.println(s.getName() + " -> " + s.getBorrowedBooks().size()));
    }

    public static Set<String> buildUniqueBookSet(Collection<Student> students, Collection<String> sampleBooks) {
        Set<String> unique = new HashSet<>(sampleBooks);
        for (Student s : students) unique.addAll(s.getBorrowedBooks());
        return unique;
    }

    public static Map<Integer, Student> buildIdMap(Collection<Student> students) {
        return students.stream().collect(Collectors.toMap(Student::getId, s -> s));
    }

    public static List<Student> studentsWithNameStartingWithR(Collection<Student> students) {
        return students.stream()
                .filter(s -> s.getName().startsWith("R"))
                .collect(Collectors.toList());
    }

    public static List<Student> searchByBook(Collection<Student> students, String bookName) {
        return students.stream()
                .filter(s -> s.getBorrowedBooks().contains(bookName))
                .collect(Collectors.toList());
    }

    public static Optional<Student> studentWithMaxBooks(Collection<Student> students) {
        return students.stream()
                .max(Comparator.comparingInt(s -> s.getBorrowedBooks().size()));
    }

    public static void removeStudentsWithNoBooks(List<Student> list) {
        long before = list.size();
        list.removeIf(s -> s.getBorrowedBooks().isEmpty());
        System.out.println("Removed " + (before - list.size()) + " students with no books");
    }

    public static Set<String> sortedStudentNames(Collection<Student> students) {
        TreeSet<String> ts = new TreeSet<>();
        for (Student s : students) ts.add(s.getName());
        return ts;
    }

    public static List<Student> mergeStudentLists(List<Student> a, List<Student> b) {
        Map<Integer, Student> map = new LinkedHashMap<>();
        for (Student s : a) map.putIfAbsent(s.getId(), s);
        for (Student s : b) map.putIfAbsent(s.getId(), s);
        return new ArrayList<>(map.values());
    }

    public static boolean updateStudentBorrowing(Map<Integer, Student> idMap, int id, String book, String operation) {
        Student s = idMap.get(id);
        if (s == null) {
            System.err.println("No student with id " + id);
            return false;
        }
        switch (operation.toLowerCase()) {
            case "add":
                boolean added = s.addBook(book);
                if (added) System.out.println("Added '" + book + "' to " + s.getName());
                else System.out.println(s.getName() + " already had '" + book + "'");
                return added;
            case "remove":
                boolean removed = s.removeBook(book);
                if (removed) System.out.println("Removed '" + book + "' from " + s.getName());
                else System.out.println(s.getName() + " did not have '" + book + "'");
                return removed;
            default:
                System.err.println("Unknown operation: " + operation);
                return false;
        }
    }

    public static List<Student> sampleStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Neha", Arrays.asList("Maths", "Science")));
        students.add(new Student(102, "Anil", Arrays.asList("English")));
        students.add(new Student(103, "Rahul", Collections.emptyList()));
        students.add(new Student(104, "Ria", Arrays.asList("Maths")));
        students.add(new Student(105, "Sara", Arrays.asList("History", "Science")));
        return students;
    }
}
