package prohladenn.vko.aoc2026;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputLine;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.function.IntUnaryOperator;

public class Day05 extends AbstractDay<InputLine> {

    private static final int MAX_DISPLAY = 9999;

    static void main() {
        new Day05().run();
    }

    @Override
    protected String getInputFileName() {
        return "day05.txt";
    }

    @Override
    protected InputLine readInput(Scanner sc) {
        return InputLine.fromSc(sc);
    }

    @Override
    protected Object solvePart1(InputLine input) {
        return sumReachable(parse(input), 3);
    }

    @Override
    protected Object solvePart2(InputLine input) {
        return sumReachable(parse(input), Integer.MAX_VALUE);
    }

    private List<IntUnaryOperator> parse(InputLine input) {
        return Arrays.stream(input.line().trim().split("\\s+")).map(this::button).toList();
    }

    private IntUnaryOperator button(String button) {
        return switch (button.charAt(1)) {
            case 'o' -> v -> Integer.parseInt(Integer.toOctalString(v));
            case 'b' -> v -> v / 10;
            case '*' -> v -> v * (button.charAt(2) - '0');
            case '/' -> v -> v / (button.charAt(2) - '0');
            default -> button.contains("->")
                    ? v -> Integer.parseInt(String.valueOf(v).replace(button.charAt(1), button.charAt(4)))
                    : v -> v * 10 + (button.charAt(1) - '0');
        };
    }

    private int sumReachable(List<IntUnaryOperator> actions, int maxPresses) {
        Set<Integer> seen = new HashSet<>(Set.of(0));
        Set<Integer> current = Set.of(0);
        for (int press = 0; press < maxPresses && !current.isEmpty(); press++) {
            Set<Integer> next = new HashSet<>();
            for (int value : current) {
                for (var action : actions) {
                    int result = action.applyAsInt(value);
                    if (result <= MAX_DISPLAY && seen.add(result)) {
                        next.add(result);
                    }
                }
            }
            current = next;
        }
        return seen.stream().mapToInt(Integer::intValue).sum();
    }
}
