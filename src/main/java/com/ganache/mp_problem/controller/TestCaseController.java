package com.ganache.mp_problem.controller;

import com.ganache.mp_problem.entity.TestCase;
import com.ganache.mp_problem.service.TestCaseService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/testcases")
@Getter
@Setter
public class TestCaseController {

    @Autowired
    private TestCaseService service;

    // CREATE test case for a problem
    @PostMapping("/problem/{problemId}")
    public TestCase create(
            @PathVariable Long problemId,
            @RequestBody TestCase testCase
    ) {
        return service.create(problemId, testCase);
    }

    // GET all test cases (you may restrict later)
    @GetMapping
    public List<TestCase> getAll() {
        return service.getAll();
    }

    // GET test case by id
    @GetMapping("/{id}")
    public TestCase getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // GET all test cases for a specific problem
    @GetMapping("/problem/{problemId}")
    public List<TestCase> getByProblem(@PathVariable Long problemId) {
        return service.getByProblem(problemId);
    }

    // UPDATE test case
    @PutMapping("/{id}")
    public TestCase update(
            @PathVariable Long id,
            @RequestBody TestCase testCase
    ) {
        return service.update(id, testCase);
    }

    // DELETE test case
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}