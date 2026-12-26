package com.example.verso;

import com.crystalgui.CrystalGuiPlugin;

public final class VersoPlugin implements CrystalGuiPlugin {

    @Override
    public void register(Registrar add) {
        add.application(Verso.APP);
    }
}
