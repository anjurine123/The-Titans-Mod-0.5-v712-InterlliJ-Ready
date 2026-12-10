// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.deity;

import thehippomaster.MutantCreatures.MutantZombie;
import net.minecraft.entity.titan.minion.EntityGiantZombieBetter;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.entity.titan.minion.EntitySpiderMinion;
import net.minecraft.entity.monster.EntitySlime;
import thehippomaster.MutantCreatures.MutantSkeleton;
import net.minecraft.entity.titan.minion.EntityWitherMinion;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import net.minecraft.entity.titan.minion.EntitySilverfishMinion;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.titan.minion.EntityGhastGuard;
import net.minecraft.entity.titan.minion.EntityPigZombieMinion;
import net.minecraft.entity.titan.EntitySlimeTitan;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import thehippomaster.MutantCreatures.MutantEnderman;
import net.minecraft.entity.titan.minion.EntityEnderColossusCrystal;
import net.minecraft.entity.titan.minion.EntityDragonMinion;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import thehippomaster.MutantCreatures.MutantCreeper;
import cpw.mods.fml.common.Loader;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.titan.EntityCaveSpiderTitan;
import net.minecraft.entity.titan.minion.EntityCaveSpiderMinion;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.titan.minion.EntityBlazeMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.EntityTitanSpirit;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EnumTitanStatus;
import net.minecraft.entity.god.EnumGodStatus;
import net.minecraft.command.IEntitySelector;

public interface IDeity
{
    IEntitySelector PlayerBlood = p_179983_1_ -> p_179983_1_ != null && (!(p_179983_1_ instanceof EntityPlayer) || !((EntityPlayer)p_179983_1_).capabilities.isCreativeMode) && !TheTitans.isADudEntity(p_179983_1_) && p_179983_1_.isEntityAlive() && !p_179983_1_.isDead && (p_179983_1_ instanceof EntityPlayer || p_179983_1_ instanceof EntityVillager || p_179983_1_ instanceof EntityGolem || p_179983_1_ instanceof EntityTameable);
    IEntitySelector SearchForAThingToKill = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && (!(p_179983_1_ instanceof EntityTitan) || p_179983_1_ instanceof EntitySnowGolemTitan || p_179983_1_ instanceof EntityIronGolemTitan || p_179983_1_ instanceof EntityGargoyleTitan || p_179983_1_ instanceof EntityWitherzilla) && (!(p_179983_1_ instanceof EntityPlayer) || !((EntityPlayer)p_179983_1_).capabilities.isCreativeMode) && (!(p_179983_1_ instanceof EntityAnimal) || p_179983_1_ instanceof EntityTameable) && !(p_179983_1_ instanceof EntityAmbientCreature) && !(p_179983_1_ instanceof EntityWaterMob) && !(p_179983_1_ instanceof IMob) && !(p_179983_1_ instanceof IMinion) && !TheTitans.isADudEntity(p_179983_1_) && p_179983_1_.isEntityAlive() && !p_179983_1_.isDead;
    IEntitySelector OGSearchForAThingToKill = p_179983_1_ -> p_179983_1_ != null && (!(p_179983_1_ instanceof EntityPlayer) || !((EntityPlayer)p_179983_1_).capabilities.isCreativeMode) && p_179983_1_.isEntityAlive() && !p_179983_1_.isDead;
    IEntitySelector BlazeTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && !(p_179983_1_ instanceof EntityBlazeMinion) && !(p_179983_1_ instanceof EntityBlazeTitan);
    IEntitySelector CaveSpiderTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && !(p_179983_1_ instanceof EntityCaveSpiderMinion) && !(p_179983_1_ instanceof EntityCaveSpiderTitan);
    IEntitySelector CreeperTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && ((!(p_179983_1_ instanceof EntityCreeperMinion) && !(p_179983_1_ instanceof EntityCreeperTitan)) || (Loader.isModLoaded("MutantCreatures") && !(p_179983_1_ instanceof MutantCreeper)));
    IEntitySelector EnderColossusSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && ((!(p_179983_1_ instanceof EntityEndermanMinion) && !(p_179983_1_ instanceof EntityEnderColossus) && !(p_179983_1_ instanceof EntityDragon) && !(p_179983_1_ instanceof EntityDragonMinion) && !(p_179983_1_ instanceof EntityEnderColossusCrystal)) || (Loader.isModLoaded("MutantCreatures") && !(p_179983_1_ instanceof MutantEnderman)));
    IEntitySelector GhastTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && !(p_179983_1_ instanceof EntityGhastMinion) && !(p_179983_1_ instanceof EntityGhastTitan);
    IEntitySelector MagmaCubeTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && !(p_179983_1_ instanceof EntityMagmaCube) && (!(p_179983_1_ instanceof EntityMagmaCubeTitan) || p_179983_1_ instanceof EntitySlimeTitan);
    IEntitySelector PigZombieTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && !(p_179983_1_ instanceof EntityPigZombieMinion) && !(p_179983_1_ instanceof EntityGhastGuard) && !(p_179983_1_ instanceof EntityPigZombieTitan);
    IEntitySelector SilverfishTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && !(p_179983_1_ instanceof EntitySilverfishMinion) && !(p_179983_1_ instanceof EntitySilverfishTitan);
    IEntitySelector SkeletonTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && ((!(p_179983_1_ instanceof EntitySkeletonMinion) && !(p_179983_1_ instanceof EntitySkeletonTitan) && !(p_179983_1_ instanceof EntityWitherMinion)) || (Loader.isModLoaded("MutantCreatures") && !(p_179983_1_ instanceof MutantSkeleton)));
    IEntitySelector SlimeTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && (!(p_179983_1_ instanceof EntitySlime) || p_179983_1_ instanceof EntityMagmaCube) && (!(p_179983_1_ instanceof EntitySlimeTitan) || p_179983_1_ instanceof EntityMagmaCubeTitan);
    IEntitySelector SpiderTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isQuackos(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && !(p_179983_1_ instanceof EntitySpiderMinion) && (!(p_179983_1_ instanceof EntitySpiderTitan) || p_179983_1_ instanceof EntityCaveSpiderTitan);
    IEntitySelector ZombieTitanSorter = p_179983_1_ -> p_179983_1_ != null && !TheTitans.isADudEntity(p_179983_1_) && !(p_179983_1_ instanceof EntityTitanSpirit) && ((!(p_179983_1_ instanceof EntityZombieMinion) && !(p_179983_1_ instanceof EntityZombieTitan) && !(p_179983_1_ instanceof EntityGiantZombieBetter)) || (Loader.isModLoaded("MutantCreatures") && !(p_179983_1_ instanceof MutantZombie)));
    
    int getNameColor();
    
    boolean shouldCrush();
    
    EnumDeityType getDeityType();
    
    EnumGodStatus getGodStatus();
    
    EnumTitanStatus getTitanStatus();
}
