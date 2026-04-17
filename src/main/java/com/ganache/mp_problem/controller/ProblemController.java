package com.ganache.mp_problem.controller;

import com.ganache.mp_problem.entity.Problem;
import com.ganache.mp_problem.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/problems")
public class ProblemController {

    @Autowired
    private ProblemService service;

    @PostMapping
    public Problem create(@RequestBody Problem problem) {
        return service.create(problem);
    }

    @GetMapping
    public List<Problem> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Problem getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Problem update(@PathVariable Long id, @RequestBody Problem problem) {
        return service.update(id, problem);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}