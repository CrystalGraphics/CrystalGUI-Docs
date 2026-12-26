package com.example.longshore;

import com.crystalgui.core.signal.Signal;

import java.util.Locale;
import java.util.Random;

/** One thing that's bought and sold: its price now, today's low and high, and where it's been for half a year. */
final class Good {

    static final int DAYS = 120;

    /** Its price has just changed. */
    final Signal.Action onPrice = new Signal.Action();
    /** Its photo, and the end of its classes. */
    final String id;
    final String name;
    final String where;
    final String unit;
    /** The price at the end of each day, the oldest first. The last one is today's, so far. */
    final double[] days = new double[DAYS];
    /** How many contracts have changed hands today. */
    int sold;
    double low;
    double high;
    /** Which way its price last went: 1, -1, or 0 if it hasn't moved yet. */
    int went;
    /** What the buyer already has: the day each was bought, then how many contracts, the oldest first. */
    final int[][] held;
    private final int digits;
    /** The smallest amount its market lets the price move by. */
    private final double step;
    /** How many dollars one contract gains when the price goes up by 1. */
    private final double size;

    /**
     * @param step  the smallest amount its market lets the price move by
     * @param size  how many dollars one contract gains when the price goes up by 1
     * @param year  how the last half year went, as a few prices with the same time between them. The last is yesterday's
     * @param rough how much a day strays from that, as a part of the price
     */
    Good(String id, String name, String where, String unit, int digits, double step, double size, int sold, double today, double rough, double... year) {
        this.id = id;
        this.name = name;
        this.where = where;
        this.unit = unit;
        this.digits = digits;
        this.step = step;
        this.size = size;
        this.sold = sold;
        Random chance = new Random(id.hashCode());
        double stray = 0;
        for (int day = 0; day < DAYS - 1; day++) {
            double at = day * (year.length - 1.0) / (DAYS - 2);
            int from = Math.min((int) at, year.length - 2);
            double between = at - from;
            // Eased, so a turn is a curve and not a corner
            double eased = between * between * (3 - 2 * between);
            stray = stray * 0.72 + chance.nextGaussian() * rough;
            double fade = Math.min(1, (DAYS - 2 - day) / 6.0);
            days[day] = onStep((year[from] + (year[from + 1] - year[from]) * eased) * (1 + stray * fade));
        }
        days[DAYS - 1] = today;
        held = new int[2 + chance.nextInt(2)][];
        for (int i = 0; i < held.length; i++) {
            held[i] = new int[]{12 + i * 34 + chance.nextInt(26), 1 + chance.nextInt(14)};
        }
        double before = yesterday();
        low = onStep(Math.min(before, today) * (1 - rough * 0.5));
        high = onStep(Math.max(before, today) * (1 + rough * 0.4));
    }

    private double onStep(double price) {
        return Math.round(price / step) * step;
    }

    double price() {
        return days[DAYS - 1];
    }

    double yesterday() {
        return days[DAYS - 2];
    }

    double change() {
        return price() - yesterday();
    }

    /** One more sale, this many of its market's steps above or below the last. */
    void trade(int steps, int contracts) {
        double price = onStep(price() + steps * step);
        days[DAYS - 1] = price;
        low = Math.min(low, price);
        high = Math.max(high, price);
        sold += contracts;
        went = Integer.signum(steps);
        onPrice.emit();
    }

    /** A price as this good's own market writes it. */
    String write(double price) {
        return String.format(Locale.ROOT, "%,." + digits + "f", price);
    }

    String writeChange() {
        return (change() < 0 ? "\u2212" : "+") + write(Math.abs(change()));
    }

    String writePercent() {
        return percentSince(yesterday());
    }

    /** What this many contracts have gained in dollars since they were bought at this price. */
    double gain(double paid, int contracts) {
        return (price() - paid) * size * contracts;
    }

    private String percentSince(double then) {
        double percent = (price() - then) / then * 100;
        return (percent < 0 ? "\u2212" : "+") + String.format(Locale.ROOT, "%.2f%%", Math.abs(percent));
    }
}
