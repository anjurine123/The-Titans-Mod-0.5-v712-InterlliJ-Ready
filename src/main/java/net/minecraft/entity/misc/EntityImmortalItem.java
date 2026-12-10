// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import java.util.List;

import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public class EntityImmortalItem extends EntityItem
{
    public EntityImmortalItem(final World world, final Entity original, final ItemStack stack) {
        this(world, original.posX, original.posY, original.posZ, stack);
        this.delayBeforeCanPickup = 20;
        this.motionX = original.motionX;
        this.motionY = original.motionY;
        this.motionZ = original.motionZ;
        this.setEntityItemStack(stack);
        this.ignoreFrustumCheck = true;
    }
    
    public EntityImmortalItem(final World world, final double x, final double y, final double z, final ItemStack stack) {
        super(world, x, y, z);
        this.setEntityItemStack(stack);
    }
    
    public EntityImmortalItem(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
        this.isImmuneToFire = true;
    }
    
    public EntityImmortalItem(final World world) {
        super(world);
        this.isImmuneToFire = true;
    }
    
    protected void dealFireDamage(final int damage) {
    }
    
    public boolean isEntityInvulnerable() {
        return true;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float damage) {
        final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, -1.0);
        if (player != null) {
            this.delayBeforeCanPickup = 0;
            this.copyLocationAndAnglesFrom(player);
        }
        return false;
    }
    
    public void onUpdate() {
        final ItemStack stack = this.getDataWatcher().getWatchableObjectItemStack(10);
        if (stack != null && stack.getItem() != null && stack.getItem().onEntityItemUpdate(this)) {
            return;
        }
        if (this.getEntityItem() == null) {
            this.setDead();
        }
        else {
            this.onEntityUpdate();
            if (this.delayBeforeCanPickup > 0) {
                --this.delayBeforeCanPickup;
            }
            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
            this.motionY -= 0.03999999910593033;
            this.noClip = this.func_145771_j(this.posX, (this.boundingBox.minY + this.boundingBox.maxY) / 2.0, this.posZ);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            final boolean flag = (int)this.prevPosX != (int)this.posX || (int)this.prevPosY != (int)this.posY || (int)this.prevPosZ != (int)this.posZ;
            if (flag || this.ticksExisted % 25 == 0) {
                if (this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ)).getMaterial() == Material.lava) {
                    this.motionY = 0.20000000298023224;
                    this.motionX = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f;
                    this.motionZ = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f;
                    this.playSound("random.fizz", 0.4f, 2.0f + this.rand.nextFloat() * 0.4f);
                }
                if (!this.worldObj.isRemote) {
                    this.searchForOtherItemsNearby2();
                }
            }
            float f = 0.98f;
            if (this.onGround) {
                f = this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY) - 1, MathHelper.floor_double(this.posZ)).slipperiness * 0.98f;
            }
            this.motionX *= f;
            this.motionY *= 0.9800000190734863;
            this.motionZ *= f;
            if (this.onGround) {
                this.motionY *= -0.5;
            }
            ++this.age;
            final ItemStack item = this.getDataWatcher().getWatchableObjectItemStack(10);
            if (!this.worldObj.isRemote && this.age >= this.lifespan && item == null) {
                this.setDead();
            }
            if (item != null && item.stackSize <= 0) {
                this.setDead();
            }
        }
    }
    
    private void searchForOtherItemsNearby2() {
        for (final EntityItem entityitem : (List<EntityItem>)this.worldObj.getEntitiesWithinAABB(EntityItem.class, this.boundingBox.expand(0.5, 0.0, 0.5))) {
            this.combineItems(entityitem);
        }
    }
}
