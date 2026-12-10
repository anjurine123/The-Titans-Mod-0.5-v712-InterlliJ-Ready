// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.MathHelper;
import net.minecraft.block.Block;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntityMob;

public class EntitySkulling extends EntityMob
{
    private int hideTimer;
    
    public EntitySkulling(final World p_i1743_1_) {
        super(p_i1743_1_);
        this.setSize(0.6f, 0.6f);
    }
    
    @SideOnly(Side.CLIENT)
    public int getHideTimer() {
        return this.hideTimer;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleHealthUpdate(final byte p_70103_1_) {
        if (p_70103_1_ == 4) {
            this.hideTimer = 100;
            this.playSound("random.pop", 1.0f, 1.0f);
        }
        else {
            super.handleHealthUpdate(p_70103_1_);
        }
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte) 0);
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(24.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.800000011920929);
    }
    
    protected Entity findPlayerToAttack() {
        return this.worldObj.getClosestVulnerablePlayerToEntity(this, 24.0);
    }
    
    public boolean isSheilded() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 0x1) != 0x0;
    }
    
    public void setSheilded(final boolean p_70839_1_) {
        byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        if (p_70839_1_) {
            b0 |= 0x1;
        }
        else {
            b0 &= 0xFFFFFFFE;
        }
        this.dataWatcher.updateObject(16, b0);
    }
    
    public boolean attackEntityFrom(final DamageSource p_70097_1_, float p_70097_2_) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (super.attackEntityFrom(p_70097_1_, p_70097_2_)) {
            final Entity entity = p_70097_1_.getEntity();
            if (entity != null) {
                if ((this.rand.nextInt(4) == 0 || p_70097_2_ > 10.0f) && !this.isSheilded()) {
                    this.worldObj.setEntityState(this, (byte)4);
                    this.hideTimer = 100;
                    this.playSound("random.pop", 1.0f, 1.0f);
                }
                if (this.isSheilded()) {
                    p_70097_2_ *= 0.2f;
                }
            }
            return true;
        }
        return false;
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isSheilded()) {
            this.motionX *= 0.25;
            this.motionZ *= 0.25;
        }
        if (this.hideTimer > 0) {
            --this.hideTimer;
        }
        this.setSheilded(this.hideTimer > 0);
    }
    
    protected String getLivingSound() {
        return "mob.spider.say";
    }
    
    protected String getHurtSound() {
        return "mob.spider.say";
    }
    
    protected String getDeathSound() {
        return "mob.spider.death";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("mob.spider.step", 0.15f, 1.25f);
    }
    
    protected void attackEntity(final Entity p_70785_1_, final float p_70785_2_) {
        if (p_70785_2_ > 2.0f && p_70785_2_ < 6.0f && this.rand.nextInt(10) == 0 && !this.isSheilded()) {
            if (this.onGround) {
                final double d0 = p_70785_1_.posX - this.posX;
                final double d2 = p_70785_1_.posZ - this.posZ;
                final float f2 = MathHelper.sqrt_double(d0 * d0 + d2 * d2);
                this.motionX = d0 / f2 * 0.5 * 0.800000011920929 + this.motionX * 0.20000000298023224;
                this.motionZ = d2 / f2 * 0.5 * 0.800000011920929 + this.motionZ * 0.20000000298023224;
                this.motionY = 0.4000000059604645;
            }
        }
        else {
            super.attackEntity(p_70785_1_, p_70785_2_);
        }
    }
    
    protected Item getDropItem() {
        return Item.getItemFromBlock(Blocks.sand);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        super.dropFewItems(p_70628_1_, p_70628_2_);
        if (p_70628_1_ && (this.rand.nextInt(3) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
            this.dropItem(Items.spider_eye, 1);
        }
    }
    
    public void setInWeb() {
    }
    
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.ARTHROPOD;
    }
    
    public boolean isPotionApplicable(final PotionEffect p_70687_1_) {
        return p_70687_1_.getPotionID() != Potion.poison.id && super.isPotionApplicable(p_70687_1_);
    }
}
