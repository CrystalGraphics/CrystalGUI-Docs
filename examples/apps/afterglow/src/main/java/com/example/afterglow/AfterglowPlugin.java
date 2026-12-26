package com.example.afterglow;

import com.crystalgui.CrystalGuiPlugin;

public final class AfterglowPlugin implements CrystalGuiPlugin {

    @Override
    public void register(Registrar add) {
        add.application(Afterglow.APP);
    }
}
