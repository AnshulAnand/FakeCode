package com.anshul.fakecode.repositories;

import com.anshul.fakecode.models.Difficulty;
import com.anshul.fakecode.models.ProblemSummary;
import io.vertx.core.Future;

import java.util.List;

public class ProblemRepository {
    private final List<ProblemSummary> problems = List.of(
            new ProblemSummary(
                    1L, "Two Sum", "two-sum",
                    Difficulty.EASY, List.of("Array", "Hash Table")),
            new ProblemSummary(
                    2L, "Balance the Shelves", "balance-the-shelves",
                    Difficulty.EASY, List.of("Array", "Prefix Sum")),
            new ProblemSummary(
                    3L, "Rotate the Notice Board", "rotate-the-notice-board",
                    Difficulty.EASY, List.of("String", "Simulation")),
            new ProblemSummary(
                    4L, "Market Stall Windows", "market-stall-windows",
                    Difficulty.MEDIUM, List.of("Array", "Sliding Window")),
            new ProblemSummary(
                    5L, "Connect the Hill Stations", "connect-the-hill-stations",
                    Difficulty.MEDIUM, List.of("Graph", "Union Find")),
            new ProblemSummary(
                    6L, "Lanterns in the Archive", "lanterns-in-the-archive",
                    Difficulty.MEDIUM, List.of("Stack", "String")),
            new ProblemSummary(
                    7L, "Merge the Delivery Routes", "merge-the-delivery-routes",
                    Difficulty.MEDIUM, List.of("Sorting", "Intervals")),
            new ProblemSummary(
                    8L, "Schedule the Night Ferries", "schedule-the-night-ferries",
                    Difficulty.HARD, List.of("Sorting", "Dynamic Programming")),
            new ProblemSummary(
                    9L, "Signals Across the Valley", "signals-across-the-valley",
                    Difficulty.HARD, List.of("Graph", "Shortest Path")),
            new ProblemSummary(
                    10L, "Repair the Mountain Relay", "repair-the-mountain-relay",
                    Difficulty.HARD, List.of("Tree", "Dynamic Programming"))
    );

    public Future<List<ProblemSummary>> findAll() {
        return Future.succeededFuture(problems);
    }
}