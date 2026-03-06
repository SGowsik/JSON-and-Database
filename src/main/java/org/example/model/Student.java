package org.example.model;

public class Student {

    private int id;
    private String name;
    private String course;

    public Student( int id, String name,String course) {
        this.name = name;
        this.id = id;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getCourse() {
        return course;
    }
}
