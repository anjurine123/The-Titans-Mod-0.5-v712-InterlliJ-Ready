// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.EntityLiving;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.world.World;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.EnumChatFormatting;
import java.util.List;
import java.util.Objects;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.theTitans.common.network.NetworkHandler;
import net.minecraft.theTitans.common.network.packets.PacketPlayerAlive;
import net.minecraft.util.MathHelper;
import net.mrbt0907.utils.Maths;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.AttributeModifier;

public class ItemTitanArmor extends ItemNormalArmor
{
    private AttributeModifier modifierHelmet;
    private AttributeModifier modifierChestplate;
    private AttributeModifier modifierLeggings;
    private AttributeModifier modifierBoots;
    private final float titanArmor;
    private final float titanResistance;
    private int delay;
    protected int soundTicks;
    
    public ItemTitanArmor(final String materialName, final ArmorMaterial material, final int type, final double[] maxHealth, final float titanArmor, final float titanResistance, final int firstcolor) {
        super(materialName, material, type, firstcolor);
        this.titanArmor = titanArmor;
        this.titanResistance = titanResistance;
        if (maxHealth.length > 3) {
            this.modifierHelmet = new AttributeModifier("Helmet modifier", maxHealth[0], 0);
            this.modifierChestplate = new AttributeModifier("Chestplate modifier", maxHealth[1], 0);
            this.modifierLeggings = new AttributeModifier("Leggings modifier", maxHealth[2], 0);
            this.modifierBoots = new AttributeModifier("Boots modifier", maxHealth[3], 0);
        }
    }
    
    protected float getArmor(final EntityLivingBase entity) {
        float armor = 0.0f;
        for (int i = 1; i < 5; ++i) {
            if (entity != null && entity.getEquipmentInSlot(i) != null && entity.getEquipmentInSlot(i).getItem() instanceof ItemTitanArmor) {
                armor += ((ItemTitanArmor)entity.getEquipmentInSlot(i).getItem()).titanArmor;
            }
        }
        return armor;
    }
    
    public void attackEntity(final ItemStack stack, final EntityLivingBase entity, float damage) {
        if (entity != null && !entity.worldObj.isRemote && damage > 0.0f) {
            final float armor = this.getArmor(entity);
            final float totalHealth = MathHelper.clamp_float(entity.getMaxHealth() * 10.0f + (float)Maths.growth(175000.0, 0.32499998807907104, armor), 0.0f, Float.MAX_VALUE);
            if (this.titanResistance > 0.0f) {
                damage *= this.titanResistance;
            }
            damage = (((armor > 24.0f) ? (armor + 1.0f) : 25.0f) - armor * damage) / ((armor > 24.0f) ? (armor + 1.0f) : 25.0f);
            entity.setHealth(entity.getHealth() - damage);
            final int armordamage = (int)damage / 4;
            if (armordamage >= 1 && entity.getAbsorptionAmount() <= 0.0f) {
                stack.damageItem(armordamage, entity);
            }
            if (entity.getHealth() > 0.0f) {
                entity.deathTime = -1;
                if (this.delay == 0) {
                    this.delay = 80;
                    NetworkHandler.sendClientPacket(new PacketPlayerAlive(entity.getCommandSenderName()), new Object[0]);
                }
            }
        }
    }
    
    protected ItemStack onNBT(final ItemStack stack, final EntityLivingBase entity) {
        if (stack != null) {
            NBTTagCompound nbt;
            if (stack.hasTagCompound()) {
                nbt = stack.getTagCompound();
            }
            else {
                nbt = new NBTTagCompound();
            }
            if (!nbt.hasKey("health")) {
                nbt.setFloat("health", entity.getMaxHealth());
            }
            stack.setTagCompound(nbt);
        }
        return stack;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        super.addInformation(p_77624_1_, p_77624_2_, p_77624_3_, p_77624_4_);
        if (p_77624_1_.getItem() instanceof ItemTitanArmor) {
            p_77624_3_.add("+" + ((ItemTitanArmor)p_77624_1_.getItem()).getArmorMaterial().getDamageReductionAmount(this.armorType) + " Normal Armor");
            p_77624_3_.add(EnumChatFormatting.BLUE + "+" + (int)((ItemTitanArmor)p_77624_1_.getItem()).titanArmor + " Titan Armor");
            if (this.titanResistance > 0.0f) {
                p_77624_3_.add(EnumChatFormatting.BLUE + "+" + ((ItemTitanArmor)p_77624_1_.getItem()).titanResistance * 100.0f + "% Titan Resistance");
            }
        }
    }
    
    public Multimap<String, AttributeModifier> getItemAttributeModifiers() {
        final Multimap<String, AttributeModifier> multimap = HashMultimap.create();
        switch (this.armorType) {
            case 0: {
                multimap.put(SharedMonsterAttributes.maxHealth.getAttributeUnlocalizedName(), this.modifierHelmet);
                break;
            }
            case 1: {
                multimap.put(SharedMonsterAttributes.maxHealth.getAttributeUnlocalizedName(), this.modifierChestplate);
                break;
            }
            case 2: {
                multimap.put(SharedMonsterAttributes.maxHealth.getAttributeUnlocalizedName(), this.modifierLeggings);
                break;
            }
            case 3: {
                multimap.put(SharedMonsterAttributes.maxHealth.getAttributeUnlocalizedName(), this.modifierBoots);
                break;
            }
        }
        return multimap;
    }
    
    public boolean getIsRepairable(final ItemStack p_82789_1_, final ItemStack p_82789_2_) {
        return false;
    }
    
    public void onSoundTick(final World world, final EntityLivingBase entity, final ItemStack itemStack) {
        ++this.soundTicks;
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, ItemStack itemStack) {
        if (this.getDamage(itemStack) > 0 && this.getDamage(itemStack) < this.getMaxDamage() - 1) {
            this.setDamage(itemStack, this.getDamage(itemStack) - this.getMaxDamage() / 100000);
        }
        if (this.delay > 0) {
            --this.delay;
        }
        if (player != null && !world.isRemote) {
            this.removeEffect(player, ClientProxy.bleeding);
            player.hurtResistantTime = 0;
            player.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
            if (itemStack != null) {
                itemStack = this.onNBT(itemStack, player);
            }
            if (this.delay == 0 && player.deathTime > 0) {
                this.delay = 80;
                NetworkHandler.sendClientPacket(new PacketPlayerAlive(player.getCommandSenderName()), new Object[0]);
                player.closeScreen();
            }
            if (this.getHealth(itemStack) > player.getMaxHealth()) {
                this.setHealth(itemStack, player.getMaxHealth());
            }
            if (player.isEntityAlive() && this.getHealth(itemStack) > 0.0f && player.getHealth() < player.getMaxHealth()) {
                player.heal(player.getMaxHealth() * 1.0E-4f);
            }
            if (this.getHealth(itemStack) <= 0.0f) {
                ++player.deathTime;
                player.setAbsorptionAmount(0.0f);
            }
            if (this.getDamage(itemStack) >= this.getMaxDamage() - 1) {
                final int i = EntityLiving.getArmorPosition(Objects.requireNonNull(itemStack)) - 1;
                final ItemStack itemstack1 = player.getCurrentArmor(i);
                if (itemstack1 != null) {
                    player.entityDropItem(new ItemStack(this, 1, this.getMaxDamage() - 1), 1.0f);
                    player.setCurrentItemOrArmor(i + 1, null);
                }
            }
        }
    }
    
    protected void removeEffect(final EntityLivingBase entity, final Potion potion) {
        if (entity != null && entity.getActivePotionEffect(potion) != null) {
            entity.removePotionEffect(potion.id);
            entity.playSound("random.fizz", 0.5f, 2.0f);
        }
    }
    
    protected void addEffect(final EntityLivingBase entity, final Potion potion, final int time, final int amplifier) {
        if (entity != null && (entity.getActivePotionEffect(potion) == null || entity.getActivePotionEffect(potion).getDuration() <= 1)) {
            entity.addPotionEffect(new PotionEffect(potion.id, time, amplifier, true));
        }
    }
    
    protected void addEffect(final EntityLivingBase entity, final Potion potion, final int amplifier) {
        if (entity != null && (entity.getActivePotionEffect(potion) == null || entity.getActivePotionEffect(potion).getDuration() <= 1)) {
            entity.addPotionEffect(new PotionEffect(potion.id, 1, amplifier, true));
        }
    }
    
    protected void addEffectLong(final EntityLivingBase entity, final Potion potion, final int amplifier) {
        if (entity != null && (entity.getActivePotionEffect(potion) == null || entity.getActivePotionEffect(potion).getDuration() <= 220)) {
            entity.addPotionEffect(new PotionEffect(potion.id, 1000, amplifier, true));
        }
    }
    
    public float getTitanArmor() {
        return this.titanArmor;
    }
    
    public float getTitanResistance() {
        return this.titanResistance;
    }
    
    public float getHealth(final ItemStack stack) {
        return (stack != null && stack.hasTagCompound() && stack.getTagCompound().hasKey("health")) ? stack.getTagCompound().getFloat("health") : 20.0f;
    }
    
    protected void setHealthAll(final EntityLivingBase entity, final float health) {
        if (entity != null) {
            for (int i = 1; i < 5; ++i) {
                if (entity.getEquipmentInSlot(i) != null && entity.getEquipmentInSlot(i).getItem() instanceof ItemTitanArmor) {
                    ((ItemTitanArmor)entity.getEquipmentInSlot(i).getItem()).setHealth(entity.getEquipmentInSlot(i), health);
                }
            }
        }
    }
    
    protected void setHealth(final ItemStack stack, final float health) {
        if (stack != null && stack.hasTagCompound() && stack.getTagCompound().hasKey("health")) {
            stack.getTagCompound().setFloat("health", health);
        }
    }
    
    protected float cap() {
        return Float.MAX_VALUE;
    }
}
