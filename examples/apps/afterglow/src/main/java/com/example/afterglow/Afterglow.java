package com.example.afterglow;

import com.crystalgui.application.ApplicationKind;

/** A photo editor that puts new light into a picture. */
public final class Afterglow {

    public static final ApplicationKind APP = ApplicationKind.define("afterglow:editor")
            .title("Afterglow").icon("afterglow:logo")
            .window(w -> w.size(1280, 832).minSize(1180, 640))
            .sheet("afterglow:editor")       // assets/afterglow/ui/styles/editor.css
            .routes(r -> r.page("main", app -> new EditorPage()))
            .start("main")
            .build();

    private Afterglow() {
    }
}
