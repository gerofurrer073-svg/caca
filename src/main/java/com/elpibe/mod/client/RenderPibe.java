package com.elpibe.mod.client;

import com.elpibe.mod.ElPibeMod;
import com.elpibe.mod.EntityPibe;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderPibe extends RenderLiving<EntityPibe> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(ElPibeMod.MODID, "textures/entity/pibe.png");

    public RenderPibe(RenderManager manager) {
        super(manager, new ModelPibe(), 0.5F);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityPibe entity) {
        return TEXTURE;
    }
}
