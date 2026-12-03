package prohladenn.vko.aoc2026;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputMatrix;

import java.util.HashSet;
import java.util.Scanner;

public class Day03 extends AbstractDay<InputMatrix> {

    static void main() {
        new Day03().run();
    }

    @Override
    protected String getInputFileName() {
        return "day03.txt";
    }

    @Override
    protected InputMatrix readInput(Scanner sc) {
        return InputMatrix.fromSc(sc);
    }

    @Override
    protected Object solvePart1(InputMatrix input) {
        var m = input.matrix();
        int len = input.cols();
        int result = 0;

        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - 1; j++) {
                if (m[i][j] != '#') continue;

                for (int s = 1; i + s < len && j + s < len; s++) {
                    if (m[i + s][j] == '#' && m[i][j + s] == '#' && m[i + s][j + s] == '#') {
                        result++;
                    }
                }
            }
        }

        return result;
    }

    @Override
    protected Object solvePart2(InputMatrix input) {
        var m = input.matrix();
        int len = input.cols();

        var points = new HashSet<Pair<Integer, Integer>>();
        for (int i = 0; i < len; i++)
            for (int j = 0; j < len; j++)
                if (m[i][j] == '#') points.add(Pair.of(i, j));

        int result = 0;
        for (var a : points) {
            for (var b : points) {
                if (a.equals(b)) continue;

                int dr = b.left() - a.left();
                int dc = b.right() - a.right();

                if (points.contains(Pair.of(b.left() - dc, b.right() + dr))
                        && points.contains(Pair.of(a.left() - dc, a.right() + dr))) result++;
                if (points.contains(Pair.of(b.left() + dc, b.right() - dr))
                        && points.contains(Pair.of(a.left() + dc, a.right() - dr))) result++;
            }
        }

        return result / 8;
    }
}
