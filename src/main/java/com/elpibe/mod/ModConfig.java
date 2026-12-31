package com.elpibe.mod;

import net.minecraftforge.common.config.Config;

@Config(modid = ElPibeMod.MODID)
public class ModConfig {
    @Config.Comment("Peso de aparicion natural (0 la desactiva). Requiere reiniciar.")
    @Config.RangeInt(min = 0, max = 100)
    public static int naturalSpawnWeight = 2;
}
