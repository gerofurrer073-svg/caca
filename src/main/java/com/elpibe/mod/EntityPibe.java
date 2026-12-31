package com.elpibe.mod;

import com.elpibe.mod.ai.EntityAIFollowLeader;
import com.elpibe.mod.ai.EntityAIStay;
import com.google.common.base.Optional;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.UUID;
import javax.annotation.Nullable;

public class EntityPibe extends EntityCreature {
    public static final int MODE_WANDER = 0;
    public static final int MODE_FOLLOW = 1;
    public static final int MODE_STAY = 2;

    public static final int GESTURE_NONE = 0;
    public static final int GESTURE_WAVE = 1;
    public static final int GESTURE_FOREHEAD = 2;
    public static final int GESTURE_HANDS = 3;
    private static final int GESTURE_TICKS = 40;
    /** Ids de estado propios: 70 + gesto. */
    private static final int STATUS_BASE = 70;

    private static final DataParameter<Integer> MODE =
            EntityDataManager.createKey(EntityPibe.class, DataSerializers.VARINT);
    private static final DataParameter<Boolean> RUNNING =
            EntityDataManager.createKey(EntityPibe.class, DataSerializers.BOOLEAN);
    private static final DataParameter<Optional<UUID>> LEADER =
            EntityDataManager.createKey(EntityPibe.class, DataSerializers.OPTIONAL_UNIQUE_ID);

    private int gesture = GESTURE_NONE;
    private int gestureTicks;

    public EntityPibe(World world) {
        super(world);
        setSize(0.6F, 1.95F);
        if (getNavigator() instanceof PathNavigateGround) {
            PathNavigateGround navigator = (PathNavigateGround) getNavigator();
            navigator.setBreakDoors(true); // permite planear rutas a traves de puertas
            navigator.setEnterDoors(true);
        }
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        dataManager.register(MODE, MODE_WANDER);
        dataManager.register(RUNNING, false);
        dataManager.register(LEADER, Optional.absent());
    }

    @Override
    protected void initEntityAI() {
        tasks.addTask(0, new EntityAISwimming(this));
        tasks.addTask(1, new EntityAIPanic(this, 1.4D));
        tasks.addTask(2, new EntityAIStay(this));
        tasks.addTask(3, new EntityAIOpenDoor(this, true));
        tasks.addTask(4, new EntityAIFollowLeader(this));
        tasks.addTask(5, new EntityAIWanderAvoidWater(this, 0.8D) {
            @Override
            public boolean shouldExecute() {
                return getMode() == MODE_WANDER && super.shouldExecute();
            }
        });
        tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        tasks.addTask(7, new EntityAILookIdle(this));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(30.0D);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.25D);
        getEntityAttribute(SharedMonsterAttributes.FOLLOW_RANGE).setBaseValue(32.0D);
    }

    public int getMode() {
        return dataManager.get(MODE);
    }

    private void setMode(int mode) {
        dataManager.set(MODE, mode);
        getNavigator().clearPath();
        setRunning(false);
        if (mode != MODE_WANDER) {
            enablePersistence();
        }
    }

    public boolean isRunning() {
        return dataManager.get(RUNNING);
    }

    public void setRunning(boolean running) {
        dataManager.set(RUNNING, running);
    }

    @Nullable
    public EntityPlayer getLeader() {
        UUID id = dataManager.get(LEADER).orNull();
        return id == null ? null : world.getPlayerEntityByUUID(id);
    }

    @Override
    protected boolean processInteract(EntityPlayer player, EnumHand hand) {
        if (hand != EnumHand.MAIN_HAND || !isEntityAlive()) {
            return false;
        }
        if (world.isRemote) {
            return true;
        }
        ItemStack stack = player.getHeldItem(hand);
        UUID leader = dataManager.get(LEADER).orNull();
        if (leader != null && !leader.equals(player.getUniqueID()) && getMode() != MODE_WANDER) {
            say(player, "msg.elpibe.busy");
        } else if (stack.getItem() instanceof ItemFood && getHealth() < getMaxHealth()) {
            heal(((ItemFood) stack.getItem()).getHealAmount(stack));
            if (!player.capabilities.isCreativeMode) {
                stack.shrink(1);
            }
            react(player, GESTURE_HANDS, ModSounds.GREET, "msg.elpibe.thanks");
        } else if (player.isSneaking()) {
            dataManager.set(LEADER, Optional.of(player.getUniqueID()));
            setMode(MODE_STAY);
            react(player, GESTURE_FOREHEAD, ModSounds.STAY, "msg.elpibe.stay");
        } else if (getMode() == MODE_FOLLOW) {
            setMode(MODE_WANDER);
            react(player, GESTURE_WAVE, ModSounds.WANDER, "msg.elpibe.wander");
        } else {
            dataManager.set(LEADER, Optional.of(player.getUniqueID()));
            setMode(MODE_FOLLOW);
            react(player, GESTURE_WAVE, ModSounds.FOLLOW, "msg.elpibe.follow");
        }
        return true;
    }

    private void say(EntityPlayer player, String key) {
        player.sendStatusMessage(new TextComponentTranslation(key, getDisplayName()), true);
    }

    private void react(EntityPlayer player, int newGesture, SoundEvent sound, String key) {
        startGesture(newGesture);
        playSound(sound, 1.0F, getSoundPitch());
        say(player, key);
    }

    private void startGesture(int newGesture) {
        world.setEntityState(this, (byte) (STATUS_BASE + newGesture));
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void handleStatusUpdate(byte id) {
        if (id > STATUS_BASE && id <= STATUS_BASE + GESTURE_HANDS) {
            gesture = id - STATUS_BASE;
            gestureTicks = GESTURE_TICKS;
        } else {
            super.handleStatusUpdate(id);
        }
    }

    public int getGesture() {
        return gesture;
    }

    /** 0 si no hay gesto; si no, avance entre 0 y 1. */
    public float getGestureProgress(float partialTicks) {
        if (gestureTicks <= 0) {
            return 0F;
        }
        return Math.min(1F, (GESTURE_TICKS - gestureTicks + partialTicks) / GESTURE_TICKS);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (world.isRemote) {
            if (gestureTicks > 0) {
                gestureTicks--;
            }
        } else if (ticksExisted % 100 == 0 && getNavigator().noPath() && rand.nextInt(3) == 0) {
            // gesto espontaneo mientras esta quieto
            startGesture(rand.nextBoolean() ? GESTURE_FOREHEAD : GESTURE_HANDS);
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setInteger("Mode", getMode());
        UUID leader = dataManager.get(LEADER).orNull();
        if (leader != null) {
            tag.setUniqueId("Leader", leader);
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        if (tag.hasUniqueId("Leader")) {
            dataManager.set(LEADER, Optional.of(tag.getUniqueId("Leader")));
        }
        dataManager.set(MODE, tag.getInteger("Mode"));
    }

    @Override
    protected boolean canDespawn() {
        return false;
    }

    /** Cuenta dentro del limite de criaturas pasivas, asi no se acumulan sin fin. */
    @Override
    public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount) {
        return type == EnumCreatureType.CREATURE;
    }

    public static boolean hasNeighbor(World world, double x, double y, double z) {
        AxisAlignedBB area = new AxisAlignedBB(x, y, z, x, y, z).grow(128.0D);
        return !world.getEntitiesWithinAABB(EntityPibe.class, area).isEmpty();
    }

    @Override
    public boolean getCanSpawnHere() {
        BlockPos pos = new BlockPos(posX, getEntityBoundingBox().minY, posZ);
        return world.getBlockState(pos.down()).getMaterial() == Material.GRASS
                && world.getLight(pos) > 8
                && !hasNeighbor(world, posX, posY, posZ)
                && super.getCanSpawnHere();
    }

    @Override
    public int getTalkInterval() {
        return 300;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.DEATH;
    }
}
