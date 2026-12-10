// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.MathHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.misc.EntityVoidGolem;
import net.minecraft.entity.misc.EntityHarcadiumGolem;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.entity.titan.EntityGargoyle;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.block.material.Material;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;
import net.minecraft.block.BlockDirectional;

public class BlockMagicPumpkin extends BlockDirectional
{
    private final boolean field_149985_a;
    @SideOnly(Side.CLIENT)
    private IIcon field_149984_b;
    @SideOnly(Side.CLIENT)
    private IIcon field_149986_M;
    
    public BlockMagicPumpkin(final boolean p_i45419_1_) {
        super(Material.gourd);
        this.setTickRandomly(true);
        this.field_149985_a = p_i45419_1_;
        this.setCreativeTab(TheTitans.titanBlocksTab);
        this.setHardness(1.0f);
        this.setStepSound(new SoundType("wood", 1.0f, 1.0f));
        this.setBlockName("magic_pumpkin");
        this.setBlockTextureName("minecraft:pumpkin");
    }
    
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(final int p_149691_1_, final int p_149691_2_) {
        return (p_149691_1_ == 1) ? this.field_149984_b : ((p_149691_1_ == 0) ? this.field_149984_b : ((p_149691_2_ == 2 && p_149691_1_ == 2) ? this.field_149986_M : ((p_149691_2_ == 3 && p_149691_1_ == 5) ? this.field_149986_M : ((p_149691_2_ == 0 && p_149691_1_ == 3) ? this.field_149986_M : ((p_149691_2_ == 1 && p_149691_1_ == 4) ? this.field_149986_M : this.blockIcon)))));
    }
    
    public void onBlockAdded(final World p_149726_1_, final int p_149726_2_, final int p_149726_3_, final int p_149726_4_) {
        super.onBlockAdded(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_);
        final EntityPlayer player = p_149726_1_.getClosestPlayer(p_149726_2_, p_149726_3_, p_149726_4_, 16.0);
        if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == Blocks.iron_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == Blocks.redstone_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == Blocks.stone && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == Blocks.stone;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == Blocks.stone && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == Blocks.stone;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityGargoyle entityirongolem = new EntityGargoyle(p_149726_1_);
                entityirongolem.setPlayerCreated(true);
                entityirongolem.setGargoyleType(0);
                entityirongolem.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, (player != null) ? (player.rotationYaw + 180.0f) : 0.0f, 0.0f);
                entityirongolem.rotationYawHead = entityirongolem.rotationYaw;
                entityirongolem.waypointX = p_149726_2_;
                entityirongolem.waypointY = p_149726_3_ - 3.0;
                entityirongolem.waypointZ = p_149726_4_;
                p_149726_1_.spawnEntityInWorld(entityirongolem);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == Blocks.sandstone && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == Blocks.redstone_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == Blocks.sandstone && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == Blocks.sandstone;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == Blocks.sandstone && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == Blocks.sandstone;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityGargoyle entityirongolem = new EntityGargoyle(p_149726_1_);
                entityirongolem.setPlayerCreated(true);
                entityirongolem.setGargoyleType(1);
                entityirongolem.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, (player != null) ? (player.rotationYaw + 180.0f) : 0.0f, 0.0f);
                entityirongolem.rotationYawHead = entityirongolem.rotationYaw;
                entityirongolem.waypointX = p_149726_2_;
                entityirongolem.waypointY = p_149726_3_ - 3.0;
                entityirongolem.waypointZ = p_149726_4_;
                p_149726_1_.spawnEntityInWorld(entityirongolem);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == Blocks.obsidian && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == Blocks.diamond_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == Blocks.obsidian && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == Blocks.obsidian;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == Blocks.obsidian && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == Blocks.obsidian;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityGargoyle entityirongolem = new EntityGargoyle(p_149726_1_);
                entityirongolem.setPlayerCreated(true);
                entityirongolem.setGargoyleType(2);
                entityirongolem.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, (player != null) ? (player.rotationYaw + 180.0f) : 0.0f, 0.0f);
                entityirongolem.rotationYawHead = entityirongolem.rotationYaw;
                entityirongolem.waypointX = p_149726_2_;
                entityirongolem.waypointY = p_149726_3_ - 3.0;
                entityirongolem.waypointZ = p_149726_4_;
                p_149726_1_.spawnEntityInWorld(entityirongolem);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == Blocks.diamond_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == Blocks.redstone_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == Blocks.gold_block && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == Blocks.gold_block;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == Blocks.gold_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == Blocks.gold_block;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityGargoyle entityirongolem = new EntityGargoyle(p_149726_1_);
                entityirongolem.setPlayerCreated(true);
                entityirongolem.setGargoyleType(3);
                entityirongolem.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, (player != null) ? (player.rotationYaw + 180.0f) : 0.0f, 0.0f);
                entityirongolem.rotationYawHead = entityirongolem.rotationYaw;
                entityirongolem.waypointX = p_149726_2_;
                entityirongolem.waypointY = p_149726_3_ - 3.0;
                entityirongolem.waypointZ = p_149726_4_;
                p_149726_1_.spawnEntityInWorld(entityirongolem);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == Blocks.iron_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == Blocks.redstone_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == Blocks.iron_block && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == Blocks.iron_block;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == Blocks.iron_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == Blocks.iron_block;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityGargoyle entityirongolem = new EntityGargoyle(p_149726_1_);
                entityirongolem.setPlayerCreated(true);
                entityirongolem.setGargoyleType(4);
                entityirongolem.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, (player != null) ? (player.rotationYaw + 180.0f) : 0.0f, 0.0f);
                entityirongolem.rotationYawHead = entityirongolem.rotationYaw;
                entityirongolem.waypointX = p_149726_2_;
                entityirongolem.waypointY = p_149726_3_ - 3.0;
                entityirongolem.waypointZ = p_149726_4_;
                p_149726_1_.spawnEntityInWorld(entityirongolem);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == Blocks.obsidian && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == Blocks.redstone_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == Blocks.end_stone && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == Blocks.end_stone;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == Blocks.end_stone && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == Blocks.end_stone;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityGargoyle entityirongolem = new EntityGargoyle(p_149726_1_);
                entityirongolem.setPlayerCreated(true);
                entityirongolem.setGargoyleType(5);
                entityirongolem.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, (player != null) ? (player.rotationYaw + 180.0f) : 0.0f, 0.0f);
                entityirongolem.rotationYawHead = entityirongolem.rotationYaw;
                entityirongolem.waypointX = p_149726_2_;
                entityirongolem.waypointY = p_149726_3_ - 3.0;
                entityirongolem.waypointZ = p_149726_4_;
                p_149726_1_.spawnEntityInWorld(entityirongolem);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == Blocks.gold_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == Blocks.redstone_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == Blocks.nether_brick && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == Blocks.nether_brick;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == Blocks.nether_brick && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == Blocks.nether_brick;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityGargoyle entityirongolem = new EntityGargoyle(p_149726_1_);
                entityirongolem.setPlayerCreated(true);
                entityirongolem.setGargoyleType(6);
                entityirongolem.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, (player != null) ? (player.rotationYaw + 180.0f) : 0.0f, 0.0f);
                entityirongolem.rotationYawHead = entityirongolem.rotationYaw;
                entityirongolem.waypointX = p_149726_2_;
                entityirongolem.waypointY = p_149726_3_ - 3.0;
                entityirongolem.waypointZ = p_149726_4_;
                p_149726_1_.spawnEntityInWorld(entityirongolem);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == TitanBlocks.harcadium_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == TitanBlocks.harcadium_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == TitanBlocks.harcadium_block && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == TitanBlocks.harcadium_block;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == TitanBlocks.harcadium_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == TitanBlocks.harcadium_block;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityHarcadiumGolem entityirongolem2 = new EntityHarcadiumGolem(p_149726_1_);
                entityirongolem2.setPlayerCreated(true);
                entityirongolem2.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, 0.0f, 0.0f);
                p_149726_1_.spawnEntityInWorld(entityirongolem2);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
        else if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_) == TitanBlocks.void_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_) == TitanBlocks.void_block) {
            final boolean flag = p_149726_1_.getBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_) == TitanBlocks.void_block && p_149726_1_.getBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_) == TitanBlocks.void_block;
            final boolean flag2 = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1) == TitanBlocks.void_block && p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1) == TitanBlocks.void_block;
            if (flag || flag2) {
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0), 0, 2);
                if (flag) {
                    p_149726_1_.setBlock(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0), 0, 2);
                }
                else {
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0), 0, 2);
                    p_149726_1_.setBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0), 0, 2);
                }
                final EntityVoidGolem entityirongolem3 = new EntityVoidGolem(p_149726_1_);
                entityirongolem3.setPlayerCreated(true);
                entityirongolem3.setLocationAndAngles(p_149726_2_ + 0.5, p_149726_3_ - 1.95, p_149726_4_ + 0.5, 0.0f, 0.0f);
                p_149726_1_.spawnEntityInWorld(entityirongolem3);
                for (int l = 0; l < 120; ++l) {
                    p_149726_1_.spawnParticle("snowballpoof", p_149726_2_ + p_149726_1_.rand.nextDouble(), p_149726_3_ - 2 + p_149726_1_.rand.nextDouble() * 3.9, p_149726_4_ + p_149726_1_.rand.nextDouble(), 0.0, 0.0, 0.0);
                }
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 2, p_149726_4_, getBlockById(0));
                if (flag) {
                    p_149726_1_.notifyBlockChange(p_149726_2_ - 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_ + 1, p_149726_3_ - 1, p_149726_4_, getBlockById(0));
                }
                else {
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ - 1, getBlockById(0));
                    p_149726_1_.notifyBlockChange(p_149726_2_, p_149726_3_ - 1, p_149726_4_ + 1, getBlockById(0));
                }
            }
        }
    }
    
    public boolean canPlaceBlockAt(final World p_149742_1_, final int p_149742_2_, final int p_149742_3_, final int p_149742_4_) {
        return p_149742_1_.getBlock(p_149742_2_, p_149742_3_, p_149742_4_).isReplaceable(p_149742_1_, p_149742_2_, p_149742_3_, p_149742_4_) && World.doesBlockHaveSolidTopSurface(p_149742_1_, p_149742_2_, p_149742_3_ - 1, p_149742_4_);
    }
    
    public void onBlockPlacedBy(final World p_149689_1_, final int p_149689_2_, final int p_149689_3_, final int p_149689_4_, final EntityLivingBase p_149689_5_, final ItemStack p_149689_6_) {
        final int l = MathHelper.floor_double(p_149689_5_.rotationYaw * 4.0f / 360.0f + 2.5) & 0x3;
        p_149689_1_.setBlockMetadataWithNotify(p_149689_2_, p_149689_3_, p_149689_4_, l, 2);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(final IIconRegister p_149651_1_) {
        this.field_149986_M = p_149651_1_.registerIcon(this.getTextureName() + "_face_" + (this.field_149985_a ? "on" : "off"));
        this.field_149984_b = p_149651_1_.registerIcon(this.getTextureName() + "_top");
        this.blockIcon = p_149651_1_.registerIcon(this.getTextureName() + "_side");
    }
}
