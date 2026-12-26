package com.example.gatefold;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.input.FocusPolicy;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.scroll.ScrollerView;

import java.util.LinkedHashMap;
import java.util.Map;

/** One album: its cover, flush with the window, and its songs. */
final class AlbumView extends UIElement {

    private final Album album;
    private final Player player;
    private final Map<Song, UIElement> rows = new LinkedHashMap<>();
    private final Button play = new Button();

    AlbumView(Album album, Player player, Runnable close) {
        this.album = album;
        this.player = player;
        addClass("album");
        UIElement art = Ui.cover(album, "large");
        art.addClass("art");

        play.addClass("play");
        play.onPressed.connect(() -> {
            if (isPlayingThis()) {
                player.toggle();
            } else {
                player.play(album.songs.get(0));
            }
        });
        UIElement songs = Ui.box("rows");
        for (Song song : album.songs) {
            UIElement row = Ui.box("row", Ui.text("number", "" + (rows.size() + 1)), WallView.bars(), Ui.text("song", song.title),
                    Ui.text("time", Song.clock(song.seconds)));
            row.setFocusPolicy(FocusPolicy.CLICK);
            row.onMouseDown.connect(press -> player.play(song));
            rows.put(song, row);
            songs.append(row);
        }
        ScrollerView scroller = new ScrollerView();
        scroller.addClass("scroller");
        scroller.append(songs);

        append(art, Ui.box("side", Ui.button("back", "Back to the albums", close), Ui.text("title", album.title), Ui.text("artist", album.artist),
                Ui.box("actions", play, Ui.box("gap"), Ui.text("facts", album.year + ", " + album.minutes() + " min")), scroller));
        whileConnected(() -> player.onMode.connect(this::mark));
        mark();
    }

    private boolean isPlayingThis() {
        return player.song().album() == album;
    }

    private void mark() {
        boolean pause = isPlayingThis() && player.playing();
        play.setText(pause ? "Pause" : "Play");
        play.setPreIcon(Ui.icon(pause ? "pause" : "play"));
        toggleClass("paused", !player.playing());
        rows.forEach((song, row) -> row.toggleClass("current", song == player.song()));
    }
}
