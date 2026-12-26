package com.example.afterglow;

import com.crystalgui.ui.dom.UIElement;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The whole window: the picture, and one strip of glass over it. */
public final class EditorPage extends UIElement {

    private final Layer night = new Layer("night", "Night", "multiply", 228, null);
    private final Layer sign = new Layer("sign", "Paloma", "normal", 342, null);
    private final Layer light = new Layer("light", "Sign light", "linear-dodge", 342, sign);
    private final Layer lamps = new Layer("lamps", "Headlights", "linear-dodge", 40, null);
    private final List<Layer> layers = Arrays.asList(night, light, sign, lamps);

    private final Map<Layer, LayerCard> cards = new LinkedHashMap<>();
    private final UIElement stack = Ui.box("stack");
    private final Controls controls = new Controls(this::toggleModes);
    private final ModeList modes = new ModeList(this::toggleModes);
    private final UIElement strip = Ui.box("strip", stack, modes, Ui.box("rule"), controls);
    private Layer chosen;

    public EditorPage() {
        addClass("editor");
        stack.append(Ui.box("card photo-card", Ui.box("small small-photo"), Ui.box("names", Ui.text("what", "Street"), Ui.text("how", "Photo")),
                Ui.button("again", "Start over", this::startOver)));
        for (Layer layer : layers) {
            LayerCard card = new LayerCard(layer, () -> choose(layer));
            cards.put(layer, card);
            stack.append(card);
            layer.onChange.connect(() -> {
                if (layer == chosen) {
                    controls.follow();
                }
            });
        }
        append(new Picture(layers), strip);
        choose(sign);
    }

    private void choose(Layer layer) {
        chosen = layer;
        cards.forEach((each, card) -> card.toggleClass("chosen", each == layer));
        controls.show(layer);
    }

    /** The blend modes take the layers' place in the strip, so nothing new covers the picture. */
    private void toggleModes() {
        boolean open = !strip.hasClass("choosing");
        if (open) {
            modes.open(chosen);
        }
        strip.toggleClass("choosing", open);
        controls.setOpen(open);
    }

    /** Takes the layers off again, the last one first, until only the photo is left. */
    private void startOver() {
        for (int i = 0; i < layers.size(); i++) {
            Layer layer = layers.get(layers.size() - 1 - i);
            document().scheduler().after(this, i * 0.08, () -> layer.setOn(false));
            // Once its light is out, so it never changes colour on the way
            document().scheduler().after(this, 0.55, layer::reset);
        }
        choose(sign);
    }
}
