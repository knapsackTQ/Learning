package com.college.model;

public class Student {
    private int id;
    private String fullName;
    private String email;
    private int age;
    private String course;

    public Student() {}

    public Student(int id, String fullName, String email, int age, String course) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}