package com.example.afterglow;

import com.crystalgui.core.signal.Signal;

/** One layer over the photo: what it's set to, and nothing about how it looks. */
final class Layer {

    /** Anything about it changed. */
    final Signal.Action onChange = new Signal.Action();
    /** The class of the elements that draw it. */
    final String id;
    final String name;
    private final String ownMode;
    /** The layer whose colour this one shares, or null. The light on the wall is always the sign's colour. */
    private final Layer lamp;
    private final float ownHue;
    private float hue;
    private String mode;
    private float strength = 1;
    private boolean on;
    private boolean shared;

    Layer(String id, String name, String mode, float hue, Layer lamp) {
        this.id = id;
        this.name = name;
        this.ownMode = mode;
        this.mode = mode;
        this.ownHue = hue;
        this.hue = hue;
        this.lamp = lamp;
        if (lamp != null) {
            lamp.shared = true;
            shared = true;
            lamp.onChange.connect(onChange::emit);
        }
    }

    boolean isOn() {
        return on;
    }

    void setOn(boolean on) {
        this.on = on;
        onChange.emit();
    }

    /** Changing its colour changes another layer's too. */
    boolean sharesColour() {
        return shared;
    }

    /** Its colour, as an angle round the colour wheel. */
    float hue() {
        return lamp == null ? hue : lamp.hue();
    }

    void setHue(float hue) {
        if (lamp != null) {
            lamp.setHue(hue);
            return;
        }
        this.hue = hue;
        onChange.emit();
    }

    /** How much of it there is, from 0 to 1. */
    float strength() {
        return strength;
    }

    void setStrength(float strength) {
        this.strength = strength;
        onChange.emit();
    }

    /** How it mixes with everything under it, as CSS writes it. */
    String mode() {
        return mode;
    }

    void setMode(String mode) {
        this.mode = mode;
        onChange.emit();
    }

    /** Puts everything back, except whether it's on. */
    void reset() {
        hue = ownHue;
        mode = ownMode;
        strength = 1;
        onChange.emit();
    }
}
