package com.example.projecttracker.service;

import com.example.projecttracker.entity.Project;
import com.example.projecttracker.exception.ProjectNotFoundException;
import com.example.projecttracker.repository.ProjectRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {


    private  final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public Project createProject (Project project){

        if(project.getEndDate().isBefore(project.getStartDate())) {
            throw new IllegalArgumentException("Project end date cannot be before start date");
        }
            return repository.save(project);
    }

    public Page<Project> getAllProjects(int page, int size, String sortBy, Sort.Direction direction){
        Pageable pageable = PageRequest.of(page, size,Sort.by(direction, sortBy));
        return repository.findAll(pageable);
    }

    public Project getProjectById (Long id){
        return repository.findById(id)
                .orElseThrow(()-> new ProjectNotFoundException("Project Not Found"));
    }

    public Project updateProject (Long id, Project updatedProject){
        if(updatedProject.getEndDate().isBefore(updatedProject.getStartDate())){
            throw new IllegalArgumentException("Project end date cannot be before start date");
        }
        Project existingProject = repository.findById(id)
                .orElseThrow(()-> new ProjectNotFoundException("Project Not Found"));
        existingProject.setName(updatedProject.getName());
        existingProject.setDescription(updatedProject.getDescription());
        existingProject.setStartDate(updatedProject.getStartDate());
        existingProject.setEndDate(updatedProject.getEndDate());
        existingProject.setStatus(updatedProject.getStatus());
        return repository.save(existingProject);
    }


    public void deleteProject(Long id){
        Project existingProject = repository.findById(id)
                .orElseThrow(()-> new ProjectNotFoundException("Project Not Found"));
        repository.delete(existingProject);
    }

    public Page<Project> getProjectsByStatus(String status, int page, int size, String sortBy, Sort.Direction direction){
        return repository.findByStatus(status,PageRequest.of(page,size,Sort.by(direction, sortBy)));
    }

    public Page<Project> searchProjectsByName(String name, int page, int size, String sortBy, Sort.Direction direction){
        return repository.findByNameContainingIgnoreCase(name,PageRequest.of(page,size,Sort.by(direction,sortBy)));
    }

    public  Page<Project> searchProjectsByNameAndStatus(String name, String status, int page, int size, String sortBy, Sort.Direction direction){
        return repository.findByNameContainingIgnoreCaseAndStatus(name,status,PageRequest.of(page,size,Sort.by(direction,sortBy)));
    }
}

