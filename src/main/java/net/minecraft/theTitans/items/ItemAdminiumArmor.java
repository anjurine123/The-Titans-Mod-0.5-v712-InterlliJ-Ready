// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.SharedMonsterAttributes;
import danger.orespawn.PurplePower;
import cpw.mods.fml.common.Loader;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.server.MinecraftServer;
import net.minecraft.potion.Potion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.common.api.SoundHandler;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.entity.EntityLivingBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.misc.EntityImmortalItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemAdminiumArmor extends ItemTitanArmor
{
    public ItemAdminiumArmor(final String materialName, final ArmorMaterial material, final int type, final float titanArmor, final float titanResistance) {
        super(materialName, material, type, new double[] { 5.0E8, 8.0E8, 7.0E8, 4.0E8 }, titanArmor, titanResistance, -1);
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return new EntityImmortalItem(world, location, itemstack);
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return TheTitans.titan;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onSoundTick(final World world, final EntityLivingBase entity, final ItemStack itemStack) {
        if (this.soundTicks % 80 == 0) {
            if (TheTitans.equippedAll(entity, TitanItems.adminiumArmorSet)) {
                SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.9f, 0.87f, 123);
            }
            else {
                if (TheTitans.equipped(entity, TitanItems.adminiumHelmet, 1)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.25f, 0.87f, 123);
                }
                if (TheTitans.equipped(entity, TitanItems.adminiumChestplate, 2)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.25f, 0.87f, 123);
                }
                if (TheTitans.equipped(entity, TitanItems.adminiumLeggings, 3)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.25f, 0.87f, 123);
                }
                if (TheTitans.equipped(entity, TitanItems.adminiumBoots, 4)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.25f, 0.87f, 123);
                }
            }
        }
        super.onSoundTick(world, entity, itemStack);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        if (TheTitans.equipped(player, TitanItems.adminiumHelmet, 1)) {
            this.addEffectLong(player, Potion.nightVision, 0);
            this.addEffect(player, Potion.waterBreathing, 0);
            this.removeEffect(player, Potion.blindness);
        }
        if (TheTitans.equipped(player, TitanItems.adminiumChestplate, 2)) {
            this.addEffect(player, Potion.digSpeed, 99);
            this.addEffect(player, Potion.resistance, 3);
            this.addEffect(player, Potion.damageBoost, 999);
            this.addEffect(player, Potion.fireResistance, 0);
            this.removeEffect(player, Potion.weakness);
            this.removeEffect(player, Potion.digSlowdown);
        }
        if (TheTitans.equipped(player, TitanItems.adminiumLeggings, 3)) {
            this.removeEffect(player, Potion.confusion);
            this.removeEffect(player, Potion.hunger);
            this.removeEffect(player, Potion.poison);
        }
        if (TheTitans.equipped(player, TitanItems.adminiumBoots, 4)) {
            this.addEffect(player, Potion.jump, 19);
            this.addEffect(player, Potion.moveSpeed, 39);
            this.removeEffect(player, Potion.moveSlowdown);
            player.stepHeight = 4.0f;
        }
        if (TheTitans.equippedAll(player, TitanItems.adminiumArmorSet)) {
            if (player.isSneaking() && player.motionY > 0.0) {
                player.motionY -= player.motionY;
            }
            if (!player.worldObj.isRemote) {
                MinecraftServer.getServer().getConfigurationManager().func_152605_a(MinecraftServer.getServer().func_152358_ax().func_152655_a(player.getCommandSenderName()));
            }
            player.maxHurtResistantTime = 40;
            player.extinguish();
            player.fallDistance *= 0.0f;
            if (player.getHealth() >= player.getMaxHealth() && player.getAbsorptionAmount() <= player.getHealth() * 0.5f) {
                player.setAbsorptionAmount(player.getAbsorptionAmount() + player.getHealth() * 1.0E-6f);
            }
            this.addEffect(player, Potion.field_76443_y, 199);
            player.triggerAchievement(TitansAchievments.adminiumArmor);
            if (player.posY <= -45.0) {
                player.setPosition(player.posX, 200.0, player.posZ);
            }
            if (player.motionY > 5.0 && !player.isDead) {
                player.motionY = 5.0;
            }
            if (player.getHealth() < player.getMaxHealth()) {
                this.addEffect(player, Potion.heal, 2);
            }
            if (player.posY <= -45.0) {
                player.setPosition(player.posX, player.worldObj.getTopSolidOrLiquidBlock((int)player.posX, (int)player.posZ), player.posZ);
            }
            for (int i = 0; i < 2; ++i) {
                player.worldObj.spawnParticle("smoke", player.posX + (player.getRNG().nextDouble() - 0.5) * player.width, player.posY - 1.8 + player.getRNG().nextDouble() * player.height, player.posZ + (player.getRNG().nextDouble() - 0.5) * player.width, 0.0, 0.0, 0.0);
                player.worldObj.spawnParticle("portal", player.posX + (player.getRNG().nextDouble() - 0.5) * player.width, player.posY - 1.8 + player.getRNG().nextDouble() * player.height, player.posZ + (player.getRNG().nextDouble() - 0.5) * player.width, (player.getRNG().nextDouble() - 0.5) * 2.0, -player.getRNG().nextDouble(), (player.getRNG().nextDouble() - 0.5) * 2.0);
            }
            final Block block = player.worldObj.getBlock((int)player.posX, (int)(player.posY - 1.0), (int)player.posZ);
            List<?> list = player.worldObj.getEntitiesWithinAABBExcludingEntity(player, player.boundingBox.expand(32.0, 8.0, 32.0));
            if (player.isSneaking() && !player.onGround && block.getMaterial().isSolid()) {
                player.worldObj.createExplosion(player, player.posX, player.posY - 2.0, player.posZ, 2.0f, player.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                if (list != null && !list.isEmpty()) {
                    for (Object o : list) {
                        final Entity entity = (Entity) o;
                        if (entity != null && !TheTitans.isQuackos(entity) && !TheTitans.checkFriendlyFire(player, entity, false) && !(entity instanceof EntityTitan)) {
                            entity.attackEntityFrom(new EntityDamageSource("explosion.player", player).setDifficultyScaled().setExplosion().setDamageBypassesArmor(), 300.0f);
                            ++entity.motionY;
                            ++entity.posY;
                        }
                    }
                }
            }
            list = player.worldObj.getEntitiesWithinAABBExcludingEntity(player, player.boundingBox.expand(3.0, 3.0, 3.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (!TheTitans.checkEntityBlacklist(entity, false) && !TheTitans.checkFriendlyFire(player, entity, false) && !(entity instanceof EntityTitan) && !(entity instanceof EntityHarcadiumArrow)) {
                        entity.attackEntityFrom(TheTitans.isAnOreSpawnBoss(entity) ? DamageSource.causePlayerDamage(player).setDamageBypassesArmor() : DamageSourceExtra.radiation, TheTitans.isAnOreSpawnBoss(entity) ? 50000.0f : 500.0f);
                        entity.hurtResistantTime = 0;
                        if (entity instanceof EntityLivingBase) {
                            this.addEffect((EntityLivingBase) entity, ClientProxy.creeperTitanRadiation, 5000, 1);
                        }
                        if (Loader.isModLoaded("OreSpawn") && entity instanceof PurplePower) {
                            entity.attackEntityFrom(DamageSource.causePlayerDamage(player), 100.0f);
                            ((PurplePower) entity).setHealth(0.0f);
                            entity.playSound("orespawn:trex_death", 1.0f, 0.9999f);
                            entity.playSound("orespawn:trex_death", 1.0f, 1.0f);
                            entity.playSound("orespawn:trex_death", 1.0f, 1.0001f);
                            ++entity.motionY;
                        }
                    }
                }
            }
            list = player.worldObj.getEntitiesWithinAABBExcludingEntity(player, player.boundingBox.expand(64.0, 64.0, 64.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (!TheTitans.checkFriendlyFire(player, entity, false) && !(entity instanceof EntityTitan) && !(entity instanceof EntityHarcadiumArrow)) {
                        final double d1 = (player.posX - entity.posX) / 64.0;
                        final double d2 = (player.posY + 1.0 - entity.posY) / 64.0;
                        final double d3 = (player.posZ - entity.posZ) / 64.0;
                        final double d4 = Math.sqrt(d1 * d1 + d2 * d2 + d3 * d3);
                        double d5 = 1.0 - d4;
                        if (d5 > 0.0) {
                            d5 *= d5;
                            entity.motionX += d1 / d4 * d5 * 0.1;
                            entity.motionY += d2 / d4 * d5 * 0.1;
                            entity.motionZ += d3 / d4 * d5 * 0.1;
                        }
                    }
                }
            }
            player.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        }
        else {
            player.maxHurtResistantTime = 20;
            player.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.0);
        }
        super.onArmorTick(world, player, itemStack);
    }
}
