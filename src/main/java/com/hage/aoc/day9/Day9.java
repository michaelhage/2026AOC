package com.hage.aoc.day9;

import com.hage.aoc.module.FileModule;

import java.util.List;

public class Day9 {

    final String filepath = getClass().getClassLoader().getResource("day9.txt").getPath();

    public void day9() {

        List<String> input = FileModule.readFile(filepath);
    }

}
