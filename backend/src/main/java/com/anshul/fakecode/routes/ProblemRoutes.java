package com.anshul.fakecode.routes;

import com.anshul.fakecode.handlers.ProblemHandler;
import io.vertx.ext.web.Router;

public class ProblemRoutes {
    private final ProblemHandler handler;

    public ProblemRoutes(ProblemHandler handler) {
        this.handler = handler;
    }

    public void register(Router router) {
        router.get("/api/problems").handler(handler::getAllProblems);
        router.get("/api/problems/:slug").handler(handler::getProblemBySlug);
    }
}