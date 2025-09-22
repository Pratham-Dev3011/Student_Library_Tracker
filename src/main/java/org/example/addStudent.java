package org.example;

import java.util.ArrayList;
import java.util.*;
import java.util.Collections;

public class addStudent {
    Scanner sc=new Scanner(System.in);
    public static List<Student> students = new ArrayList<>();
    public static List<Student> sampleStudents() {
        students.add(new Student(101, "Neha", Arrays.asList("Maths", "Science")));
        students.add(new Student(102, "Anil", Arrays.asList("English")));
        students.add(new Student(103, "Rahul", Collections.emptyList()));
        students.add(new Student(104, "Ria", Arrays.asList("Maths")));
        students.add(new Student(105, "Sara", Arrays.asList("History", "Science")));
        return students;
    }
    public addStudent(){
        System.out.println("enter id");
        int id=sc.nextInt();
        System.out.println("enter name");


    }


}
