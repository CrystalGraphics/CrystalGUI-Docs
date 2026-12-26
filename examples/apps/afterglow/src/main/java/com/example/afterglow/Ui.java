package com.example.afterglow;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.service.AnchoredPlacement;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.overlay.Tooltip;
import com.crystalgui.widget.svg.SvgElement;
import com.crystalgui.widget.text.UIText;

/** Short ways to make the elements that every part of the editor uses. */
final class Ui {

    private Ui() {
    }

    /** An element with these classes, with a space between them. */
    static UIElement box(String names, UIElement... inside) {
        UIElement box = classes(new UIElement(), names);
        box.append(inside);
        return box;
    }

    static UIText text(String names, String words) {
        return classes(new UIText(words), names);
    }

    static <T extends UIElement> T classes(T element, String names) {
        for (String name : names.split(" ")) {
            element.addClass(name);
        }
        return element;
    }

    static SvgElement icon(String name) {
        return classes(new SvgElement("afterglow:textures/gui/" + name + ".svg"), "icon");
    }

    /** A button that's only an icon, with its name as a tooltip. */
    static Button button(String icon, String name, Runnable pressed) {
        Button button = classes(new Button(), "tool").setPreIcon(icon(icon));
        Tooltip.attach(button, name).setSide(AnchoredPlacement.Side.TOP);
        button.onPressed.connect(pressed);
        return button;
    }
}
