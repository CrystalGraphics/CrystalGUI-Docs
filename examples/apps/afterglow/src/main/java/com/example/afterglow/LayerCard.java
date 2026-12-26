package com.example.afterglow;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.input.FocusPolicy;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.text.UIText;

/** One layer in the strip: a small picture of it, its name and blend mode, and the eye that shows and hides it. */
final class LayerCard extends UIElement {

    private final Layer layer;
    private final UIText mode = Ui.text("how", "");
    private final Button eye;

    LayerCard(Layer layer, Runnable choose) {
        this.layer = layer;
        addClass("card");
        eye = Ui.button("hidden", "Show or hide", () -> layer.setOn(!layer.isOn()));
        eye.addClass("eye");
        UIElement small = Ui.box("small small-" + layer.id);
        if (layer.id.equals("sign")) {
            small.append(Ui.text("", "Paloma"));
        }
        if (layer.sharesColour()) {
            small.append(Ui.box("shared", Ui.icon("link")));
        }
        append(small, Ui.box("names", Ui.text("what", layer.name), mode), eye);
        setFocusPolicy(FocusPolicy.CLICK);
        onMouseDown.connect(press -> choose.run());
        layer.onChange.connect(this::follow);
        follow();
    }

    private void follow() {
        toggleClass("off", !layer.isOn());
        setVariable("--hue", "" + layer.hue());
        mode.setText(Modes.name(layer.mode()));
        eye.setPreIcon(Ui.icon(layer.isOn() ? "eye" : "hidden"));
    }
}
