package com.example.projecttracker.repository;

import com.example.projecttracker.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    public Page<Project> findByStatus (String status, Pageable pageable);
    public Page<Project> findByNameContainingIgnoreCase(String name, Pageable pageable);
    public Page<Project> findByNameContainingIgnoreCaseAndStatus(String name, String status, Pageable pageable);


}
