package com.elpibe.mod.client;

import com.elpibe.mod.ElPibeMod;
import com.elpibe.mod.EntityPibe;
import com.elpibe.mod.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = ElPibeMod.MODID, value = Side.CLIENT)
public final class ClientEvents {
    private ClientEvents() {
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityPibe.class, RenderPibe::new);
        ModelLoader.setCustomModelResourceLocation(ModItems.SPAWN_PIBE, 0,
                new ModelResourceLocation(ModItems.SPAWN_PIBE.getRegistryName(), "inventory"));
    }
}
