package com.caristeo.potionbelt.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ClientConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue SHOW_HUD, SHOW_KEYS, SHOW_EMPTY;
    public static final ModConfigSpec.EnumValue<HudSide> HUD_SIDE;
    public static final ModConfigSpec.DoubleValue HUD_SCALE;
    public static final ModConfigSpec.IntValue LOCAL_PARTICLES;
    public enum HudSide { LEFT, RIGHT }
    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        SHOW_HUD = b.define("showHud", true);
        HUD_SIDE = b.defineEnum("hudSide", HudSide.RIGHT);
        HUD_SCALE = b.defineInRange("hudScale", 1.0, 0.5, 2.0);
        SHOW_KEYS = b.define("showKeyNames", true);
        SHOW_EMPTY = b.define("showEmptySlots", true);
        LOCAL_PARTICLES = b.defineInRange("localParticles", 3, 0, 20);
        SPEC = b.build();
    }
    private ClientConfig() {}
}
