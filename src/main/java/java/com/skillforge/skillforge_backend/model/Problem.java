package com.skillforge.skillforge_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
@NotBlank(message = "Title cannot be empty")
private String title;

@NotBlank(message = "Difficulty cannot be empty")
@Pattern(
    regexp = "(?i)^(Easy|Medium|Hard)$",
    message = "Difficulty must be Easy, Medium, or Hard"
)
private String difficulty;

@NotBlank(message = "Topic cannot be empty")
private String topic;


    public Problem() {
    }

    public Problem(String title, String difficulty) {
        this.title = title;
        this.difficulty = difficulty;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getTopic() {
    return topic;
}

public void setTopic(String topic) {
    this.topic = topic;
}
}