package com.example.portarden;

import java.util.Arrays;
import java.util.List;

/** Port Arden, which isn't a real city. Everything's placed on a map 1280 wide and 800 high. */
final class City {

    private final Station central = new Station("Arden Central", 420, 400, "nw");
    private final Station fishmarket = new Station("Fishmarket", 510, 490, "e");
    private final Station bridge = new Station("Bridge Street", 600, 400, "nw");
    private final Station university = new Station("University", 860, 300, "se");
    private final Station arboretum = new Station("Arboretum", 780, 220, "e");
    private final Station opera = new Station("Opera", 420, 540, "se");

    final List<Line> lines = Arrays.asList(
            new Line("coast", "Coast line", new float[]{70, 250, 270, 250, 600, 580, 600, 745},
                    new Station("Quarry Hill", 70, 250, "n"), new Station("Milner Road", 190, 250, "n"),
                    new Station("St Anne\u2019s", 335, 315, "sw"), central, fishmarket,
                    new Station("Old Harbour", 600, 625, "w"), new Station("Saltpans", 600, 685, "w"),
                    new Station("Lighthouse", 600, 745, "w")),
            new Line("cross", "Crosstown", new float[]{45, 400, 726, 400, 826, 300, 1225, 300},
                    new Station("Weaver Fields", 45, 400, "se"), new Station("Tannery", 165, 400, "n"),
                    new Station("Park Gate", 295, 400, "s"), central, bridge, new Station("Eastbank", 690, 400, "se"),
                    university, new Station("Observatory", 985, 300, "n"), new Station("Pinewood", 1105, 300, "n"),
                    new Station("Airport", 1225, 300, "n")),
            new Line("cedar", "Cedar line", new float[]{420, 45, 420, 590, 320, 690, 110, 690},
                    new Station("North Gate", 420, 45, "e"), new Station("The Cedars", 420, 160, "e"),
                    new Station("Museum", 420, 275, "e"), central, opera, new Station("Canal Street", 365, 645, "se"),
                    new Station("Mill End", 235, 690, "s"), new Station("Western Dock", 110, 690, "s")),
            new Line("island", "Island line", new float[]{750, 45, 750, 190, 890, 330, 890, 640},
                    new Station("Highfield", 750, 45, "w"), new Station("Lock Lane", 750, 125, "w"), arboretum, university,
                    new Station("Shipyard", 890, 430, "e"), new Station("Gull Island", 890, 640, "e")),
            new Line("summit", "Summit line", new float[]{55, 540, 460, 540, 955, 45},
                    new Station("Ropewalk", 55, 540, "n"), new Station("Brickfields", 180, 540, "n"),
                    new Station("Cooper\u2019s Yard", 305, 540, "n"), opera, fishmarket, bridge, arboretum,
                    new Station("Reservoir", 875, 125, "e"), new Station("Summit", 955, 45, "e")));

    /** The land, then the island. Everything else is water. */
    static final String LAND = "M-400 -400 H590 C560 -100 520 60 545 170 C565 262 640 300 652 372 C662 430 610 470 640 530 "
            + "C660 572 672 620 664 690 C656 770 690 860 660 1200 H-400 Z "
            + "M650 -400 C622 -100 582 50 606 150 C630 246 686 286 680 362 C676 420 690 462 744 476 C820 506 870 478 930 462 "
            + "C1010 440 1040 480 1110 452 C1180 424 1230 440 1300 404 C1420 350 1500 380 1700 340 V-400 Z "
            + "M820 640 C814 596 856 574 900 580 C952 586 1010 606 1008 650 C1006 698 942 716 892 710 C850 704 824 684 820 640 Z";
}
