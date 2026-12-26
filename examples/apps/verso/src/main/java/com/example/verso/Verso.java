package com.example.verso;

import com.crystalgui.application.ApplicationKind;

/** A book of poems from everywhere, each set in its own language. */
public final class Verso {

    public static final ApplicationKind APP = ApplicationKind.define("verso:book")
            .title("Verso").icon("verso:logo")
            .window(w -> w.size(1280, 832).minSize(960, 640))
            .sheet("verso:book")       // assets/verso/ui/styles/book.css
            .routes(r -> r.page("main", app -> new BookPage()))
            .start("main")
            .build();

    private Verso() {
    }
}
