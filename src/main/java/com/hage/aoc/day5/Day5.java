package com.hage.aoc.day5;

public class Day5 {

    private int add;
    private int mul;
    private int div;
    private String replaceBefore;
    private String replaceAfter;


    private void setValues(String[] options) {

        for(String option : options) {

            if( option.startsWith("*") ) {

                mul = Integer.parseInt(option.substring(1));

            } else if( option.startsWith("/") ) {

                div = Integer.parseInt(option.substring(1));

            } else if(option.contains("->")) {

                replaceBefore = option.substring(0, option.indexOf("->"));
                replaceAfter = option.substring(option.indexOf("->") + 1);

            } else if( option.startsWith("[0-9]") ) {

                add = Integer.parseInt(option);

            }

        }

    }

    public int add(int number) {

        number += add;
        return number;
    }

    public int multiply(int number) {
        number *= mul;
        return number;
    }

    public int divide(int number) {
        number /= div;
        return number;
    }

    public int replace(int number) {

        String numberString = String.valueOf(number);

        numberString = numberString.replaceAll(replaceBefore, replaceAfter);

        return Integer.parseInt(numberString);

    }

    public int octal(int number) {

        return Integer.parseInt(Integer.toOctalString(number));
    }

    public int backspace(int number) {

        String numberString = String.valueOf(number);
        numberString = numberString.substring(0, numberString.length() - 1);

        if(numberString.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(numberString);

    }

    public void day5() {

        String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        String[] options = input.replaceAll( "[\\[\\]]", "" ).split(" ");



    }



}
