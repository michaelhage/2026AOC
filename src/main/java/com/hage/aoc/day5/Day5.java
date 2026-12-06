package com.hage.aoc.day5;

import com.hage.aoc.module.FileModule;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 {

    boolean PART_2_FLAG = false;
    final String filepath = getClass().getClassLoader().getResource("day5.txt").getPath();
    final int MAX_BUTTON_PRESSES = 3;
    final int MAX_NUMBER_DIGITS = 4;
    String[] options;
    Set<Integer> seenNumbers = new HashSet<>();

    public int add(int number, String option) {

        String numberStr = String.valueOf(number);
        numberStr = numberStr.concat(option);

        if(PART_2_FLAG && numberStr.length() > MAX_NUMBER_DIGITS) {
            return number;
        }

        return Integer.parseInt(numberStr);
    }

    public int multiply(int number, String option) {

        int mul = Integer.parseInt( option.substring(1) );

        int newNumber = number * mul;

        if(PART_2_FLAG && String.valueOf(newNumber).length() > MAX_NUMBER_DIGITS) {
            return number;
        }

        return newNumber;
    }

    public int division(int number, String option) {

        int div = Integer.parseInt( option.substring(1) );

        number /= div;
        return number;
    }

    public int replace(int number, String option) {

        String replaceBefore =  option.substring(0, 1);
        String replaceAfter =  option.substring(3);

        String numberStr = String.valueOf(number);

        numberStr = numberStr.replaceAll(replaceBefore, replaceAfter);

        return Integer.parseInt(numberStr);

    }

    public int octal(int number) {

        String numberStr = Integer.toOctalString(number);

        if(PART_2_FLAG && numberStr.length() > MAX_NUMBER_DIGITS) {
            return number;
        }

        return Integer.parseInt(numberStr);
    }

    public int backspace(int number) {

        String numberStr = String.valueOf(number);
        numberStr = numberStr.substring(0, numberStr.length() - 1);

        if(numberStr.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(numberStr);

    }

    public int pressButtonPart1(int number, int buttonPresses) {

        int newNumber;
        int count = 0;

        if(!seenNumbers.contains(number)) {
            seenNumbers.add(number);
            count = number;
        }

        if(buttonPresses == MAX_BUTTON_PRESSES) {
            return count;
        }

        for( String option : options ) {

//            Multiply
            if (option.startsWith("*")) {

                newNumber = multiply(number, option);

//            Divide
            } else if (option.startsWith("/")) {

                newNumber = division(number, option);

//            Replace
            } else if (option.contains("->")) {

                newNumber = replace(number, option);

//            Octal
            } else if (option.equals("oct")) {

                newNumber = octal(number);

//            Backspace
            } else if (option.equals("bksp")) {

                newNumber = backspace(number);

//            Addition
            } else {

                newNumber = add(number, option);

            }

//            if(!seenNumbers.contains(newNumber)) {
//                seenNumbers.add(newNumber);
//                count +=  newNumber;
//            }

            count += pressButtonPart1(newNumber, buttonPresses + 1);

        }

        
        return count;
    }

    public int solvePart1(String input) {

        PART_2_FLAG = false;
        options = input.replaceAll( "[\\[\\]]", "" ).split(" ");
        seenNumbers = new HashSet<>();

        return pressButtonPart1(0, 0);
    }

    public int pressButtonPart2(int number) {

        List<Integer> numberList = new ArrayList<>();
        int newNumber;
        int count = 0;

//        if(!seenNumbers.contains(number)) {
//            seenNumbers.add(number);
//            count = number;
//        }

//        if(buttonPresses == MAX_BUTTON_PRESSES) {
//            return count;
//        }

        for( String option : options ) {

//            Multiply
            if (option.startsWith("*")) {

                newNumber = multiply(number, option);

//            Divide
            } else if (option.startsWith("/")) {

                newNumber = division(number, option);

//            Replace
            } else if (option.contains("->")) {

                newNumber = replace(number, option);

//            Octal
            } else if (option.equals("oct")) {

                newNumber = octal(number);

//            Backspace
            } else if (option.equals("bksp")) {

                newNumber = backspace(number);

//            Addition
            } else {

                newNumber = add(number, option);

            }

            if(!seenNumbers.contains(newNumber)) {
                seenNumbers.add(newNumber);
                count += newNumber;
                numberList.add(newNumber);
            }
//            count += pressButtonPart1(newNumber, buttonPresses + 1);

        }

        for( int num :  numberList ) {
            count += pressButtonPart2(num);
        }

        return count;
    }

    public int solvePart2(String input) {

        PART_2_FLAG = true;
        options = input.replaceAll( "[\\[\\]]", "" ).split(" ");
        seenNumbers = new HashSet<>();

        return pressButtonPart2(0);
    }

    public void day5() {

        long startTime = System.currentTimeMillis();

//        String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        String input = FileModule.readFile(filepath).getFirst();

        int countPart1 = solvePart1(input);

        System.out.printf("Part 1: %d\n", countPart1);

        int countPart2 = solvePart2(input);

        System.out.printf("Part 2: %d\n", countPart2);

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 5 - Total Execution Time: %dms\n", (endTime - startTime));

    }

}
