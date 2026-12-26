package com.example.portarden;

/** One train. It goes to the end of its line and back for ever, so where it is only depends on the time. */
final class Train {

    final Line line;
    private final float head;

    Train(Line line, float head) {
        this.line = line;
        this.head = head;
    }

    /** How far through its journey there and back it is, in seconds. */
    float time(double now) {
        return (float) ((now + head) % line.round);
    }
}
