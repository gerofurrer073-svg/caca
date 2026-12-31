package com.elpibe.mod;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;

public final class ModSounds {
    public static final SoundEvent AMBIENT = create("pibe.ambient");
    public static final SoundEvent GREET = create("pibe.greet");
    public static final SoundEvent FOLLOW = create("pibe.follow");
    public static final SoundEvent STAY = create("pibe.stay");
    public static final SoundEvent WANDER = create("pibe.wander");
    public static final SoundEvent HURT = create("pibe.hurt");
    public static final SoundEvent DEATH = create("pibe.death");

    public static final SoundEvent[] ALL = {AMBIENT, GREET, FOLLOW, STAY, WANDER, HURT, DEATH};

    private ModSounds() {
    }

    private static SoundEvent create(String name) {
        ResourceLocation id = new ResourceLocation(ElPibeMod.MODID, name);
        return new SoundEvent(id).setRegistryName(id);
    }
}
