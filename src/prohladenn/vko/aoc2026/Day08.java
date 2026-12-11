package prohladenn.vko.aoc2026;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputLines;

import java.util.Scanner;

class Day08 extends AbstractDay<Day08.Input> {

    private static final long PART_2_SHIFT = 100000000000000L;

    static void main() {
        new Day08().run();
    }

    @Override
    protected String getInputFileName() {
        return "day08.txt";
    }

    @Override
    protected Day08.Input readInput(Scanner sc) {
        return parseInput(InputLines.fromSc(sc));
    }

    @Override
    protected Object solvePart1(Day08.Input input) {
        return password(input.seed(), input.start(), input.length());
    }

    @Override
    protected Object solvePart2(Day08.Input input) {
        return password(input.seed(), input.start() + PART_2_SHIFT, input.length());
    }

    private Input parseInput(InputLines input) {
        if (input.lines().size() != 3) throw new IllegalArgumentException();

        return new Input(
                input.lines().getFirst().split(":")[1].trim(),
                Long.parseLong(input.lines().get(1).split(":")[1].trim()),
                Integer.parseInt(input.lines().get(2).split(":")[1].trim())
        );
    }

    private String password(String seed, long start, int length) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < length; i++) result.append(charAt(seed, start + i));

        return result.toString();
    }

    private char charAt(String seed, long pos) {
        long n = 0;
        long len = seed.length();

        while (len < pos) len += ++n;

        while (n > 0) {
            long prevLen = len - n;

            if (pos > prevLen) pos = 2 * n - (pos - prevLen);

            len = prevLen;
            n--;
        }

        return seed.charAt((int) pos - 1);
    }

    record Input(String seed, long start, int length) {
    }
}
