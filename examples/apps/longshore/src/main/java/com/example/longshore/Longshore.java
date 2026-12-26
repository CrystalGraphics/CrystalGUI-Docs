package com.example.longshore;

import com.crystalgui.application.ApplicationKind;

/** A desk for whoever buys what's sold by the tonne: every price in one table, and the story of one beside it. */
public final class Longshore {

    public static final ApplicationKind APP = ApplicationKind.define("longshore:desk")
            .title("Longshore").icon("longshore:logo")
            .window(w -> w.size(1280, 832).minSize(1080, 640))
            .sheet("longshore:desk")       // assets/longshore/ui/styles/desk.css
            .routes(r -> r.page("main", app -> new DeskPage()))
            .start("main")
            .build();

    private Longshore() {
    }
}
