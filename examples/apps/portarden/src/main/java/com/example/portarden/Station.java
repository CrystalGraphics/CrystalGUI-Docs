package com.example.portarden;

import java.util.ArrayList;
import java.util.List;

/** One stop: where it is, where its name goes beside it, and the lines that call there. */
final class Station {

    final String name;
    final float x;
    final float y;
    /** Which side its name is on: {@code n}, {@code e}, {@code s}, {@code w}, or two together, such as {@code ne}. */
    final String side;
    final List<Line> lines = new ArrayList<>();

    Station(String name, float x, float y, String side) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.side = side;
    }
}
