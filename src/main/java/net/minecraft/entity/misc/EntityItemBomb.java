// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import java.util.List;
import java.util.Iterator;

import net.minecraft.block.material.Material;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.*;
import net.minecraft.block.Block;
import net.minecraft.theTitans.init.TitanItems;
import java.util.ArrayList;
import net.minecraft.item.Item;
import net.mrbt0907.utils.Maths;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityItemBomb extends EntityGiantBomb
{
    private boolean startSpewing;
    private int xpTicks;
    
    public EntityItemBomb(final World p_i1773_1_) {
        super(p_i1773_1_);
        this.ticksExisted += this.rand.nextInt(200);
        this.setSize(16.0f, 16.0f);
        this.rotationYaw = (float)(Math.random() * 360.0);
        this.motionX = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 3.0f;
        this.motionY = (float)(Math.random() * 0.2) * 2.0f + 1.0;
        this.motionZ = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 3.0f;
    }
    
    public EntityItemBomb(final World p_i1775_1_, final double p_i1775_2_, final double p_i1775_4_, final double p_i1775_6_) {
        this(p_i1775_1_);
        this.setPosition(p_i1775_2_, p_i1775_4_, p_i1775_6_);
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, (byte) 0);
        this.dataWatcher.addObject(20, 0);
        this.getDataWatcher().addObjectByDataType(10, 5);
    }
    
    public int getItemAmount() {
        return this.dataWatcher.getWatchableObjectInt(20);
    }
    
    public void setItemCount(final int p_82215_1_) {
        this.dataWatcher.updateObject(20, p_82215_1_);
    }
    
    public ItemStack getEntityItem() {
        final ItemStack itemstack = this.getDataWatcher().getWatchableObjectItemStack(10);
        return (itemstack == null) ? new ItemStack(Blocks.bedrock) : itemstack;
    }
    
    public void setEntityItemStack(final ItemStack p_92058_1_) {
        this.getDataWatcher().updateObject(10, p_92058_1_);
        this.getDataWatcher().setObjectWatched(10);
    }
    
    public boolean getWildCard() {
        return this.dataWatcher.getWatchableObjectByte(19) == 1;
    }
    
    public void setWildCard(final boolean p_82201_1_) {
        this.setEntityItemStack(new ItemStack(Blocks.bedrock));
        this.dataWatcher.updateObject(19, (byte)(p_82201_1_ ? 1 : 0));
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setShort("Value", (short)this.getItemAmount());
        tagCompound.setBoolean("WildCard", this.getWildCard());
        if (this.getEntityItem() != null) {
            tagCompound.setTag("Item", this.getEntityItem().writeToNBT(new NBTTagCompound()));
        }
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setItemCount(tagCompund.getShort("Value"));
        this.setWildCard(tagCompund.getBoolean("WildCard"));
        final NBTTagCompound nbttagcompound1 = tagCompund.getCompoundTag("Item");
        this.setEntityItemStack(ItemStack.loadItemStackFromNBT(nbttagcompound1));
        this.getDataWatcher().getWatchableObjectItemStack(10);
    }
    
    public boolean isBurning() {
        return false;
    }
    
    protected float getGravityVelocity() {
        return 0.05f;
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
    }
    
    public boolean canBeCollidedWith() {
        return true;
    }

    public void applyEntityCollision(Entity p_70108_1_) {
    }

    public void onCollideWithPlayer(EntityPlayer p_70100_1_) {
    }

    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (!this.isDead && !this.worldObj.isRemote && source.getEntity() != null && !source.isExplosion()) {
            if (this.getWildCard()) {
                this.startSpewing = true;
            }
            else {
                for (int i1 = 0; i1 < this.getItemAmount(); ++i1) {
                    final EntityItem entityitem = new EntityItem(this.worldObj, this.posX, this.posY + 1.0, this.posZ, new ItemStack(this.getEntityItem().getItem(), 1, this.getEntityItem().getItemDamage()));
                    entityitem.delayBeforeCanPickup = 40;
                    entityitem.motionX = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 3.0f;
                    entityitem.motionY = (float)(Math.random() * 0.2) * 2.0f + 0.5;
                    entityitem.motionZ = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 3.0f;
                    this.worldObj.spawnEntityInWorld(entityitem);
                    this.setDead();
                }
            }
        }
        return true;
    }
    
    public void setDead() {
        super.setDead();
        this.playSound("random.explode", 5.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
        this.playSound("random.break", 5.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
        this.worldObj.spawnParticle((this.getItemAmount() >= 32) ? "hugeexplosion" : "largeexplode", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + 3.0 + (this.rand.nextDouble() - 0.5) * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
    }
    
    public void onUpdate() {
        this.onEntityUpdate();
        ++this.xpTicks;
        if (this.getWildCard() && this.xpTicks % 5 == 0) {
            if (Maths.chance()) {
                final Iterator<?> list = Item.itemRegistry.iterator();
                final List<Item> items = new ArrayList<>();
                while (list.hasNext()) {
                    final Item i = (Item)list.next();
                    if (i != null && i != TitanItems.ultimaBlade && i != TitanItems.optimaAxe) {
                        items.add(i);
                    }
                }
                if (!items.isEmpty()) {
                    final Item i = items.get(Maths.random(items.size() - 1));
                    if (i != null) {
                        this.setEntityItemStack(new ItemStack(i, i.getItemStackLimit(), 0));
                    }
                }
            }
            else {
                final Iterator<?> list = Block.blockRegistry.iterator();
                final List<Block> blocks = new ArrayList<>();
                while (list.hasNext()) {
                    final Block j = (Block)list.next();
                    if (j != null && j != Blocks.air) {
                        blocks.add(j);
                    }
                }
                if (!blocks.isEmpty()) {
                    final Block j = blocks.get(Maths.random(blocks.size() - 1));
                    if (j != null) {
                        this.setEntityItemStack(new ItemStack(j, 64, 0));
                    }
                }
            }
            if (this.startSpewing) {
                final EntityItem entityitem = new EntityItem(this.worldObj, this.posX, this.posY + 1.0, this.posZ, this.getEntityItem());
                entityitem.delayBeforeCanPickup = 40;
                entityitem.motionX = Maths.random(-1.0, 1.0) * 0.5;
                entityitem.motionY = Maths.random(0.5, 1.0) * 0.5;
                entityitem.motionZ = Maths.random(-1.0, 1.0) * 0.5;
                this.worldObj.spawnParticle((this.getItemAmount() >= 32) ? "hugeexplosion" : "largeexplode", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + 3.0 + (this.rand.nextDouble() - 0.5) * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
                this.playSound("mob.chicken.plop", 5.0f, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 1.75f);
                this.worldObj.spawnEntityInWorld(entityitem);
                this.setItemCount(this.getItemAmount() - 1);
            }
        }
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.motionY -= 0.03999999910593033;
        this.noClip = this.func_145771_j(this.posX, (this.boundingBox.minY + this.boundingBox.maxY) / 2.0, this.posZ);
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        float f = 0.98f;
        if (this.onGround) {
            f = this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY) - 1, MathHelper.floor_double(this.posZ)).slipperiness * 0.98f;
        }
        this.motionX *= f;
        this.motionY *= 0.9800000190734863;
        this.motionZ *= f;
        if (this.onGround) {
            this.motionY *= -0.5;
            if (Math.abs(this.motionX) < 1.0E-4) {
                this.motionX = 0.0;
            }
            if (Math.abs(this.motionZ) < 1.0E-4) {
                this.motionZ = 0.0;
            }
        }
        if (this.getEntityItem() == null) {
            this.setEntityItemStack(new ItemStack(Blocks.bedrock));
        }
        if (this.getItemAmount() < 1) {
            this.setDead();
        }
    }
}
