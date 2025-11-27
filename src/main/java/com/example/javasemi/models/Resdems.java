package com.example.javasemi.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "resdems")
public class Resdems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate demand;

    private Integer servid; // Assuming this links to a Service entity, but for now, just an Integer

    private Integer quantity;

    public Resdems() {}

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDemand() {
        return demand;
    }

    public void setDemand(LocalDate demand) {
        this.demand = demand;
    }

    public Integer getServid() {
        return servid;
    }

    public void setServid(Integer servid) {
        this.servid = servid;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}