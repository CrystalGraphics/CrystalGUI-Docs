package com.example.gatefold;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class Album {

    /** The names of its pictures, in assets/gatefold/textures/covers. */
    public final String id;
    public final String title;
    public final String artist;
    public final int year;
    /** The colour the window turns when it's open, and the colour of the words on it. */
    public final String page;
    public final String ink;
    public final List<Song> songs;
    /** The picture behind its songs' words, or null if none of them has any. */
    private Wide wide;

    private Album(String id, String title, String artist, int year, String page, String ink, List<Song> songs) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.year = year;
        this.page = page;
        this.ink = ink;
        this.songs = Collections.unmodifiableList(songs);
        for (Song song : songs) {
            song.album = this;
        }
    }

    /** An album whose songs are written with their length after them, such as "Slack Tide 7:20". */
    static Album of(String id, String title, String artist, int year, String page, String ink, String... songs) {
        List<Song> made = new ArrayList<>();
        for (String song : songs) {
            made.add(song(song));
        }
        return new Album(id, title, artist, year, page, ink, made);
    }

    static Album of(String id, String title, String artist, int year, String page, String ink, Song... songs) {
        return new Album(id, title, artist, year, page, ink, Arrays.asList(songs));
    }

    /**
     * A wider part of the picture that's on the cover.
     *
     * @param width  how many pixels wide the file is
     * @param height how many pixels high it is
     * @param x      where its left edge is on the cover, if the cover is 1 wide. It's below 0 when the picture starts further left
     * @param y      where its top edge is, in the same way
     * @param across how wide it is, in the same way
     */
    Album wide(int width, int height, float x, float y, float across) {
        wide = new Wide(width, height, x, y, across);
        return this;
    }

    Wide wide() {
        return wide;
    }

    static final class Wide {

        final int width;
        final int height;
        final float x;
        final float y;
        final float across;

        private Wide(int width, int height, float x, float y, float across) {
            this.width = width;
            this.height = height;
            this.x = x;
            this.y = y;
            this.across = across;
        }
    }

    static Song song(String written, Song.Line... words) {
        int space = written.lastIndexOf(' ');
        String[] length = written.substring(space + 1).split(":");
        int seconds = Integer.parseInt(length[0]) * 60 + Integer.parseInt(length[1]);
        return new Song(written.substring(0, space), seconds, Arrays.asList(words));
    }

    static Song.Line line(double from, String words) {
        return new Song.Line(from, words);
    }

    public int minutes() {
        int seconds = 0;
        for (Song song : songs) {
            seconds += song.seconds;
        }
        return Math.round(seconds / 60f);
    }
}
