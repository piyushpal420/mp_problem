package com.ganache.mp_problem.service;

import com.ganache.mp_problem.entity.Problem;
import com.ganache.mp_problem.entity.TestCase;
import com.ganache.mp_problem.repository.ProblemRepository;
import com.ganache.mp_problem.repository.TestCaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestCaseService {

    @Autowired
    private TestCaseRepository testCaseRepository;

    @Autowired
    private ProblemRepository problemRepository;

    public TestCase create(Long problemId, TestCase testCase) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        testCase.setProblem(problem);
        return testCaseRepository.save(testCase);
    }

    public List<TestCase> getAll() {
        return testCaseRepository.findAll();
    }

    public TestCase getById(Long id) {
        return testCaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Test case not found"));
    }

    public List<TestCase> getByProblem(Long problemId) {
        return testCaseRepository.findByProblemId(problemId);
    }

    public TestCase update(Long id, TestCase updated) {
        TestCase existing = getById(id);

        existing.setInput(updated.getInput());
        existing.setExpectedOutput(updated.getExpectedOutput());

        return testCaseRepository.save(existing);
    }

    public void delete(Long id) {
        testCaseRepository.deleteById(id);
    }
}