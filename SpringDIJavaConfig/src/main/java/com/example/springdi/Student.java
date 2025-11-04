package com.example.springdi;

public class Student {
    private Course course;
    private String name;

    public Student(Course course) {
        this.course = course;
        this.name = "Aayush";
    }

    public void displayInfo() {
        System.out.println("Student Name: " + name);
        course.displayCourseInfo();
    }
}
