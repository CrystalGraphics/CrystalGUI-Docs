package com.example.portarden;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/** One line: its way across the city, its stations in order, and the trains on it. */
final class Line {

    /** How long a train waits at a station, in seconds. */
    static final float WAIT = 2.2f;
    /** How round the bends are. */
    private static final float ROUND = 34;

    /** What its classes in the stylesheet end in. */
    final String id;
    final String name;
    final List<Station> stations;
    /** The corners of its way: x, y, x, y... */
    private final float[] corners;
    final List<Train> trains = new ArrayList<>();
    /** How far along the way each station is. The drawing measures them. */
    float[] stops;
    /** When a train that left the first station at 0 gets to each stop: all the way there, then all the way back. */
    private float[] arrivals;
    /** How long there and back takes. */
    float round;

    Line(String id, String name, float[] corners, Station... stations) {
        this.id = id;
        this.name = name;
        this.corners = corners;
        this.stations = Arrays.asList(stations);
        for (Station station : stations) {
            station.lines.add(this);
        }
    }

    /** Its way as a path, with every corner rounded off. */
    String path() {
        StringBuilder path = new StringBuilder(at("M", corners[0], corners[1]));
        for (int i = 2; i < corners.length - 2; i += 2) {
            float x = corners[i];
            float y = corners[i + 1];
            path.append(at("L", x + toward(i, -2, 0), y + toward(i, -2, 1)));
            path.append(at("Q", x, y)).append(at("", x + toward(i, 2, 0), y + toward(i, 2, 1)));
        }
        return path.append(at("L", corners[corners.length - 2], corners[corners.length - 1])).toString();
    }

    /** From corner {@code i}, how far across (0) or down (1) the bend begins, on the way to the corner {@code step} from it. */
    private float toward(int i, int step, int axis) {
        double dx = corners[i + step] - corners[i];
        double dy = corners[i + step + 1] - corners[i + 1];
        return (float) ((axis == 0 ? dx : dy) / Math.hypot(dx, dy) * ROUND);
    }

    private static String at(String command, float x, float y) {
        return String.format(Locale.ROOT, "%s%.2f %.2f ", command, x, y);
    }

    /** Works out the timetable once the stations' places along the way are known. */
    void schedule(float[] stops, int trains) {
        this.stops = stops;
        int count = stops.length;
        arrivals = new float[count * 2 - 1];
        for (int i = 1; i < arrivals.length; i++) {
            int from = i <= count - 1 ? i - 1 : 2 * (count - 1) - i + 1;
            int to = i <= count - 1 ? i : 2 * (count - 1) - i;
            arrivals[i] = arrivals[i - 1] + WAIT + 1.1f + Math.abs(stops[to] - stops[from]) / 46;
        }
        round = arrivals[arrivals.length - 1];
        for (int i = 0; i < trains; i++) {
            this.trains.add(new Train(this, round * i / trains));
        }
    }

    private int stopOf(int leg) {
        return leg < stops.length ? leg : 2 * (stops.length - 1) - leg;
    }

    /** How far along the way a train is, this long after it left the first station. */
    float distanceAt(float time) {
        int leg = 0;
        while (leg < arrivals.length - 2 && arrivals[leg + 1] <= time) {
            leg++;
        }
        float moving = (time - arrivals[leg] - WAIT) / (arrivals[leg + 1] - arrivals[leg] - WAIT);
        float gone = Math.max(0, Math.min(1, moving));
        // Slow out of one station and into the next
        float eased = gone * gone * (3 - 2 * gone);
        float from = stops[stopOf(leg)];
        return from + (stops[stopOf(leg + 1)] - from) * eased;
    }

    /** Seconds until a train that's at {@code time} calls at a station, going out ({@code true}) or coming back. */
    float until(int station, boolean out, float time) {
        int last = stops.length - 1;
        float due = arrivals[out ? station : 2 * last - station];
        // Still at the platform counts as here
        float left = due - time;
        return left < -WAIT + 0.3f ? left + round : left;
    }
}
