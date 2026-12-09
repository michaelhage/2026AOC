package com.hage.aoc.day9;

public class BoardPosition {

    public final int x;
    public final int y;
    public Trace trace;

    public BoardPosition(int x, int y, Trace trace) {
        this.x = x;
        this.y = y;
        this.trace = trace;
    }

    public boolean isDamaged() {
        return this.trace == Trace.DAMAGED;
    }

    public long calculatePrintTime() {
        return x + y * 1000L + trace.printTime;
    }
}
