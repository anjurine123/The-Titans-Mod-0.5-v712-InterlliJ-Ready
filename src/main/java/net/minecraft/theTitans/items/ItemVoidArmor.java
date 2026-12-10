// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import java.util.List;
import net.minecraft.util.DamageSource;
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

public class ItemVoidArmor extends ItemTitanArmor
{
    public ItemVoidArmor(final String materialName, final ArmorMaterial material, final int type, final float titanArmor, final float titanResistance) {
        super(materialName, material, type, new double[] { 5.0E7, 8.0E7, 7.0E7, 4.0E7 }, titanArmor, titanResistance, -1);
    }
    
    @Override
    public boolean getIsRepairable(final ItemStack p_82789_1_, final ItemStack p_82789_2_) {
        return TitanItems.voidItem == p_82789_2_.getItem();
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return TheTitans.beyond_godly;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onSoundTick(final World world, final EntityLivingBase entity, final ItemStack itemStack) {
        if (this.soundTicks % 80 == 0) {
            if (TheTitans.equippedAll(entity, TitanItems.voidArmorSet)) {
                SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.9f, 0.9f, 120);
            }
            else {
                if (TheTitans.equipped(entity, TitanItems.voidHelmet, 1)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.2f, 0.9f, 120);
                }
                if (TheTitans.equipped(entity, TitanItems.voidChestplate, 2)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.2f, 0.9f, 120);
                }
                if (TheTitans.equipped(entity, TitanItems.voidLeggings, 3)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.2f, 0.9f, 120);
                }
                if (TheTitans.equipped(entity, TitanItems.voidBoots, 4)) {
                    SoundHandler.playSoundAttatched(entity, "thetitans:harcadiumHum", 0.2f, 0.9f, 120);
                }
            }
        }
        super.onSoundTick(world, entity, itemStack);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        if (TheTitans.equipped(player, TitanItems.voidHelmet, 1)) {
            this.addEffectLong(player, Potion.nightVision, 0);
            this.addEffect(player, Potion.waterBreathing, 0);
            this.removeEffect(player, Potion.blindness);
        }
        if (TheTitans.equipped(player, TitanItems.voidChestplate, 2)) {
            this.addEffect(player, Potion.digSpeed, 99);
            this.addEffect(player, Potion.resistance, 3);
            this.addEffect(player, Potion.damageBoost, 49);
            this.addEffect(player, Potion.fireResistance, 0);
            this.removeEffect(player, Potion.weakness);
            this.removeEffect(player, Potion.digSlowdown);
            if (player.isBurning()) {
                player.extinguish();
            }
        }
        if (TheTitans.equipped(player, TitanItems.voidLeggings, 3)) {
            this.removeEffect(player, Potion.confusion);
            this.removeEffect(player, Potion.hunger);
            this.removeEffect(player, Potion.poison);
        }
        if (TheTitans.equipped(player, TitanItems.voidBoots, 4)) {
            this.addEffect(player, Potion.jump, 5);
            this.addEffect(player, Potion.moveSpeed, 19);
            this.removeEffect(player, Potion.moveSlowdown);
            player.stepHeight = 2.0f;
        }
        if (TheTitans.equippedAll(player, TitanItems.voidArmorSet)) {
            player.extinguish();
            player.fallDistance *= 0.0f;
            if (player.getHealth() >= player.getMaxHealth() && player.getAbsorptionAmount() <= player.getHealth() * 0.5f) {
                player.setAbsorptionAmount(player.getAbsorptionAmount() + player.getHealth() * 1.0E-6f);
            }
            this.addEffect(player, Potion.field_76443_y, 99);
            player.triggerAchievement(TitansAchievments.voidArmor);
            if (player.isSneaking() && player.motionY > 0.0) {
                player.motionY -= player.motionY;
            }
            for (int i = 0; i < 4; ++i) {
                player.worldObj.spawnParticle("depthsuspend", player.posX + (player.getRNG().nextDouble() - 0.5) * player.width * 2.0, player.posY - 1.75 + player.getRNG().nextDouble() * player.height, player.posZ + (player.getRNG().nextDouble() - 0.5) * player.width * 2.0, 0.0, 0.05, 0.0);
            }
            final List<?> list11 = player.worldObj.getEntitiesWithinAABBExcludingEntity(player, player.boundingBox.expand(3.0, 3.0, 3.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity = (Entity) o;
                    if (entity instanceof EntityLivingBase && !TheTitans.isQuackos(entity) && !TheTitans.checkFriendlyFire(player, entity, false) && entity.attackEntityFrom(DamageSource.outOfWorld, 4.0f)) {
                        this.addEffect((EntityLivingBase) entity, Potion.blindness, 5000, 1);
                        this.addEffect((EntityLivingBase) entity, Potion.confusion, 5000, 1);
                        this.addEffect((EntityLivingBase) entity, Potion.moveSlowdown, 5000, 9);
                        this.addEffect((EntityLivingBase) entity, Potion.wither, 5000, 3);
                    }
                }
            }
        }
        super.onArmorTick(world, player, itemStack);
    }
}
