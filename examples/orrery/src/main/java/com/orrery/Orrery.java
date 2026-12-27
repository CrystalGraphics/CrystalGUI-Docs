package com.orrery;

import com.crystalgui.application.ApplicationKind;
import com.crystalgui.ui.dom.UIElement;

/** A little solar system that keeps time. A year on Earth takes six seconds. */
public class Orrery {
    public static final ApplicationKind APP = ApplicationKind.define("orrery:sky")
            .sheet("@orrery:orrery")        // this project's ui/styles/orrery.css
            .icon("@orrery:orrery")         // its ui/icons/orrery.svg
            .title("Orrery")
            .window(w -> w.size(420, 420))
            .routes(r -> r.page("main", _ -> sky()))
            .start("main")
            .build();

    public static void main(String[] args) {
        APP.run();
    }

    static UIElement sky() {
        UIElement sky = new UIElement().addClass("sky");
        sky.append(new UIElement().addClass("sun"));
        planet(sky, "mercury", 38, 7, 0.24);
        planet(sky, "venus", 57, 12, 0.62);
        planet(sky, "earth", 80, 14, 1);
        planet(sky, "mars", 104, 9, 1.88);
        planet(sky, "jupiter", 138, 31, 11.9);
        return sky;
    }

    /** One planet: how far out it is and how big, in the stylesheet's units, and how many of our years it takes to go round. */
    static void planet(UIElement sky, String name, int distance, int size, double years) {
        UIElement orbit = new UIElement().addClass("orbit");
        orbit.setVariable("--distance", String.valueOf(distance));
        orbit.setVariable("--size", String.valueOf(size));
        orbit.setVariable("--year", years * 6 + "s");
        orbit.append(new UIElement().addClass("planet").addClass(name));
        sky.append(orbit);
    }
}
