package prohladenn.vko.aoc2026;

import prohladenn.vko._template.AbstractDay;
import prohladenn.vko._template.Inputs.InputLines;

import java.util.Arrays;
import java.util.Scanner;

public class Day04 extends AbstractDay<InputLines> {

    static void main() {
        new Day04().run();
    }

    @Override
    protected String getInputFileName() {
        return "day04.txt";
    }

    @Override
    protected InputLines readInput(Scanner sc) {
        return InputLines.fromSc(sc);
    }

    @Override
    protected Object solvePart1(InputLines input) {
        return input.lines().stream()
                .map(String::toCharArray)
                .mapToInt(this::solvePart1For1)
                .sum();
    }

    private int solvePart1For1(char[] input) {
        var pattern = new char[input.length];
        int patternLen = 1;
        boolean isOk;

        for (; patternLen < input.length; patternLen++) {
            pattern = Arrays.copyOf(input, patternLen);
            isOk = true;

            for (int i = 0; i < input.length; i += patternLen) {
                if (!isMatch(input, i, pattern, patternLen)) {
                    isOk = false;
                    break;
                }
            }

            if (isOk) {
                break;
            }
        }
        return patternLen;
    }

    private boolean isMatch(char[] input, int start, char[] pattern, int patternLen) {
        for (int i = start, j = 0; i < input.length && j < patternLen; i++, j++) {
            if (input[i] == '?' || input[i] == pattern[j]) continue;
            if (input[i] != pattern[j] && pattern[j] == '?')
                pattern[j] = input[i];
            else {
                return false;
            }
        }
        return true;
    }

    @Override
    protected Object solvePart2(InputLines input) {
        return solvePart1For1(String.join("", input.lines()).toCharArray());
    }
}
