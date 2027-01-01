package com.anshul.fakecode.repositories;

import com.anshul.fakecode.models.Problem;
import com.anshul.fakecode.models.ProblemSummary;
import io.vertx.core.Future;

import java.util.List;
import java.util.Optional;

public class ProblemRepository {
    private final List<Problem> problems = ProblemSeedData.PROBLEMS;

    public Future<List<ProblemSummary>> findAll() {
        return Future.succeededFuture(problems.stream().map(Problem::summary).toList());
    }

    public Future<Optional<Problem>> findBySlug(String slug) {
        Optional<Problem> result = problems.stream()
                .filter(p -> p.summary().slug().equals(slug))
                .findFirst();

        return Future.succeededFuture(result);
    }
}
