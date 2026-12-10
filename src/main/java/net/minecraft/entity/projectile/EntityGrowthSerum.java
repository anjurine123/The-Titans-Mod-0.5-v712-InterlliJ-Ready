// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityList;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.misc.EntityThinUndeadOther;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.misc.EntityUndeadOther;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.entity.titan.EntityGargoyle;
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.titan.EntityCaveSpiderTitan;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.titan.EntitySlimeTitan;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import java.util.HashMap;

public class EntityGrowthSerum extends EntityThrowable
{
    private static HashMap<Class<? extends EntityLivingBase>, Class<? extends EntityLivingBase>> mobToTitan;
    
    public EntityGrowthSerum(final World worldIn) {
        super(worldIn);
        EntityGrowthSerum.mobToTitan.put(EntitySnowman.class, EntitySnowGolemTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySlime.class, EntitySlimeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityMagmaCube.class, EntityMagmaCubeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySilverfish.class, EntitySilverfishTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityCaveSpider.class, EntityCaveSpiderTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySpider.class, EntitySpiderTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityGargoyle.class, EntityGargoyleTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityZombie.class, EntityZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityUndeadOther.class, EntityZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityPigZombie.class, EntityPigZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySkeleton.class, EntitySkeletonTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityThinUndeadOther.class, EntitySkeletonTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityCreeper.class, EntityCreeperTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityBlaze.class, EntityBlazeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityIronGolem.class, EntityIronGolemTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityGhast.class, EntityGhastTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityEnderman.class, EntityEnderColossus.class);
        this.setSize(0.5f, 0.5f);
    }
    
    public EntityGrowthSerum(final World worldIn, final EntityLivingBase p_i1780_2_) {
        super(worldIn, p_i1780_2_);
        EntityGrowthSerum.mobToTitan.put(EntitySnowman.class, EntitySnowGolemTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySlime.class, EntitySlimeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityMagmaCube.class, EntityMagmaCubeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySilverfish.class, EntitySilverfishTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityCaveSpider.class, EntityCaveSpiderTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySpider.class, EntitySpiderTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityGargoyle.class, EntityGargoyleTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityZombie.class, EntityZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityUndeadOther.class, EntityZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityPigZombie.class, EntityPigZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySkeleton.class, EntitySkeletonTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityThinUndeadOther.class, EntitySkeletonTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityCreeper.class, EntityCreeperTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityBlaze.class, EntityBlazeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityIronGolem.class, EntityIronGolemTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityGhast.class, EntityGhastTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityEnderman.class, EntityEnderColossus.class);
        this.setSize(0.5f, 0.5f);
    }
    
    public EntityGrowthSerum(final World worldIn, final double p_i1781_2_, final double p_i1781_4_, final double p_i1781_6_) {
        super(worldIn, p_i1781_2_, p_i1781_4_, p_i1781_6_);
        EntityGrowthSerum.mobToTitan.put(EntitySnowman.class, EntitySnowGolemTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySlime.class, EntitySlimeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityMagmaCube.class, EntityMagmaCubeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySilverfish.class, EntitySilverfishTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityCaveSpider.class, EntityCaveSpiderTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySpider.class, EntitySpiderTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityGargoyle.class, EntityGargoyleTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityZombie.class, EntityZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityUndeadOther.class, EntityZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityPigZombie.class, EntityPigZombieTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntitySkeleton.class, EntitySkeletonTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityThinUndeadOther.class, EntitySkeletonTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityCreeper.class, EntityCreeperTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityBlaze.class, EntityBlazeTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityIronGolem.class, EntityIronGolemTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityGhast.class, EntityGhastTitan.class);
        EntityGrowthSerum.mobToTitan.put(EntityEnderman.class, EntityEnderColossus.class);
        this.setSize(0.5f, 0.5f);
    }
    
    protected void onImpact(final MovingObjectPosition p_70184_1_) {
        if (!this.worldObj.isRemote) {
            if (p_70184_1_.entityHit != null) {
                if (p_70184_1_.entityHit instanceof EntityLivingBase && !p_70184_1_.entityHit.isDead) {
                    final EntityLivingBase mob = (EntityLivingBase)p_70184_1_.entityHit;
                    if (containsTitan(mob)) {
                        final EntityLivingBase living = getTitan(mob);
                        if (living != null) {
                            living.copyLocationAndAnglesFrom(mob);
                            this.worldObj.spawnEntityInWorld(living);
                            mob.setDead();
                        }
                    }
                    else if (mob.isEntityAlive()) {
                        mob.playSound("game.player.hurt", 2.0f, 2.0f);
                        mob.setFire(20);
                        mob.attackEntityFrom(DamageSourceExtra.wip, 2000.0f);
                        this.dropItem(TitanItems.growthSerum, 1);
                        this.setDead();
                    }
                }
            }
            else {
                this.playSound("game.player.hurt", 2.0f, 2.0f);
                this.dropItem(TitanItems.growthSerum, 1);
                this.setDead();
            }
        }
    }
    
    public static EntityLivingBase getTitan(final EntityLivingBase living) {
        final String name = EntityList.classToStringMapping.get(EntityGrowthSerum.mobToTitan.get(living.getClass())).toString();
        final EntityLivingBase mob = (EntityLivingBase)EntityList.createEntityByName(name, living.worldObj);
        if (living instanceof EntitySkeleton && ((EntitySkeleton)living).getSkeletonType() == 1) {
            ((EntitySkeletonTitan)mob).setSkeletonType(1);
        }
        if (living instanceof EntityLiving) {
            ((EntityLiving)mob).onSpawnWithEgg(null);
        }
        return mob;
    }
    
    public static boolean containsTitan(final EntityLivingBase living) {
        for (final Class key : EntityGrowthSerum.mobToTitan.keySet()) {
            if (living.getClass().isAssignableFrom(key)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        EntityGrowthSerum.mobToTitan = new HashMap<>();
    }
}
