package com.elpibe.mod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemSpawnPibe extends Item {
    public ItemSpawnPibe() {
        setRegistryName(ElPibeMod.MODID, "spawn_pibe");
        setUnlocalizedName(ElPibeMod.MODID + ".spawn_pibe");
        setCreativeTab(CreativeTabs.MISC);
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand,
                                      EnumFacing facing, float hitX, float hitY, float hitZ) {
        BlockPos target = pos.offset(facing);
        ItemStack stack = player.getHeldItem(hand);
        if (!player.canPlayerEdit(target, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        if (!world.isRemote) {
            EntityPibe pibe = new EntityPibe(world);
            pibe.setLocationAndAngles(target.getX() + 0.5D, target.getY(), target.getZ() + 0.5D,
                    player.rotationYaw + 180F, 0F);
            pibe.onInitialSpawn(world.getDifficultyForLocation(target), null);
            if (stack.hasDisplayName()) {
                pibe.setCustomNameTag(stack.getDisplayName());
            }
            world.spawnEntity(pibe);
            if (!player.capabilities.isCreativeMode) {
                stack.shrink(1);
            }
        }
        return EnumActionResult.SUCCESS;
    }
}
