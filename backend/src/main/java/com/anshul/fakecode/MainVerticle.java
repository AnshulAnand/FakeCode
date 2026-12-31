package com.anshul.fakecode;

import com.anshul.fakecode.handlers.ProblemHandler;
import com.anshul.fakecode.repositories.ProblemRepository;
import com.anshul.fakecode.routes.ProblemRoutes;
import com.anshul.fakecode.services.ProblemService;
import io.vertx.core.Future;
import io.vertx.core.VerticleBase;
import io.vertx.core.http.HttpServer;
import io.vertx.ext.web.Router;
import io.vertx.core.json.JsonObject;

public class MainVerticle extends VerticleBase {
    static final String HOST = "127.0.0.1";
    static final int PORT = 8080;

    @Override
    public Future<Void> start() {
        Router router = Router.router(vertx);

        router.route().handler(ctx -> {
            System.out.println("Middleware logger: " + ctx.request().method() + " " + ctx.request().uri());
            ctx.next();
        });

        router.get("/health").handler(ctx -> {
            JsonObject body = new JsonObject()
                    .put("status", "up")
                    .put("service", "FakeCode")
                    .put("version", "1.0.0");

            ctx.response()
                    .putHeader("Content-Type", "application/json")
                    .end(body.encode());
        });

        ProblemRepository repository = new ProblemRepository();
        ProblemService service = new ProblemService(repository);
        ProblemHandler handler = new ProblemHandler(service);
        ProblemRoutes routes = new ProblemRoutes(handler);
        routes.register(router);

        HttpServer server = vertx.createHttpServer();
        server.requestHandler(router);

        return server.listen(PORT, HOST).mapEmpty();
    }
}