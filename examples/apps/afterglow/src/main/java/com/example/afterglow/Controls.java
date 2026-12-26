package com.example.afterglow;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.control.Slider;
import com.crystalgui.widget.text.UIText;

/** What the chosen layer is set to: its colour, how much of it there is, and its blend mode. */
final class Controls extends UIElement {

    private final Slider colour = new Slider().setRange(0, 360);
    private final Slider strength = new Slider().setRange(0, 100);
    private final UIText percent = Ui.text("value", "");
    private final Button mode;
    private final UIText whose = Ui.text("whose", "");
    private Layer layer;
    /** The sliders are showing a layer, and nobody is moving them. */
    private boolean following;

    Controls(Runnable openModes) {
        addClass("controls");
        colour.addClass("colour");
        strength.addClass("strength");
        mode = Ui.classes(new Button(), "field").setPostIcon(Ui.icon("down"));
        mode.onPressed.connect(openModes);
        colour.onValueChanged.connect(value -> {
            if (!following) {
                layer.setHue(value);
            }
        });
        strength.onValueChanged.connect(value -> {
            if (!following) {
                layer.setStrength(value / 100);
            }
        });
        append(Ui.box("line", Ui.text("label", "Color"), Ui.box("rail", Ui.box("hues"), colour)), Ui.box("line", Ui.text("label", "Strength"), strength, percent),
                Ui.box("line", Ui.text("label", "Blend"), mode, whose));
    }

    /** The arrow points at what pressing it does. */
    void setOpen(boolean open) {
        mode.setPostIcon(Ui.icon(open ? "up" : "down"));
    }

    void show(Layer shown) {
        layer = shown;
        whose.setText(shown.name);
        follow();
    }

    void follow() {
        following = true;
        colour.setValue(layer.hue());
        strength.setValue(layer.strength() * 100);
        following = false;
        setVariable("--hue", "" + layer.hue());
        percent.setText(Math.round(layer.strength() * 100) + "%");
        mode.setText(Modes.name(layer.mode()));
    }
}
