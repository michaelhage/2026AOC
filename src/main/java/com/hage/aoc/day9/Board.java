package com.hage.aoc.day9;

import java.util.*;

public class Board {

    public final int width;
    public final int height;
    public List<List<Node>> nodes;
    private int nonObstructedNodesCount;

    public Board(List<String> input) {
        this.width = input.getFirst().length();
        this.height = input.size();
        this.nonObstructedNodesCount = 0;

        this.nodes = createBoard(input);
        createNeighbors();
    }

    private List<List<Node>> createBoard(List<String> input) {

        List<List<Node>> board = new ArrayList<>();

        for (int y = 0; y < height; y++) {

            List<Node> row = new ArrayList<>();

            String line = input.get(y);

            for(Trace trace : Trace.traceStringReplace()) {
                line = line.replaceAll(
                        String.valueOf(trace.originalCharacter),
                        String.valueOf(trace.character));
            }

            for (int x = 0; x < width; x++) {
                char character = line.charAt(x);
                Trace trace = Trace.getTrace(character);

                nonObstructedNodesCount += trace != Trace.OBSTRUCTION ? 1 : 0;
                row.add(new Node(x, y, trace));
            }

            board.add(row);
        }

        return board;
    }

    private void createNeighbors() {
        for (List<Node> row : nodes) {
            for (Node node : row) {

                node.adjacentNodeUp = node.getAdjacentNode(this, 0, -1);
                node.adjacentNodeDown = node.getAdjacentNode(this, 0, 1);
                node.adjacentNodeLeft = node.getAdjacentNode(this, -1, 0);
                node.adjacentNodeRight = node.getAdjacentNode(this, 1, 0);

            }
        }
    }

    public void fixDamagedNodes(LinkedHashSet<Node> nodesToFix) {

        LinkedHashSet<Node> recheckNodes = new LinkedHashSet<>();

        for(Node node : nodesToFix) {

            if(node.isDamaged()) {

                Set<Trace> possibleTraceReplacement = node.checkPossibleTraceReplacement();

                if(possibleTraceReplacement.size() == 1) {
                    node.trace = possibleTraceReplacement.iterator().next();
//                    set node to immutable if it is no longer damaged in this step
                    node.immutable = true;
                    recheckNodes.addAll(node.getAdjacentDamagedNodes());

                }
            }
        }

        if(!recheckNodes.isEmpty()) {
            fixDamagedNodes(recheckNodes);
        }

    }

    public void fixDamagedNodes() {

        LinkedHashSet<Node> recheckNodes = new LinkedHashSet<>();

        for (List<Node> row : nodes) {

            recheckNodes.addAll(row);
        }


        fixDamagedNodes(recheckNodes);
    }


    private Node checkNextPathNode(LinkedHashSet<Node> path, Node currentNode) {

        Node nextNode1 = currentNode.getAdjacentNode(currentNode.trace.connection1);

        if(!path.contains(nextNode1)) {
            return nextNode1;
        }

        Node nextNode2 = currentNode.getAdjacentNode(currentNode.trace.connection2);
        if(!path.contains(nextNode2)) {
            return nextNode2;
        }

        return null;

    }

    private LinkedHashSet<Node> sublistPath(LinkedHashSet<Node> path, int index) {

        LinkedHashSet<Node> sublist = new LinkedHashSet<>();
        Iterator<Node> iterator = path.iterator();

        System.out.printf("Path Size %d, Path Index %d\n", path.size(), index);

        for(int i = 0; i < index; i++) {

            sublist.add( iterator.next() );

        }

        return sublist;

    }

    public void fixRemainingBoard() {

        LinkedHashSet<Node> path = new LinkedHashSet<>();
        LinkedHashSet<Node> fixedNodes = new LinkedHashSet<>();
        boolean sentBack = false;

        int pathIndex = 0;

//        start at the top left corner of the board and traverse through the board
        Node currentNode = nodes.getFirst().getFirst();

//        checking if the path has reached the end of the board
        loop:
        while( path.size() < nonObstructedNodesCount - 1) {

            System.out.println(this);

            path.add(currentNode);
            currentNode.pathIndex = pathIndex++;

            if(currentNode.immutable) {

                Node nextNode = checkNextPathNode(path, currentNode);

                if(nextNode == null) {

                    sentBack = true;

                    currentNode = fixedNodes.removeLast();
                    path = sublistPath(path, currentNode.pathIndex);
                    pathIndex = currentNode.pathIndex - 1;
                    continue;

                }

                currentNode = nextNode;

                continue;
            }

//            if the current node has been reset, then we do not want to reset the possible traces
            if(!sentBack) {
                currentNode.possibleTraceReplacement = currentNode.checkPossibleTraceReplacement();
//                sentBack = false;
            }

            if(currentNode.possibleTraceReplacement.isEmpty()) {
                sentBack = true;

//                set the mutable node back to damaged
                currentNode.trace = Trace.DAMAGED;

                currentNode = fixedNodes.removeLast();
                path = sublistPath(path, currentNode.pathIndex);
                pathIndex = currentNode.pathIndex - 1;
                continue;
            }
            Iterator<Trace> traceIterator = currentNode.possibleTraceReplacement.iterator();

            while(traceIterator.hasNext()) {

//            change the trace
                currentNode.trace = traceIterator.next();
                traceIterator.remove();

                Node nextNode = checkNextPathNode(path, currentNode);

                if(nextNode == null) {
                    continue;
                }

//                get possible trace replacements for the current node
                fixedNodes.add(currentNode);
                currentNode = nextNode;
                sentBack = false;

                continue loop;
            }

//            send back
            sentBack = true;

//            set the mutable node back to damaged
            currentNode.trace = Trace.DAMAGED;

//            set the current node to the last fixed node
            currentNode = fixedNodes.removeLast();
            path = sublistPath(path, currentNode.pathIndex);
            pathIndex = currentNode.pathIndex - 1;

        }

        System.out.println("Done");

    }

    public long getPrintTime() {

        long printTime = 0L;

        for (List<Node> row : nodes) {
            for (Node node : row) {
                printTime += node.getPrintTime();
            }
        }

        return printTime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (List<Node> row : nodes) {
            for (Node node : row) {
                sb.append(node.trace.character);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
