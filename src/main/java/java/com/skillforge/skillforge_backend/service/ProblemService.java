
package com.skillforge.skillforge_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.skillforge.skillforge_backend.model.Problem;
import com.skillforge.skillforge_backend.repository.ProblemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ProblemService {

    private final ProblemRepository problemRepository;

    public ProblemService(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    // Create a problem
    public Problem addProblem(Problem problem) {
        return problemRepository.save(problem);
    }

    // Read all problems
    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    // Count all problems
    public long getTotalProblems() {
        return problemRepository.count();
    }

    // Find a problem by ID
    public Problem getProblemById(Long id) {
        return problemRepository.findById(id).orElse(null);
    }

    // Update a problem
   
   public Problem updateProblem(Long id, Problem updatedProblem) {

    Problem existingProblem = getProblemById(id);

    if (existingProblem == null) {
        return null;
    }

    existingProblem.setTitle(updatedProblem.getTitle());
    existingProblem.setDifficulty(updatedProblem.getDifficulty());
    existingProblem.setTopic(updatedProblem.getTopic());

    return problemRepository.save(existingProblem);
}

    // Delete a problem
    public boolean deleteProblem(Long id) {

        if (!problemRepository.existsById(id)) {
            return false;
        }

        problemRepository.deleteById(id);
        return true;
    }

    // Search problems by title
public List<Problem> searchProblemsByTitle(String title) {
    return problemRepository.findByTitleContainingIgnoreCase(title);
}

// Filter problems by difficulty
public List<Problem> filterProblemsByDifficulty(String difficulty) {
    return problemRepository.findByDifficultyIgnoreCase(difficulty);
}

// Filter problems by topic
public List<Problem> filterProblemsByTopic(String topic) {
    return problemRepository.findByTopicIgnoreCase(topic);
}

// Search problems by title starting with a word
public List<Problem> searchProblemsByTitleStartingWith(String title) {
    return problemRepository.findByTitleStartingWithIgnoreCase(title);
}

public List<Problem> getProblemsByDifficultyUsingQuery(String difficulty) {
    return problemRepository.findProblemsByDifficultyUsingQuery(difficulty);
}

public Page<Problem> getProblemsWithPagination(Pageable pageable) {
    return problemRepository.findAll(pageable);
}

}
