// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.potion.Potion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.common.api.SoundHandler;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;

public class ItemDemontiumArmor extends ItemTitanArmor
{
    public ItemDemontiumArmor(final String materialName, final ArmorMaterial material, final int type, final float titanArmor, final float titanResistance) {
        super(materialName, material, type, new double[] { 5000.0, 8000.0, 7000.0, 4000.0 }, titanArmor, titanResistance, -1);
    }
    
    @Override
    public boolean getIsRepairable(final ItemStack p_82789_1_, final ItemStack p_82789_2_) {
        return TitanItems.demontiumIngot == p_82789_2_.getItem();
    }
    
    @Override
    public void onSoundTick(final World world, final EntityLivingBase entity, final ItemStack itemStack) {
        if (this.soundTicks % 80 == 0) {
            if (TheTitans.equippedAll(entity, TitanItems.demontiumArmorSet)) {
                SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.4f, 1.5f, 119);
            }
            else {
                if (TheTitans.equipped(entity, TitanItems.demontiumHelmet, 1)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.1f, 1.5f, 119);
                }
                if (TheTitans.equipped(entity, TitanItems.demontiumChestplate, 2)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.1f, 1.5f, 119);
                }
                if (TheTitans.equipped(entity, TitanItems.demontiumLeggings, 3)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.1f, 1.5f, 119);
                }
                if (TheTitans.equipped(entity, TitanItems.demontiumBoots, 4)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.1f, 1.5f, 119);
                }
            }
        }
        super.onSoundTick(world, entity, itemStack);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        if (TheTitans.equipped(player, TitanItems.demontiumHelmet, 1)) {
            this.addEffectLong(player, Potion.nightVision, 0);
            this.addEffect(player, Potion.waterBreathing, 0);
            this.removeEffect(player, Potion.blindness);
        }
        if (TheTitans.equipped(player, TitanItems.demontiumChestplate, 2)) {
            this.addEffect(player, Potion.digSpeed, 3);
            this.addEffect(player, Potion.resistance, 3);
            this.addEffect(player, Potion.damageBoost, 9);
            this.addEffect(player, Potion.fireResistance, 0);
            this.removeEffect(player, Potion.weakness);
            this.removeEffect(player, Potion.digSlowdown);
        }
        if (TheTitans.equipped(player, TitanItems.demontiumLeggings, 3)) {
            this.removeEffect(player, Potion.confusion);
            this.removeEffect(player, Potion.hunger);
            this.removeEffect(player, Potion.poison);
        }
        if (TheTitans.equipped(player, TitanItems.demontiumBoots, 4)) {
            this.addEffect(player, Potion.jump, 3);
            this.addEffect(player, Potion.moveSpeed, 3);
            this.removeEffect(player, Potion.moveSlowdown);
        }
        if (TheTitans.equippedAll(player, TitanItems.demontiumArmorSet)) {
            player.extinguish();
            player.fallDistance *= 0.0f;
            if (player.getHealth() >= player.getMaxHealth() && player.getAbsorptionAmount() <= player.getHealth() * 0.5f) {
                player.setAbsorptionAmount(player.getAbsorptionAmount() + 0.05f);
            }
            this.addEffect(player, Potion.field_76443_y, 29);
            if (player.isSneaking() && player.motionY > 0.0) {
                player.motionY -= player.motionY;
            }
        }
        super.onArmorTick(world, player, itemStack);
    }
}
