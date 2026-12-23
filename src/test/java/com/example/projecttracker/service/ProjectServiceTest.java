package com.example.projecttracker.service;

import com.example.projecttracker.entity.Project;
import com.example.projecttracker.exception.ProjectNotFoundException;
import com.example.projecttracker.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class ProjectServiceTest  {

    @Mock
    ProjectRepository repository;

    @InjectMocks
    ProjectService service;

    @Test
    void testCreateProject(){
        Project project = new Project(
                null,
                "Project Tracker",
                "Unit testing with JUnit",
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2027, 3, 21),
                "PLANNED"
        );
        when(repository.save(project)).thenReturn(project);
        Project savedProject = service.createProject(project);
        assertEquals("Project Tracker", savedProject.getName());
        verify(repository, times(1)).save(project);
    }

    @Test
    void testCreateProjectWithInvalidDates(){
        Project project = new Project(
                null,
                "Project Tracker Test",
                "Unit testing with JUnit",
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2026, 12, 10),
                "PLANNED"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createProject(project)
        );
        verify(repository, never()).save(project);

    }

    @Test
    void  testGetProjectById(){
        Project project = new Project(
                1L,
                "Project Tracker ",
                "Testing getProjectById",
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2027, 03, 21),
                "PLANNED");
        when(repository.findById(1L)).thenReturn(Optional.of(project));
        Project foundProject = service.getProjectById(1L);

        assertEquals(1L, foundProject.getId());

        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testGetProjectByIdNotFound(){

        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(
                ProjectNotFoundException.class,
                ()->service.getProjectById(99L)
        );
        verify(repository, times(1)).findById(99L);
    }

    @Test
    void testUpdateProject(){
        Project oldProject = new Project(1L,
                "Project Tracker ",
                "Testing getProjectById",
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2027, 03, 21),
                "PLANNED");
        Project updatedProject = new Project(null,
                "Updated Project",
                "Updated using JUnit and Mockito",
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2027, 04, 21),
                "IN_PROGRESS");
        when(repository.findById(1L)).thenReturn(Optional.of(oldProject));
        when(repository.save(oldProject)).thenReturn(oldProject);
        Project result = service.updateProject(1L, updatedProject);
        assertEquals(1L, result.getId());
        assertEquals("Updated Project", result.getName());
        assertEquals("Updated using JUnit and Mockito", result.getDescription());
        assertEquals("IN_PROGRESS", result.getStatus());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(oldProject);

    }
    @Test
    void testDeleteProject(){
        Project project = new Project(1L,
                "Project Tracker ",
                "Testing getProjectById",
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2027, 03, 21),
                "PLANNED");

        when(repository.findById(1L)).thenReturn(Optional.of(project));
        service.deleteProject(1L);
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).delete(project);

    }

    @Test
    void testDeleteProjectNotFound(){
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(
                ProjectNotFoundException.class,
        ()->service.deleteProject(99L)
        );
        verify(repository, never()).delete(any(Project.class));
    }
}
