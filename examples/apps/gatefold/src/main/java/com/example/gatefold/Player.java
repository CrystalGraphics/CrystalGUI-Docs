package com.example.gatefold;

import com.crystalgui.core.signal.Signal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** What's playing, and what comes next. It knows nothing about the screen, and makes no sound. */
public final class Player {

    /** The song changed. */
    public final Signal.Action onSong = new Signal.Action();
    /** Something in the queue changed, or moved. */
    public final Signal.Action onQueue = new Signal.Action();
    /** It was played, paused, or told to shuffle or repeat. */
    public final Signal.Action onMode = new Signal.Action();

    private final List<Song> next = new ArrayList<>();
    private final List<Song> before = new ArrayList<>();
    private final Random random = new Random();
    private Song song;
    private double at;
    private boolean playing;
    private boolean shuffled;
    private boolean repeats;

    /** Plays a song, then the rest of its album. */
    public void play(Song chosen) {
        remember();
        List<Song> songs = chosen.album().songs;
        next.clear();
        next.addAll(songs.subList(songs.indexOf(chosen) + 1, songs.size()));
        if (shuffled) {
            Collections.shuffle(next, random);
        }
        start(chosen);
        onQueue.emit();
    }

    /** Puts these songs next, instead of the ones that were waiting. */
    public void queue(List<Song> songs) {
        next.clear();
        next.addAll(songs);
        onQueue.emit();
    }

    public void toggle() {
        playing = !playing;
        onMode.emit();
    }

    public void skip() {
        if (next.isEmpty()) {
            return;
        }
        remember();
        start(next.remove(0));
        onQueue.emit();
    }

    /** Back to the start of this song. In its first three seconds, back to the one before. */
    public void back() {
        if (at > 3 || before.isEmpty()) {
            seek(0);
            return;
        }
        next.add(0, song);
        start(before.remove(before.size() - 1));
        onQueue.emit();
    }

    public void seek(double seconds) {
        at = Math.max(0, Math.min(song.seconds, seconds));
    }

    public void toggleShuffle() {
        shuffled = !shuffled;
        if (shuffled) {
            Collections.shuffle(next, random);
            onQueue.emit();
        }
        onMode.emit();
    }

    public void toggleRepeat() {
        repeats = !repeats;
        onMode.emit();
    }

    /** Puts a song somewhere else in the queue. */
    public void move(Song moved, int to) {
        next.remove(moved);
        next.add(Math.max(0, Math.min(next.size(), to)), moved);
        onQueue.emit();
    }

    /** Call this every frame, with the seconds since the last one. */
    public void tick(double seconds) {
        if (!playing) {
            return;
        }
        at += seconds;
        if (at < song.seconds) {
            return;
        }
        if (repeats) {
            at = 0;
        } else if (next.isEmpty()) {
            at = song.seconds;
            toggle();
        } else {
            skip();
        }
    }

    public Song song() {
        return song;
    }

    public List<Song> next() {
        return Collections.unmodifiableList(next);
    }

    public double at() {
        return at;
    }

    public boolean playing() {
        return playing;
    }

    public boolean shuffled() {
        return shuffled;
    }

    public boolean repeats() {
        return repeats;
    }

    private void remember() {
        if (song != null) {
            before.add(song);
        }
    }

    private void start(Song chosen) {
        song = chosen;
        at = 0;
        playing = true;
        onSong.emit();
        onMode.emit();
    }
}
