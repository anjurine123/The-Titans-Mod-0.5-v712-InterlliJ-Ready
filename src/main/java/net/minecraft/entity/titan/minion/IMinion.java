// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.entity.IRangedAttackMob;
import net.mrbt0907.utils.Maths;
import java.util.List;
import net.minecraft.util.MathHelper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.IMob;

public interface IMinion extends IMob
{
    String getSummonName();
    
    void setMinionType(final int p0);
    
    EnumMinionType getMinionType();
    
    int getMinionTypeInt();
    
    EntityLiving getMaster();
    
    void setMaster(final EntityLiving p0);
    
    default boolean isFriendly(final Entity entity) {
        return false;
    }
    
    default boolean startGrounded() {
        return true;
    }
    
    default String getSummonSound() {
        return "thetitans:titansummonminion";
    }
    
    default float getSummonVolume() {
        return 2.0f;
    }
    
    default float getSummonPitch() {
        return 1.0f;
    }
    
    default double getSummonYOffset() {
        return 0.0;
    }
    
    static EnumMinionType minionTypes(final int type) {
        switch (type) {
            case 1: {
                return EnumMinionType.PRIEST;
            }
            case 2: {
                return EnumMinionType.ZEALOT;
            }
            case 3: {
                return EnumMinionType.BISHOP;
            }
            case 4: {
                return EnumMinionType.GUARDIAN;
            }
            case 5: {
                return EnumMinionType.TEMPLAR;
            }
            case 6: {
                return EnumMinionType.ARBITRATOR;
            }
            case 7: {
                return EnumMinionType.GRANDMASTER;
            }
            case 8: {
                return EnumMinionType.LORD;
            }
            default: {
                return EnumMinionType.LOYALIST;
            }
        }
    }
    
    static double getMinionHealthMultiplier(final double basestat, final int miniontype, int miniontitanstatusid) {
        ++miniontitanstatusid;
        double lordpercent = 0.0;
        if (miniontitanstatusid == 1) {
            lordpercent = 4.8E10;
        }
        if (miniontitanstatusid == 2) {
            lordpercent = 4.8E13;
        }
        if (miniontitanstatusid == 3) {
            lordpercent = 4.8E16;
        }
        switch (miniontype) {
            case 1: {
                return basestat * 4.0;
            }
            case 2: {
                return basestat * 15.0;
            }
            case 3: {
                return basestat * 300.0;
            }
            case 4: {
                return basestat * 600.0;
            }
            case 5: {
                return basestat * (lordpercent * 0.001);
            }
            case 6: {
                return basestat * (lordpercent * 0.01);
            }
            case 7: {
                return basestat * (lordpercent * 0.1);
            }
            case 8: {
                return basestat * lordpercent;
            }
            default: {
                return basestat * 1.5;
            }
        }
    }
    
    static double getMinionAttackMultiplier(final double basestat, final int miniontype, int miniontitanstatusid) {
        ++miniontitanstatusid;
        double lordpercent = 0.0;
        if (miniontitanstatusid == 1) {
            lordpercent = 480000.0;
        }
        if (miniontitanstatusid == 2) {
            lordpercent = 4.8E7;
        }
        if (miniontitanstatusid == 3) {
            lordpercent = 4.8E9;
        }
        switch (miniontype) {
            case 1: {
                return basestat * 1.5 * miniontitanstatusid;
            }
            case 2: {
                return basestat * 3.0 * miniontitanstatusid;
            }
            case 3: {
                return basestat * 30.0 * miniontitanstatusid;
            }
            case 4: {
                return basestat * 60.0 * miniontitanstatusid;
            }
            case 5: {
                return basestat * (lordpercent * 0.001) * miniontitanstatusid;
            }
            case 6: {
                return basestat * (lordpercent * 0.01) * miniontitanstatusid;
            }
            case 7: {
                return basestat * (lordpercent * 0.1) * miniontitanstatusid;
            }
            case 8: {
                return basestat * lordpercent * miniontitanstatusid;
            }
            default: {
                return basestat;
            }
        }
    }
    
    static double getMinionSpeedMultiplier(final double basestat, final int miniontype, int miniontitanstatusid) {
        ++miniontitanstatusid;
        switch (miniontype) {
            case 1: {
                return basestat * 1.1;
            }
            case 2: {
                return basestat * 1.2;
            }
            case 3: {
                return basestat * 1.3;
            }
            case 4: {
                return basestat * 1.3;
            }
            case 5: {
                return basestat * 1.4;
            }
            case 6: {
                return basestat * 1.5;
            }
            case 7: {
                return basestat * 1.75;
            }
            case 8: {
                return basestat * 2.0;
            }
            default: {
                return basestat;
            }
        }
    }
    
    static int getMinionExpMultiplier(final int basestat, final int miniontype) {
        switch (miniontype) {
            case 1: {
                return basestat * 3;
            }
            case 2: {
                return basestat * 10;
            }
            case 3: {
                return basestat * 500;
            }
            case 4: {
                return basestat * 1000;
            }
            case 5: {
                return basestat * 2000;
            }
            case 6: {
                return basestat * 32000;
            }
            case 7: {
                return basestat * 480000;
            }
            case 8: {
                return basestat * 6400000;
            }
            default: {
                return basestat;
            }
        }
    }
    
    static void minionLoot(final IMinion mob, final EntityLiving living, final World world, final Random rand, final int looting) {
        if (mob.getMinionTypeInt() >= 1) {
            for (int k = 0; k < rand.nextInt(3) + looting + (mob.getMinionTypeInt() - 1); ++k) {
                living.dropItem(Items.experience_bottle, 1);
            }
            for (int k = 0; k < rand.nextInt(2) + looting + (mob.getMinionTypeInt() - 1); ++k) {
                living.dropItem(Items.clay_ball, 1);
            }
            if (mob.getMinionTypeInt() >= 2) {
                for (int k = 0; k < rand.nextInt(2) + looting + (mob.getMinionTypeInt() - 2); ++k) {
                    living.dropItem(Items.golden_apple, 1);
                }
                for (int k = 0; k < 1 + rand.nextInt(3) + looting + (mob.getMinionTypeInt() - 2); ++k) {
                    living.dropItem(Items.brick, 1);
                }
                for (int k = 0; k < rand.nextInt(3) + looting + (mob.getMinionTypeInt() - 2); ++k) {
                    living.dropItem(TitanItems.bronzeIngot, 1);
                }
                if (mob.getMinionTypeInt() >= 3) {
                    for (int k = 0; k < rand.nextInt(2) + looting + (mob.getMinionTypeInt() - 3); ++k) {
                        living.dropItem(Items.iron_ingot, 1);
                    }
                    for (int k = 0; k < rand.nextInt(2) + looting + (mob.getMinionTypeInt() - 3); ++k) {
                        living.dropItem(TitanItems.leadIngot, 1);
                    }
                    for (int k = 0; k < rand.nextInt(2) + looting + (mob.getMinionTypeInt() - 3); ++k) {
                        living.dropItem(Items.gold_ingot, 1);
                    }
                    for (int k = 0; k < rand.nextInt(2) + looting + (mob.getMinionTypeInt() - 3); ++k) {
                        switch (rand.nextInt(5)) {
                            case 0: {
                                living.dropItem(Items.emerald, 1);
                                break;
                            }
                            case 1: {
                                living.dropItem(Items.diamond, 1);
                                break;
                            }
                            case 2: {
                                living.dropItem(TitanItems.sapphire, 1);
                                break;
                            }
                            case 3: {
                                living.dropItem(TitanItems.ruby, 1);
                                break;
                            }
                            default: {
                                living.dropItem(Items.gold_ingot, 1);
                                break;
                            }
                        }
                    }
                    if (mob.getMinionTypeInt() >= 5) {
                        for (int k = 0; k < rand.nextInt(3) + looting + (mob.getMinionTypeInt() - 4); ++k) {
                            living.dropItem(TitanItems.steelIngot, 1);
                        }
                        for (int k = 0; k < rand.nextInt(3) + looting + (mob.getMinionTypeInt() - 4); ++k) {
                            living.dropItem(TitanItems.platinumIngot, 1);
                        }
                        if (rand.nextInt(5 - ((looting >= 3) ? 3 : looting)) == 0) {
                            living.dropItem(TitanItems.pleasantBladeSeed, 1 + (mob.getMinionTypeInt() - 4));
                        }
                        if (rand.nextInt(100) == 0) {
                            living.dropItem(TitanItems.malgrumSeeds, 1 + (mob.getMinionTypeInt() - 4));
                        }
                        if (mob.getMinionTypeInt() >= 6) {
                            for (int k = 0; k < rand.nextInt(3) + looting + (mob.getMinionTypeInt() - 6); ++k) {
                                living.dropItem(TitanItems.titanium_ingot, 1);
                            }
                            for (int k = 0; k < rand.nextInt(3) + looting + (mob.getMinionTypeInt() - 6); ++k) {
                                living.dropItem(TitanItems.malgrum, 1);
                            }
                            if (rand.nextInt(20) == 0) {
                                living.dropItem(TitanItems.demontiumIngot, 1 + (mob.getMinionTypeInt() - 6));
                            }
                            if (rand.nextInt(100) == 0) {
                                living.dropItem(TitanItems.jadeite, 1 + (mob.getMinionTypeInt() - 6));
                            }
                            if (mob.getMinionTypeInt() >= 7) {
                                for (int k = 0; k < rand.nextInt(3) + looting; ++k) {
                                    living.dropItem(TitanItems.demontiumIngot, 1);
                                }
                                for (int k = 0; k < rand.nextInt(3) + looting; ++k) {
                                    living.dropItem(Items.nether_star, 1);
                                }
                                if (rand.nextInt(20) == 0) {
                                    living.dropItem(TitanItems.harcadiumWaflet, 1);
                                }
                                if (rand.nextInt(100) == 0) {
                                    living.dropItem(TitanItems.harcadiumWafer, 1);
                                }
                                if (mob.getMinionTypeInt() >= 8) {
                                    for (int k = 0; k < 5 + rand.nextInt(15); ++k) {
                                        living.dropItem(TitanItems.harcadium, 1 + looting);
                                    }
                                    for (int k = 0; k < 5 + rand.nextInt(15); ++k) {
                                        living.dropItem(TitanItems.withrenium, 1 + looting);
                                    }
                                    living.dropItem(TitanItems.voidItem, 1);
                                    living.dropItem(TitanItems.eventSpawnItem, 4);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    static void minionRandomizer(final IMinion mob, final World world, final Random rand, final EntityPlayer player, final String name, final double x, final double y, final double z) {
        if (!world.isRemote) {
            mob.setMinionType(0);
            if (player != null && rand.nextFloat() <= 0.2f && player.getTotalArmorValue() >= 15) {
                mob.setMinionType(1);
                if (rand.nextFloat() <= 0.1f && player.getTotalArmorValue() >= 20) {
                    mob.setMinionType(2);
                    if (rand.nextFloat() <= 0.05f && player.getTotalArmorValue() >= 24 && EventData.getBool(world, "PostWither")) {
                        mob.setMinionType(3);
                        if (rand.nextFloat() <= 0.05f && player.getTotalArmorValue() >= 25 && EventData.getBool(world, "PostDragon")) {
                            mob.setMinionType(4);
                            if (rand.nextFloat() <= 0.05f && EventData.getBool(world, "PostWither") && EventData.getBool(world, "PostDragon")) {
                                mob.setMinionType(5);
                                TheTitans.conjureMinion(mob.getSummonName(), world, x, y, z, EnumMinionType.GUARDIAN.getID(), 0, rand);
                                TheTitans.conjureMinion(mob.getSummonName(), world, x, y, z, EnumMinionType.GUARDIAN.getID(), 0, rand);
                                if (rand.nextFloat() <= 0.05f && EventData.getBool(world, "TemplarKilled")) {
                                    mob.setMinionType(6);
                                    if (rand.nextFloat() <= 0.025f && EventData.getBool(world, "ArbitratorKilled")) {
                                        mob.setMinionType(7);
                                        if (rand.nextFloat() <= 0.00625f && EventData.getBool(world, "GrandmasterKilled")) {
                                            mob.setMinionType(8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    static void healAlly(final EntityLiving caller, EntityLivingBase target, final double area) {
        if (!caller.worldObj.isRemote && (caller.ticksExisted + caller.getEntityId()) % 40 == 0 && target != null) {
            if (caller.isEntityAlive() && caller.canEntityBeSeen(target) && caller.getDistanceToEntity(target) <= 24.0 && target.getHealth() < target.getMaxHealth()) {
                target.addPotionEffect(new PotionEffect(Potion.regeneration.id, 200 * ((IMinion)caller).getMinionTypeInt(), ((IMinion)caller).getMinionTypeInt()));
                target.heal((float)((IMinion)caller).getMinionTypeInt());
                caller.playSound("mob.wither.shoot", 1.0f, 3.0f);
            }
            else {
                target = null;
            }
        }
    }
    
    static void superJump(final EntityLiving caller, final EntityLivingBase target) {
        if (!caller.worldObj.isRemote && target != null) {
            final double d0 = caller.getDistanceToEntity(target);
            if (d0 < caller.width && caller.canEntityBeSeen(target) && caller.isEntityAlive() && caller.ticksExisted % 20 == 0) {
                caller.attackEntityAsMob(target);
            }
            if (caller.getRNG().nextInt(40) == 0 && caller.onGround && d0 < 256.0 && target.posY >= caller.posY + caller.getEyeHeight() + 4.0) {
                final double d2 = target.posX - caller.posX;
                final double d3 = target.posZ - caller.posZ;
                final float f2 = MathHelper.sqrt_double(d2 * d2 + d3 * d3);
                caller.motionY += 1.5;
                caller.motionX = d2 / f2 * 0.75 * 0.75 + caller.motionX * 0.75;
                caller.motionZ = d3 / f2 * 0.75 * 0.75 + caller.motionZ * 0.75;
            }
        }
    }
    
    static void callAllies(final EntityLiving caller, final EntityLivingBase attacker, final double area) {
        final List<?> list = caller.worldObj.getEntitiesWithinAABBExcludingEntity(caller, caller.boundingBox.expand(area, area, area));
        for (Object o : list) {
            final Entity allies = (Entity) o;
            if (allies instanceof EntityLiving && allies.getClass() == caller.getClass() && ((EntityLiving) allies).getAttackTarget() == null) {
                ((EntityLiving) allies).setAttackTarget(attacker);
            }
        }
        if (caller.getAttackTarget() == null) {
            caller.setAttackTarget(attacker);
        }
    }
    
    static boolean dodge(final EntityLiving mob, final World world, final Random random) {
        final int difficulty = TheTitans.getDifficulty(world);
        boolean shouldDodge = false;
        if (mob instanceof IMinion && ((IMinion)mob).getMinionTypeInt() >= 2) {
            switch (difficulty) {
                case 1: {
                    shouldDodge = false;
                    break;
                }
                case 2: {
                    shouldDodge = Maths.chance(20);
                    break;
                }
                case 3: {
                    shouldDodge = Maths.chance(33);
                    break;
                }
                default: {
                    shouldDodge = Maths.chance(50);
                    break;
                }
            }
        }
        if (!world.isRemote && shouldDodge) {
            final float rotationYawHead = mob.rotationYawHead;
            mob.rotationYaw = rotationYawHead;
            mob.renderYawOffset = rotationYawHead;
            mob.playSound("thetitans:titanSwing", 1.0f, 2.0f);
            switch (random.nextInt(3)) {
                case 0: {
                    mob.moveFlying(0.0f, mob.moveForward = -2.0f, 0.99f);
                    mob.moveStrafing = 0.01f;
                    break;
                }
                case 1: {
                    mob.moveFlying(mob.moveStrafing = 1.0f, 0.0f, 0.25f);
                    break;
                }
                default: {
                    mob.moveFlying(mob.moveStrafing = -1.0f, 0.0f, 0.25f);
                    break;
                }
            }
            mob.motionY = 0.41999998688697815;
            if (mob.isPotionActive(Potion.jump)) {
                mob.motionY += (mob.getActivePotionEffect(Potion.jump).getAmplifier() + 1) * 0.1f;
            }
            if (mob.isSprinting()) {
                final float f = mob.rotationYaw * 0.017453292f;
                mob.motionX -= MathHelper.sin(f) * 0.2f;
                mob.motionZ += MathHelper.cos(f) * 0.2f;
            }
            mob.isAirBorne = true;
        }
        return shouldDodge;
    }
    
    static void heraldOnUpdate(final EntityLiving mob, final World world, final Random random, final boolean canfly, final float flyingoffset, final double flyingspeed) {
        if (mob.ticksExisted % 40 == 0) {
            mob.heal(1000.0f);
        }
        if (random.nextInt(150) == 1) {
            mob.heal(2000.0f);
        }
        if (random.nextInt(100) == 1 && mob.getHealth() < mob.getMaxHealth() * 0.75) {
            mob.heal(4000.0f);
        }
        if (random.nextInt(35) == 1 && mob.getHealth() < mob.getMaxHealth() * 0.5) {
            mob.heal(8000.0f);
        }
        if (random.nextInt(30) == 1 && mob.getHealth() < mob.getMaxHealth() * 0.25) {
            mob.heal(16000.0f);
        }
        mob.isAirBorne = !mob.onGround;
        if (mob.motionX > 3.0) {
            mob.motionX = 3.0;
        }
        if (mob.motionZ > 3.0) {
            mob.motionZ = 3.0;
        }
        if (mob.motionX < -3.0) {
            mob.motionX = -3.0;
        }
        if (mob.motionZ < -3.0) {
            mob.motionZ = -3.0;
        }
        if (!mob.onGround) {
            mob.stepHeight = mob.height;
            mob.motionY *= 0.75;
            if (world.isRemote) {
                for (int i = 0; i < 3; ++i) {
                    world.spawnParticle("explode", mob.posX + (random.nextDouble() - 0.5) * mob.width, mob.posY, mob.posZ + (random.nextDouble() - 0.5) * mob.width, 0.0, 0.0, 0.0);
                }
            }
        }
        if (mob.posY < 0.0) {
            mob.motionY += flyingspeed * 0.5 - mob.motionY;
        }
        if (!world.isRemote && mob.getAttackTarget() != null) {
            final EntityLivingBase target = mob.getAttackTarget();
            if (mob.posY < 240.0 && !(target instanceof IMinion) && target.posY + target.getEyeHeight() > mob.posY + mob.getEyeHeight() + flyingoffset) {
                mob.motionY += flyingspeed * 0.5 - mob.motionY;
            }
            if (mob.posY < 240.0 && !(target instanceof IMinion) && target.posY + target.getEyeHeight() < mob.posY + mob.getEyeHeight() + flyingoffset + 2.0) {
                mob.motionY -= flyingspeed * 0.5 + mob.motionY;
            }
            if (canfly) {
                mob.getLookHelper().setLookPositionWithEntity(target, 40.0f, (float)mob.getVerticalFaceSpeed());
                final float rotationYawHead = mob.rotationYawHead;
                mob.rotationYaw = rotationYawHead;
                mob.renderYawOffset = rotationYawHead;
                final double d0 = target.posX - mob.posX;
                final double d2 = target.posZ - mob.posZ;
                final double d3 = d0 * d0 + d2 * d2;
                if (mob.getDistanceSqToEntity(target) > target.width + 2.0) {
                    final double d4 = MathHelper.sqrt_double(d3);
                    mob.motionX += d0 / d4 * flyingspeed - mob.motionX;
                    mob.motionZ += d2 / d4 * flyingspeed - mob.motionZ;
                }
                else {
                    mob.motionX *= mob.motionX;
                    mob.motionZ *= mob.motionZ;
                }
                if (mob instanceof IRangedAttackMob && mob.ticksExisted % 10 == 0) {
                    mob.attackEntityAsMob(target);
                    ((IRangedAttackMob)mob).attackEntityWithRangedAttack(target, 1.0f);
                }
            }
            else {
                if (mob.onGround) {
                    mob.getNavigator().getPathToEntityLiving(target);
                }
                else {
                    mob.getMoveHelper().setMoveTo(target.posX, target.boundingBox.minY, target.posZ, flyingspeed);
                }
                if (mob instanceof IRangedAttackMob && mob.ticksExisted % 40 == 0) {
                    ((IRangedAttackMob)mob).attackEntityWithRangedAttack(target, 1.0f);
                }
            }
        }
        final List<?> area = world.getEntitiesWithinAABBExcludingEntity(mob, mob.boundingBox.expand(8.0, 8.0, 8.0));
        if (!world.isRemote && area != null && mob.getAttackTarget() != null && !area.isEmpty() && mob.ticksExisted % ((mob.getHealth() < mob.getMaxHealth() / 2.0f) ? 40 : 160) == 0) {
            world.createExplosion(mob, mob.posX, mob.posY, mob.posZ, mob.width * 12.0f, false);
            for (Object o : area) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityLivingBase && mob.canAttackClass(entity.getClass())) {
                    entity.motionY += random.nextDouble();
                    ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(ClientProxy.electricJudgment.id, 10, 1));
                    world.playAuxSFXAtEntity(null, 1017, (int) entity.posX, (int) entity.posY, (int) entity.posZ, 0);
                }
            }
        }
    }
}
