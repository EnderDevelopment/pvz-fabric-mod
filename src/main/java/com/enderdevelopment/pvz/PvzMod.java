package com.enderdevelopment.pvz;

import net.fabricmc.api.ModInitializer;

public final class PvzMod implements ModInitializer {
    public static final String MOD_ID = "pvz";

    @Override
    public void onInitialize() {
        ModContent.init();
        ModEntities.init();
    }
}
