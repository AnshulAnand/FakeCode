package com.anshul.fakecode.services;

import com.anshul.fakecode.models.ProblemSummary;
import com.anshul.fakecode.repositories.ProblemRepository;
import io.vertx.core.Future;

import java.util.List;

public class ProblemService {
    private final ProblemRepository repository;

    public ProblemService(ProblemRepository repository) {
        this.repository = repository;
    }

    public Future<List<ProblemSummary>> getAllProblems() {
        return repository.findAll();
    }
}