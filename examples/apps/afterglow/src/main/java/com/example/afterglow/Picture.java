package com.example.afterglow;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.input.FocusPolicy;

import java.util.List;

/**
 * The photo, with each layer's light over it. The stylesheet decides what a layer looks like. This only tells it four
 * numbers: {@code --hue}, {@code --strength}, {@code --mode} and whether the layer is on.
 */
final class Picture extends UIElement {

    Picture(List<Layer> layers) {
        addClass("picture");
        append(Ui.box("photo"));
        for (Layer layer : layers) {
            UIElement drawn = draw(layer.id);
            drawn.addClass("layer");
            append(drawn);
            Runnable follow = () -> {
                drawn.toggleClass("on", layer.isOn());
                drawn.setVariable("--hue", "" + layer.hue());
                drawn.setVariable("--strength", "" + layer.strength());
                drawn.setVariable("--mode", layer.mode());
            };
            layer.onChange.connect(follow);
            follow.run();
        }
        setFocusPolicy(FocusPolicy.CLICK);
        onMouseDown.connect(press -> addClass("original"));
        onMouseUp.connect(press -> removeClass("original"));
        onMouseLeave.connect(left -> removeClass("original"));
    }

    private static UIElement draw(String id) {
        switch (id) {
            case "sign":
                return Ui.box("sign", Ui.text("paloma", "Paloma"), Ui.text("open", "ABIERTO"));
            case "lamps":
                return Ui.box("lamps", Ui.box("ground"), Ui.box("beam"), Ui.box("bulbs"));
            default:
                return Ui.box(id);
        }
    }
}
