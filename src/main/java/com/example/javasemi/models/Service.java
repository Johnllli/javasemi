package com.example.javasemi.models;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "wtype", nullable = false, length = 10)
    private String wtype;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // Default constructor
    public Service() {
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getWtype() {
        return wtype;
    }

    public void setWtype(String wtype) {
        this.wtype = wtype;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Service{" +
               "id=" + id +
               ", wtype='" + wtype + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}
