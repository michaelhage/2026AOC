package com.hage.aoc.day9;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public enum Trace {

    OBSTRUCTION('#', '#', 0, 0, 0, 0, 0),
    DAMAGED('.', '.', 0, 0, 0, 0, 0),
    VERTICAL('|', '|', 0, 1, 0, -1, 2),
    HORIZONTAL('-', '-', 1, 0, -1, 0, 3),
    CORNER_TOPRIGHT('┌', 'F', 0, -1, 1, 0, 5),
    CORNER_TOPLEFT('┐', '7', 0, -1, -1, 0, 7),
    CORNER_BOTTOMRIGHT('└', 'L', 0, 1, 1, 0, 11),
    CORNER_BOTTOMLEFT('┘', 'J', 0, 1, -1, 0, 13);

    public final char character;
    public final char originalCharacter;
    public final int directionX1;
    public final int directionY1;
    public final int directionX2;
    public final int directionY2;
    public final int printTime;

    Trace(char character, char originalCharacter, int directionX1, int directionY1, int directionX2, int directionY2, int printTime) {
        this.character = character;
        this.originalCharacter = originalCharacter;
        this.directionX1 = directionX1;
        this.directionY1 = directionY1;
        this.directionX2 = directionX2;
        this.directionY2 = directionY2;
        this.printTime = printTime;
    }

    public static List<Trace> traceStringReplace() {
        return List.of(
                CORNER_TOPRIGHT,
                CORNER_TOPLEFT,
                CORNER_BOTTOMLEFT,
                CORNER_BOTTOMRIGHT
        );
    }

    public static Set<Trace> getTraceReplacement() {
        return new HashSet<>(List.of(
                VERTICAL,
                HORIZONTAL,
                CORNER_TOPRIGHT,
                CORNER_TOPLEFT,
                CORNER_BOTTOMLEFT,
                CORNER_BOTTOMRIGHT
        ));
    }

    public static Trace getTrace(char character) {
        for (Trace trace : Trace.values()) {
            if (trace.character == character) {
                return trace;
            }
        }
        throw new IllegalArgumentException("Unknown trace character: " + character);
    }
}
