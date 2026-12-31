package com.elpibe.mod.ai;

import com.elpibe.mod.EntityPibe;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class EntityAIFollowLeader extends EntityAIBase {
    private final EntityPibe pibe;
    private EntityPlayer leader;
    private int repathTimer;

    public EntityAIFollowLeader(EntityPibe pibe) {
        this.pibe = pibe;
        setMutexBits(3); // movimiento y mirada
    }

    @Override
    public boolean shouldExecute() {
        if (pibe.getMode() != EntityPibe.MODE_FOLLOW) {
            return false;
        }
        leader = pibe.getLeader();
        return leader != null && !leader.isSpectator() && pibe.getDistanceSq(leader) > 16.0D;
    }

    @Override
    public boolean shouldContinueExecuting() {
        return pibe.getMode() == EntityPibe.MODE_FOLLOW && leader.isEntityAlive()
                && leader.world == pibe.world && pibe.getDistanceSq(leader) > 6.25D;
    }

    @Override
    public void startExecuting() {
        repathTimer = 0;
    }

    @Override
    public void resetTask() {
        leader = null;
        pibe.setRunning(false);
        pibe.getNavigator().clearPath();
    }

    @Override
    public void updateTask() {
        pibe.getLookHelper().setLookPositionWithEntity(leader, 10.0F, pibe.getVerticalFaceSpeed());
        if (--repathTimer > 0) {
            return;
        }
        repathTimer = 10;
        double distanceSq = pibe.getDistanceSq(leader);
        boolean run = distanceSq > 49.0D || leader.isSprinting();
        pibe.setRunning(run);
        if (distanceSq > 576.0D && leader.onGround) {
            teleportNearLeader();
        } else {
            pibe.getNavigator().tryMoveToEntityLiving(leader, run ? 1.5D : 1.0D);
        }
    }

    private void teleportNearLeader() {
        World world = pibe.world;
        for (int attempt = 0; attempt < 12; attempt++) {
            BlockPos pos = new BlockPos(
                    MathHelper.floor(leader.posX) + pibe.getRNG().nextInt(7) - 3,
                    MathHelper.floor(leader.getEntityBoundingBox().minY),
                    MathHelper.floor(leader.posZ) + pibe.getRNG().nextInt(7) - 3);
            IBlockState floor = world.getBlockState(pos.down());
            if (floor.getMaterial().blocksMovement() && isFree(world, pos) && isFree(world, pos.up())) {
                pibe.setLocationAndAngles(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D,
                        pibe.rotationYaw, pibe.rotationPitch);
                pibe.getNavigator().clearPath();
                return;
            }
        }
    }

    private static boolean isFree(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        return !state.getMaterial().blocksMovement() && !state.getMaterial().isLiquid();
    }
}
