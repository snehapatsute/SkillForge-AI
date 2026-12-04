
package com.skillforge.skillforge_backend.controller;

import java.util.List;
import org.springframework.data.domain.Sort;
import java.util.Map;

import com.skillforge.skillforge_backend.dto.StudentDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.skillforge.skillforge_backend.model.Problem;
import com.skillforge.skillforge_backend.service.ProblemService;
import com.skillforge.skillforge_backend.service.StudentService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;
import com.skillforge.skillforge_backend.dto.StudentDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@RestController
public class HelloController {

    private final ProblemService problemService;
    private final StudentService studentService;

    // public HelloController(ProblemService problemService) {
    //     this.problemService = problemService;
    // }
public HelloController(StudentService studentService,
                       ProblemService problemService) {

    this.studentService = studentService;
    this.problemService = problemService;
}

    @GetMapping("/hello")
    public String sayHello() {
        return "Welcome to SkillForge AI - Auto Restart Tested!";
    }

    @GetMapping("/project")
    public Map<String, String> getProjectDetails() {
        return Map.of(
            "projectName", "SkillForge AI",
            "backend", "Java Spring Boot",
            "status", "In Development"
        );
    }

    @GetMapping("/technology")
    public Map<String, String> display() {
        return Map.of(
            "language", "Java",
            "framework", "Spring Boot",
            "database", "PostgreSQL"
        );
    }

    @GetMapping("/api/info")
public Map<String, String> getProjectInfo() {

    return Map.of(
        "projectName", "SkillForge AI",
        "developer", "Java Full Stack",
        "status", "In Development"
    );
}

@GetMapping("/api/student")
public Map<String, String> myinfo(){

    return Map.of(
        "name", "Sneha",
        "course", "Computer Engineering",
        "semester", "7th",
         "goal", "Java Developer"
    );
}
@PostMapping("/api/greet")
public String greetUser(@RequestBody Map<String, String> data) {

    String name = data.get("name");
    String course = data.get("course");
    String goal = data.get("goal");

    return "Hello " + name +
           "!\nYou are studying " + course +
           ".\nYour goal is " + goal + ".";
}


    // Create a problem
  @PostMapping("/problems")
public ResponseEntity<Problem> createProblem(
        @Valid @RequestBody Problem problem) {

    Problem savedProblem = problemService.addProblem(problem);

    return ResponseEntity.status(HttpStatus.CREATED)
            .body(savedProblem);
}

    // Read all problems
    @GetMapping("/problems")
    public List<Problem> getAllProblems() {
        return problemService.getAllProblems();
    }

    // Count problems
    @GetMapping("/problems/count")
    public long getTotalProblems() {
        return problemService.getTotalProblems();
    }

    // Read one problem by ID
    @GetMapping("/problems/{id}")
    public ResponseEntity<Problem> getProblemById(
            @PathVariable Long id) {

        Problem problem = problemService.getProblemById(id);

        if (problem == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(problem);
    }

    // Update a problem
    @PutMapping("/problems/{id}")
    public ResponseEntity<Problem> updateProblem(
            @PathVariable Long id,
            @Valid @RequestBody Problem updatedProblem) {

        Problem problem = problemService.updateProblem(id, updatedProblem);

        if (problem == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(problem);
    }

    // Delete a problem
    @DeleteMapping("/problems/{id}")
    public ResponseEntity<String> deleteProblem(
            @PathVariable Long id) {

        boolean deleted = problemService.deleteProblem(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // Search problems by title
@GetMapping("/problems/search")
public List<Problem> searchProblems(@RequestParam String title) {
    return problemService.searchProblemsByTitle(title);
}

// Filter problems by difficulty
@GetMapping("/problems/filter")
public List<Problem> filterProblems(@RequestParam String difficulty) {
    return problemService.filterProblemsByDifficulty(difficulty);
}

// Filter problems by topic
@GetMapping("/problems/topic")
public List<Problem> getProblemsByTopic(
        @RequestParam String topic) {
    return problemService.filterProblemsByTopic(topic);
}

@PostMapping("/api/student-dto")
public String studentInfo(@Valid @RequestBody StudentDTO student) {

    return "Hello " + student.getName() +
           "! Your course is " + student.getCourse() +
           " and your goal is " + student.getGoal();
}

@PostMapping("/student-dto")
public ResponseEntity<StudentDTO> saveStudent(@Valid @RequestBody StudentDTO student) {

return ResponseEntity.status(HttpStatus.CREATED).body(student);
}

@GetMapping("/student-message")
public String getStudentMessage(){
    return studentService.getStudentMessage("sneha");
}

@GetMapping("/problems/search-starting")
public List<Problem> searchProblemsStartingWith(
        @RequestParam String title) {

    return problemService.searchProblemsByTitleStartingWith(title);
}

@GetMapping("/problems/custom-query")
public List<Problem> getProblemsByDifficultyUsingQuery(
        @RequestParam String difficulty) {

    return problemService.getProblemsByDifficultyUsingQuery(difficulty);
}

@GetMapping("/problems/page")
public Page<Problem> getProblemsWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "title") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return problemService.getProblemsWithPagination(pageable);
}
}
