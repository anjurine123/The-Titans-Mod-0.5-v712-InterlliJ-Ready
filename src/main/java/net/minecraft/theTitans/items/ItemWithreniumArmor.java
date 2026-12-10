// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import java.util.List;
import net.mrbt0907.utils.Maths;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.potion.Potion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.theTitans.common.api.SoundHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.EnumRarity;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;

public class ItemWithreniumArmor extends ItemTitanArmor
{
    public ItemWithreniumArmor(final String materialName, final ArmorMaterial material, final int type, final float titanArmor, final float titanResistance) {
        super(materialName, material, type, new double[] { 500000.0, 800000.0, 700000.0, 400000.0 }, titanArmor, titanResistance, 16776960);
    }
    
    @Override
    public boolean getIsRepairable(final ItemStack p_82789_1_, final ItemStack p_82789_2_) {
        return TitanItems.withrenium == p_82789_2_.getItem();
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return TheTitans.ultra_epic;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onSoundTick(final World world, final EntityLivingBase entity, final ItemStack itemStack) {
        if (this.soundTicks % 80 == 0) {
            if (TheTitans.equippedAll(entity, TitanItems.withreniumArmorSet)) {
                SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.75f, 1.0f, 119);
            }
            else {
                if (TheTitans.equipped(entity, TitanItems.withreniumHelmet, 1)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.15f, 1.0f, 119);
                }
                if (TheTitans.equipped(entity, TitanItems.withreniumChestplate, 2)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.15f, 1.0f, 119);
                }
                if (TheTitans.equipped(entity, TitanItems.withreniumLeggings, 3)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.15f, 1.0f, 119);
                }
                if (TheTitans.equipped(entity, TitanItems.withreniumBoots, 4)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.15f, 1.0f, 119);
                }
            }
        }
        super.onSoundTick(world, entity, itemStack);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        if (TheTitans.equipped(player, TitanItems.withreniumHelmet, 1)) {
            this.addEffectLong(player, Potion.nightVision, 0);
            this.addEffect(player, Potion.waterBreathing, 0);
            this.removeEffect(player, Potion.blindness);
        }
        if (TheTitans.equipped(player, TitanItems.withreniumChestplate, 2)) {
            this.addEffect(player, Potion.digSpeed, 4);
            this.addEffect(player, Potion.resistance, 3);
            this.addEffect(player, Potion.damageBoost, 14);
            this.addEffect(player, Potion.fireResistance, 0);
            this.removeEffect(player, Potion.weakness);
            this.removeEffect(player, Potion.digSlowdown);
        }
        if (TheTitans.equipped(player, TitanItems.withreniumLeggings, 3)) {
            this.removeEffect(player, Potion.confusion);
            this.removeEffect(player, Potion.hunger);
            this.removeEffect(player, Potion.poison);
        }
        if (TheTitans.equipped(player, TitanItems.withreniumBoots, 4)) {
            this.addEffect(player, Potion.jump, 4);
            this.addEffect(player, Potion.moveSpeed, 4);
            this.removeEffect(player, Potion.moveSlowdown);
            player.stepHeight = 2.0f;
        }
        if (TheTitans.equippedAll(player, TitanItems.withreniumArmorSet)) {
            if (player.isSneaking() && player.motionY > 0.0) {
                player.motionY -= player.motionY;
            }
            if (player.getHealth() >= player.getMaxHealth() && player.getAbsorptionAmount() <= player.getHealth() * 0.5f) {
                player.setAbsorptionAmount(player.getAbsorptionAmount() + 0.075f);
            }
            this.addEffect(player, Potion.field_76443_y, 49);
            this.removeEffect(player, Potion.wither);
            player.triggerAchievement(TitansAchievments.withireniumArmor);
            player.extinguish();
            player.fallDistance *= 0.0f;
            if (Maths.chance(25)) {
                player.worldObj.spawnParticle("flame", player.posX + (player.getRNG().nextDouble() - 0.5) * player.width * 2.0, player.posY - 1.75 + player.getRNG().nextDouble() * player.height, player.posZ + (player.getRNG().nextDouble() - 0.5) * player.width * 2.0, 0.0, 0.05, 0.0);
            }
            final List<?> list11 = player.worldObj.getEntitiesWithinAABBExcludingEntity(player, player.boundingBox.expand(4.0, 4.0, 4.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity = (Entity) o;
                    if (entity instanceof EntityLivingBase && !TheTitans.isQuackos(entity) && !TheTitans.checkFriendlyFire(player, entity, false)) {
                        entity.setFire(30);
                        this.addEffect((EntityLivingBase) entity, Potion.wither, 500, 1);
                    }
                }
            }
        }
        super.onArmorTick(world, player, itemStack);
    }
}
