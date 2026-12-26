package com.example.portarden;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.text.UIText;

import java.util.ArrayList;
import java.util.List;

/** The next trains from one station. The rows keep their places while the minutes count down. */
final class Times extends UIElement {

    /** How many of the map's seconds are one minute here, because nobody wants to wait for real. */
    static final float MINUTE = 5;
    /** A train this close, in seconds, is already pulling in. */
    private static final float SOON = 0.8f;

    /** One way a train can leave this station. */
    private static final class Departure {

        Line line;
        int stop;
        boolean out;
        float left;
    }

    final Station station;
    private final List<Departure> departures = new ArrayList<>();
    private final UIElement rows = Ui.box("rows");
    private String shown = "";

    Times(Station station) {
        this.station = station;
        addClass("times");
        append(Ui.text("station-name", station.name), rows);
        for (Line line : station.lines) {
            int stop = line.stations.indexOf(station);
            add(line, stop, true);
            add(line, stop, false);
        }
    }

    private void add(Line line, int stop, boolean out) {
        if (stop == (out ? line.stations.size() - 1 : 0)) {
            return;
        }
        Departure departure = new Departure();
        departure.line = line;
        departure.stop = stop;
        departure.out = out;
        departures.add(departure);
    }

    void follow(double now) {
        for (Departure each : departures) {
            each.left = Float.MAX_VALUE;
            for (Train train : each.line.trains) {
                each.left = Math.min(each.left, each.line.until(each.stop, each.out, train.time(now)));
            }
        }
        departures.sort((a, b) -> Float.compare(a.left, b.left));
        StringBuilder wanted = new StringBuilder();
        for (Departure each : departures) {
            wanted.append(each.line.id).append(each.out).append(minutes(each)).append(' ');
        }
        if (wanted.toString().equals(shown)) {
            return;
        }
        shown = wanted.toString();
        rows.removeAll();
        for (Departure each : departures) {
            Station end = each.line.stations.get(each.out ? each.line.stations.size() - 1 : 0);
            UIText time = Ui.text("time", minutes(each));
            UIElement row = Ui.box("departure of-" + each.line.id, Ui.box("mark"), Ui.text("end", end.name), time);
            row.toggleClass("here", each.left <= SOON);
            rows.append(row);
        }
    }

    private static String minutes(Departure departure) {
        return departure.left <= SOON ? "now" : (int) Math.ceil(departure.left / MINUTE) + " min";
    }
}
