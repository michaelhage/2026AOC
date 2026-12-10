package com.hage.aoc.day9;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;

public class Node {

    public final int x;
    public final int y;
    public Trace trace;

    public boolean immutable;
    public int pathIndex;

    public Set<Trace> possibleTraceReplacement;

    public Node adjacentNodeUp;
    public Node adjacentNodeDown;
    public Node adjacentNodeLeft;
    public Node adjacentNodeRight;

    private static final List<BiConsumer<Node, Set<Trace>>> checkMethods = List.of(
            Node::checkAdjacentUpCharacters,
            Node::checkAdjacentDownCharacters,
            Node::checkAdjacentLeftCharacters,
            Node::checkAdjacentRightCharacters
    );

    public Node(int x, int y, Trace trace) {
        this.x = x;
        this.y = y;
        this.trace = trace;

        this.immutable = trace != Trace.DAMAGED;
        this.pathIndex = -1;
    }

    public Node getAdjacentNode(Board board, int dx, int dy) {

        int newX = this.x + dx;
        int newY = this.y + dy;

        if(newX < 0 || newX >= board.width ||
                newY < 0 || newY >= board.height) {
            return null;
        }

        return board.nodes.get(newY).get(newX);

    }

    public boolean isDamaged() {
        return this.trace == Trace.DAMAGED;
    }

    public long getPrintTime() {
        return (1 + y + x * 1000L) * trace.printTime;
    }

    public Node getAdjacentNode(Direction direction) {
        return switch (direction) {
            case UP -> adjacentNodeUp;
            case DOWN -> adjacentNodeDown;
            case LEFT -> adjacentNodeLeft;
            case RIGHT -> adjacentNodeRight;
        };
    }

    public static void checkAdjacentUpCharacters(Node node, Set<Trace> possibleTraceReplacement) {

//            if UP is null or obstructed, remove all trace possibilities that require UP
        if(node.adjacentNodeUp == null) {

            possibleTraceReplacement.remove(Trace.VERTICAL);
            possibleTraceReplacement.remove(Trace.CORNER_BOTTOMLEFT);
            possibleTraceReplacement.remove(Trace.CORNER_BOTTOMRIGHT);
            return;
        }

        switch(node.adjacentNodeUp.trace) {
            case OBSTRUCTION, HORIZONTAL, CORNER_BOTTOMLEFT, CORNER_BOTTOMRIGHT -> {
                possibleTraceReplacement.remove(Trace.VERTICAL);
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMLEFT);
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMRIGHT);
            }
            case VERTICAL, CORNER_TOPLEFT, CORNER_TOPRIGHT -> {
                possibleTraceReplacement.remove(Trace.HORIZONTAL);
                possibleTraceReplacement.remove(Trace.CORNER_TOPLEFT);
                possibleTraceReplacement.remove(Trace.CORNER_TOPRIGHT);
            }
        }

    }

    public static void checkAdjacentDownCharacters(Node node, Set<Trace> possibleTraceReplacement) {

//            if DOWN is null remove all trace possibilities that require UP
        if(node.adjacentNodeDown == null) {

            possibleTraceReplacement.remove(Trace.VERTICAL);
            possibleTraceReplacement.remove(Trace.CORNER_TOPRIGHT);
            possibleTraceReplacement.remove(Trace.CORNER_TOPLEFT);
            return;
        }

        switch(node.adjacentNodeDown.trace) {
            case OBSTRUCTION, HORIZONTAL, CORNER_TOPRIGHT, CORNER_TOPLEFT -> {
                possibleTraceReplacement.remove(Trace.VERTICAL); // |
                possibleTraceReplacement.remove(Trace.CORNER_TOPRIGHT); // ┌
                possibleTraceReplacement.remove(Trace.CORNER_TOPLEFT); // ┐
            }
            case VERTICAL, CORNER_BOTTOMRIGHT, CORNER_BOTTOMLEFT -> {
                possibleTraceReplacement.remove(Trace.HORIZONTAL); // -
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMRIGHT); // └
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMLEFT); // ┘
            }
        }

    }

    public static void checkAdjacentLeftCharacters(Node node, Set<Trace> possibleTraceReplacement) {

//            if LEFT is null remove all trace possibilities that require LEFT
        if(node.adjacentNodeLeft == null) {

            possibleTraceReplacement.remove(Trace.HORIZONTAL);
            possibleTraceReplacement.remove(Trace.CORNER_TOPLEFT);
            possibleTraceReplacement.remove(Trace.CORNER_BOTTOMLEFT);
            return;
        }

        switch(node.adjacentNodeLeft.trace) {
            case OBSTRUCTION, VERTICAL, CORNER_TOPLEFT, CORNER_BOTTOMLEFT -> {
                possibleTraceReplacement.remove(Trace.HORIZONTAL); // -
                possibleTraceReplacement.remove(Trace.CORNER_TOPLEFT); // ┐
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMLEFT); // ┘
            }
            case HORIZONTAL, CORNER_BOTTOMRIGHT, CORNER_TOPRIGHT -> {
                possibleTraceReplacement.remove(Trace.VERTICAL); // |
                possibleTraceReplacement.remove(Trace.CORNER_TOPRIGHT); // ┌
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMRIGHT); // └
            }
        }

    }

    public static void checkAdjacentRightCharacters(Node node, Set<Trace> possibleTraceReplacement) {

//       if RIGHT is null remove all trace possibilities that require LEFT
        if(node.adjacentNodeRight == null) {

            possibleTraceReplacement.remove(Trace.HORIZONTAL);
            possibleTraceReplacement.remove(Trace.CORNER_TOPRIGHT);
            possibleTraceReplacement.remove(Trace.CORNER_BOTTOMRIGHT);
            return;
        }

        switch(node.adjacentNodeRight.trace) {
            case OBSTRUCTION, VERTICAL, CORNER_TOPRIGHT, CORNER_BOTTOMRIGHT -> {
                possibleTraceReplacement.remove(Trace.HORIZONTAL); // -
                possibleTraceReplacement.remove(Trace.CORNER_TOPRIGHT); // ┌
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMRIGHT); // └
            }
            case HORIZONTAL, CORNER_BOTTOMLEFT, CORNER_TOPLEFT -> {
                possibleTraceReplacement.remove(Trace.VERTICAL); // |
                possibleTraceReplacement.remove(Trace.CORNER_TOPLEFT); // ┐
                possibleTraceReplacement.remove(Trace.CORNER_BOTTOMLEFT); // ┘
            }
        }

    }

    public Set<Trace> checkPossibleTraceReplacement() {

        Set<Trace> possibleTraceReplacement = Trace.getTraceReplacement();

        for (BiConsumer<Node, Set<Trace>> checkMethod : checkMethods) {
            checkMethod.accept(this, possibleTraceReplacement);
        }
        return possibleTraceReplacement;
    }

    public List<Node> getAdjacentDamagedNodes() {
        List<Node> adjacentDamagedNodes = new ArrayList<>();

        if (adjacentNodeUp != null && adjacentNodeUp.isDamaged()) {
            adjacentDamagedNodes.add(adjacentNodeUp);
        }
        if (adjacentNodeDown != null && adjacentNodeDown.isDamaged()) {
            adjacentDamagedNodes.add(adjacentNodeDown);
        }
        if (adjacentNodeLeft != null && adjacentNodeLeft.isDamaged()) {
            adjacentDamagedNodes.add(adjacentNodeLeft);
        }
        if (adjacentNodeRight != null && adjacentNodeRight.isDamaged()) {
            adjacentDamagedNodes.add(adjacentNodeRight);
        }

        return adjacentDamagedNodes;
    }

}
