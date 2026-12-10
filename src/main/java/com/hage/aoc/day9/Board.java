package com.hage.aoc.day9;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Board {

    public final int width;
    public final int height;
    public List<List<Node>> nodes;

    public Board(List<String> input) {
        this.width = input.getFirst().length();
        this.height = input.size();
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
