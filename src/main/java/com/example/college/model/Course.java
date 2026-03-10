package com.example.college.model;

import jakarta.persistence.*;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int totalSeats;
    private int availableSeats;
    private int cutoff;
    private int fees;

    public Course() {}

    public Course(String name, int totalSeats, int availableSeats, int cutoff, int fees) {
        this.name = name;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.cutoff = cutoff;
        this.fees = fees;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public int getCutoff() {
        return cutoff;
    }

    public int getFees() {
        return fees;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void setCutoff(int cutoff) {
        this.cutoff = cutoff;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }
}