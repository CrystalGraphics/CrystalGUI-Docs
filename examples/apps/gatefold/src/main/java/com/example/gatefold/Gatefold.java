package com.example.gatefold;

import com.crystalgui.application.ApplicationKind;

/** A music player whose window takes the colour of the album that's open. */
public final class Gatefold {

    public static final ApplicationKind APP = ApplicationKind.define("gatefold:player")
            .title("Gatefold").icon("gatefold:logo")
            .window(w -> w.size(1280, 832).minSize(300, 440))
            .sheet("gatefold:player")        // assets/gatefold/ui/styles/player.css
            .routes(r -> r.page("main", app -> new PlayerPage()))
            .start("main")
            .build();

    private Gatefold() {
    }
}
