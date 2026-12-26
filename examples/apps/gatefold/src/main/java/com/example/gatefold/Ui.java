package com.example.gatefold;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.service.AnchoredPlacement;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.overlay.Tooltip;
import com.crystalgui.widget.svg.SvgElement;
import com.crystalgui.widget.text.UIText;

/** Short ways to make the elements that every part of the player uses. */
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
        return classes(new UIText(words.replace('\'', '’')), names);
    }

    private static <T extends UIElement> T classes(T element, String names) {
        for (String name : names.split(" ")) {
            element.addClass(name);
        }
        return element;
    }

    static SvgElement icon(String name) {
        SvgElement icon = new SvgElement("gatefold:textures/gui/" + name + ".svg");
        icon.addClass("icon");
        return icon;
    }

    /** A button that's only an icon, with its name as a tooltip. */
    static Button button(String icon, String name, Runnable pressed) {
        Button button = new Button().setPreIcon(icon(icon));
        button.addClass("tool");
        Tooltip.attach(button, name).setSide(AnchoredPlacement.Side.TOP);
        button.onPressed.connect(pressed);
        return button;
    }

    /** Fills an element with the wide picture behind an album's words. */
    static void photo(UIElement element, Album album) {
        element.setVariable("--photo", "image(\"gatefold:textures/covers/wide/" + album.id + ".jpg\")");
    }

    /** An album's cover. Its size is "large", "medium" or "small". */
    static UIElement cover(Album album, String size) {
        UIElement cover = box("cover");
        cover.setVariable("--cover", "image(\"gatefold:textures/covers/" + size + "/" + album.id + ".jpg\")");
        return cover;
    }
}
