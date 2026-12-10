// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.effects;

import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.Potion;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.common.api.DamageSourceExtra;

public class PotionElectricJudgement extends Potion
{
    public PotionElectricJudgement(final int p_i1573_1_, final boolean p_i1573_2_, final int p_i1573_3_) {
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
        Minecraft.getMinecraft().renderEngine.getTexture(ClientProxy.titanpotions);
        Minecraft.getMinecraft().renderEngine.bindTexture(ClientProxy.titanpotions);
        return super.getStatusIconIndex();
    }
    
    public boolean isReady(final int p_76397_1_, final int p_76397_2_) {
        final int k = 60 >> p_76397_2_;
        return k <= 0 || p_76397_2_ >= 60 || p_76397_1_ % k == 0;
    }
    
    public void performEffect(final EntityLivingBase p_76394_1_, final int p_76394_2_) {
        if (p_76394_1_.isEntityAlive()) {
            if (!p_76394_1_.worldObj.isRemote && p_76394_1_.isEntityAlive()) {
                p_76394_1_.worldObj.addWeatherEffect(new EntityLightningBolt(p_76394_1_.worldObj, p_76394_1_.posX - 0.5, p_76394_1_.posY, p_76394_1_.posZ - 0.5));
            }
            p_76394_1_.attackEntityFrom(DamageSourceExtra.lightningBolt, 5.0f * p_76394_2_ + p_76394_2_);
            p_76394_1_.setFire(20 + p_76394_2_);
        }
        super.performEffect(p_76394_1_, p_76394_2_);
    }
}
