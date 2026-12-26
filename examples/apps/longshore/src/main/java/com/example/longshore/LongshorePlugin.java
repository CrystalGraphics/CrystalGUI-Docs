package com.example.longshore;

import com.crystalgui.CrystalGuiPlugin;

public final class LongshorePlugin implements CrystalGuiPlugin {

    @Override
    public void register(Registrar add) {
        add.application(Longshore.APP);
    }
}
