package com.hage.aoc.day6;

import com.hage.aoc.module.FileModule;

import java.util.*;

public class Day6 {

    final String filepath = getClass().getClassLoader().getResource("day6.txt").getPath();

    private List<Integer> getLightNodesWithLeastConnections(LinkedHashMap<Integer, LightNode> lightNodes) {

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

    private String findMiddleNode(LinkedHashMap<Integer, LightNode> lightNodes) {

        List<Integer> nodeList = getLightNodesWithLeastConnections(lightNodes);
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

    private void findDistance(LinkedHashMap<Integer, LightNode> lightNodes) {

        List<Integer> nodeList = getLightNodesWithLeastConnections(lightNodes);
        List<Integer> newNodeList = new ArrayList<>();

        for(int distance = 0; nodeList.isEmpty(); distance++) {

            for( int nodeID : nodeList ) {

                for( int connectionID : lightNodes.get(nodeID).getConnections() ) {

                    if( lightNodes.get(connectionID).getDistance() < distance ) {}

                }

            }

            nodeList = newNodeList;
            newNodeList = new ArrayList<>();

        }

    }

    private void solvePart1(List<String> input) {

        LinkedHashMap<Integer, LightNode> lightNodes = createLightNodes(input);

        System.out.println("Day 6 Part 1: " + findMiddleNode(lightNodes));

    }

    private void solvePart2(List<String> input) {

        LinkedHashMap<Integer, LightNode> lightNodes = createLightNodes(input);

        List<Integer> cornerNodeIDs = getLightNodesWithLeastConnections(lightNodes);

        cornerNodeIDs.get(0);

        System.out.println("Day 6 Part 2: " + findMiddleNode(lightNodes));

    }

    public void day6() {

        long startTime = System.currentTimeMillis();

        List<String> input = FileModule.readFile(filepath);

        solvePart1(input);

//        solvePart2(input);

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 6 - Total Execution Time: %dms\n", (endTime - startTime));
    }

}
