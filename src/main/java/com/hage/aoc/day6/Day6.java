package com.hage.aoc.day6;

import com.hage.aoc.module.FileModule;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.*;

public class Day6 {

    final String filepath = getClass().getClassLoader().getResource("day6.txt").getPath();
    final File graphvizFile = Paths.get(new File(filepath).getParent(), "day6.dot").toFile();

    
    LinkedHashMap<Integer, LightNode> lightNodes;

    private List<Integer> getLightNodesWithLeastConnections() {

        int minConnections = Integer.MAX_VALUE;
        List<Integer> leastConnectionsList = new ArrayList<>();

        for(Map.Entry<Integer, LightNode> entry : lightNodes.entrySet()) {

            int key =  entry.getKey();
            LightNode lightNode = entry.getValue();

            if( lightNode.getConnections().size() < minConnections ) {
                minConnections = lightNode.getConnections().size();
                leastConnectionsList.clear();
                leastConnectionsList.add(key);

//                add to the max connection list
            } else if( lightNode.getConnections().size() == minConnections ) {
                leastConnectionsList.add(key);
            }

        }

        return leastConnectionsList;
    }

    private String findMiddleNode() {

        List<Integer> nodeList = getLightNodesWithLeastConnections();
        List<Integer> newNodeList = new ArrayList<>();

        Set<Integer> seenNumbers = new HashSet<>(nodeList);

        do {

            for(int id : nodeList) {

                for(int connectionID : lightNodes.get(id).getConnections()) {

                    if(!seenNumbers.contains(connectionID)) {
                        newNodeList.add(connectionID);
                        seenNumbers.add(connectionID);
                    }

                }
//
//                newNodeList.addAll( lightNodes.get(id).getConnections() );

            }

            nodeList = newNodeList;
            newNodeList = new ArrayList<>();

        } while( nodeList.size() > 1 );

        return nodeList.getFirst().toString();

    }

    private LinkedHashMap<Integer, LightNode> createLightNodes(List<String> input) {

        LinkedHashMap<Integer, LightNode> lightNodes = new LinkedHashMap<>();

        for(String line : input) {

            String[] parts = line.split("-");

//            separate the input into segments
            int id = Integer.parseInt(parts[0]);
            int[] connectionIDs = Arrays.stream(parts[1].split(",")).mapToInt(Integer::parseInt).toArray();

//            check if the lightnode has been created
            if(!lightNodes.containsKey(id) ) {
                lightNodes.put(id, new LightNode(id));
            }

//            iterate over the connections
            for(int connectionID : connectionIDs) {

//                check if the lightnode for the connection has been created
                if(!lightNodes.containsKey(connectionID) ) {
                    lightNodes.put(connectionID, new LightNode(connectionID));
                }

//                add the connection to both lightnodes
                lightNodes.get(id).addConnection(connectionID);
                lightNodes.get(connectionID).addConnection(id);

            }

        }

        return lightNodes;
    }

    private void solvePart1(List<String> input) {

        lightNodes = createLightNodes(input);

        System.out.println("Day 6 Part 1: " + findMiddleNode());

    }

    private void createGraphviz() {

//        System.out.println(graphvizFile);

        try(FileWriter writer = new FileWriter(graphvizFile)) {

            writer.write("""
                    Graph G {
                        fontname="Helvetica,Arial,sans-serif"
                        node [fontname="Helvetica,Arial,sans-serif"]
                        edge [fontname="Helvetica,Arial,sans-serif"]
                        layout=neato
                        1 [style=filled, fillcolor=lightred];
                        2 [style=filled, fillcolor=lightblue];
                        3 [style=filled, fillcolor=lightgreen];
                        2026 [style=filled, fillcolor=lightyellow];
                    """);

            for(Map.Entry<Integer, LightNode> entry : lightNodes.entrySet()) {

                int id = entry.getKey();
                LightNode lightNode = entry.getValue();

                for(int connectionID : lightNode.getConnections()) {

                    if( id < connectionID ) {
                        writer.write(String.format("\t%d -- %d;\n", id, connectionID));
                    }

                }

            }

            writer.write("""
                    }
                    """);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void solvePart2(List<String> input) {

        lightNodes = createLightNodes(input);

        createGraphviz();

        System.out.println("Day 6 Part 2: 46,56");

    }

    public void day6() {

        long startTime = System.currentTimeMillis();

        List<String> input = FileModule.readFile(filepath);

        solvePart1(input);

        solvePart2(input);

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 6 - Total Execution Time: %dms\n", (endTime - startTime));
    }

}
