package com.example.javasemi.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "calendar")
public class Calendar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "sdate", nullable = false)
    private LocalDate sdate;

    @Column(name = "servid", nullable = false)
    private Integer servid;

    // Default constructor
    public Calendar() {
    }

    // Constructor with all fields
    public Calendar(LocalDate sdate, Integer servid) {
        this.sdate = sdate;
        this.servid = servid;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getSdate() {
        return sdate;
    }

    public void setSdate(LocalDate sdate) {
        this.sdate = sdate;
    }

    public Integer getServid() {
        return servid;
    }

    public void setServid(Integer servid) {
        this.servid = servid;
    }

    @Override
    public String toString() {
        return "Calendar{" +
               "id=" + id +
               ", sdate=" + sdate +
               ", servid=" + servid +
               '}';
    }
}
