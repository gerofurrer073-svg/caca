package com.elpibe.mod;

import net.minecraft.entity.EnumCreatureType;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;

@Mod(modid = ElPibeMod.MODID, name = "El Pibe", version = "1.0.0", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber(modid = ElPibeMod.MODID)
public class ElPibeMod {
    public static final String MODID = "elpibe";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new SpawnLimiter());
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        if (ModConfig.naturalSpawnWeight <= 0) {
            return;
        }
        List<Biome> biomes = new ArrayList<>();
        for (Biome biome : ForgeRegistries.BIOMES) {
            if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.PLAINS)
                    || BiomeDictionary.hasType(biome, BiomeDictionary.Type.FOREST)
                    || BiomeDictionary.hasType(biome, BiomeDictionary.Type.SAVANNA)) {
                biomes.add(biome);
            }
        }
        EntityRegistry.addSpawn(EntityPibe.class, ModConfig.naturalSpawnWeight, 1, 1,
                EnumCreatureType.CREATURE, biomes.toArray(new Biome[0]));
    }

    @SubscribeEvent
    public static void registerEntities(RegistryEvent.Register<EntityEntry> event) {
        event.getRegistry().register(EntityEntryBuilder.<EntityPibe>create()
                .entity(EntityPibe.class)
                .id(new ResourceLocation(MODID, "pibe"), 0)
                .name(MODID + ".pibe")
                .tracker(80, 3, true)
                .build());
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(ModItems.SPAWN_PIBE);
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll(ModSounds.ALL);
    }

    /** La generacion de chunks no llama a getCanSpawnHere, por eso se limita tambien aca. */
    public static class SpawnLimiter {
        @SubscribeEvent
        public void onCheckSpawn(LivingSpawnEvent.CheckSpawn event) {
            if (event.getEntityLiving() instanceof EntityPibe && !event.isSpawner()
                    && EntityPibe.hasNeighbor(event.getWorld(), event.getX(), event.getY(), event.getZ())) {
                event.setResult(Event.Result.DENY);
            }
        }
    }
}
