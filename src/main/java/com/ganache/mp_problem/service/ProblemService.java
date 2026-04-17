package com.ganache.mp_problem.service;

import com.ganache.mp_problem.entity.Problem;
import com.ganache.mp_problem.repository.ProblemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProblemService {

    @Autowired
    private ProblemRepository repository;

    public Problem create(Problem problem) {
        return repository.save(problem);
    }

    public List<Problem> getAll() {
        return repository.findAll();
    }

    public Problem getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Problem update(Long id, Problem updated) {
        Problem existing = getById(id);

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setDifficulty(updated.getDifficulty());
        existing.setTimeLimitSeconds(updated.getTimeLimitSeconds());
        existing.setBoilerplate(updated.getBoilerplate());
        existing.setEditorial(updated.getEditorial());
        existing.setSolution(updated.getSolution());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}