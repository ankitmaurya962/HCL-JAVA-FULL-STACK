package org.example;

public class Student {
    private int student_id;
    private int age;
    private String name;

    public Student(int student_id, String name, int age) {
        this.student_id = student_id;
        this.age = age;
        this.name = name;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getStudent_id() {
        return student_id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }
}
