package com.hage.aoc.day6;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LightNode {

    private int number;
    private Set<Integer> connections;

    private int distance;
    private int x;
    private int y;

    LightNode(int number) {
        this.number = number;
        connections = new HashSet<>();
        distance = Integer.MAX_VALUE;
        x = -1;
        y = -1;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Set<Integer> getConnections() {
        return connections;
    }

    public void addConnection(int connection) {
        connections.add(connection);
    }

    public void addConnections(List<Integer> connections) {
        this.connections.addAll(connections);
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
