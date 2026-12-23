package com.example.projecttracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

@Entity
@Table(name = "projects")
public class Project {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


   @NotBlank(message = "Project Name Cannot be Blank")
   @Column(nullable = false,length = 120)
   private String name;


   @Column(length = 1000)
   private String description;


   @NotNull(message = "Start Date should not be null")
   private LocalDate startDate;

    @NotNull(message = "End Date should not be null")
   private LocalDate endDate;


    @Column(nullable = false)
    @Pattern(
            regexp = "^(PLANNED|IN_PROGRESS|COMPLETED|ON_HOLD)$",
            message = "Invalid project status"
    )
    @NotNull(message = "Project status is required")
   private String status = "PLANNED";

    public Project() {
    }

    public Project(Long id, String name, String description, LocalDate startDate, LocalDate endDate, String status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
