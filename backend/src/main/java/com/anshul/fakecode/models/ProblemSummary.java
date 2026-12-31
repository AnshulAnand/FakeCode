package com.anshul.fakecode.models;

import java.util.List;

public record ProblemSummary(
        long id,
        String title,
        String slug,
        Difficulty difficulty,
        List<String> tags
) {
    public ProblemSummary {
        tags = List.copyOf(tags);
    }
}