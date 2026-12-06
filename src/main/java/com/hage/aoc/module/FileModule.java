package com.hage.aoc.module;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileModule {

    public static List<String> readFile(File file) {

        List<String> lines = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line = null;

            while( (line = br.readLine()) != null ) {

                lines.add(line);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return lines;

    }

    public static List<String> readFile(String path) {
        return readFile(new File(path));
    }


}
