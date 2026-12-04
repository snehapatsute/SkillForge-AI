package com.skillforge.skillforge_backend.repository;

import java.util.List;

import com.skillforge.skillforge_backend.model.Problem;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProblemRepository
        extends JpaRepository<Problem, Long> {

List<Problem> findByTitleContainingIgnoreCase(String title);

List<Problem> findByDifficultyIgnoreCase(String difficulty);

List<Problem> findByTopicIgnoreCase(String topic);

List<Problem> findByTitleStartingWithIgnoreCase(String title);

@Query("SELECT p FROM Problem p WHERE LOWER(p.difficulty) = LOWER(:difficulty)")
List<Problem> findProblemsByDifficultyUsingQuery(
        @Param("difficulty") String difficulty);
}