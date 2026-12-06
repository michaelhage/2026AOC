package com.hage.aoc.day5;

import com.hage.aoc.module.FileModule;

import java.util.HashSet;
import java.util.Set;

public class Day5 {

    final String filepath = getClass().getClassLoader().getResource("day5.txt").getPath();

    String[] options;
    Set<Integer> seenNumbers = new HashSet<>();

    public int add(int number, String option) {

        String numberStr = String.valueOf(number);
        numberStr = numberStr.concat(option);

        return Integer.parseInt(numberStr);
    }

    public int multiply(int number, String option) {

        int mul = Integer.parseInt( option.substring(1) );

        number *= mul;
        return number;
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

        return Integer.parseInt(Integer.toOctalString(number));
    }

    public int backspace(int number) {

        String numberStr = String.valueOf(number);
        numberStr = numberStr.substring(0, numberStr.length() - 1);

        if(numberStr.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(numberStr);

    }

    public int pressButton(int number, int buttonPresses) {

        int newNumber;
        int count = 0;

        if(!seenNumbers.contains(number)) {
            seenNumbers.add(number);
            count = number;
        }

        if(buttonPresses == 3) {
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

            count += pressButton(newNumber, buttonPresses + 1);

        }

        
        return count;
    }

    public int solve(String input) {
        options = input.replaceAll( "[\\[\\]]", "" ).split(" ");
        seenNumbers = new HashSet<>();

        return pressButton(0, 0);

    }


    public void day5() {

        long startTime = System.currentTimeMillis();

//        String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        String input = FileModule.readFile(filepath).getFirst();

        int count = solve(input);

        System.out.println(count);

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 5 - Total Execution Time: %dms", (endTime - startTime));

    }

}
