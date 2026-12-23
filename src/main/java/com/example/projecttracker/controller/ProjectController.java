package com.example.projecttracker.controller;

import com.example.projecttracker.entity.Project;
import com.example.projecttracker.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@Tag(name = "Project Management", description = "REST APIs for managing projects")
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create a new project",description = "Creates a project and saves it to the PostgreSQL database")
    public Project createProject(@RequestBody @Valid Project project){
        return service.createProject(project);
    }


    @GetMapping
    @Operation(summary = "Get all projects",description = "Retrieves projects with pagination and sorting support")
    public Page<Project> getAllProjects(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "name") String sortBy,@RequestParam(defaultValue = "ASC") Sort.Direction direction){
        return service.getAllProjects(page, size,sortBy,direction);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get project by ID",description = "Retrieves a project using its unique ID")
    public Project getProjectById(@PathVariable Long id){
        return service.getProjectById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update project",description = "Updates an existing project's details")
    public Project updateProject(@PathVariable Long id, @Valid @RequestBody Project project){
        return service.updateProject(id, project);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete project",description = "Deletes a project using its ID")
    public void deleteProject(@PathVariable Long id){
        service.deleteProject(id);
    }

    @GetMapping("/filter")
    @Operation(summary = "Filter projects by status",description = "Retrieves projects matching a specified status with pagination and sorting")
    public Page<Project> getProjectsByStatus (@RequestParam String status, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "ASC")Sort.Direction direction){
        return service.getProjectsByStatus(status,page,size,sortBy,direction);
    }

    @GetMapping("/search")
    @Operation(summary = "Search projects by name",description = "Searches project names using partial, case-insensitive matching")
    public Page<Project> searchProjectsByName(@RequestParam String name, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "ASC")Sort.Direction direction){
        return service.searchProjectsByName(name, page, size, sortBy, direction);
    }

    @GetMapping("/search/by-name-and-status")
    @Operation(summary = "Search by name and status",description = "Searches projects using both name and status criteria")
    public Page<Project> searchProjectsByNameAndStatus(@RequestParam String name, @RequestParam String status, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "ASC")Sort.Direction direction){
        return service.searchProjectsByNameAndStatus(name, status, page, size, sortBy, direction);
    }

}
