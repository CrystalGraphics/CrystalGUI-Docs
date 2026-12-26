package com.example.gatefold;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.text.UIText;

import java.util.ArrayList;
import java.util.List;

/** The words of the song, as big as its picture. The line being sung stays in one place, and the rest move past it. */
final class WordsView extends UIElement {

    private final Player player;
    private final UIElement lines = Ui.box("lines");
    private final List<UIText> shown = new ArrayList<>();
    private int now = Integer.MIN_VALUE;

    WordsView(Player player, Runnable close) {
        this.player = player;
        addClass("words");
        UIElement photo = Ui.box("photo");
        Ui.photo(photo, player.song().album());
        append(photo, Ui.button("back", "Close the words", close), Ui.box("window", lines));
        for (Song.Line line : player.song().words) {
            UIText text = Ui.text("line", line.words);
            shown.add(text);
            lines.append(text);
        }
        follow();
        whileConnected(() -> document().scheduler().every(this, seconds -> follow()));
    }

    private void follow() {
        int line = player.song().lineAt(player.at());
        if (line == now) {
            return;
        }
        now = line;
        lines.setVariable("--line", "" + line);
        for (int i = 0; i < shown.size(); i++) {
            UIText text = shown.get(i);
            text.toggleClass("sung", i == line);
            text.toggleClass("before", i == line - 1);
            text.toggleClass("after", i == line + 1);
        }
    }
}
