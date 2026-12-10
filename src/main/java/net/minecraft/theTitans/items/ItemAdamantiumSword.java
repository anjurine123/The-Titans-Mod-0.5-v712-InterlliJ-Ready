// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraftforge.common.util.EnumHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.misc.EntityImmortalItem;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOre;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.IGrowable;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.Entity;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemAdamantiumSword extends ItemTitanSword
{
    public static ToolMaterial enumToolMaterialAdamantium;
    
    public ItemAdamantiumSword() {
        super("adamantium", ItemAdamantiumSword.enumToolMaterialAdamantium, -1, -1);
    }
    
    @Override
    public boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        stack.damageItem(1, attacker);
        if (target != null && !target.worldObj.isRemote && !TheTitans.isQuackos(target)) {
            super.hitEntity(stack, target, attacker);
            target.motionY += 4.0 - target.getDistanceToEntity(attacker) * 0.1;
            target.hurtResistantTime = 0;
            if (target.height < 6.0f && !(target instanceof EntityTitan)) {
                if (target.onGround) {
                    return true;
                }
            }
            try {
                ReflectionHelper.findField(EntityLivingBase.class, new String[] { "recentlyHit", "field_70718_bc" }).setInt(target, 100);
            }
            catch (final Exception e) {
                target.hurtResistantTime = 0;
            }
            try {
                ReflectionHelper.findField(EntityLivingBase.class, new String[] { "hurt_timer" }).setInt(target, 0);
                target.hurtResistantTime = 0;
            }
            catch (final Exception e) {
                target.hurtResistantTime = 0;
            }
            target.setHealth(target.getHealth() - this.getDamage() * TheTitans.getBonusDamageVSGiantMobs(target instanceof EntityTitan));
            target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), this.getDamage() * TheTitans.getBonusDamageVSGiantMobs(target instanceof EntityTitan));
            target.playSound("thetitans:titanpunch", 10.0f, 1.0f);
            if (target.height == 50.0f && target.width == 15.0f) {
                target.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(0.0);
                target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), 40.0f);
                target.handleHealthUpdate((byte)3);
                target.addPotionEffect(new PotionEffect(ClientProxy.death.id, Integer.MAX_VALUE, 19));
                ++target.deathTime;
            }
        }
        return true;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final int x, final int y, final int z, final EntityPlayer player) {
        return true;
    }
    
    public static MovingObjectPosition raytraceFromEntity(final World world, final Entity player, final boolean wut, final double range) {
        final float f = 1.0f;
        final float f2 = player.prevRotationPitch + (player.rotationPitch - player.prevRotationPitch) * f;
        final float f3 = player.prevRotationYaw + (player.rotationYaw - player.prevRotationYaw) * f;
        final double d0 = player.prevPosX + (player.posX - player.prevPosX) * f;
        double d2 = player.prevPosY + (player.posY - player.prevPosY) * f;
        if (!world.isRemote && player instanceof EntityPlayer) {
            d2 += 1.62;
        }
        final double d3 = player.prevPosZ + (player.posZ - player.prevPosZ) * f;
        final Vec3 vec3 = Vec3.createVectorHelper(d0, d2, d3);
        final float f4 = MathHelper.cos(-f3 * 0.017453292f - 3.1415927f);
        final float f5 = MathHelper.sin(-f3 * 0.017453292f - 3.1415927f);
        final float f6 = -MathHelper.cos(-f2 * 0.017453292f);
        final float f7 = MathHelper.sin(-f2 * 0.017453292f);
        final float f8 = f5 * f6;
        final float f9 = f4 * f6;
        final Vec3 vec4 = vec3.addVector(f8 * range, f7 * range, f9 * range);
        return world.rayTraceBlocks(vec3, vec4, wut);
    }
    
    @Override
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        final MovingObjectPosition raycast = raytraceFromEntity(entityLiving.worldObj, entityLiving, true, 6.0);
        if (!entityLiving.worldObj.isRemote && raycast != null) {
            final Block block = entityLiving.worldObj.getBlock(raycast.blockX, raycast.blockY, raycast.blockZ);
            if ((block instanceof IGrowable && !(block instanceof BlockGrass)) || block.getMaterial() == Material.circuits || block instanceof BlockOre) {
                entityLiving.worldObj.func_147480_a(raycast.blockX, raycast.blockY, raycast.blockZ, true);
            }
            else {
                final int l = entityLiving.worldObj.getBlockMetadata(raycast.blockX, raycast.blockY, raycast.blockZ);
                entityLiving.worldObj.playAuxSFX(2001, raycast.blockX, raycast.blockY, raycast.blockZ, Block.getIdFromBlock(block) + (l << 12));
                final EntityItem entityitem = new EntityItem(entityLiving.worldObj, raycast.blockX, raycast.blockY, raycast.blockZ, new ItemStack(Item.getItemFromBlock(block), 1, l));
                entityLiving.worldObj.spawnEntityInWorld(entityitem);
                entityLiving.worldObj.setBlockToAir(raycast.blockX, raycast.blockY, raycast.blockZ);
            }
        }
        return super.onEntitySwing(entityLiving, stack);
    }
    
    public boolean isDamageable() {
        return false;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return new EntityImmortalItem(world, location, itemstack);
    }
    
    @Override
    protected double getRange() {
        return 16.0;
    }
    
    @Override
    protected double getDashSpeed() {
        return 12.0;
    }
    
    public int getUseTime() {
        return 5;
    }
    
    public int getHurtTime() {
        return 5;
    }
    
    @Override
    protected int getMaxUses() {
        return 19;
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        super.setDamage(stack, 0);
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return TheTitans.godly;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return true;
    }
    
    static {
        ItemAdamantiumSword.enumToolMaterialAdamantium = EnumHelper.addToolMaterial("Adamantium", Integer.MAX_VALUE, 2, 9999999.0f, 1.0E19f, 0);
    }
}
