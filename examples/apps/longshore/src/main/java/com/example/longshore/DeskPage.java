package com.example.longshore;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.service.AnchoredPlacement;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.overlay.Tooltip;
import com.crystalgui.widget.text.UIText;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** The whole window: every price on the left, and the chosen good on the right. */
public final class DeskPage extends UIElement {

    private final Market market = new Market();
    private final Map<Good, GoodRow> rows = new LinkedHashMap<>();
    private final Story story = new Story();
    private final UIText clock = Ui.text("", "");
    /** Seconds since midnight in New York. */
    private double time = 11 * 3600 + 42 * 60 + 6;

    public DeskPage() {
        addClass("desk");
        UIElement table = Ui.box("table", Ui.box("row heads", clock, Ui.text("", "30 days"), Ui.text("", "Last"),
                Ui.text("", "Change"), Ui.text("", ""), Ui.text("", "Today\u2019s range"), Ui.text("", "Sold")));
        for (Market.Group group : market.groups) {
            table.append(Ui.text("group", group.name));
            for (Good good : group.goods) {
                GoodRow row = new GoodRow(good, () -> choose(good));
                rows.put(good, row);
                table.append(row);
            }
        }
        // One of them shows at a time
        append(table, story, Ui.classes(light("moon", "Night"), "to-night"), Ui.classes(light("sun", "Day"), "to-day"));
        choose(market.coffee);
        whileConnected(() -> document().scheduler().every(this, this::tick));
    }

    private void choose(Good good) {
        rows.forEach((each, row) -> row.toggleClass("chosen", each == good));
        story.show(good);
    }

    private void tick(double seconds) {
        market.tick(seconds);
        time += seconds;
        int now = (int) time;
        clock.setText(String.format(Locale.ROOT, "Friday 18 December, %d:%02d:%02d", now / 3600, now / 60 % 60, now % 60));
    }

    private Button light(String icon, String name) {
        Button button = Ui.classes(new Button(), "tool").setPreIcon(Ui.icon(icon));
        Tooltip.attach(button, name).setSide(AnchoredPlacement.Side.LEFT);
        button.onPressed.connect(this::changeLight);
        return button;
    }

    private void changeLight() {
        // Two pictures of the page are on the screen meanwhile, and they have to agree
        market.hold(1.6);
        document().startViewTransition(() -> toggleClass("night", !hasClass("night")), "light");
    }
}
