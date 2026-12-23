package com.example.projecttracker.exception;

public class ProjectNotFoundException  extends  RuntimeException {
    public ProjectNotFoundException(String message) {
        super(message);
    }


}
