package com.hage.aoc.day9;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public enum Trace {

    OBSTRUCTION('#', '#', null, null, 0),
    DAMAGED('.', '.', null, null, 0),
    VERTICAL('|', '|', Direction.UP, Direction.DOWN, 2),
    HORIZONTAL('-', '-', Direction.LEFT, Direction.RIGHT, 3),
    CORNER_TOPRIGHT('┌', 'F', Direction.DOWN, Direction.RIGHT, 5),
    CORNER_TOPLEFT('┐', '7', Direction.DOWN, Direction.LEFT, 7),
    CORNER_BOTTOMRIGHT('└', 'L', Direction.UP, Direction.RIGHT, 11),
    CORNER_BOTTOMLEFT('┘', 'J', Direction.UP, Direction.LEFT, 13);

    public final char character;
    public final char originalCharacter;
    public final Direction connection1;
    public final Direction connection2;
    public final int printTime;

    Trace(char character, char originalCharacter, Direction connection1, Direction connection2, int printTime) {
        this.character = character;
        this.originalCharacter = originalCharacter;
        this.connection1 = connection1;
        this.connection2 = connection2;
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
