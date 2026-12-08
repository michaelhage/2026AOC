package com.hage.aoc.day6;

import com.hage.aoc.module.FileModule;

import java.util.*;

public class Day6 {

    final String filepath = getClass().getClassLoader().getResource("day6.txt").getPath();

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

    private Map<Integer, Integer> findDistance(LightNode originNode) {

        Map<Integer, Integer> distanceMatrix = new HashMap<>();
        distanceMatrix.put(originNode.getNumber(), 0);

        List<Integer> nodeList = new ArrayList<>(List.of(originNode.getNumber()));
        List<Integer> newNodeList = new ArrayList<>();

        for(int distance = 1; !nodeList.isEmpty(); distance++) {

            for( int nodeID : nodeList ) {

                for( int connectionID : lightNodes.get(nodeID).getConnections() ) {

                    if( distanceMatrix.getOrDefault(connectionID, Integer.MAX_VALUE) > distance ) {
                        distanceMatrix.put(connectionID, distance);
                        newNodeList.add(connectionID);
                    }

                }

            }

            nodeList = newNodeList;
            newNodeList = new ArrayList<>();

        }

        return distanceMatrix;

    }

    private void solvePart1(List<String> input) {

        lightNodes = createLightNodes(input);

        System.out.println("Day 6 Part 1: " + findMiddleNode());

    }

    private void solvePart2(List<String> input) {

        lightNodes = createLightNodes(input);

        List<Integer> cornerNodeIDs = getLightNodesWithLeastConnections();

        Map<Integer, Map<Integer, Integer>> distanceMatrices = new HashMap<>();

        for( int cornerID : cornerNodeIDs ) {

            distanceMatrices.put(cornerID, findDistance(lightNodes.get(cornerID)));

        }

//        get diagonal side length, then divide by 2 to get the distance for the side length of the square
        int sideLength = distanceMatrices.get(cornerNodeIDs.getFirst()).values().stream().mapToInt(Integer::intValue).max().orElse(0) / 2;;

//        for( int a : cornerNodeIDs ) {
//
//            for( int b : cornerNodeIDs ) {
//
//                if( a != b ) {
//
//                    calculateCoordinates()
//
//                }
//
//            }
//
//        }


        System.out.println("Day 6 Part 2: " + findMiddleNode());

    }

    public void day6() {

        long startTime = System.currentTimeMillis();

        List<String> input = FileModule.readFile(filepath);

//        solvePart1(input);

        solvePart2(input);

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 6 - Total Execution Time: %dms\n", (endTime - startTime));
    }

}
