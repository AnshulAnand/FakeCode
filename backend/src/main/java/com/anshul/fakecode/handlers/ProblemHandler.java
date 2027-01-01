package com.anshul.fakecode.handlers;

import com.anshul.fakecode.models.ProblemSummary;
import com.anshul.fakecode.models.Problem;
import com.anshul.fakecode.models.Example;
import com.anshul.fakecode.services.ProblemService;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;

import java.util.List;

public class ProblemHandler {
    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_LIMIT = 20;

    private final ProblemService service;

    public ProblemHandler(ProblemService service) {
        this.service = service;
    }

    public void getAllProblems(RoutingContext ctx) {
        service.getAllProblems()
                .map(ProblemHandler::toResponse)
                .compose(ctx::json)
                .onFailure(ctx::fail);
    }

    public void getProblemBySlug(RoutingContext ctx) {
        String slug = ctx.pathParam("slug");

        service.getProblemBySlug(slug)
                .compose(res -> {
                    if (res.isEmpty()) {
                        ctx.response().setStatusCode(404);
                        return ctx.json(new JsonObject().put("message", "Problem not found"));
                    }

                    Problem problem = res.get();
                    ProblemSummary summary = problem.summary();

                    JsonArray examples = new JsonArray();
                    for (Example example : problem.examples()) {
                        examples.add(new JsonObject()
                                .put("input", example.input())
                                .put("output", example.output())
                                .put("explanation", example.explanation()));
                    }

                    JsonObject body = new JsonObject()
                            .put("id", summary.id())
                            .put("title", summary.title())
                            .put("slug", summary.slug())
                            .put("difficulty", summary.difficulty().name())
                            .put("tags", new JsonArray(summary.tags()))
                            .put("description", problem.description())
                            .put("constraints", new JsonArray(problem.constraints()))
                            .put("examples", examples);

                    return ctx.json(body);
                })
                .onFailure(ctx::fail);
    }

    private static JsonObject toResponse(List<ProblemSummary> problems) {
        JsonArray items = new JsonArray();
        for (ProblemSummary problem : problems) {
            items.add(new JsonObject()
                    .put("id", problem.id())
                    .put("title", problem.title())
                    .put("slug", problem.slug())
                    .put("difficulty", problem.difficulty().name())
                    .put("tags", new JsonArray(problem.tags()))
                    .put("status", "UNATTEMPTED"));
        }

        int totalItems = problems.size();
        JsonObject pagination = new JsonObject()
                .put("page", DEFAULT_PAGE)
                .put("limit", DEFAULT_LIMIT)
                .put("totalItems", totalItems)
                .put("totalPages", Math.ceilDiv(totalItems, DEFAULT_LIMIT));

        return new JsonObject().put("problems", items).put("pagination", pagination);
    }
}