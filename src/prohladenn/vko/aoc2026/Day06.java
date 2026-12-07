package prohladenn.vko.aoc2026;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputLines;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Day06 extends AbstractDay<InputLines> {

    static void main() {
        new Day06().run();
    }

    @Override
    protected String getInputFileName() {
        return "day06.txt";
    }

    @Override
    protected InputLines readInput(Scanner sc) {
        return InputLines.fromSc(sc);
    }

    @Override
    protected Object solvePart1(InputLines input) {
        var graph = parseGraph(input);
        var border = graph.keySet().stream()
                .filter(id -> graph.get(id).size() < 4)
                .toList();
        return bfs(graph, border).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow()
                .getKey();
    }

    @Override
    protected Object solvePart2(InputLines input) {
        var graph = parseGraph(input);
        var corners = graph.keySet().stream()
                .filter(id -> graph.get(id).size() == 2)
                .toList();

        var origin = corners.getFirst();
        var fromOrigin = bfs(graph, List.of(origin));
        var opposite = corners.stream()
                .max(Comparator.comparing(fromOrigin::get))
                .orElseThrow();
        int size = fromOrigin.get(opposite) / 2 + 1;

        var adjacent = corners.stream()
                .filter(id -> !id.equals(origin) && !id.equals(opposite))
                .toList();
        var fromCornerA = bfs(graph, List.of(adjacent.get(0)));
        var fromCornerB = bfs(graph, List.of(adjacent.get(1)));

        int[][] anchors = {
                {1, 47, 30},
                {2, 29, 59},
                {3, 56, 35}
        };
        var target = localPosition(2026, fromOrigin, fromCornerA, fromCornerB, size);

        for (int swap = 0; swap < 2; swap++) {
            for (int sx = -1; sx <= 1; sx += 2) {
                for (int sy = -1; sy <= 1; sy += 2) {
                    var first = localPosition(anchors[0][0], fromOrigin, fromCornerA, fromCornerB, size);
                    int offsetX = anchors[0][1] - sx * first[swap];
                    int offsetY = anchors[0][2] - sy * first[1 - swap];

                    boolean matches = true;
                    for (int i = 1; i < anchors.length && matches; i++) {
                        var position = localPosition(anchors[i][0], fromOrigin, fromCornerA, fromCornerB, size);
                        int x = sx * position[swap] + offsetX;
                        int y = sy * position[1 - swap] + offsetY;
                        matches = x == anchors[i][1] && y == anchors[i][2];
                    }

                    if (matches) {
                        int x = sx * target[swap] + offsetX;
                        int y = sy * target[1 - swap] + offsetY;
                        return x + "," + y;
                    }
                }
            }
        }

        throw new IllegalStateException("Could not orient the grid using lights 1, 2, and 3");
    }

    private Map<Integer, Set<Integer>> parseGraph(InputLines input) {
        var graph = new HashMap<Integer, Set<Integer>>();
        input.lines().forEach(line -> {
            var split = line.split("-");
            var id1 = Integer.parseInt(split[0]);
            for (var s : split[1].split(",")) {
                var id2 = Integer.parseInt(s);
                graph.computeIfAbsent(id1, _ -> new HashSet<>()).add(id2);
                graph.computeIfAbsent(id2, _ -> new HashSet<>()).add(id1);
            }
        });
        return graph;
    }

    private Map<Integer, Integer> bfs(Map<Integer, Set<Integer>> graph,
                                      Collection<Integer> sources) {
        var dist = new HashMap<Integer, Integer>();
        var queue = new ArrayDeque<Integer>();
        for (int s : sources) {
            dist.put(s, 0);
            queue.add(s);
        }
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            for (int next : graph.get(cur)) {
                if (dist.putIfAbsent(next, dist.get(cur) + 1) == null) {
                    queue.add(next);
                }
            }
        }
        return dist;
    }

    private int[] localPosition(int id,
                                Map<Integer, Integer> fromOrigin,
                                Map<Integer, Integer> fromCornerA,
                                Map<Integer, Integer> fromCornerB,
                                int size) {
        int toOrigin = fromOrigin.get(id);
        return new int[]{
                (toOrigin - fromCornerA.get(id) + size - 1) / 2,
                (toOrigin - fromCornerB.get(id) + size - 1) / 2
        };
    }
}
