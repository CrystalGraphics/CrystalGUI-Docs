package com.example.gatefold;

import com.crystalgui.ui.box.Box;
import com.crystalgui.ui.dom.UIElement;

import org.joml.Vector2f;

/** The whole window: one view at a time, with the bar under it and the queue over it. */
public final class PlayerPage extends UIElement {

    private final Player player = Records.lastNight();
    private final UIElement view = Ui.box("view");
    private final QueueDrawer queue = new QueueDrawer(player);
    private final WallView wall = new WallView(player, this::open);
    /** The album that's open, or null on the wall. */
    private Album album;
    private boolean words;

    public PlayerPage() {
        addClass("page");
        append(view, new PlayerBar(player, queue, this::toggleWords), queue);
        view.append(wall);
        recolour();
        player.onSong.connect(this::songChanged);
        whileConnected(() -> document().scheduler().every(this, seconds -> player.tick(seconds)));
    }

    /** Opens an album: its cover flies to its place, and its colour spreads out from where the cover was. */
    private void open(Album chosen, UIElement cover) {
        wall.markLast(chosen);
        floodFrom(cover);
        wall.addClass("leaving");
        document().startViewTransition(() -> {
            wall.removeClass("leaving");
            album = chosen;
            show(new AlbumView(chosen, player, this::close));
        }, "open");
    }

    private void close() {
        document().startViewTransition(() -> {
            album = null;
            show(wall);
        }, "close");
    }

    private void toggleWords() {
        // Only the open album's own cover can grow into the picture. Any other fades, as from one song's words to the next's
        boolean own = album != null && album == player.song().album();
        if (own) {
            lineUp(album.wide());
        }
        document().startViewTransition(() -> {
            words = !words;
            show(words ? new WordsView(player, this::toggleWords) : album == null ? wall : new AlbumView(album, player, this::close));
        }, !own ? "next" : words ? "hush" : "words");
    }

    private void show(UIElement shown) {
        view.removeAll();
        view.append(shown);
        toggleClass("singing", words);
        recolour();
    }

    /** The words follow the song. If the new one has none, they close. */
    private void songChanged() {
        if (!words) {
            recolour();
        } else if (player.song().words.isEmpty()) {
            toggleWords();
        } else {
            document().startViewTransition(() -> show(new WordsView(player, this::toggleWords)), "next");
        }
    }

    /**
     * The window's colours come from the album that's open. On the wall, they come from the one that's playing, and over a
     * song's words everything is light, because its picture is darkened.
     */
    private void recolour() {
        if (words) {
            setVariable("--page", "#0c0b0a");
            setVariable("--ink", "#f6efe4");
            return;
        }
        Album from = album == null ? player.song().album() : album;
        setVariable("--page", from.page);
        setVariable("--ink", from.ink);
    }

    /**
     * Tells the stylesheet where the wide picture has to be to lie exactly over the cover, and where the cover has to be to
     * lie exactly over the wide picture. The stylesheet draws the wide one with {@code 60% 50% / cover}.
     */
    private void lineUp(Album.Wide wide) {
        float width = box().width();
        float height = box().height();
        float art = view.box().height();
        float drawn = Math.max(width / wide.width, height / wide.height);
        float scale = wide.across * art / (wide.width * drawn);
        float x = wide.x * art - (width - wide.width * drawn) * 0.6f * scale;
        float y = wide.y * art - (height - wide.height * drawn) * 0.5f * scale;
        document().setVariable("--art-size", art + "px");
        document().setVariable("--photo-width", width + "px");
        document().setVariable("--photo-height", height + "px");
        document().setVariable("--photo-x", x + "px");
        document().setVariable("--photo-y", y + "px");
        document().setVariable("--photo-scale", "" + scale);
        document().setVariable("--art-x", -x / scale + "px");
        document().setVariable("--art-y", -y / scale + "px");
        document().setVariable("--art-scale", "" + 1 / scale);
    }

    /** Tells the stylesheet where the flood starts. */
    private void floodFrom(UIElement cover) {
        Vector2f centre = Box.centreIn(cover.box(), document().box());
        document().setVariable("--flood-x", centre.x + "px");
        document().setVariable("--flood-y", centre.y + "px");
    }
}
