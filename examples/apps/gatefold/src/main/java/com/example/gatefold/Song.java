package com.example.gatefold;

import java.util.Collections;
import java.util.List;

public final class Song {

    public final String title;
    public final int seconds;
    /** Its words, in the order they're sung. Most songs have none. */
    public final List<Line> words;
    /** The album it's on, which sets this when it's made. */
    Album album;

    Song(String title, int seconds, List<Line> words) {
        this.title = title;
        this.seconds = seconds;
        this.words = Collections.unmodifiableList(words);
    }

    public Album album() {
        return album;
    }

    /** Which line is being sung this many seconds in, or -1 before the first. */
    public int lineAt(double at) {
        int line = -1;
        while (line + 1 < words.size() && words.get(line + 1).from <= at) {
            line++;
        }
        return line;
    }

    /** Seconds as minutes and seconds, such as 3:07. */
    public static String clock(double seconds) {
        int whole = (int) seconds;
        return whole / 60 + ":" + (whole % 60 < 10 ? "0" : "") + whole % 60;
    }

    /** A line of a song, and when it starts. */
    public static final class Line {

        public final double from;
        public final String words;

        Line(double from, String words) {
            this.from = from;
            this.words = words;
        }
    }
}
