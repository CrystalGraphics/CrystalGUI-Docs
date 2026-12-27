package com.orrery;

import com.crystalgui.application.*;
import com.crystalgui.screen.CgUiScreen;
import com.crystalgui.style.sheet.StyleSheetRegistry;
import com.crystalgui.ui.dom.UIElement;

/** A year on Earth takes six seconds. */
public class Orrery {
    static UIElement sky() {
        UIElement sky = new UIElement().addClass("sky");
        sky.append(new UIElement().addClass("sun"));
        // @orrery is this project, so this is its ui/styles/orrery.css. Save that, and the planets change
        sky.onConnected(() -> sky.document().styles().addStylesheet(StyleSheetRegistry.of("@orrery:orrery")));
        planet(sky, "mercury", 38, 7, 0.24);
        planet(sky, "venus", 57, 12, 0.62);
        planet(sky, "earth", 80, 14, 1);
        planet(sky, "mars", 104, 9, 1.88);
        planet(sky, "jupiter", 138, 31, 11.9);
        return sky;
    }

    public static void main(String[] args) {
        // A new name each time, so you can run it again
        ApplicationKind orrery = ApplicationKind.define("orrery:sky" + System.nanoTime())
                .title("Orrery").window(w -> w.size(420, 420)).content(_ -> sky()).build();
        CgUiScreen.run(() -> {
            ApplicationRegistry apps = ApplicationRuntime.client().applications();
            apps.install(orrery);
            apps.launch(orrery, null);
        });
    }

    /** One planet: how far out it is, how big it is, and how many of our years it takes to go round. */
    static void planet(UIElement sky, String name, int distance, int size, double years) {
        UIElement orbit = new UIElement().addClass("orbit");
        orbit.setVariable("--distance", distance + "px");
        orbit.setVariable("--size", size + "px");
        orbit.setVariable("--year", years * 6 + "s");
        orbit.append(new UIElement().addClass("planet").addClass(name));
        sky.append(orbit);
    }
}
