package com.example.gatefold;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.input.FocusPolicy;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.control.TextField;
import com.crystalgui.widget.scroll.ScrollerView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Every album, edge to edge. */
final class WallView extends UIElement {

    /** What a cover does when it's pressed. */
    interface Opener {

        void open(Album album, UIElement cover);
    }

    private static final String[] ORDERS = {"Recently added", "By artist", "By year"};

    private final Player player;
    private final UIElement grid = Ui.box("grid");
    private final Map<Album, UIElement> tiles = new LinkedHashMap<>();
    private int order;

    WallView(Player player, Opener opener) {
        this.player = player;
        addClass("wall");
        for (Album album : Records.ALL) {
            tiles.put(album, tile(album, opener));
        }
        tiles.values().forEach(grid::append);

        TextField search = new TextField().setPlaceholder("Search").setPlaceholderShownUnfocused(true);
        search.addClass("search");
        search.onTextChanged.connect(this::find);
        Button sort = new Button(ORDERS[0]);
        sort.addClass("sort");
        sort.onPressed.connect(() -> document().startViewTransition(() -> {
            order = (order + 1) % ORDERS.length;
            sort.setText(ORDERS[order]);
            sort();
        }, "sort"));

        ScrollerView scroller = new ScrollerView();
        scroller.addClass("scroller");
        scroller.append(grid);
        append(Ui.box("top", Ui.text("name", "Albums"), Ui.text("count", "" + Records.ALL.size()), Ui.box("gap"), sort,
                Ui.box("find", Ui.icon("search"), search)), scroller);
        whileConnected(() -> {
            markPlaying();
            return player.onMode.connect(this::markPlaying);
        });
    }

    private UIElement tile(Album album, Opener opener) {
        UIElement cover = Ui.cover(album, "medium");
        UIElement play = Ui.box("go", Ui.icon("play"), Ui.icon("pause"));
        UIElement tile = Ui.box("tile", cover, Ui.box("over", Ui.box("names", Ui.text("song", album.title), Ui.text("by", album.artist)), play),
                Ui.box("on", bars()));
        tile.setFocusPolicy(FocusPolicy.CLICK);
        play.onMouseDown.connect(press -> {
            press.stopPropagation();
            if (player.song().album() == album) {
                player.toggle();
            } else {
                player.play(album.songs.get(0));
            }
        });
        tile.onMouseDown.connect(press -> opener.open(album, cover));
        return tile;
    }

    static UIElement bars() {
        return Ui.box("bars", Ui.box("bar-1"), Ui.box("bar-2"), Ui.box("bar-3"));
    }

    /** Gives one cover the class that joins it to the open album's cover. */
    void markLast(Album last) {
        tiles.forEach((album, tile) -> tile.toggleClass("last", album == last));
    }

    private void markPlaying() {
        tiles.forEach((album, tile) -> tile.toggleClass("playing", player.playing() && player.song().album() == album));
    }

    private void sort() {
        markLast(null);
        List<Album> albums = new ArrayList<>(Records.ALL);
        if (order == 1) {
            albums.sort(Comparator.comparing(album -> album.artist));
        } else if (order == 2) {
            albums.sort(Comparator.comparing(album -> -album.year));
        }
        for (Album album : albums) {
            grid.append(tiles.get(album));
        }
    }

    private void find(String words) {
        String wanted = words.trim().toLowerCase();
        tiles.forEach((album, tile) -> tile.toggleClass("away",
                !album.title.toLowerCase().contains(wanted) && !album.artist.toLowerCase().contains(wanted)));
    }
}
