// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.effects;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.EntityTitanSpirit;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;

public class PotionDeath extends Potion
{
    private static final ResourceLocation advancedwither;
    
    public PotionDeath(final int p_i1573_1_, final boolean p_i1573_2_, final int p_i1573_3_) {
        super(p_i1573_1_, p_i1573_2_, p_i1573_3_);
    }
    
    public Potion setIconIndex(final int x, final int y) {
        super.setIconIndex(x, y);
        return this;
    }
    
    public boolean isBadEffect() {
        return true;
    }
    
    public int getStatusIconIndex() {
        Minecraft.getMinecraft().renderEngine.getTexture(PotionDeath.advancedwither);
        Minecraft.getMinecraft().renderEngine.bindTexture(PotionDeath.advancedwither);
        return super.getStatusIconIndex();
    }
    
    public boolean isReady(final int p_76397_1_, final int p_76397_2_) {
        final int k = 40 >> p_76397_2_;
        return k <= 0 || p_76397_2_ >= 40 || p_76397_1_ % k == 0;
    }
    
    public void performEffect(final EntityLivingBase p_76394_1_, final int p_76394_2_) {
        p_76394_1_.attackEntityFrom(DamageSourceExtra.outOfWorld, 40.0f * p_76394_2_);
        p_76394_1_.setFire(20);
        if (p_76394_1_.deathTime > 0) {
            ++p_76394_1_.deathTime;
            if (p_76394_1_.deathTime > 20) {
                p_76394_1_.setDead();
            }
        }
        if (p_76394_1_.getMaxHealth() > 1.0E7f && !(p_76394_1_ instanceof EntityTitanSpirit) && !(p_76394_1_ instanceof EntityTitan) && !(p_76394_1_ instanceof EntityPlayer)) {
            p_76394_1_.playSound("random.explode", 2.0f, 1.0f + p_76394_1_.getRNG().nextFloat());
            p_76394_1_.setHealth(p_76394_1_.getHealth() / 2.0f);
            if (p_76394_1_.getHealth() <= 1.0f) {
                p_76394_1_.worldObj.createExplosion(null, p_76394_1_.posX, p_76394_1_.posY, p_76394_1_.posZ, 7.0f, false);
                p_76394_1_.setDead();
            }
        }
        super.performEffect(p_76394_1_, p_76394_2_);
    }
    
    static {
        advancedwither = new ResourceLocation(TheTitans.MODID, "/textures/entities/effects/withered.png".substring(1));
    }
}
