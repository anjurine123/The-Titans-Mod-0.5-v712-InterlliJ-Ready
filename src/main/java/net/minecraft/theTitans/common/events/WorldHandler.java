// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.events;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.misc.*;
import net.minecraft.entity.projectile.*;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.theTitans.client.api.userInterface.EnumPostMode;
import net.minecraft.theTitans.client.api.userInterface.GuiDialogueTip;
import net.minecraft.theTitans.client.api.userInterface.GuiEventPreTitanTip;
import net.minecraft.world.WorldProvider;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import net.minecraft.entity.titan.minion.EntityBlazeMinion;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.titan.minion.EntityPigZombieMinion;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.titan.minion.EntityCaveSpiderMinion;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.titan.minion.EntitySpiderMinion;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.titan.minion.EntitySilverfishMinion;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.MapGenNetherBridge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraft.world.WorldServer;
import net.minecraft.theTitans.client.api.GuiEntry;
import net.minecraftforge.event.world.WorldEvent;

import java.util.*;

import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.theTitans.common.network.NetworkHandler;
import net.minecraft.theTitans.common.network.packets.PacketWorldData;
import net.minecraft.entity.monster.EntityMob;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import cpw.mods.fml.common.eventhandler.EventPriority;
import net.minecraft.stats.StatList;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.Item;
import net.minecraft.theTitans.common.CommonProxy;
import net.minecraft.potion.Potion;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.titan.minion.EntityWitherzillaMinion;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.theTitans.client.ClientProxy;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

import java.lang.reflect.Field;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.command.IEntitySelector;
import net.minecraft.entity.EntityCreature;
import net.minecraft.theTitans.common.configs.TitanConfig;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.deity.EntityDeity;
import net.minecraft.theTitans.items.ItemTitanArmor;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.EntityLiving;
import net.minecraft.theTitans.common.ChunkLoadingEvent;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.entity.titan.EntityTitanSpirit;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.titan.minion.ITemplar;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.entity.EntityLivingBase;

public class WorldHandler
{
    private static HashMap<Class<? extends EntityLivingBase>, Class<? extends EntityLivingBase>> minionSwap;
    
    public WorldHandler() {
        Map<EntityLivingBase, Integer> ticks = new HashMap<>();
    }

    @SubscribeEvent
    public void onLivingUpdate(final LivingEvent event) {
        if (event instanceof net.minecraftforge.event.entity.living.LivingSetAttackTargetEvent) {
            return;
        }
        final World world = event.entityLiving.worldObj;
        world.theProfiler.startSection("onTitanLivingUpdate");
        if (event.entityLiving.getMaxHealth() < 0.0f) {
            event.entity.isDead = true;
        }
        if (event.entity instanceof EntityDragonPart) {
            event.entity.extinguish();
        }
        if (event.entityLiving instanceof EntityEnderman) {
            final EntityEnderman entity = (EntityEnderman)event.entityLiving;
            if (entity.getEntityToAttack() != null && !entity.getEntityToAttack().isEntityAlive()) {
                entity.setTarget(null);
            }
            if (entity.getAttackTarget() != null && !entity.getAttackTarget().isEntityAlive()) {
                entity.setAttackTarget(null);
            }
            if (entity.getEntityToAttack() != null || entity.getAttackTarget() != null) {
                entity.setScreaming(true);
            }
        }
        if (!world.isRemote && event.entityLiving instanceof EntityPlayer) {
            final EntityPlayer entity2 = (EntityPlayer)event.entityLiving;
            if (entity2.isEntityAlive()) {
                if (entity2.ticksExisted % 100 == 0) {
                    final float prevHealth = entity2.getHealth();
                    final AttributeModifier playerHealth = new AttributeModifier(UUID.fromString("2cbbaa4a-78c1-11ec-90d6-0242ac120042"), "Player Health", entity2.experienceLevel * 2, 0);
                    final IAttributeInstance iattributeinstance = entity2.getEntityAttribute(SharedMonsterAttributes.maxHealth);
                    iattributeinstance.removeModifier(playerHealth);
                    iattributeinstance.applyModifier(playerHealth);
                    entity2.setHealth(prevHealth);
                }
                if (entity2.ticksExisted % 100 == 0) {
                    final AttributeModifier playerAttack = new AttributeModifier(UUID.fromString("2cbbaa4a-78c1-11ec-90d6-0242ac120069"), "Player Attack", (entity2.experienceLevel / 20 > 99) ? 99.0 : ((double)(entity2.experienceLevel / 20)), 0);
                    final IAttributeInstance iattributeinstance2 = entity2.getEntityAttribute(SharedMonsterAttributes.attackDamage);
                    iattributeinstance2.removeModifier(playerAttack);
                    iattributeinstance2.applyModifier(playerAttack);
                }
                if ((entity2.dimension == 0 || entity2.dimension == -1) && entity2.ticksExisted > 60 && entity2.ticksExisted % 20 == 0) {
                    TheTitans.setLayer(world, TitanBlocks.corminium, (int)entity2.posX, 0, (int)entity2.posZ, 32);
                    TheTitans.setLayer(world, TitanBlocks.bedrock_block, (int)entity2.posX, 1, (int)entity2.posZ, 32);
                    TheTitans.setLayer(world, Blocks.bedrock, (int)entity2.posX, 2, (int)entity2.posZ, 32);
                }
                if (entity2.capabilities.isFlying && entity2.moveForward == 0.0f && entity2.moveStrafing == 0.0f) {
                    entity2.motionX *= 0.0;
                    entity2.motionZ *= 0.0;
                }
            }
            if (!world.loadedEntityList.isEmpty() && !world.isRemote) {
                for (int i = 0; i < world.loadedEntityList.size(); ++i) {
                    final Entity check = (Entity) world.loadedEntityList.get(i);
                    if ((check instanceof IDeity || (check instanceof ITemplar && ((ITemplar)check).getMinionType() == EnumMinionType.LORD)) && check.isDead) {
                        if ((check instanceof EntityLivingBase && ((EntityLivingBase)check).getHealth() > 0.0f) || (check instanceof EntityTitan && ((EntityTitan)check).getTitanHealth() > 0.0f)) {
                            check.onUpdate();
                        }
                        if (check instanceof EntityTitan && ((EntityTitan)check).getTitanHealth() <= 0.0f) {
                            check.setDead();
                        }
                        if (check instanceof EntityTitanSpirit) {
                            check.setDead();
                        }
                    }
                }
            }
        }
        if (event.entityLiving instanceof IMinion && ((IMinion)event.entityLiving).getMinionType() == EnumMinionType.LORD) {
            if (event.entityLiving.motionX > 1.75 || event.entityLiving.motionX < -1.75) {
                event.entityLiving.motionX = 0.0;
            }
            if (event.entityLiving.motionZ > 1.75 || event.entityLiving.motionZ < -1.75) {
                event.entityLiving.motionZ = 0.0;
            }
            if (event.entityLiving.motionY > 1.75 || event.entityLiving.motionY < -1.75) {
                event.entityLiving.motionY = 0.0;
            }
        }
        if (!(event.entityLiving instanceof EntityPlayer)) {
            final EntityLivingBase entity3 = event.entityLiving;
            final NBTTagCompound data = entity3.getEntityData();
            data.setInteger("PlayerHits", 10);
            Label_0884: {
                if (entity3.hurtResistantTime > 0) {
                    if (!TheTitans.isMythicalCreaturesBoss(entity3)) {
                        if (!entity3.getClass().getCanonicalName().startsWith("twilightsparkle.basic")) {
                            break Label_0884;
                        }
                    }
                    try {
                        final Field f = entity3.getClass().getDeclaredField("dmgDelay");
                        f.setAccessible(true);
                        f.setInt(entity3, 0);
                    }
                    catch (final Exception ex) {}
                    entity3.hurtResistantTime = 5;
                }
            }
            Label_1041: {
                if (entity3.hurtResistantTime > 0) {
                    if (!TheTitans.isAnOreSpawnBoss(entity3) && !entity3.getClass().getCanonicalName().startsWith("danger.orespawn")) {
                        if (!entity3.getClass().getCanonicalName().startsWith("net.minecraft.entity.orespawnaddon")) {
                            break Label_1041;
                        }
                    }
                    try {
                        final Field f = entity3.getClass().getDeclaredField("hurt_timer");
                        f.setAccessible(true);
                        f.setInt(entity3, 0);
                    }
                    catch (final Exception ex2) {}
                    try {
                        final Field f = entity3.getClass().getDeclaredField("large_unknown_detected");
                        f.setAccessible(true);
                        f.setInt(entity3, 0);
                    }
                    catch (final Exception ex3) {}
                    entity3.hurtResistantTime = 5;
                    if (entity3.getClass().getCanonicalName().startsWith("danger.orespawn.CaterKiller")) {
                        try {
                            final Field f = entity3.getClass().getDeclaredField("ticker");
                            f.setAccessible(true);
                            f.setInt(entity3, 0);
                        }
                        catch (final Exception ex4) {}
                    }
                }
            }
            if (!(entity3 instanceof EntityTitan) && world.getClosestPlayerToEntity(entity3, 128.0) != null && !world.isRemote && (entity3 instanceof IBossDisplayData || TheTitans.isAnOreSpawnBoss(entity3) || TheTitans.isMythicalCreaturesBoss(entity3))) {
                ChunkLoadingEvent.updateLoaded(entity3);
            }
            if (entity3 instanceof EntityLiving) {
                final EntityLiving living = (EntityLiving)entity3;
                if (!world.isRemote && living.ticksExisted % 30 == 0 && (living.getClass().getCanonicalName().startsWith("danger.orespawn.TheKing") || living.getClass().getCanonicalName().startsWith("danger.orespawn.TheQueen"))) {
                    world.playSoundAtEntity(living, "orespawn:MothraWings", 10.0f, 0.75f);
                }
                if (living.isEntityAlive() && living.ticksExisted % 20 == 0 && living.getRNG().nextInt(80) == 0) {
                    if (living instanceof EntityWitch) {
                        living.playSound("mob.villager.idle", 1.0f, (living.getRNG().nextFloat() - living.getRNG().nextFloat()) * 0.2f + 1.0f);
                    }
                    if (living.getClass().getCanonicalName().startsWith("danger.orespawn.TheKing")) {
                        living.playSound("orespawn:king_living", 10.0f, 1.0f);
                    }
                    if (living.getClass().getCanonicalName().startsWith("danger.orespawn.TheQueen")) {
                        living.playSound("orespawn:king_living", 10.0f, 1.05f);
                    }
                    if (living.getClass().getCanonicalName().startsWith("danger.orespawn.Godzilla")) {
                        living.playSound("orespawn:godzilla_living", 10.0f, 1.1f);
                    }
                    if (living.getClass().getCanonicalName().startsWith("danger.orespawn.Kraken")) {
                        living.playSound("orespawn:kraken_living", 10.0f, 1.0f);
                    }
                    if (living.getClass().getCanonicalName().startsWith("danger.orespawn.PitchBlack")) {
                        living.playSound("orespawn:pitchblack_living", 5.0f, 0.5f);
                    }
                }
                if (!living.isNoDespawnRequired() && (living.getClass() == EntitySlime.class || living.getClass() == EntitySilverfish.class || living instanceof EntityAmbientCreature || living instanceof EntityWaterMob || TheTitans.isADudEntity(living) || living.getClass().getCanonicalName().startsWith("danger.orespawn.AttackSquid")) && world.getClosestPlayerToEntity(living, 64.0) == null && !living.isNoDespawnRequired()) {
                    living.isDead = true;
                }
                if (living.getClass().getCanonicalName().startsWith("danger.orespawn") && world.difficultySetting.getDifficultyId() == 0 && !living.isNoDespawnRequired() && !(living instanceof EntityCow)) {
                    living.isDead = true;
                }
                if (living.getClass() == EntityWither.class) {
                    final EntityWither wither = (EntityWither)living;
                    if (wither.getAttackTarget() != null && wither.isArmored() && wither.ticksExisted % 10 == 0) {
                        wither.attackEntityWithRangedAttack(wither.getAttackTarget(), 1.0f);
                    }
                    if (wither.getAttackTarget() != null && wither.getDistanceToEntity(wither.getAttackTarget()) <= 8.0 && wither.ticksExisted % 20 == 0 && (wither.getRNG().nextInt(80) == 0 || !wither.canEntityBeSeen(wither.getAttackTarget()))) {
                        wither.setHealth(wither.getHealth() + 50.0f);
                        world.newExplosion(wither, wither.posX, wither.posY + 2.0, wither.posZ, 7.0f, false, world.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                        world.playBroadcastSound(1013, (int)wither.posX, (int)wither.posY, (int)wither.posZ, 0);
                    }
                }
                if (living.isEntityAlive() && living.getClass() == EntityDragon.class) {
                    final EntityDragon dragon = (EntityDragon)living;
                    if (dragon.getAttackTarget() != null && dragon.getAttackTarget().isEntityAlive() && dragon.getDistanceToEntity(dragon.getAttackTarget()) > 10.0) {
                        float p_82196_2_ = 3.0f;
                        EntityLivingBase p_82196_1_ = dragon.getAttackTarget();
                        dragon.targetX = p_82196_1_.posX + dragon.getRNG().nextGaussian();
                        dragon.targetY = p_82196_1_.posY + p_82196_1_.getEyeHeight() + dragon.getRNG().nextDouble();
                        dragon.targetZ = p_82196_1_.posZ + dragon.getRNG().nextGaussian();
                        if (dragon.motionX <= 0.1 || dragon.motionX >= -0.1 || dragon.motionY <= 0.1 || dragon.motionY >= -0.1 || dragon.motionZ <= 0.1 || dragon.motionZ >= -0.1) {
                            dragon.forceNewTarget = true;
                        }
                        dragon.swingItem();
                        switch (dragon.getRNG().nextInt(4)) {
                            case 0: {
                                final EntityArrow entityarrow = new EntityArrow(dragon.worldObj, dragon, p_82196_1_, 1.6f, 1.0f);
                                entityarrow.setIsCritical(true);
                                entityarrow.setDamage(p_82196_2_ * 2.0f + dragon.getRNG().nextGaussian() * 0.25 + dragon.worldObj.difficultySetting.getDifficultyId() * 0.11f);
                                dragon.playSound("random.bow", 1.0f, 1.0f / (dragon.getRNG().nextFloat() * 0.4f + 0.8f));
                                dragon.worldObj.spawnEntityInWorld(entityarrow);
                                break;
                            }
                            case 1: {
                                final EntityPotion entitypotion = new EntityPotion(dragon.worldObj, dragon, 32732);
                                if (p_82196_1_.isEntityUndead()) {
                                    entitypotion.setPotionDamage(32725);
                                }
                                final double d0 = p_82196_1_.posY + 0.5;
                                entitypotion.rotationPitch += 20.0f;
                                final double d2 = p_82196_1_.posX + p_82196_1_.motionX - dragon.posX;
                                final double d3 = d0 - dragon.posY;
                                final double d4 = p_82196_1_.posZ + p_82196_1_.motionZ - dragon.posZ;
                                final float f1 = MathHelper.sqrt_double(d2 * d2 + d4 * d4);
                                entitypotion.setThrowableHeading(d2, d3 + f1 * 0.2f, d4, 1.6f, f1 / 20.0f);
                                dragon.worldObj.spawnEntityInWorld(entitypotion);
                                break;
                            }
                            case 2: {
                                final double d5 = dragon.getDistanceSqToEntity(p_82196_1_);
                                final double d6 = p_82196_1_.posX - dragon.posX;
                                final double d7 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (dragon.posY + p_82196_1_.height / 2.0f);
                                final double d8 = p_82196_1_.posZ - dragon.posZ;
                                final float f2 = MathHelper.sqrt_float(MathHelper.sqrt_double(d5)) * 0.1f;
                                dragon.worldObj.playAuxSFXAtEntity(null, 1009, (int)dragon.posX, (int)dragon.posY, (int)dragon.posZ, 0);
                                final EntitySmallFireball entitysmallfireball = new EntitySmallFireball(dragon.worldObj, dragon, d6 + dragon.getRNG().nextGaussian() * f2, d7, d8 + dragon.getRNG().nextGaussian() * f2);
                                entitysmallfireball.posY = dragon.posY + 1.6f;
                                entitysmallfireball.posX = dragon.posX - dragon.getLookVec().xCoord * 6.0f;
                                entitysmallfireball.posZ = dragon.posZ - dragon.getLookVec().zCoord * 6.0f;
                                dragon.worldObj.spawnEntityInWorld(entitysmallfireball);
                                break;
                            }
                        }
                    }
                    this.attackEntitiesInList(world, dragon, dragon.dragonPartHead, 5.0, (float)TheTitans.adjustValueToProgressionSystem(world, 50.0));
                    this.attackEntitiesInList(world, dragon, dragon.dragonPartWing1, 5.0, (float)TheTitans.adjustValueToProgressionSystem(world, 20.0));
                    this.attackEntitiesInList(world, dragon, dragon.dragonPartWing2, 5.0, (float)TheTitans.adjustValueToProgressionSystem(world, 20.0));
                    this.attackEntitiesInList(world, dragon, dragon.dragonPartBody, 6.0, (float)TheTitans.adjustValueToProgressionSystem(world, 30.0));
                    this.attackEntitiesInList(world, dragon, dragon.dragonPartTail1, 4.0, (float)TheTitans.adjustValueToProgressionSystem(world, 10.0));
                    this.attackEntitiesInList(world, dragon, dragon.dragonPartTail2, 4.0, (float)TheTitans.adjustValueToProgressionSystem(world, 10.0));
                    this.attackEntitiesInList(world, dragon, dragon.dragonPartTail3, 4.0, (float)TheTitans.adjustValueToProgressionSystem(world, 10.0));
                    this.collideWithEntities(world, dragon, dragon.dragonPartWing1, 4.0, 2.0, 1.0);
                    this.collideWithEntities(world, dragon, dragon.dragonPartWing2, 4.0, 2.0, 1.0);
                }
            }
            for (int j = 1; j < 5; ++j) {
                if (entity3.getEquipmentInSlot(j) != null && entity3.getEquipmentInSlot(j).getItem() instanceof ItemTitanArmor) {
                    entity3.getEquipmentInSlot(j).getItem().onUpdate(entity3.getEquipmentInSlot(j), entity3.worldObj, entity3, j, false);
                }
            }
        }
        if (!world.isRemote && !event.entityLiving.isDead && event.entityLiving instanceof EntityLiving && !(event.entityLiving instanceof EntityDeity)) {
            final EntityLiving mob = (EntityLiving)event.entityLiving;
            if (mob instanceof IMob && !(mob instanceof EntityGhast) && !(mob instanceof EntitySlime) && (mob.ticksExisted + mob.getEntityId()) % 5 == 0) {
                if (TitanConfig.unitedMobs) {
                    if (mob instanceof EntityCreature) {
                        mob.targetTasks.taskEntries.clear();
                    }
                    if (mob instanceof EntityCreature && ((EntityCreature)mob).getEntityToAttack() == null) {
                        final List<?> list = world.selectEntitiesWithinAABB(EntityLivingBase.class, mob.boundingBox.expand((mob instanceof EntityEnderman) ? 64.0 : 16.0, 16.0, (mob instanceof EntityEnderman) ? 64.0 : 16.0), IDeity.PlayerBlood);
                        for (int k1 = 0; k1 < 20 && !list.isEmpty(); ++k1) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list.get(mob.getRNG().nextInt(list.size()));
                            if (entitylivingbase != mob && entitylivingbase.isEntityAlive() && entitylivingbase.canEntityBeSeen(mob)) {
                                ((EntityCreature)mob).setTarget(entitylivingbase);
                                if (mob instanceof EntityEnderman) {
                                    ((EntityEnderman)mob).setScreaming(true);
                                }
                            }
                        }
                    }
                    if (mob.getAttackTarget() == null) {
                        final List<?> list = world.selectEntitiesWithinAABB(EntityLivingBase.class, mob.boundingBox.expand(mob.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue(), 12.0, mob.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue()), IDeity.PlayerBlood);
                        for (int k1 = 0; k1 < 20 && !list.isEmpty(); ++k1) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list.get(mob.getRNG().nextInt(list.size()));
                            if (entitylivingbase != mob && entitylivingbase.isEntityAlive() && entitylivingbase.canEntityBeSeen(mob)) {
                                mob.setAttackTarget(entitylivingbase);
                            }
                        }
                    }
                }
                else if (TheTitans.TitansFFAMode) {
                    if (mob instanceof EntityCreature && ((EntityCreature)mob).getEntityToAttack() == null) {
                        final List<?> list = world.selectEntitiesWithinAABB(EntityLivingBase.class, mob.boundingBox.expand(64.0, 12.0, 64.0), IEntitySelector.selectAnything);
                        for (int k1 = 0; k1 < 20 && !list.isEmpty(); ++k1) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list.get(mob.getRNG().nextInt(list.size()));
                            if (!(entitylivingbase instanceof EntityPlayer) && entitylivingbase != mob && entitylivingbase.isEntityAlive() && entitylivingbase.canEntityBeSeen(mob) && entitylivingbase.getClass() != mob.getClass()) {
                                ((EntityCreature)mob).setTarget(entitylivingbase);
                                if (mob instanceof EntityEnderman) {
                                    ((EntityEnderman)mob).setScreaming(true);
                                }
                            }
                        }
                    }
                    if (mob.getAttackTarget() == null) {
                        final List<?> list = world.selectEntitiesWithinAABB(EntityLivingBase.class, mob.boundingBox.expand(mob.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue(), 12.0, mob.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue()), IEntitySelector.selectAnything);
                        for (int k1 = 0; k1 < 20 && !list.isEmpty(); ++k1) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list.get(mob.getRNG().nextInt(list.size()));
                            if (!(entitylivingbase instanceof EntityPlayer) && entitylivingbase != mob && entitylivingbase.isEntityAlive() && entitylivingbase.canEntityBeSeen(mob) && entitylivingbase.getClass() != mob.getClass()) {
                                mob.setAttackTarget(entitylivingbase);
                            }
                        }
                    }
                }
                else {
                    if (mob instanceof EntityCreature && ((EntityCreature)mob).getEntityToAttack() == null && mob.getClass() != EntityEnderman.class && !(mob instanceof IMinion)) {
                        final List<?> list = world.selectEntitiesWithinAABB(EntityLivingBase.class, mob.boundingBox.expand(16.0, 16.0, 16.0), IDeity.SearchForAThingToKill);
                        for (int k1 = 0; k1 < 20 && !list.isEmpty(); ++k1) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list.get(mob.getRNG().nextInt(list.size()));
                            if (!(entitylivingbase instanceof EntityPlayer) && entitylivingbase != mob && entitylivingbase.isEntityAlive() && entitylivingbase.canEntityBeSeen(mob) && (entitylivingbase instanceof EntityVillager || entitylivingbase instanceof EntityGolem)) {
                                ((EntityCreature)mob).setTarget(entitylivingbase);
                            }
                        }
                    }
                    if (mob.getAttackTarget() == null && mob.getClass() == EntityDragon.class) {
                        final List<?> list = world.selectEntitiesWithinAABB(EntityLivingBase.class, mob.boundingBox.expand(100.0, 100.0, 100.0), IDeity.EnderColossusSorter);
                        for (int k1 = 0; k1 < 20 && !list.isEmpty(); ++k1) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list.get(mob.getRNG().nextInt(list.size()));
                            if (!(entitylivingbase instanceof EntityPlayer) && entitylivingbase != mob && entitylivingbase.isEntityAlive()) {
                                mob.setAttackTarget(entitylivingbase);
                            }
                        }
                    }
                }
            }
        }
        if (!world.isRemote && !event.entityLiving.isDead && event.entityLiving.ticksExisted == 1 && event.entityLiving instanceof EntityVillager) {
            ((EntityVillager)event.entityLiving).tasks.addTask(0, new EntityAIAvoidEntity((EntityCreature)event.entityLiving, EntityTitan.class, 96.0f, 1.2, 1.2));
            ((EntityVillager)event.entityLiving).tasks.addTask(1, new EntityAIAvoidEntity((EntityCreature)event.entityLiving, IMob.class, 8.0f, 0.6, 0.6));
        }
        event.entity.worldObj.theProfiler.endSection();
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onLivingHurt(final LivingAttackEvent event) {
        final World world = event.entity.worldObj;
        final EntityLivingBase entity = event.entityLiving;
        world.theProfiler.startSection("onTitanLivingHurtUpdate");
        if (entity != null) {
            if (TheTitans.isAnOreSpawnBoss(entity) && event.source.getEntity() == null) {
                event.setCanceled(true);
            }
            if (entity.isEntityAlive() && entity.hurtResistantTime <= 5 && entity instanceof EntityWitch) {
                entity.playSound("mob.villager.hit", 1.0f, (entity.getRNG().nextFloat() - entity.getRNG().nextFloat()) * 0.2f + 1.0f);
            }
            TheTitans.enactAprilFoolsShenanigans(world, entity);
            if (event.source.isExplosion()) {
                entity.hurtResistantTime = 0;
            }
            if (event.source.getEntity() != null) {
                final Entity attacker = event.source.getEntity();
                if (event.source.getEntity() instanceof EntityGolem) {
                    try {
                        ReflectionHelper.findField(EntityLivingBase.class, new String[] { "recentlyHit", "field_70718_bc" }).setInt(entity, 100);
                    }
                    catch (final Exception ex) {}
                }
            }
            if (entity.getClass().getCanonicalName().startsWith("danger.orespawn.Godzilla")) {
                entity.playSound("orespawn:alo_hurt", 10.0f, 1.1f);
            }
            if (entity.getClass().getCanonicalName().startsWith("danger.orespawn.TheKing")) {
                entity.playSound("orespawn:king_hit", 10.0f, 1.0f);
            }
            if (entity.getClass().getCanonicalName().startsWith("danger.orespawn.TheQueen")) {
                entity.playSound("orespawn:king_hit", 10.0f, 1.0f);
            }
            if (!world.isRemote && event.source.isFireDamage() && entity.getActivePotionEffect(ClientProxy.bleeding) != null) {
                entity.removePotionEffect(ClientProxy.bleeding.id);
            }
            if (entity instanceof EntityPlayerMP && !((EntityPlayerMP)entity).capabilities.isFlying) {
                final EntityPlayerMP player = (EntityPlayerMP)entity;
                player.mcServer.getConfigurationManager().sendPacketToAllPlayers(new S12PacketEntityVelocity(player));
            }
            final float amount = 0.0f;
            if (entity instanceof EntityLiving && ((EntityLiving)entity).getAttackTarget() != null && (!((EntityLiving)entity).getAttackTarget().isEntityAlive() || !entity.canEntityBeSeen(((EntityLiving)entity).getAttackTarget()))) {
                ((EntityLiving)entity).setAttackTarget(null);
            }
            if (entity instanceof EntityCreature && ((EntityCreature)entity).getEntityToAttack() != null && (!((EntityCreature)entity).getEntityToAttack().isEntityAlive() || !entity.canEntityBeSeen(((EntityCreature)entity).getEntityToAttack()))) {
                ((EntityCreature)entity).setTarget(null);
            }
            if (entity.isEntityAlive() && event.source.getEntity() != null && event.source.getEntity() instanceof EntityLivingBase && event.source.getEntity().isEntityAlive()) {
                final EntityLivingBase attacker2 = (EntityLivingBase)event.source.getEntity();
                if (attacker2 instanceof EntityPlayer) {
                    if (attacker2.getTotalArmorValue() >= 20) {
                        ((EntityPlayer)attacker2).triggerAchievement(TitansAchievments.heavilyarmored);
                    }
                    if (attacker2.getTotalArmorValue() > 24) {
                        ((EntityPlayer)attacker2).triggerAchievement(TitansAchievments.fullyarmored);
                    }
                }
                if (entity.getClass() == EntityDragon.class) {
                    final EntityDragon dragon = (EntityDragon)entity;
                    if (dragon.isEntityAlive()) {
                        dragon.setAttackTarget(attacker2);
                        final float f1 = dragon.rotationYaw * 3.1415927f / 180.0f;
                        final float f2 = MathHelper.sin(f1);
                        final float f3 = MathHelper.cos(f1);
                        dragon.targetX = dragon.posX + f2 * 5.0f + (dragon.getRNG().nextFloat() - 0.5f) * 2.0f;
                        dragon.targetY = dragon.posY + dragon.getRNG().nextFloat() * 3.0f + 1.0;
                        dragon.targetZ = dragon.posZ - f3 * 5.0f + (dragon.getRNG().nextFloat() - 0.5f) * 2.0f;
                    }
                }
                if (entity instanceof EntityLiving) {
                    ((EntityLiving)entity).getNavigator().clearPathEntity();
                }
                if (!world.isRemote && attacker2 instanceof EntityPlayer && TheTitans.isADudEntity(entity)) {
                    EventData.damageEntity(entity, event.source, entity.getMaxHealth());
                }
                if (TheTitans.isSameFaction(attacker2, entity)) {
                    if (!(attacker2 instanceof EntityPlayer)) {
                        event.setCanceled(true);
                    }
                    if (attacker2 instanceof EntityLiving && ((EntityLiving)attacker2).getAttackTarget() != null && ((EntityLiving)attacker2).getAttackTarget() == entity) {
                        ((EntityLiving)attacker2).setAttackTarget(null);
                    }
                    if (entity instanceof EntityLiving && ((EntityLiving)entity).getAttackTarget() != null && ((EntityLiving)entity).getAttackTarget() == attacker2) {
                        ((EntityLiving)entity).setAttackTarget(null);
                    }
                }
                else if (!(attacker2 instanceof EntityPlayer) || !((EntityPlayer) attacker2).capabilities.isCreativeMode) {
                    if (entity.getRNG().nextInt(20 + entity.getTotalArmorValue()) == 0 && !(entity instanceof EntityGolem) && !(entity instanceof EntityBlaze) && !entity.isEntityUndead() && !(entity instanceof IBossDisplayData) && !TheTitans.isAnOreSpawnBoss(entity) && !TheTitans.isMythicalCreaturesBoss(entity) && world.difficultySetting.getDifficultyId() != 0) {
                        if (entity.getActivePotionEffects().contains(ClientProxy.bleeding)) {
                            entity.addPotionEffect(new PotionEffect(ClientProxy.bleeding.id, 20 + (int)event.ammount * 20 + entity.getActivePotionEffect(ClientProxy.bleeding).getDuration(), entity.getActivePotionEffect(ClientProxy.bleeding).getAmplifier() + 1));
                        }
                        else {
                            entity.addPotionEffect(new PotionEffect(ClientProxy.bleeding.id, 20 + (int)event.ammount * 20));
                        }
                    }
                    final IAttributeInstance iattributeinstance = entity.getEntityAttribute(SharedMonsterAttributes.followRange);
                    final double range = (iattributeinstance == null) ? 16.0 : iattributeinstance.getAttributeValue();
                    final List<?> list = world.getEntitiesWithinAABBExcludingEntity(entity, entity.boundingBox.expand(range, range, range));
                    for (Object o : list) {
                        final Entity entity2 = (Entity) o;
                        if (entity2 instanceof EntityLiving && TheTitans.isSameFaction(entity, entity2) && entity2.getDistanceToEntity(entity) <= range && ((EntityLiving) entity2).getAttackTarget() == null) {
                            ((EntityLiving) entity2).setAttackTarget(attacker2);
                            ((EntityLiving) entity2).playLivingSound();
                        }
                        if (entity instanceof EntityLiving) {
                            ((EntityLiving) entity).setAttackTarget(attacker2);
                        }
                    }
                }
                if ((attacker2 instanceof IBossDisplayData || TheTitans.isMythicalCreaturesBoss(attacker2) || TheTitans.isAMutant(attacker2)) && !(attacker2 instanceof IEntityAdditionalSpawnData) && !(attacker2 instanceof EntityTitan) && !TheTitans.isSameFaction(attacker2, entity)) {
                    if (!(entity instanceof EntityPlayer) || event.source.canHarmInCreative() || !((EntityPlayer) entity).capabilities.isCreativeMode) {
                        EventData.damageEntity(entity, event.source, (float)TheTitans.adjustValueToProgressionSystem(world, (entity instanceof EntityPlayer) ? ((double)event.ammount) : ((double)(event.ammount * 2.0f))));
                    }
                    if (TheTitans.isAnOreSpawnBoss(entity) || TheTitans.isMythicalCreaturesBoss(entity)) {
                        EventData.damageEntity(entity, event.source, (float)TheTitans.adjustValueToProgressionSystem(world, event.ammount));
                    }
                    if (attacker2 instanceof IDeity) {
                        EventData.damageEntity(entity, event.source, (float)TheTitans.adjustValueToProgressionSystem(world, event.ammount * 50.0f));
                    }
                }
                if (TheTitans.isAnOreSpawnBoss(attacker2) && !TheTitans.isSameFaction(attacker2, entity)) {
                    if (!(entity instanceof EntityPlayer) || event.source.canHarmInCreative() || !((EntityPlayer) entity).capabilities.isCreativeMode) {
                        EventData.damageEntity(entity, event.source, (float)TheTitans.adjustValueToProgressionSystem(world, event.ammount * 3.0f));
                    }
                    if (TheTitans.isAnOreSpawnBoss(entity) || TheTitans.isMythicalCreaturesBoss(entity)) {
                        EventData.damageEntity(entity, event.source, (float)TheTitans.adjustValueToProgressionSystem(world, event.ammount * 6.0f));
                    }
                    if (attacker2 instanceof IDeity) {
                        EventData.damageEntity(entity, event.source, (float)TheTitans.adjustValueToProgressionSystem(world, event.ammount * 100.0f));
                    }
                }
                if (attacker2.getClass() == EntityWitherzillaMinion.class && !TheTitans.isSameFaction(attacker2, entity)) {
                    if (!(entity instanceof EntityPlayer) || event.source.canHarmInCreative() || !((EntityPlayer) entity).capabilities.isCreativeMode) {
                        EventData.damageEntity(entity, event.source, (float)(TheTitans.adjustValueToProgressionSystem(world, 800.0) * (10 * entity.getRNG().nextInt(world.difficultySetting.getDifficultyId()))));
                    }
                    entity.playSound("game.player.hurt", 5.0f, 1.0f);
                    byte b0 = 10;
                    if (world.difficultySetting == EnumDifficulty.NORMAL) {
                        b0 = 40;
                    }
                    else if (world.difficultySetting == EnumDifficulty.HARD) {
                        b0 = 90;
                    }
                    entity.addPotionEffect(new PotionEffect(Potion.wither.id, 20 * b0, world.difficultySetting.getDifficultyId()));
                    entity.addPotionEffect(new PotionEffect(CommonProxy.advancedWither.id, 5 * b0));
                }
                if (attacker2.getClass() == EntityDragon.class && !TheTitans.isSameFaction(attacker2, entity) && ((EntityDragon)attacker2).getAttackTarget() != null && !((EntityDragon)attacker2).getAttackTarget().isEntityAlive()) {
                    ((EntityDragon)attacker2).setAttackTarget(null);
                }
                if (attacker2.getClass() == EntityWither.class && entity.getClass() != EntityWither.class && !event.source.isExplosion() && (!(entity instanceof EntityPlayer) || event.source.canHarmInCreative() || !((EntityPlayer) entity).capabilities.isCreativeMode) && !TheTitans.isSameFaction(attacker2, entity)) {
                    EventData.damageEntity(entity, event.source, (float)(TheTitans.adjustValueToProgressionSystem(world, 8.0) * entity.getRNG().nextInt(4 + world.difficultySetting.getDifficultyId())));
                    entity.addPotionEffect(new PotionEffect(Potion.wither.id, 20 * TheTitans.getDifficulty(world), world.difficultySetting.getDifficultyId()));
                    attacker2.setHealth(attacker2.getHealth() + attacker2.getRNG().nextFloat() * world.difficultySetting.getDifficultyId());
                    ((EntityWither)attacker2).attackEntityWithRangedAttack(entity, 1.0f);
                }
                if (TheTitans.getDifficulty(world) >= 3 && !TheTitans.isADudEntity(entity) && !TheTitans.isQuackos(entity) && (TheTitans.isAnOreSpawnBoss(entity) || TheTitans.isMythicalCreaturesBoss(entity) || entity instanceof IBossDisplayData) && entity.isEntityAlive() && event.ammount >= entity.getHealth()) {
                    entity.dropItem(Item.getItemFromBlock(Blocks.gold_block), TheTitans.getDifficulty(world));
                    if (TheTitans.getDifficulty(world) >= 4) {
                        entity.dropItem(Item.getItemFromBlock(Blocks.diamond_block), TheTitans.getDifficulty(world) - 1);
                    }
                    if (TheTitans.getDifficulty(world) >= 5) {
                        entity.dropItem(Item.getItemFromBlock(TitanBlocks.sapphire_block), TheTitans.getDifficulty(world) - 2);
                    }
                    if (TheTitans.getDifficulty(world) >= 6) {
                        entity.dropItem(Item.getItemFromBlock(TitanBlocks.onyx_block), TheTitans.getDifficulty(world) - 3);
                    }
                    if (TheTitans.getDifficulty(world) >= 7) {
                        entity.dropItem(Item.getItemFromBlock(TitanBlocks.ruby_block), TheTitans.getDifficulty(world) - 4);
                        if (entity.getRNG().nextInt(100) == 0) {
                            entity.dropItem(TitanItems.harcadiumWaflet, 1);
                        }
                    }
                }
            }
            if (entity instanceof EntityPlayer) {
                final EntityPlayer player2 = (EntityPlayer)entity;
                final float prevHealth = player2.getHealth();
                final float damage = event.ammount;
                if (entity.hurtResistantTime <= 0 && entity.isEntityAlive() && (event.source.canHarmInCreative() || !player2.capabilities.isCreativeMode)) {
                    if (!entity.isEntityAlive()) {
                        event.setCanceled(true);
                    }
                    else {
                        EventData.damageEntity(player2, event.source, damage);
                        player2.addStat(StatList.damageTakenStat, Math.round(damage * 10.0f));
                        player2.setHealth(prevHealth);
                    }
                }
            }
        }
        event.entity.worldObj.theProfiler.endSection();
    }
    
    @SubscribeEvent
    public void onLivingDeath(final LivingDeathEvent event) {
        final EntityLivingBase entity = event.entityLiving;
        final Entity killer = event.source.getEntity();
        final World world = entity.worldObj;
        world.theProfiler.startSection("onTitanLivingDeathUpdate");
        for (final EventObject eve : EventObject.instances) {
            if (eve.onDeath(event.entity)) {
                break;
            }
        }
        if (entity instanceof EntityPlayer) {
            for (int i = 0; i < 4; ++i) {
                final EntityPlayer player = (EntityPlayer)entity;
                if (player.getCurrentArmor(i) != null && player.getCurrentArmor(i).getItem() instanceof ItemTitanArmor && ((ItemTitanArmor)player.getCurrentArmor(i).getItem()).getHealth(player.getCurrentArmor(i)) > 0.0f) {
                    player.isDead = false;
                    player.deathTime = 0;
                    event.setCanceled(true);
                    break;
                }
            }
        }
        if (entity instanceof EntityWitch) {
            entity.playSound("mob.villager.death", 1.0f, (entity.getRNG().nextFloat() - entity.getRNG().nextFloat()) * 0.2f + 1.0f);
        }
        if (!world.isRemote) {
            if (!TheTitans.TitansFFAMode && entity instanceof EntityMob && !(entity instanceof IMinion) && !(entity instanceof EntityWraith) && entity.isEntityUndead() && !(entity instanceof IBossDisplayData) && entity.getRNG().nextFloat() <= (EventData.getBool(world, "PostWither") ? 0.1f : 1.0E-4f)) {
                final EntityWraith living = new EntityWraith(world);
                living.copyLocationAndAnglesFrom(entity);
                living.onSpawnWithEgg(null);
                living.playLivingSound();
                world.spawnEntityInWorld(living);
                world.playAuxSFXAtEntity(null, 1017, (int)living.posX, (int)living.posY + 1, (int)living.posZ, 0);
            }
            if (!EventData.getBool(world, "PostDragon") && entity instanceof EntityDragon) {
                EventData.saveInstance.setBoolean(world, "PostDragon", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("PostDragon", true), new Object[0]);
                TheTitans.debug("The world is now post ender dragon");
                String context = TheTitans.translateMult("event", "pretitan.postdragon", 5, new Object[0]);
                if (EventData.getBool(world, "PostWither")) {
                    GuiDialogueTip.init();
                    GuiDialogueTip.preTitan.emit(new String[]{context, TheTitans.translateMult("event", "pretitan.complete", 5, new Object[0])}, 0, EnumPostMode.POST_DRAGON);
                } else {
                    GuiDialogueTip.init();
                    GuiDialogueTip.preTitan.emit(new String[]{context}, 0, EnumPostMode.PRE_DRAGON);
                }
                EventData.sendMessage(world, context);
            }
            if (!EventData.getBool(world, "PostWither") && entity instanceof EntityWither) {
                EventData.saveInstance.setBoolean(world, "PostWither", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("PostWither", true), new Object[0]);
                TheTitans.debug("The world is now post wither");
                String context = TheTitans.translateMult("event", "pretitan.postwither", 5, new Object[0]);
                if (EventData.getBool(world, "PostDragon")) {
                    GuiDialogueTip.init();
                    GuiDialogueTip.preTitan.emit(new String[]{context, TheTitans.translateMult("event", "pretitan.complete", 5, new Object[0])}, 0, EnumPostMode.POST_WITHER);
                } else {
                    GuiDialogueTip.init();
                    GuiDialogueTip.preTitan.emit(new String[]{context}, 0, EnumPostMode.PRE_WITHER);
                }
                EventData.sendMessage(world, context);
            }
            if (!EventData.getBool(world, "TemplarKilled") && entity instanceof IMinion && ((IMinion)entity).getMinionType() == EnumMinionType.TEMPLAR) {
                EventData.saveInstance.setBoolean(world, "TemplarKilled", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("TemplarKilled", true), new Object[0]);
                TheTitans.debug("First Templar has been killed");
                EventData.sendMessage(world, TheTitans.translate("event", "pretitan.posttemplar", new Object[0]));
            }
            if (!EventData.getBool(world, "ArbitratorKilled") && entity instanceof IMinion && ((IMinion)entity).getMinionType() == EnumMinionType.ARBITRATOR) {
                EventData.saveInstance.setBoolean(world, "ArbitratorKilled", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("ArbitratorKilled", true), new Object[0]);
                TheTitans.debug("First Arbitrator has been killed");
                EventData.sendMessage(world, TheTitans.translate("event", "pretitan.postarbitrator", new Object[0]));
            }
            if (!EventData.getBool(world, "GrandmasterKilled") && entity instanceof IMinion && ((IMinion)entity).getMinionType() == EnumMinionType.GRANDMASTER) {
                EventData.saveInstance.setBoolean(world, "GrandmasterKilled", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("GrandmasterKilled", true), new Object[0]);
                TheTitans.debug("First Grandmaster has been killed");
                EventData.sendMessage(world, TheTitans.translate("event", "pretitan.postgrandmaster", new Object[0]));
            }
            if (!EventData.getBool(world, "PostLord") && entity instanceof IMinion && ((IMinion)entity).getMinionType() == EnumMinionType.LORD) {
                EventData.saveInstance.setBoolean(world, "PostLord", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("PostLord", true), new Object[0]);
                TheTitans.debug("The world is now post lord");
                EventData.sendMessage(world, TheTitans.translate("event", "pretitan.postlord", new Object[0]));
            }
            if (!EventData.isTitanMode(world) && EventData.getBool(world, "PostDragon") && EventData.getBool(world, "PostWither")) {
                EventData.saveInstance.setBoolean(world, "PreTitanComplete", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("PreTitanComplete", true), new Object[0]);
                TheTitans.debug("The world can now spawn and awaken titans");
                String context = TheTitans.translateMult("event", "pretitan.complete", 5, new Object[0]);
                EventData.sendMessage(world, context);
            }
            if (!EventData.getBool(world, "PostFirstTitan") && entity instanceof EntityTitan && !((EntityTitan)entity).hasNoSoul()) {
                EventData.saveInstance.setBoolean(world, "PostFirstTitan", true);
                NetworkHandler.sendClientPacket(new PacketWorldData("PostFirstTitan", true), new Object[0]);
                TheTitans.debug("You beat your first Titan");
                EventData.sendMessage(world, TheTitans.translate("event", "posttitan.firsttitan", new Object[0]));
            }
            if (TheTitans.isAnOreSpawnBoss(entity)) {
                TheTitans.debug("Orespawn boss killed");
                EventData.sendMessage(world, EnumChatFormatting.BOLD + entity.getCommandSenderName() + " has been defeated!");
                if (!world.isRemote && world.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                    int i = (int)(entity.getMaxHealth() * 2.0f);
                    if (i >= 20000) {
                        final EntityXPBomb entitylargefireball = new EntityXPBomb(world, entity.posX, entity.posY + entity.getEyeHeight(), entity.posZ);
                        entitylargefireball.setPosition(entity.posX, entity.posY + entity.getEyeHeight(), entity.posZ);
                        ++entitylargefireball.motionY;
                        entitylargefireball.setXPCount(i);
                        world.spawnEntityInWorld(entitylargefireball);
                    }
                    else {
                        while (i > 0) {
                            final int j = EntityXPOrb.getXPSplit(i);
                            i -= j;
                            world.spawnEntityInWorld(new EntityXPOrb(world, entity.posX, entity.posY + entity.getEyeHeight(), entity.posZ, j));
                        }
                    }
                }
            }
            if (entity instanceof EntitySilverfish && killer != null && killer instanceof EntityPlayer) {
                ((EntityPlayer)killer).triggerAchievement(TitansAchievments.slaysilverfish);
            }
            if (entity instanceof EntityPig) {
                final int i = MathHelper.floor_double(entity.posX);
                final int j = MathHelper.floor_double(entity.posY);
                final int k = MathHelper.floor_double(entity.posZ);
                if (world.getBlock(i, j - 1, k) == TitanBlocks.pig_iron_block && world.getBlock(i, j - 2, k) == Blocks.soul_sand) {
                    entity.playSound("mob.pig.death", 1.0f, 0.8f);
                    entity.playSound("mob.pig.death", 1.0f, 0.75f);
                    entity.playSound("mob.pig.death", 1.0f, 0.7f);
                    entity.playSound("mob.pig.death", 1.0f, 0.65f);
                    entity.playSound("mob.pig.death", 1.0f, 0.6f);
                    entity.playSound("mob.pig.death", 1.0f, 0.55f);
                    entity.playSound("mob.pig.death", 1.0f, 0.5f);
                    entity.dropItem(TitanItems.pigIronIngot, 1);
                    entity.setDead();
                }
                if (world.getBlock(i, j - 1, k) == Blocks.iron_block && world.getBlock(i, j - 2, k) == Blocks.soul_sand) {
                    entity.playSound("mob.pig.death", 1.0f, 0.8f);
                    entity.playSound("mob.pig.death", 1.0f, 0.75f);
                    entity.playSound("mob.pig.death", 1.0f, 0.7f);
                    entity.playSound("mob.pig.death", 1.0f, 0.65f);
                    entity.playSound("mob.pig.death", 1.0f, 0.6f);
                    entity.playSound("mob.pig.death", 1.0f, 0.55f);
                    entity.playSound("mob.pig.death", 1.0f, 0.5f);
                    world.setBlock(i, j - 1, k, TitanBlocks.pig_iron_block);
                    entity.setDead();
                }
            }
        }
        event.entity.worldObj.theProfiler.endSection();
    }
    
    @SubscribeEvent
    public void onWorldLoad(final WorldEvent.Load event) {
        GuiEventPreTitanTip.init();
        if (EventData.saveInstance == null) {
            EventData.saveInstance = TitanSavedData.getStorageData(event.world);
        }
    }
    
    @SubscribeEvent
    public void onWorldUnload(final WorldEvent.Unload event) {
        if (event.world.isRemote) {
            GuiEntry.instances.clear();
        } else {
            EntityWitherzilla.theGod = null;
        }
        if (event.world instanceof WorldServer && event.world.equals(EventData.deleteWorld)) {
            EventData.deleteWorld((WorldServer)event.world);
        }
    }
    
    @SubscribeEvent
    public void onMapGen(final InitMapGenEvent event) {
        if (event.type == InitMapGenEvent.EventType.NETHER_BRIDGE) {
            event.newGen = new MapGenNetherBridge();
            ((MapGenNetherBridge)event.newGen).getSpawnList().add(new BiomeGenBase.SpawnListEntry(EntityThinUndeadOther.class, 10, 2, 3));
            ((MapGenNetherBridge)event.newGen).getSpawnList().add(new BiomeGenBase.SpawnListEntry(EntityUndeadOther.class, 10, 4, 4));
        }
    }
    
    @SubscribeEvent
    public void createEvent(final EntityJoinWorldEvent event) {
        final Minecraft mc = Minecraft.getMinecraft();
        final World world = event.entity.worldObj;
        if (event.world.provider == WorldProvider.getProviderForDimension(1) || event.world.provider == WorldProvider.getProviderForDimension(-1)) {
            mc.gameSettings.renderDistanceChunks = Math.min(10, mc.gameSettings.renderDistanceChunks);
        }
        if (event.entity instanceof EntityPlayer) {
            ((EntityPlayer)event.entity).heal(((EntityPlayer)event.entity).getMaxHealth());
        }
        if (!TheTitans.TitansFFAMode && !world.isRemote && event.entity instanceof EntityLiving && !event.entity.isDead) {
            final EntityLiving mob = (EntityLiving)event.entity;
            if (!mob.isNoDespawnRequired() && !TheTitans.isQuackos(mob) && !(mob instanceof EntityTitanSpirit) && (mob.getClass() == EntitySlime.class || mob.getClass() == EntitySilverfish.class || mob instanceof EntityAmbientCreature || mob instanceof EntityWaterMob || TheTitans.isADudEntity(mob) || mob.getClass().getCanonicalName().startsWith("danger.orespawn.AttackSquid") || mob.getClass().getCanonicalName().startsWith("danger.orespawn.Lizard")) && world.getClosestPlayerToEntity(mob, -1.0) != null && mob.getDistanceToEntity(world.getClosestPlayerToEntity(mob, -1.0)) >= 48.0) {
                mob.setDead();
            }
            if (!world.isRemote && (mob.getClass().getCanonicalName().startsWith("danger.orespawn.") || mob.getClass().getCanonicalName().startsWith("twilightsparkle.basic.")) && !(mob instanceof EntityCow) && world.getClosestPlayerToEntity(mob, -1.0) != null && !world.getClosestPlayerToEntity(mob, -1.0).capabilities.isCreativeMode && mob.getDistanceToEntity(world.getClosestPlayerToEntity(mob, -1.0)) > 16.0 && (mob.getDistanceToEntity(world.getClosestPlayerToEntity(mob, -1.0)) <= 64.0 || (mob.getDistanceToEntity(world.getClosestPlayerToEntity(mob, -1.0)) >= 100.0 && !TheTitans.isAnOreSpawnBoss(mob) && !TheTitans.isMythicalCreaturesBoss(mob))) && !mob.isNoDespawnRequired()) {
                mob.setDead();
            }
            if (mob.getClass().getCanonicalName().startsWith("danger.orespawn.TheKing")) {
                mob.playSound("orespawn:king_living", 10.0f, 0.95f);
            }
            if (mob.getClass().getCanonicalName().startsWith("danger.orespawn.TheQueen")) {
                mob.playSound("orespawn:king_living", 10.0f, 1.0f);
            }
            if (containsMinion(mob)) {
                final EntityLivingBase living = getTitanMinionOf(mob);
                if (living != null && world.rand.nextFloat() <= 0.2f) {
                    living.copyLocationAndAnglesFrom(mob);
                    if (living.isEntityInsideOpaqueBlock()) {
                        living.setPosition(living.posX, world.getTopSolidOrLiquidBlock((int)living.posX, (int)living.posZ), living.posZ);
                    }
                    living.setEntityId(mob.getEntityId() + 1);
                    world.spawnEntityInWorld(living);
                    world.removeEntity(mob);
                }
            }
        }
        if (event.entity instanceof EntityPlayer) {
            ((EntityPlayer)event.entity).triggerAchievement(TitansAchievments.welcome);
        }
        if (event.entity instanceof EntityLivingBase && world != null && !world.isRemote && !event.entity.isDead) {
            final EntityLivingBase mob2 = (EntityLivingBase)event.entity;
            final NBTTagCompound playnice = mob2.getEntityData();
            playnice.setInteger("Mob Battle Mode (Set To 1)", 1);
            if (mob2 instanceof EntityPlayer) {
                world.getGameRules().setOrCreateGameRule("keepInventory", "true");
            }
            mob2.maxHurtResistantTime = ((mob2 instanceof EntityPlayer || mob2 instanceof EntityTameable) ? 20 : 10);
            if (mob2 instanceof EntityLiving) {
                TheTitans.enactAprilFoolsShenanigans(world, mob2);
                final EntityLiving boss = (EntityLiving)mob2;
                if (boss.getClass() == EntityDragon.class) {
                    boss.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(TheTitans.adjustValueToProgressionSystem(world, (TitanConfig.enderDragonHealth <= 200.0) ? 200.0 : TitanConfig.enderDragonHealth));
                    boss.setHealth(boss.getMaxHealth());
                    boss.func_110163_bv();
                }
                if (boss.getClass() == EntityWither.class) {
                    boss.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(TheTitans.adjustValueToProgressionSystem(world, (TitanConfig.witherHealth <= 300.0) ? 300.0 : TitanConfig.witherHealth));
                    ((EntityWither)boss).func_82206_m();
                    boss.setHealth(boss.getMaxHealth());
                    boss.func_110163_bv();
                }
                if (!TheTitans.isQuackos(boss) && (boss instanceof IBossDisplayData || TheTitans.isAMutant(boss)) && !(boss instanceof IEntityAdditionalSpawnData) && !(boss instanceof EntityTitan) && boss.getClass() != EntityWither.class && boss.getClass() != EntityDragon.class) {
                    final AttributeModifier bossHealth = new AttributeModifier(UUID.fromString("2cbbaa4a-78c1-11ec-90d6-0242ac120003"), "Boss Scaler", TheTitans.adjustValueToProgressionSystem(world, 10.0) - 1.0, 1);
                    final IAttributeInstance iattributeinstance = boss.getEntityAttribute(SharedMonsterAttributes.maxHealth);
                    iattributeinstance.removeModifier(bossHealth);
                    iattributeinstance.applyModifier(bossHealth);
                    boss.setHealth(boss.getMaxHealth());
                    if (boss instanceof IBossDisplayData) {
                        boss.func_110163_bv();
                    }
                }
                if (TheTitans.isMythicalCreaturesBoss(boss)) {
                    final AttributeModifier bossHealth = new AttributeModifier(UUID.fromString("2cbbaa4a-78c1-11ec-90d6-0242ac120003"), "Boss Scaler", TheTitans.adjustValueToProgressionSystem(world, 10.0) - 1.0, 1);
                    final IAttributeInstance iattributeinstance = boss.getEntityAttribute(SharedMonsterAttributes.maxHealth);
                    iattributeinstance.removeModifier(bossHealth);
                    iattributeinstance.applyModifier(bossHealth);
                    boss.setHealth(boss.getMaxHealth());
                    if (world.getClosestPlayerToEntity(boss, -1.0) != null && boss.getDistanceToEntity(world.getClosestPlayerToEntity(boss, -1.0)) > 16.0 && !boss.isNoDespawnRequired()) {
                        boss.setDead();
                    }
                    else {
                        boss.func_110163_bv();
                    }
                }
                if (TheTitans.isAnOreSpawnBoss(boss)) {
                    final AttributeModifier bossHealth = new AttributeModifier(UUID.fromString("2cbbaa4a-78c1-11ec-90d6-0242ac120003"), "Boss Scaler", TheTitans.adjustValueToProgressionSystem(world, 20.0) - 1.0, 1);
                    final IAttributeInstance iattributeinstance = boss.getEntityAttribute(SharedMonsterAttributes.maxHealth);
                    iattributeinstance.removeModifier(bossHealth);
                    iattributeinstance.applyModifier(bossHealth);
                    boss.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
                    boss.setHealth(boss.getMaxHealth());
                    if (boss.getClass() == EntityList.stringToClassMapping.get("thetitans.OverlordScorpion") || boss.getClass() == EntityList.stringToClassMapping.get("thetitans.MethuselahKraken") || boss.getClass() == EntityList.stringToClassMapping.get("thetitans.BurningMobzilla") || boss.getClass() == EntityList.stringToClassMapping.get("Mobzilla") || boss.getClass() == EntityList.stringToClassMapping.get("TheKing") || boss.getClass() == EntityList.stringToClassMapping.get("The Queen") || (world.getClosestPlayerToEntity(boss, -1.0) != null && boss.getDistanceToEntity(world.getClosestPlayerToEntity(boss, -1.0)) < 16.0)) {
                        boss.func_110163_bv();
                        try {
                            final Field f = boss.getClass().getDeclaredField("guard_mode");
                            f.setAccessible(true);
                            f.setInt(boss, 1);
                        }
                        catch (final Exception ex) {}
                    }
                    if (world.getClosestPlayerToEntity(boss, -1.0) != null && boss.getDistanceToEntity(world.getClosestPlayerToEntity(boss, -1.0)) >= 16.0 && !boss.isNoDespawnRequired()) {
                        boss.setDead();
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.action == PlayerInteractEvent.Action.RIGHT_CLICK_AIR || event.action == PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK) {
            EntityPlayer p = event.entityPlayer;
            List<Entity> list = new ArrayList<>(event.world.loadedEntityList);
            for (Entity en : list) {
                if (en instanceof EntityTitan) {
                    if (en.boundingBox.expand(4.0, 4.0, 4.0).offset(-p.getLookVec().xCoord * 2, p.getLookVec().yCoord * 2, -p.getLookVec().zCoord * 2).intersectsWith(p.boundingBox))
                        ((EntityTitan)en).interact(event.entityPlayer);
                }
            }
        }
    }
    
    public static EntityLivingBase getTitanMinionOf(final EntityLivingBase living) {
        if (!WorldHandler.minionSwap.containsKey(living.getClass())) {
            return null;
        }
        final String name = EntityList.classToStringMapping.get(WorldHandler.minionSwap.get(living.getClass())).toString();
        final EntityLivingBase mob = (EntityLivingBase)EntityList.createEntityByName(name, living.worldObj);
        if (living instanceof EntitySkeleton && ((EntitySkeleton)living).getSkeletonType() == 1 && mob != null) {
            ((EntitySkeletonMinion)mob).setSkeletonType(1);
        }
        if (living instanceof EntityLiving && mob != null) {
            ((EntityLiving)mob).onSpawnWithEgg(null);
        }
        living.motionX = Objects.requireNonNull(mob).motionX;
        living.motionY = mob.motionY;
        living.motionZ = mob.motionZ;
        return mob;
    }
    
    public static boolean containsMinion(final EntityLivingBase living) {
        for (final Class key : WorldHandler.minionSwap.keySet()) {
            if (living.isEntityAlive() && living.getClass().isAssignableFrom(WorldHandler.minionSwap.get(key))) {
                return true;
            }
        }
        return false;
    }
    
    private void collideWithEntities(final World world, final EntityLivingBase attacker, final Entity center, final double area, final double verti, final double hori) {
        final List<Entity> list = world.getEntitiesWithinAABBExcludingEntity(attacker, center.boundingBox.expand(area, area, area));
        final double d0 = (center.boundingBox.minX + center.boundingBox.maxX) / 2.0;
        final double d2 = (center.boundingBox.minZ + center.boundingBox.maxZ) / 2.0;
        for (final Entity entity : list) {
            if (entity instanceof EntityLivingBase) {
                final double perc = verti * (1.0 - ((EntityLivingBase)entity).getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getBaseValue());
                final double d3 = entity.posX - d0;
                final double d4 = entity.posZ - d2;
                final double d5 = d3 * d3 + d4 * d4;
                entity.addVelocity(d3 / d5 * perc, hori, d4 / d5 * perc);
            }
        }
    }
    
    private void attackEntitiesInList(final World world, final EntityLivingBase attacker, final Entity center, final double area, final float damage) {
        final List list = world.getEntitiesWithinAABBExcludingEntity(attacker, center.boundingBox.expand(area, area, area).offset(attacker.motionX, attacker.motionY, attacker.motionZ));
        for (Object o : list) {
            final Entity entity = (Entity) o;
            if (entity instanceof EntityLivingBase && entity.attackEntityFrom(DamageSource.causeMobDamage(attacker), damage) && attacker instanceof EntityDragon && center == ((EntityDragon) attacker).dragonPartHead) {
                ((EntityDragon) attacker).slowed = true;
                ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 160 * world.difficultySetting.getDifficultyId(), world.difficultySetting.getDifficultyId()));
                entity.addVelocity(0.0, 0.01, 0.0);
                entity.playSound("game.player.hurt", 2.0f, 0.6f + attacker.getRNG().nextFloat() * 0.4f);
            }
        }
    }
    
    static {
        (WorldHandler.minionSwap = new HashMap<>()).put(EntitySilverfish.class, EntitySilverfishMinion.class);
        WorldHandler.minionSwap.put(EntitySpider.class, EntitySpiderMinion.class);
        WorldHandler.minionSwap.put(EntityCaveSpider.class, EntityCaveSpiderMinion.class);
        WorldHandler.minionSwap.put(EntitySpider.class, EntitySpiderMinion.class);
        WorldHandler.minionSwap.put(EntityZombie.class, EntityZombieMinion.class);
        WorldHandler.minionSwap.put(EntityUndeadOther.class, EntityZombieMinion.class);
        WorldHandler.minionSwap.put(EntityPigZombie.class, EntityPigZombieMinion.class);
        WorldHandler.minionSwap.put(EntitySkeleton.class, EntitySkeletonMinion.class);
        WorldHandler.minionSwap.put(EntityThinUndeadOther.class, EntitySkeletonMinion.class);
        WorldHandler.minionSwap.put(EntityCreeper.class, EntityCreeperMinion.class);
        WorldHandler.minionSwap.put(EntityBlaze.class, EntityBlazeMinion.class);
        WorldHandler.minionSwap.put(EntityGhast.class, EntityGhastMinion.class);
        WorldHandler.minionSwap.put(EntityEnderman.class, EntityEndermanMinion.class);
    }
}
