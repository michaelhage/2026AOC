package com.hage.aoc.day9;

import com.hage.aoc.module.FileModule;

import java.util.List;

public class Day9 {

    final String filepath = getClass().getClassLoader().getResource("day9.txt").getPath();

    public void day9() {

        long startTime = System.currentTimeMillis();

        List<String> input = FileModule.readFile(filepath);

        Board board = new Board(input);

        System.out.println(board);

//        Part 1
        board.fixDamagedNodes();

        System.out.println(board);

//        Part 2
        board.fixRemainingBoard();

        System.out.printf("Print Time: %d\n", board.getPrintTime());

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 9 - Total Execution time: %d ms\n", (endTime - startTime));
    }

}
