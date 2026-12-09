package com.hage.aoc.day9;

public enum Trace {

    HASH('#', 0, 0, 0, 0, 0),
    DAMAGED('.', 0, 0, 0, 0, 0),
    VERTICAL('|', 0, 1, 0, -1, 2),
    HORIZONTAL('-', 1, 0, -1, 0, 3),
    CORNER_F('F', 0, -1, 1, 0, 5),
    CORNER_7('7', 0, -1, -1, 0, 7),
    CORNER_L('L', 0, 1, 1, 0, 11),
    CORNER_J('J', 0, 1, -1, 0, 13);

    public final char character;
    public final int directionX1;
    public final int directionY1;
    public final int directionX2;
    public final int directionY2;
    public final int printTime;

    Trace(char character, int directionX1, int directionY1, int directionX2, int directionY2, int printTime) {
        this.character = character;
        this.directionX1 = directionX1;
        this.directionY1 = directionY1;
        this.directionX2 = directionX2;
        this.directionY2 = directionY2;
        this.printTime = printTime;
    }
}
