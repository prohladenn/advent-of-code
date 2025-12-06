package prohladenn.vko.aoc2025;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputMatrix;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class Day06 extends AbstractDay<InputMatrix> {

    static void main() {
        new Day06().run();
    }

    @Override
    protected String getInputFileName() {
        return "day06.txt";
    }

    @Override
    protected InputMatrix readInput(Scanner sc) {
        return InputMatrix.fromSc(sc);
    }

    @Override
    protected Object solvePart1(InputMatrix input) {
        return solve(input, this::processRows);
    }

    @Override
    protected Object solvePart2(InputMatrix input) {
        return solve(input, this::processColumns);
    }

    @FunctionalInterface
    private interface SegmentProcessor {
        BigInteger process(InputMatrix input, int start, int end);
    }

    private BigInteger solve(InputMatrix input, SegmentProcessor processor) {
        var total = BigInteger.ZERO;
        int start, end = -2;

        for (int col = 1; col < input.cols(); col++) {
            if (input.matrix()[input.rows() - 1][col] != ' ') {
                start = end + 2;
                end = col - 2;
                total = total.add(processor.process(input, start, end));
            }
        }

        return total.add(processor.process(input, end + 2, input.cols() - 1));
    }

    private BigInteger processRows(InputMatrix input, int start, int end) {
        boolean addMode = input.matrix()[input.rows() - 1][start] == '+';
        var acc = addMode ? BigInteger.ZERO : BigInteger.ONE;

        for (int row = 0; row < input.rows() - 1; row++) {
            var slice = new String(Arrays.copyOfRange(input.matrix()[row], start, end + 1)).trim();
            var value = new BigInteger(slice);
            acc = addMode ? acc.add(value) : acc.multiply(value);
        }

        return acc;
    }

    private BigInteger processColumns(InputMatrix input, int start, int end) {
        boolean addMode = input.matrix()[input.rows() - 1][start] == '+';
        var acc = addMode ? BigInteger.ZERO : BigInteger.ONE;

        for (int col = end; col >= start; col--) {
            char[] vertical = new char[input.rows() - 1];
            for (int row = 0; row < input.rows() - 1; row++) {
                vertical[row] = input.matrix()[row][col];
            }
            var slice = new String(vertical).trim();
            var value = new BigInteger(slice);
            acc = addMode ? acc.add(value) : acc.multiply(value);
        }

        return acc;
    }
}
