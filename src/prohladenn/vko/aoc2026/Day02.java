package prohladenn.vko.aoc2026;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputLines;

import java.util.Scanner;
import java.util.stream.Collectors;

public class Day02 extends AbstractDay<InputLines> {

    private static final String SINGLE = "roygbv";
    private static final String DOUBLE = SINGLE + SINGLE;
    private static final String BEST_ORDER = "rvbgyo";

    static void main() {
        new Day02().run();
    }

    @Override
    protected String getInputFileName() {
        return "day02.txt";
    }

    @Override
    protected InputLines readInput(Scanner sc) {
        return InputLines.fromSc(sc);
    }

    @Override
    protected Object solvePart1(InputLines input) {
        return input.lines().stream()
                .collect(Collectors.toMap(this::label, this::solvePart1For1));
    }

    private int solvePart1For1(String input) {
        int current = 0;

        for (char next : input.toCharArray()) {
            int pos = current % SINGLE.length();
            int nextIndex = DOUBLE.indexOf(next, pos + 1);
            current += nextIndex - pos;
        }

        return current;
    }

    @Override
    protected Object solvePart2(InputLines input) {
        return input.lines().stream()
                .collect(Collectors.toMap(this::label, this::solvePart2For1));
    }

    private Pair<String, Integer> solvePart2For1(String input) {
        int[] counts = new int[SINGLE.length()];
        for (char ch : input.toCharArray()) {
            counts[SINGLE.indexOf(ch)]++;
        }

        StringBuilder rearranged = new StringBuilder(input.length());
        for (char color : BEST_ORDER.toCharArray()) {
            rearranged.repeat(String.valueOf(color), counts[SINGLE.indexOf(color)]);
        }

        String program = rearranged.toString();
        return Pair.of(label(program), solvePart1For1(program));
    }

    private String label(String s) {
        return s.substring(0, Math.min(10, s.length())) + "...";
    }
}
