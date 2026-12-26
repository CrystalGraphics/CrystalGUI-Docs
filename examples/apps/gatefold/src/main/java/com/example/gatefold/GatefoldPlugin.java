package com.example.gatefold;

import com.crystalgui.CrystalGuiPlugin;

public final class GatefoldPlugin implements CrystalGuiPlugin {

    @Override
    public void register(Registrar add) {
        add.application(Gatefold.APP);
    }
}
