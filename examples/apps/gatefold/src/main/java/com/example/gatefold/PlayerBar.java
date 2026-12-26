package com.example.gatefold;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.control.Button;
import com.crystalgui.widget.control.Slider;
import com.crystalgui.widget.text.UIText;

/** What's playing, and everything you can do about it. It's under every view. */
final class PlayerBar extends UIElement {

    private final Player player;
    private final UIElement thumb = Ui.box("thumb");
    /** One pixel of the picture behind each of these songs' words, so it's loaded before anybody sees them. */
    private final UIElement thisPhoto = Ui.box("ahead");
    private final UIElement nextPhoto = Ui.box("ahead");
    private final UIText song = Ui.text("song", "");
    private final UIText by = Ui.text("by", "");
    private final UIText at = Ui.text("time", "");
    private final UIText length = Ui.text("time end", "");
    private final Slider position = new Slider();
    private final Button go;
    private final Button shuffle;
    private final Button repeat;
    private final Button words;
    private final Button next;
    private final QueueDrawer queue;
    /** The slider is following the song, and nobody is moving it. */
    private boolean following;

    PlayerBar(Player player, QueueDrawer queue, Runnable toggleWords) {
        this.player = player;
        this.queue = queue;
        addClass("bar");
        next = Ui.button("queue", "Queue", queue::toggle);
        shuffle = Ui.button("shuffle", "Shuffle", player::toggleShuffle);
        repeat = Ui.button("repeat", "Repeat this song", player::toggleRepeat);
        go = Ui.button("pause", "Play or pause", player::toggle);
        go.addClass("go");
        words = Ui.button("words", "Words", toggleWords);
        words.addClass("sing");
        position.addClass("position");
        position.onValueChanged.connect(value -> {
            if (!following) {
                player.seek(value);
            }
        });
        Slider volume = new Slider().setValue(0.62f);
        volume.addClass("volume");

        append(Ui.box("now", thumb, Ui.box("names", song, by)),
                Ui.box("middle",
                        Ui.box("controls", shuffle, Ui.button("previous", "Back", player::back), go, Ui.button("next", "Next", player::skip), repeat),
                        Ui.box("scrub", at, position, length)),
                Ui.box("extras", words, next, Ui.icon("volume"), volume));

        player.onSong.connect(this::songChanged);
        player.onQueue.connect(this::queueChanged);
        player.onMode.connect(this::modeChanged);
        songChanged();
        queueChanged();
        modeChanged();
        whileConnected(() -> document().scheduler().every(this, seconds -> follow()));
    }

    private void songChanged() {
        Song playing = player.song();
        thumb.removeAll();
        UIElement cover = Ui.cover(playing.album(), "small");
        // For when the window is so small that the cover fills it
        cover.setVariable("--large", "image(\"gatefold:textures/covers/large/" + playing.album().id + ".jpg\")");
        thumb.append(cover);
        song.setText(playing.title.replace('\'', '’'));
        by.setText(playing.album().artist);
        length.setText(Song.clock(playing.seconds));
        words.setEnabled(!playing.words.isEmpty());
        load(thisPhoto, playing);
        following = true;
        position.setRange(0, playing.seconds);
        following = false;
        follow();
    }

    private void queueChanged() {
        load(nextPhoto, player.next().isEmpty() ? null : player.next().get(0));
    }

    private void load(UIElement pixel, Song song) {
        pixel.removeSelf();
        if (song != null && !song.words.isEmpty()) {
            Ui.photo(pixel, song.album());
            append(pixel);
        }
    }

    private void modeChanged() {
        go.setPreIcon(Ui.icon(player.playing() ? "pause" : "play"));
        shuffle.toggleClass("chosen", player.shuffled());
        repeat.toggleClass("chosen", player.repeats());
    }

    private void follow() {
        following = true;
        position.setValue((float) player.at());
        following = false;
        at.setText(Song.clock(player.at()));
        next.toggleClass("chosen", queue.isPulledOut());
    }
}
