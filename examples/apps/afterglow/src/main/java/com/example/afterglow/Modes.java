package com.example.afterglow;

/** The 27 blend modes, in the order Photoshop groups them. */
final class Modes {

    /** One column for each group, more or less. The names are CSS's own. */
    static final String[][] COLUMNS = {
            {"normal", "darken", "multiply", "color-burn", "linear-burn", "darker-color"},
            {"lighten", "screen", "color-dodge", "linear-dodge", "plus-lighter", "lighter-color"},
            {"overlay", "soft-light", "hard-light", "vivid-light", "linear-light", "pin-light"},
            {"hard-mix", "difference", "exclusion", "subtract", "divide"},
            {"hue", "saturation", "color", "luminosity"}};

    private Modes() {
    }

    /** {@code "linear-dodge"} as people read it: <i>Linear dodge</i>. */
    static String name(String mode) {
        return Character.toUpperCase(mode.charAt(0)) + mode.substring(1).replace('-', ' ');
    }
}
