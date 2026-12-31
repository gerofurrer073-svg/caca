package com.elpibe.mod.ai;

import com.elpibe.mod.EntityPibe;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIStay extends EntityAIBase {
    private final EntityPibe pibe;

    public EntityAIStay(EntityPibe pibe) {
        this.pibe = pibe;
        setMutexBits(1); // ocupa el movimiento, pero puede seguir mirando
    }

    @Override
    public boolean shouldExecute() {
        return pibe.getMode() == EntityPibe.MODE_STAY && !pibe.isInWater();
    }

    @Override
    public void startExecuting() {
        pibe.getNavigator().clearPath();
    }
}
