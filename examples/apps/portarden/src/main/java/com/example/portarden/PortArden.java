package com.example.portarden;

import com.crystalgui.application.ApplicationKind;

/** The live map of a harbour city's trains. */
public final class PortArden {

    public static final ApplicationKind APP = ApplicationKind.define("portarden:map")
            .title("Port Arden Transit").icon("portarden:logo")
            .window(w -> w.size(1280, 832).minSize(960, 640))
            .sheet("portarden:map")       // assets/portarden/ui/styles/map.css
            .routes(r -> r.page("main", app -> new MapPage()))
            .start("main")
            .build();

    private PortArden() {
    }
}
