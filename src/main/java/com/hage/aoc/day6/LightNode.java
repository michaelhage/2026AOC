package com.hage.aoc.day6;

import java.util.ArrayList;
import java.util.List;

public class LightNode {

    private int number;
    private List<Integer> connections;

    LightNode(int number) {
        this.number = number;
        connections = new ArrayList<>();
    }

    public int getNumber() {return number;}

    public void setNumber(int number) {this.number = number;}

    public List<Integer> getConnections() {return connections;}

    public void addConnection(int connection) {
        connections.add(connection);
    }

    public void addConnections(List<Integer> connections) {
        this.connections.addAll(connections);
    }

}
