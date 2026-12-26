package com.example.longshore;

import com.crystalgraphics.svg.element.SvgShape;
import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.svg.SvgElement;

import java.util.Locale;

/** Some days' prices, drawn as a line. Its height is always from the lowest of them to the highest. */
final class Line extends UIElement {

    private final double wide;
    private final double tall;
    /** What it's drawn in, for anything else that belongs on it. */
    final SvgElement drawing;
    private final SvgShape under;
    private final SvgShape line = SvgShape.path("M0 0").addClass("line");
    private double[] days = new double[0];
    private int first;
    double low;
    double high;

    Line(int wide, int tall, boolean filled) {
        this.wide = wide;
        this.tall = tall;
        drawing = new SvgElement().viewBox(0, 0, wide, tall);
        under = filled ? SvgShape.path("M0 0").addClass("under") : null;
        if (filled) {
            drawing.append(under);
        }
        drawing.append(line);
        append(drawing);
    }

    /** Draws the last {@code count} of the days. */
    void show(double[] days, int count) {
        show(days, count, Double.MAX_VALUE, -Double.MAX_VALUE);
    }

    /** Draws the last {@code count} of the days, with room for today's low and high too. */
    void show(double[] days, int count, double todayLow, double todayHigh) {
        this.days = days;
        first = days.length - count;
        low = todayLow;
        high = todayHigh;
        for (int day = first; day < days.length; day++) {
            low = Math.min(low, days[day]);
            high = Math.max(high, days[day]);
        }
        StringBuilder path = new StringBuilder();
        for (int day = first; day < days.length; day++) {
            path.append(day == first ? "M" : "L").append(String.format(Locale.ROOT, "%.2f %.2f ", x(day), y(days[day])));
        }
        line.d(path.toString());
        if (under != null) {
            under.d(path + "L" + wide + " " + tall + " L0 " + tall + " Z");
        }
    }

    double x(int day) {
        return (day - first) * wide / (days.length - 1 - first);
    }

    double y(double price) {
        return tall - 2 - (price - low) / Math.max(1e-9, high - low) * (tall - 4);
    }

    /** The day nearest to this far across, where 0 is the left edge and 1 is the right. */
    int dayAt(double across) {
        int count = days.length - first;
        return first + Math.max(0, Math.min(count - 1, (int) Math.round(across * (count - 1))));
    }
}
