package com.example.verso;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.text.UIText;
import org.joml.Vector2f;

/** The whole window: one poem at a time, and a line under it. */
public final class BookPage extends UIElement {

    /** How much bigger a pressed letter gets, which is the scale in the stylesheet. */
    private static final float CLOSER = 8.5f;

    private final UIElement view = Ui.box("view");
    private final UIText poet = Ui.text("poet", "");
    private final UIText when = Ui.text("when", "");
    private final UIText english = Ui.text("english", "");
    private final Button meaning = Ui.classes(new Button("In English"), "meaning");
    private final UIText number = Ui.text("number", "");
    private int open;

    public BookPage() {
        addClass("book");
        meaning.onPressed.connect(() -> toggleClass("translated", !hasClass("translated")));
        append(view, Ui.box("foot", Ui.box("names", poet, when), english, meaning,
                Ui.button("back", "The poem before", () -> turnTo(open - 1)), number, Ui.button("next", "The next poem", () -> turnTo(open + 1))));
        show(0);
    }

    private void turnTo(int page) {
        boolean on = page > open;
        document().startViewTransition(() -> show(Math.floorMod(page, Poem.BOOK.size())), on ? "on" : "back");
    }

    private void show(int page) {
        removeClass("on-" + Poem.BOOK.get(open).id);
        open = page;
        Poem poem = Poem.BOOK.get(page);
        addClass("on-" + poem.id);
        removeClass("translated");
        removeClass("close");
        view.removeAll();
        UIElement words = poem.page();
        words.onMouseDown.connect(press -> comeCloser(words, press.getPosition().x(), press.getPosition().y()));
        view.append(words);
        poet.setText(poem.poet);
        when.setText(poem.when);
        number.setText((page + 1) + " of " + Poem.BOOK.size());
        english.setText(poem.english);
        meaning.toggleClass("none", poem.english.isEmpty());
    }

    /** Brings the letter that was pressed right up close, or goes back to the whole page. */
    private void comeCloser(UIElement words, float x, float y) {
        if (!hasClass("close")) {
            Vector2f spot = view.toLocal(x, y);
            // The spot that stays still while the page grows, so what was pressed ends up in the middle
            words.setVariable("--spot-x", (spot.x * CLOSER - view.box().width() / 2) / (CLOSER - 1) + "px");
            words.setVariable("--spot-y", (spot.y * CLOSER - view.box().height() / 2) / (CLOSER - 1) + "px");
        }
        toggleClass("close", !hasClass("close"));
    }
}
