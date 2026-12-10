// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.api;

import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;

public class DamageSourceExtra extends DamageSource
{
    public static DamageSource wip;
    public static DamageSource destroy;
    public static DamageSource lightningBolt;
    public static DamageSource mindCrush;
    public static DamageSource radiation;
    
    public DamageSourceExtra(final String damageTypeIn) {
        super(damageTypeIn);
    }
    
    public static DamageSource causeSoulStealingDamage(final Entity p_92087_0_) {
        return new EntityDamageSource("soulSucking", p_92087_0_).setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode().setMagicDamage();
    }
    
    public static DamageSource causeSquishingDamage(final Entity p_92087_0_) {
        return new EntityDamageSource("squash", p_92087_0_).setDamageBypassesArmor().setDifficultyScaled();
    }
    
    public static DamageSource causeArmorPiercingMobDamage(final Entity p_92087_0_) {
        return new EntityDamageSource("mob", p_92087_0_).setDamageBypassesArmor().setDamageIsAbsolute();
    }
    
    public static DamageSource causeAntiTitanDamage(final Entity p_92087_0_) {
        return new EntityDamageSource("mob", p_92087_0_).setDamageBypassesArmor().setDamageIsAbsolute();
    }
    
    public static DamageSource causeHarcadiumArrowDamage(final EntityHarcadiumArrow arrow, final Entity p_76353_1_) {
        return new EntityDamageSourceIndirect("arrow", arrow, p_76353_1_).setDamageAllowedInCreativeMode().setDamageBypassesArmor().setDamageIsAbsolute();
    }
    
    public static DamageSource causeHomingSkullDamage(final Entity p_92087_0_) {
        return new EntityDamageSource("arrow", p_92087_0_).setDamageBypassesArmor();
    }
    
    public static DamageSource causeHomingSkullDamageVSEnderDragon(final Entity p_92087_0_) {
        return new EntityDamageSource("arrow", p_92087_0_).setDamageBypassesArmor().setExplosion();
    }
    
    public static DamageSource causeVaroizationDamage(final Entity p_92087_0_) {
        return new EntityDamageSource("vaporize", p_92087_0_).setDamageBypassesArmor().setMagicDamage();
    }
    
    public static DamageSource causeCreeperTitanExplosionDamage(final Entity p_92087_0_) {
        return new EntityDamageSource("explosion.player", p_92087_0_).setDifficultyScaled().setDamageBypassesArmor().setExplosion();
    }
    
    static {
        DamageSourceExtra.wip = new DamageSource("wip").setDamageBypassesArmor().setDamageAllowedInCreativeMode().setDamageIsAbsolute();
        DamageSourceExtra.destroy = new DamageSource("outOfWorld").setDamageBypassesArmor().setDamageAllowedInCreativeMode().setDamageIsAbsolute().setDifficultyScaled();
        DamageSourceExtra.lightningBolt = new DamageSource("lightningBolt").setFireDamage().setDamageBypassesArmor().setDamageIsAbsolute();
        DamageSourceExtra.mindCrush = new DamageSource("mindcrush").setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode();
        DamageSourceExtra.radiation = new DamageSource("radiation").setDamageBypassesArmor().setDamageIsAbsolute();
    }
}
