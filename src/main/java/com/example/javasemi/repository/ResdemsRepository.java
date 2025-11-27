package com.example.javasemi.repository;

import com.example.javasemi.models.Resdems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResdemsRepository extends JpaRepository<Resdems, Integer> {
}