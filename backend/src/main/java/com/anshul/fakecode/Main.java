package com.anshul.fakecode;

import io.vertx.core.Vertx;

public class Main {
    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();

        vertx.deployVerticle(new MainVerticle())
                .onSuccess(deploymentId -> {
                    System.out.printf("Listening on http://%s:%d%n",
                            MainVerticle.HOST, MainVerticle.PORT);
                })
                .onFailure(error -> {
                    System.err.println("Could not start the HTTP server");
                    error.printStackTrace(System.err);

                    vertx.close().onFailure(closeError -> {
                        System.err.println("Could not close Vert.x");
                        closeError.printStackTrace(System.err);
                    });
                });
    }
}