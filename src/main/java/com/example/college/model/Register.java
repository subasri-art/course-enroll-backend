package com.example.college.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "register")
public class Register {

    @Id
    private String email;

    private String name;
    private String phone;
    private String schoolName;
    private String roll12;
    private double marks10;
    private double marks12;
    private String group12;
    private double cutoff;
    private String course;
    private String status;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

    public String getRoll12() { return roll12; }
    public void setRoll12(String roll12) { this.roll12 = roll12; }

    public double getMarks10() { return marks10; }
    public void setMarks10(double marks10) { this.marks10 = marks10; }

    public double getMarks12() { return marks12; }
    public void setMarks12(double marks12) { this.marks12 = marks12; }

    public String getGroup12() { return group12; }
    public void setGroup12(String group12) { this.group12 = group12; }

    public double getCutoff() { return cutoff; }
    public void setCutoff(double cutoff) { this.cutoff = cutoff; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}