package com.example.portarden;

import com.crystalgraphics.svg.SvgNode;
import com.crystalgraphics.svg.element.SvgShape;
import com.crystalgraphics.svg.element.SvgText;
import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.text.UIText;
import com.crystalgui.widget.svg.SvgElement;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** The whole window: the city, its trains, and the times at the station that was pressed. */
public final class MapPage extends UIElement {

    private static final float WIDE = 1280;
    private static final float TALL = 800;
    /** How much closer a pressed station comes. */
    private static final float CLOSER = 2.1f;

    private final City city = new City();
    private final SvgElement map = new SvgElement().viewBox(0, 0, WIDE, TALL);
    /** How long a train is drawn, which is the dash in the stylesheet. */
    private static final float TRAIN = 19;
    /** The clock when the app opens, in minutes since midnight. */
    private static final int OPENED = 22 * 60 + 47;

    private final Map<Train, SvgShape[]> trains = new LinkedHashMap<>();
    private final Map<Station, SvgShape> rings = new LinkedHashMap<>();
    private double now = 24.2;
    private Times times;
    private final UIText clock = Ui.text("clock", "");

    /** What a pressed station brings closer: the station and the water or streets round it. Nobody sees it. */
    private final SvgShape near = SvgShape.rect(0, 0, WIDE / CLOSER, TALL / CLOSER);

    public MapPage() {
        addClass("city");
        map.addClass("map");
        map.append(SvgShape.path(City.LAND).addClass("land"));
        for (Line line : city.lines) {
            map.append(SvgShape.path(line.path()).addClass("way").addClass("of-" + line.id).id("way-" + line.id));
            measure(line);
        }
        Set<Station> stations = new LinkedHashSet<>();
        city.lines.forEach(line -> stations.addAll(line.stations));
        for (Station station : stations) {
            boolean change = station.lines.size() > 1;
            SvgShape ring = SvgShape.circle(station.x, station.y, change ? 9 : 6);
            rings.put(station, ring);
            map.append(of(station, ring.addClass(change ? "change" : "stop")));
            map.onClick(ring, () -> open(station));
        }
        for (Line line : city.lines) {
            for (Train train : line.trains) {
                SvgShape[] shapes = {dash(line, "edge"), dash(line, "train")};
                trains.put(train, shapes);
                map.append(shapes[0]);
                map.append(shapes[1]);
            }
        }
        for (Station station : stations) {
            map.append(of(station, name(station, station.lines.size() > 1)));
        }
        map.append(near.addClass("near-it"));
        map.playersCanZoom(true);
        append(map, Ui.box("title", Ui.text("city-name", "Port Arden"), clock), legend());
        whileConnected(() -> document().scheduler().every(this, this::tick));
    }

    private static SvgShape dash(Line line, String name) {
        return SvgShape.path(line.path()).addClass(name).addClass("of-" + line.id);
    }

    /** Everything a line owns has its class, so the stylesheet can bring that line forward. */
    private static <T extends SvgNode> T of(Station station, T node) {
        for (Line line : station.lines) {
            node.addClass("of-" + line.id);
        }
        return node;
    }

    /** Finds how far along the line each station is, by looking for the nearest place to it. */
    private void measure(Line line) {
        String way = "way-" + line.id;
        float length = map.lengthOf(way);
        float[] stops = new float[line.stations.size()];
        for (int i = 0; i < stops.length; i++) {
            Station station = line.stations.get(i);
            double nearest = Double.MAX_VALUE;
            for (float along = 0; along <= length; along += 2) {
                double away = Math.hypot(map.pointAt(way, along).x() - station.x, map.pointAt(way, along).y() - station.y);
                if (away < nearest) {
                    nearest = away;
                    stops[i] = along;
                }
            }
        }
        line.schedule(stops, stops.length > 7 ? 4 : 3);
    }

    private static SvgText name(Station station, boolean change) {
        float away = change ? 18 : 15;
        float x = station.x;
        float y = station.y + 5;
        boolean slanted = station.side.length() == 2;
        if (station.side.contains("n")) {
            y -= slanted ? 13 : away + 5;
        }
        if (station.side.contains("s")) {
            y += slanted ? change ? 18 : 13 : away + 5;
        }
        if (station.side.contains("e")) {
            x += slanted ? change ? 17 : 11 : away;
        }
        if (station.side.contains("w")) {
            x -= slanted ? change ? 15 : 11 : away;
        }
        String hangs = station.side.contains("e") ? "after" : station.side.contains("w") ? "before" : "centred";
        SvgText name = SvgText.text(station.name).at(x, y);
        name.addClass("name").addClass(hangs);
        if (change) {
            name.addClass("big");
        }
        return name;
    }

    private UIElement legend() {
        UIElement legend = Ui.box("legend");
        for (Line line : city.lines) {
            legend.append(Ui.box("entry of-" + line.id, Ui.box("mark"), Ui.text("", line.name)));
        }
        return legend;
    }

    /** Glides in to a station and opens its times. Pressing it again goes back out to the whole city. */
    private void open(Station station) {
        boolean leaving = times != null && times.station == station;
        if (times != null) {
            remove(times);
            times = null;
        }
        rings.values().forEach(ring -> ring.removeClass("open"));
        if (leaving) {
            map.showAll();
            removeClass("near");
            return;
        }
        rings.get(station).addClass("open");
        times = new Times(station);
        times.follow(now);
        append(times);
        addClass("near");
        // Down and to the left, so its times have room
        near.x(station.x - WIDE / CLOSER * 0.36f).y(station.y - TALL / CLOSER * 0.62f);
        map.zoomTo(near);
    }

    private void tick(double seconds) {
        now += seconds;
        // Each train is a short dash of its line, so it goes round every bend with it
        trains.forEach((train, shapes) -> {
            float middle = train.line.distanceAt(train.time(now));
            float end = train.line.stops[train.line.stops.length - 1] - TRAIN;
            float back = Math.max(0, Math.min(end, middle - TRAIN / 2));
            for (SvgShape shape : shapes) {
                shape.inlineStyle("stroke-dashoffset: " + -back + "px");
            }
        });
        int minutes = OPENED + (int) (now / Times.MINUTE);
        clock.setText(String.format(Locale.ROOT, "%d:%02d", minutes / 60 % 24, minutes % 60));
        if (times != null) {
            times.follow(now);
        }
    }
}
