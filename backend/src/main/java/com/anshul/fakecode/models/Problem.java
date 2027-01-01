package com.anshul.fakecode.models;

import java.util.List;

public record Problem(ProblemSummary summary, String description, List<String> constraints, List<Example> examples) {
    public Problem {
        constraints = List.copyOf(constraints);
        examples = List.copyOf(examples);
    }
}
