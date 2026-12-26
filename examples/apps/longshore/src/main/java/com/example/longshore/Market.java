package com.example.longshore;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Everything on the desk, and the sales that move its prices. All of it is made up. */
final class Market {

    /** A few goods that are sold in the same place, under one heading. */
    static final class Group {

        final String name;
        final List<Good> goods;

        Group(String name, Good... goods) {
            this.name = name;
            this.goods = Arrays.asList(goods);
        }
    }

    final Good coffee = new Good("coffee", "Coffee", "New York, March", "US cents a pound", 2, 0.05, 375, 18204, 318.65, 0.011,
            246, 239, 262, 291, 283, 312, 334, 321, 311.20);

    final List<Group> groups = Arrays.asList(
            new Group("From the farm",
                    coffee,
                    new Good("cocoa", "Cocoa", "New York, March", "dollars a tonne", 0, 1, 10, 9871, 5914, 0.014,
                            8420, 8010, 7650, 7120, 6480, 6230, 5790, 6120, 6038),
                    new Good("sugar", "Sugar", "New York, March", "US cents a pound", 2, 0.01, 1120, 41530, 15.02, 0.008,
                            17.4, 16.8, 16.1, 16.6, 15.7, 14.9, 14.4, 14.8, 14.91),
                    new Good("cotton", "Cotton", "New York, March", "US cents a pound", 2, 0.01, 500, 12066, 64.18, 0.006,
                            69.3, 68.1, 66.4, 67.2, 65.8, 64.1, 63.2, 63.9, 64.31),
                    new Good("oranges", "Orange juice", "New York, March", "US cents a pound", 2, 0.05, 150, 743, 171.25, 0.017,
                            288, 274, 241, 252, 219, 187, 162, 158, 166.40)),
            new Group("Grain",
                    new Good("wheat", "Wheat", "Chicago, March", "US cents a bushel", 2, 0.25, 50, 53418, 517.25, 0.007,
                            571, 552, 538, 541, 519, 506, 528, 534, 519.75),
                    new Good("maize", "Maize", "Chicago, March", "US cents a bushel", 2, 0.25, 50, 128340, 447.5, 0.006,
                            402, 398, 411, 419, 431, 426, 438, 441, 443.25),
                    new Good("soybeans", "Soybeans", "Chicago, January", "US cents a bushel", 2, 0.25, 50, 97215, 1052.75, 0.006,
                            1011, 1034, 1022, 1048, 1093, 1126, 1118, 1084, 1061.5),
                    new Good("rice", "Rough rice", "Chicago, January", "dollars a hundredweight", 3, 0.005, 2000, 612, 10.12, 0.008,
                            13.2, 12.6, 12.1, 11.4, 11.0, 10.5, 10.1, 9.9, 10.085)),
            new Group("Metal and timber",
                    new Good("copper", "Copper", "New York, March", "dollars a pound", 4, 0.0005, 25000, 36902, 5.412, 0.008,
                            4.52, 4.61, 4.48, 4.74, 4.97, 5.08, 5.02, 5.27, 5.338),
                    new Good("silver", "Silver", "New York, March", "dollars an ounce", 3, 0.005, 5000, 44187, 58.215, 0.013,
                            36.1, 38.4, 39.2, 43.8, 48.6, 46.9, 50.7, 54.3, 57.09),
                    new Good("gold", "Gold", "New York, February", "dollars an ounce", 1, 0.1, 100, 151766, 4312.6, 0.006,
                            3340, 3390, 3480, 3720, 3990, 4080, 4050, 4190, 4328.4),
                    new Good("lumber", "Lumber", "Chicago, January", "dollars a thousand feet", 1, 0.5, 27.5, 428, 545.5, 0.011,
                            642, 668, 631, 602, 588, 571, 549, 536, 541)));

    private final Random chance = new Random(7);
    private double wait = 1.1;

    /** Lets time go by: about every second, one or two of the goods are sold again. */
    void tick(double seconds) {
        wait -= seconds;
        if (wait > 0) {
            return;
        }
        wait = 0.55 + chance.nextDouble() * 0.7;
        Group group = groups.get(chance.nextInt(groups.size()));
        sell(group.goods.get(chance.nextInt(group.goods.size())));
        if (chance.nextInt(3) == 0) {
            sell(coffee);
        }
    }

    /** Nothing is sold for this many seconds. */
    void hold(double seconds) {
        wait = Math.max(wait, seconds);
    }

    private void sell(Good good) {
        int steps = 1 + chance.nextInt(2);
        good.trade(chance.nextBoolean() ? steps : -steps, 1 + chance.nextInt(24));
    }
}
