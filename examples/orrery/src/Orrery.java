import com.crystalgui.application.*;
import com.crystalgui.screen.CgUiScreen;
import com.crystalgui.style.sheet.StyleSheet;
import com.crystalgui.ui.dom.UIElement;

/** A little solar system. A year on Earth takes six seconds. */
public class Orrery {
    static UIElement sky() {
        UIElement sky = new UIElement().addClass("sky");
        sky.append(new UIElement().addClass("sun"));
        sky.onConnected(() -> sky.document().styles().addStylesheet(StyleSheet.parse(CSS)));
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
                .title("Orrery").window(w -> w.size(440, 440)).content(_ -> sky()).build();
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

    static final String CSS = """
            .sky { width: 100%; height: 100%; overflow: hidden;
                background: radial-gradient(circle at 50% 50%, #2a1c3d, #0a0d1c 62%); }
            .sun, .orbit { position: absolute; left: 50%; top: 50%; border-radius: 50%; }
            .sun { width: 42px; height: 42px; margin: -21px 0 0 -21px;
                background: radial-gradient(circle, #fff6d8, #ffc24a 55%, #ff8a1f);
                box-shadow: 0 0 24px #ffb03a, 0 0 70px #ff7a1899; }
            .orbit { width: calc(var(--distance) * 2); height: calc(var(--distance) * 2);
                margin: calc(var(--distance) * -1) 0 0 calc(var(--distance) * -1);
                border: 1px solid #ffffff1f; animation: year var(--year) linear infinite; }
            .planet { position: absolute; left: 100%; top: 50%; width: var(--size); height: var(--size);
                margin: calc(var(--size) / -2) 0 0 calc(var(--size) / -2); border-radius: 50%; }
            @keyframes year { to { rotate: 360deg; } }
            .mercury { background: linear-gradient(90deg, #d9c8b4, #5e5148); }
            .venus { background: linear-gradient(90deg, #ffe9bd, #b87a34); }
            .earth { background: linear-gradient(90deg, #8fd6ff, #2a63c9 55%, #14265c); }
            .mars { background: linear-gradient(90deg, #ffab7d, #8a2f17); }
            .jupiter { background: linear-gradient(90deg, #f7dfc0, #c98f5e 55%, #5b3a26); }
            .saturn { background: linear-gradient(90deg, #ffeebd, #c9a35c 55%, #5e4826);
                outline: 2px solid #e8cf97aa; outline-offset: 4px; }
            """;
}
