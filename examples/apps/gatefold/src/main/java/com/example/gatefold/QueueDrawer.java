package com.example.gatefold;

import com.crystalgraphics.easing.CgSpringEasing;
import com.crystalgui.style.animation.AnimationTimeline;
import com.crystalgui.style.animation.DrivenTimeline;
import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.ui.service.Drag;
import com.crystalgui.widget.scroll.ScrollerView;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/** The songs that play next. Drag one to move it, and throw the drawer to the right to shut it. */
final class QueueDrawer extends UIElement {

    /** How wide the drawer is, and how high a song in it is. The stylesheet has the same numbers. */
    private static final int WIDTH = 568;
    private static final int ROW = 60;

    private final Player player;
    private final UIElement now = Ui.box("now-playing");
    private final UIElement list = Ui.box("list");
    private final Map<Song, UIElement> rows = new HashMap<>();
    /** How far it's open, from 0 to 1. */
    private final DrivenTimeline open = new DrivenTimeline(this);

    QueueDrawer(Player player) {
        this.player = player;
        addClass("drawer");
        UIElement head = Ui.box("head", Ui.text("heading", "Now playing"), Ui.box("gap"), Ui.button("close", "Close", this::toggle));
        ScrollerView scroller = new ScrollerView();
        scroller.addClass("scroller");
        scroller.append(list);
        append(head, now, Ui.text("heading next-up", "Next up"), scroller);
        DrivenTimeline.publish(this, "--queue", open);
        open.followDrag(head, AnimationTimeline.Axis.X, -WIDTH);
        player.onQueue.connect(this::place);
        player.onSong.connect(this::songChanged);
        place();
        songChanged();
    }

    void toggle() {
        open.animateTo(isPulledOut() ? 0 : 1, CgSpringEasing.physics(1, 260, 32, 0));
    }

    boolean isPulledOut() {
        return open.at() >= 0.5f;
    }

    private void songChanged() {
        now.removeAll();
        now.append(cells(player.song()));
    }

    /** Gives each song its place, from 0 at the top, and lets go of the ones that aren't waiting any more. */
    private void place() {
        for (Iterator<Map.Entry<Song, UIElement>> each = rows.entrySet().iterator(); each.hasNext(); ) {
            Map.Entry<Song, UIElement> row = each.next();
            if (!player.next().contains(row.getKey())) {
                row.getValue().removeSelf();
                each.remove();
            }
        }
        int place = 0;
        for (Song song : player.next()) {
            UIElement row = rows.get(song);
            if (row == null) {
                row = row(song);
                rows.put(song, row);
                list.append(row);
            }
            row.setVariable("--place", "" + place++);
        }
        list.setVariable("--songs", "" + place);
    }

    private UIElement row(Song song) {
        UIElement row = Ui.box("queued", cells(song));
        row.onMouseDown.connect(press -> carry(song, row, press.getPosition().x(), press.getPosition().y()));
        return row;
    }

    private static UIElement[] cells(Song song) {
        return new UIElement[]{Ui.cover(song.album(), "small"),
                Ui.box("names", Ui.text("song", song.title), Ui.text("by", song.album().artist)), Ui.text("time", Song.clock(song.seconds))};
    }

    private void carry(Song song, UIElement row, float x, float y) {
        int from = player.next().indexOf(song);
        Drag.start(row, x, y, new Drag.Listener() {
            @Override
            public void onDragUpdate(float nowX, float nowY, float startX, float startY, float across, float down) {
                float top = from * ROW + down;
                row.addClass("held");
                row.setVariable("--top", "" + top);
                player.move(song, Math.round(top / ROW));
            }

            @Override
            public void onDragEnd(float nowX, float nowY) {
                row.removeClass("held");
            }

            @Override
            public void onDragCancel() {
                player.move(song, from);
                row.removeClass("held");
            }
        }).measuredIn(this);
    }
}
