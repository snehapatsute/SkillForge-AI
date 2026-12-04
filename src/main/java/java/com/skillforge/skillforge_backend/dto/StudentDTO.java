package com.skillforge.skillforge_backend.dto;
import jakarta.validation.constraints.NotBlank;

public class StudentDTO {
    @NotBlank(message="Name cannot be empty")
    private String name;
    @NotBlank(message="Course cannot be empty")
    private String course;
    
    @NotBlank(message="Goal cannot be empty")
    private String goal;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }
}