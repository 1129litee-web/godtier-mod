package com.godtier;

import net.fabricmc.api.ClientModInitializer;

public class GodTierModClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // Item/armor rendering is handled entirely by the JSON models and
        // resource-pack-style textures under src/main/resources/assets/godtier.
        // Nothing extra needed here unless you add custom rendering later
        // (e.g. a glowing armor layer or particle trail).
    }
}
