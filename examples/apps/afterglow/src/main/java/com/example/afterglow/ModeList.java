package com.example.afterglow;

import com.crystalgui.ui.dom.UIElement;
import com.crystalgui.widget.control.Button;

/** Every blend mode. Resting on one shows it on the picture, and pressing it keeps it. */
final class ModeList extends UIElement {

    private final Runnable done;
    private Layer layer;
    private String kept;
    /** The one the pointer is over, or null. */
    private String over;

    ModeList(Runnable done) {
        this.done = done;
        addClass("modes");
        onMouseLeave.connect(left -> pointAt(null));
    }

    void open(Layer layer) {
        this.layer = layer;
        kept = layer.mode();
        removeAll();
        for (String[] group : Modes.COLUMNS) {
            UIElement column = Ui.box("column");
            for (String mode : group) {
                column.append(entry(mode));
            }
            append(column);
        }
    }

    /** Waits a moment first, so crossing the list doesn't flash every mode on the way. */
    private void pointAt(String mode) {
        over = mode;
        document().scheduler().after(this, 0.09, () -> {
            if (mode != null && mode.equals(over)) {
                layer.setMode(mode);
            } else if (mode == null && over == null) {
                layer.setMode(kept);
            }
        });
    }

    private Button entry(String mode) {
        Button entry = Ui.classes(new Button(Modes.name(mode)), "mode");
        entry.toggleClass("kept", mode.equals(kept));
        entry.onMouseEnter.connect(entered -> pointAt(mode));
        entry.onPressed.connect(() -> {
            over = null;
            kept = mode;
            layer.setMode(mode);
            done.run();
        });
        return entry;
    }
}
