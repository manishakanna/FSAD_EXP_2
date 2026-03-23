package com.klef.fsad;

import javax.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    private int id;

    private String name;
    private String branch;

    public Student() {}

    public Student(int id, String name, String branch) {
        this.id = id;
        this.name = name;
        this.branch = branch;
    }

    // Getters & Setters
}