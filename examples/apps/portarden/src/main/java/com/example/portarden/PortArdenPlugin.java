package com.example.portarden;

import com.crystalgui.CrystalGuiPlugin;

public final class PortArdenPlugin implements CrystalGuiPlugin {

    @Override
    public void register(Registrar add) {
        add.application(PortArden.APP);
    }
}
