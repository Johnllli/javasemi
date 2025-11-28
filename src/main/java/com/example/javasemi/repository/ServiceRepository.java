package com.example.javasemi.repository;

import com.example.javasemi.models.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Changed from a class to an interface extending JpaRepository
@Repository
public interface ServiceRepository extends JpaRepository<Service, Integer> {
    // JpaRepository provides methods like findAll(), findById(), save(), deleteById()
    // No need to implement these methods; Spring Data JPA does it automatically.
}
