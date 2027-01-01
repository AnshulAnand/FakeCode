package com.anshul.fakecode.repositories;

import com.anshul.fakecode.models.Difficulty;
import com.anshul.fakecode.models.Example;
import com.anshul.fakecode.models.Problem;
import com.anshul.fakecode.models.ProblemSummary;

import java.util.List;

final class ProblemSeedData {
    static final List<Problem> PROBLEMS = List.of(
            new Problem(
                    new ProblemSummary(1L, "Two Sum", "two-sum", Difficulty.EASY, List.of("Array", "Hash Table")),
                    """
                    Find two distinct positions in a list whose values add up to a given target. Positions are
                    numbered from 1. Equal values at different positions may form the pair.

                    ## Input
                    The first line contains integers **n** and **target**. The second line contains **n** integers.
                    Exactly one pair of positions has the required sum.

                    ## Output
                    Print the two positions in increasing order, separated by a space.
                    """,
                    List.of("2 ≤ n ≤ 200,000", "Each value and target is between −10⁹ and 10⁹ inclusive."),
                    List.of(
                            new Example("4 9\n2 7 11 15", "1 2", "The values at positions 1 and 2 sum to 9."),
                            new Example("5 6\n3 1 3 9 0", "1 3", "The two 3s occupy distinct positions and sum to 6.")
                    )),
            new Problem(
                    new ProblemSummary(2L, "Balance the Shelves", "balance-the-shelves", Difficulty.EASY,
                            List.of("Array", "Prefix Sum")),
                    """
                    A row of shelves holds books of different weights. Make one cut between neighboring shelves
                    to split the row into two nonempty groups. Minimize the absolute difference between the
                    total weights of the two groups.

                    ## Input
                    The first line contains the number of shelves **n**. The second line contains **n** shelf
                    weights in left-to-right order.

                    ## Output
                    Print the number of shelves to the left of the cut and the minimum difference, separated
                    by a space. If several cuts give the same difference, use the leftmost cut.
                    """,
                    List.of("2 ≤ n ≤ 200,000", "1 ≤ each shelf weight ≤ 10⁹"),
                    List.of(
                            new Example("4\n3 1 2 6", "3 0", "The cut after shelf 3 leaves total weights 6 and 6."),
                            new Example("3\n1 1 1", "1 1", "Both cuts give difference 1. The leftmost cut follows shelf 1.")
                    )),
            new Problem(
                    new ProblemSummary(3L, "Rotate the Notice Board", "rotate-the-notice-board", Difficulty.EASY,
                            List.of("String", "Simulation")),
                    """
                    The notice board displays a row of letters. One right rotation moves the last letter to
                    the front and shifts every other letter one position to the right.

                    ## Input
                    The first line contains a nonempty string **s** of ASCII letters with no spaces.
                    The second line contains the number of right rotations **k**.

                    ## Output
                    Print the string after exactly **k** right rotations. Preserve the case of each letter.
                    """,
                    List.of("1 ≤ length of s ≤ 200,000", "0 ≤ k ≤ 10¹⁸"),
                    List.of(
                            new Example("ABCDE\n2", "DEABC", "The last two letters move to the front in their original order."),
                            new Example("xyz\n7", "zxy", "Six rotations restore the original string. One more moves z to the front.")
                    )),
            new Problem(
                    new ProblemSummary(4L, "Market Stall Windows", "market-stall-windows", Difficulty.MEDIUM,
                            List.of("Array", "Sliding Window")),
                    """
                    Choose exactly **k** consecutive market stalls. Each stall contributes a signed profit,
                    so some stalls can reduce the total. Find the largest total profit of any valid window.

                    ## Input
                    The first line contains integers **n** and **k**. The second line contains **n** signed
                    integers giving the stall profits from left to right.

                    ## Output
                    Print the maximum profit followed by the 1-based starting position of a window that
                    achieves it, separated by a space. Use the smallest starting position in case of a tie.
                    """,
                    List.of("1 ≤ k ≤ n ≤ 200,000", "−10⁹ ≤ each profit ≤ 10⁹"),
                    List.of(
                            new Example("6 3\n2 -1 4 3 -2 5", "6 2", "Windows starting at 2 and 4 both sum to 6. Start at 2."),
                            new Example("4 2\n-5 -2 -7 -1", "-7 1", "The window totals are −7, −9, and −8, so the first is best.")
                    )),
            new Problem(
                    new ProblemSummary(5L, "Connect the Hill Stations", "connect-the-hill-stations", Difficulty.MEDIUM,
                            List.of("Graph", "Union Find")),
                    """
                    There are **n** hill stations and initially no roads. Roads are added one at a time and
                    can be traveled in either direction. Two stations are in the same group if they are
                    connected by a path of roads. A station with no roads forms its own group.

                    ## Input
                    The first line contains integers **n** and **q**. Each of the next **q** lines contains two
                    distinct station numbers **u** and **v**, specifying a road to add. Stations are numbered
                    from 1 through **n**. The same road may be added more than once.

                    ## Output
                    After each road addition, print the current number of groups on its own line.
                    """,
                    List.of("2 ≤ n ≤ 200,000", "1 ≤ q ≤ 200,000", "1 ≤ u, v ≤ n and u ≠ v"),
                    List.of(
                            new Example("5 5\n1 2\n2 3\n1 3\n4 5\n3 5", "4\n3\n3\n2\n1",
                                    "The third road joins stations already in one group. The last road joins the final two groups."),
                            new Example("4 3\n1 2\n3 4\n2 1", "3\n2\n2",
                                    "The third road duplicates the first road, leaving two groups.")
                    )),
            new Problem(
                    new ProblemSummary(6L, "Lanterns in the Archive", "lanterns-in-the-archive", Difficulty.MEDIUM,
                            List.of("Stack", "String")),
                    """
                    An archive log uses the opening symbols **(**, **[**, and **{** and their corresponding
                    closing symbols **)**, **]**, and **}**. A closing symbol must match the most recent opening
                    symbol that has yet to close. A valid log pairs every symbol according to this rule.

                    ## Input
                    One line contains the nonempty log string. It contains only the six bracket characters
                    described above, with no spaces.

                    ## Output
                    Print **YES** if the log is valid or **NO** otherwise.
                    """,
                    List.of("1 ≤ length of the log ≤ 200,000"),
                    List.of(
                            new Example("{[()]}[]", "YES", "The braces contain matching nested pairs. The final square pair is separate."),
                            new Example("([)]", "NO", "The first closing parenthesis arrives while the square bracket is still open.")
                    )),
            new Problem(
                    new ProblemSummary(7L, "Merge the Delivery Routes", "merge-the-delivery-routes", Difficulty.MEDIUM,
                            List.of("Sorting", "Intervals")),
                    """
                    Each delivery route covers a closed interval on a straight road. Replace the routes with
                    the smallest set of disjoint closed intervals covering exactly the same points. Intervals
                    that overlap or share an endpoint must merge. For example, [1, 2] and [2, 4] merge,
                    while [1, 2] and [3, 4] leave a gap.

                    ## Input
                    The first line contains the number of routes **n**. Each of the next **n** lines contains
                    integer endpoints **l** and **r**, with **l ≤ r**. The routes may appear in any order.

                    ## Output
                    Print the number of merged intervals. Then print one line per merged interval with its
                    two endpoints separated by a space, in increasing order of left endpoint.
                    """,
                    List.of("1 ≤ n ≤ 200,000", "−10⁹ ≤ l ≤ r ≤ 10⁹"),
                    List.of(
                            new Example("4\n8 10\n1 3\n2 6\n6 7", "2\n1 7\n8 10",
                                    "The three intervals starting at 1, 2, and 6 form [1, 7]. The last gap separates [8, 10]."),
                            new Example("3\n-3 -1\n0 2\n2 2", "2\n-3 -1\n0 2",
                                    "The single point [2, 2] is already inside [0, 2]. The gap between −1 and 0 remains.")
                    )),
            new Problem(
                    new ProblemSummary(8L, "Schedule the Night Ferries", "schedule-the-night-ferries", Difficulty.HARD,
                            List.of("Sorting", "Dynamic Programming")),
                    """
                    One crew can operate at most **k** ferry trips. Each trip has a fixed start time, end time,
                    and profit. The crew can take a new trip at or after the previous trip's end time. Maximize
                    the crew's total profit.

                    ## Input
                    The first line contains integers **n** and **k**. Each of the next **n** lines contains
                    integers **start**, **end**, and **profit** for one trip. Trips may appear in any order.

                    ## Output
                    Print the maximum total profit from at most **k** compatible trips.
                    """,
                    List.of("1 ≤ n ≤ 20,000", "1 ≤ k ≤ min(n, 30)", "0 ≤ start < end ≤ 10⁹", "1 ≤ profit ≤ 10⁹"),
                    List.of(
                            new Example("5 2\n1 3 5\n3 5 6\n1 5 11\n5 7 7\n7 8 4", "18",
                                    "Take the trips from 1 to 5 and 5 to 7. They earn 11 + 7 and share only the changeover time."),
                            new Example("4 3\n0 2 4\n2 4 5\n4 6 6\n1 5 14", "15",
                                    "The first three trips earn 4 + 5 + 6. The trip from 1 to 5 overlaps each of them.")
                    )),
            new Problem(
                    new ProblemSummary(9L, "Signals Across the Valley", "signals-across-the-valley", Difficulty.HARD,
                            List.of("Graph", "Shortest Path")),
                    """
                    Send a signal from tower **1** to tower **n** through a network of two-way links.
                    Traversing a link adds its delay. A booster can reduce the delay of at most one link
                    traversal to zero. Find the minimum possible total delay.

                    ## Input
                    The first line contains integers **n** and **m**. Each of the next **m** lines contains
                    integers **u**, **v**, and **w**, describing a two-way link between distinct towers
                    **u** and **v** with delay **w**. Towers are numbered from 1 through **n**. Parallel links
                    are permitted.

                    ## Output
                    Print the minimum total delay, or **-1** if tower **n** is unreachable.
                    """,
                    List.of("2 ≤ n ≤ 200,000", "0 ≤ m ≤ 200,000", "1 ≤ u, v ≤ n and u ≠ v", "1 ≤ w ≤ 10⁹"),
                    List.of(
                            new Example("4 4\n1 2 8\n2 4 3\n1 3 5\n3 4 5", "3",
                                    "Boost the link from 1 to 2 and pay only the delay 3 from 2 to 4."),
                            new Example("5 3\n1 2 4\n2 3 2\n4 5 1", "-1",
                                    "Towers 1 and 5 lie in different connected components. A booster cannot add a link.")
                    )),
            new Problem(
                    new ProblemSummary(10L, "Repair the Mountain Relay", "repair-the-mountain-relay", Difficulty.HARD,
                            List.of("Tree", "Dynamic Programming")),
                    """
                    Mountain relay stations form a tree. You may repair any subset of stations, paying the
                    stated cost once for each repaired station. A link is serviced if at least one of its
                    endpoints is repaired. Find the minimum cost to service every link.

                    ## Input
                    The first line contains the number of stations **n**. The second line contains **n**
                    repair costs in station number order. Each of the next **n − 1** lines contains the two
                    station numbers of a link. Stations are numbered from 1 through **n**, and the links
                    form a connected tree.

                    ## Output
                    Print the minimum total repair cost. For a single station with no links, print **0**.
                    """,
                    List.of("1 ≤ n ≤ 200,000", "0 ≤ each repair cost ≤ 10⁹", "Every link joins two distinct stations."),
                    List.of(
                            new Example("4\n8 2 1 3\n1 2\n1 3\n1 4", "6",
                                    "Repairing the three leaves costs 2 + 1 + 3 and services every link for less than repairing the center."),
                            new Example("5\n5 3 4 3 5\n1 2\n2 3\n3 4\n4 5", "6",
                                    "Stations 2 and 4 together service all four links for 3 + 3.")
                    ))
    );

    private ProblemSeedData() {}
}
