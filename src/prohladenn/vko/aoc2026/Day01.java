package prohladenn.vko.aoc2026;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputLines;

import java.util.Comparator;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Day01 extends AbstractDay<InputLines> {

    static void main() {
        new Day01().run();
    }

    @Override
    protected String getInputFileName() {
        return "day01.txt";
    }

    @Override
    protected InputLines readInput(Scanner sc) {
        return InputLines.fromSc(sc);
    }

    @Override
    protected Object solvePart1(InputLines input) {
        return solve(input, Map.Entry.comparingByValue(Comparator.reverseOrder()));
    }

    @Override
    protected Object solvePart2(InputLines input) {
        return solve(input, Map.Entry.comparingByValue());
    }

    private long solve(InputLines input, Comparator<Map.Entry<String, Long>> comparator) {
        return input.lines().stream()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()))
                .entrySet().stream()
                .sorted(comparator)
                .limit(3)
                .map(Map.Entry::getKey)
                .mapToLong(Long::parseLong)
                .reduce(1L, (a, b) -> a * b);
    }
}
