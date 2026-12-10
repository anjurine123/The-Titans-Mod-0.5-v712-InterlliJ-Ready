// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.materials;

import net.minecraft.util.MathHelper;
import net.minecraft.item.ItemTool;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.ItemSword;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.Item;

public class ItemMaterial
{
    private Item.ToolMaterial toolMaterial;
    private ItemArmor.ArmorMaterial armorMaterial;
    private String name;
    private int harvestLevel;
    private int durability;
    private float efficiency;
    private float damage;
    private final int[] armor;
    private int enchantability;
    
    public ItemMaterial(final String name) {
        this.armor = new int[4];
        this.name = name;
    }
    
    public ItemMaterial(final String name, final int harvestLevel, final int durability, final float efficiency, final float damage, final int enchantability) {
        this.armor = new int[4];
        this.name = name;
        this.harvestLevel = harvestLevel;
        this.durability = durability;
        this.efficiency = efficiency;
        this.damage = damage;
        this.enchantability = enchantability;
        this.toolMaterial = EnumHelper.addToolMaterial(name, harvestLevel, durability, efficiency, damage, enchantability);
    }
    
    public ItemMaterial(final String name, final int durability, final int helmetArmor, final int chestplateArmor, final int leggingsArmor, final int bootsArmor, final int enchantability) {
        this.armor = new int[4];
        this.name = name;
        this.durability = durability;
        this.armor[0] = helmetArmor;
        this.armor[1] = chestplateArmor;
        this.armor[2] = leggingsArmor;
        this.armor[3] = bootsArmor;
        this.armorMaterial = EnumHelper.addArmorMaterial(name, durability, this.armor, enchantability);
    }
    
    public static void apply(final int key, final float value, final Item... items) {
        for (Item item : items) {
            if (item instanceof ItemSword) {
                final ItemSword sword = (ItemSword) item;
                switch (key) {
                    case 1: {
                        TheTitans.reflect.set(ItemSword.class, sword, value, "field_150934_a");
                        break;
                    }
                    default: {
                        sword.setMaxDamage((int) value);
                        break;
                    }
                }
            } else if (item instanceof ItemTool) {
                final ItemTool tool = (ItemTool) item;
                switch (key) {
                    case 1: {
                        TheTitans.reflect.set(ItemTool.class, tool, value, "damageVsEntity", "field_77865_bY");
                        break;
                    }
                    case 2: {
                        tool.setHarvestLevel((String) TheTitans.reflect.get(ItemTool.class, tool, "toolClass"), (int) value);
                        break;
                    }
                    case 3: {
                        TheTitans.reflect.set(ItemTool.class, tool, value, "efficiencyOnProperMaterial", "field_77864_a");
                        break;
                    }
                    default: {
                        tool.setMaxDamage((int) value);
                        break;
                    }
                }
            } else if (item instanceof ItemArmor) {
                final ItemArmor armorPiece = (ItemArmor) item;
                armorPiece.setMaxDamage((int) value);
            }
        }
    }
    
    public static void apply(final int[] value, final Item... items) {
        for (Item item : items) {
            if (item instanceof ItemArmor) {
                final ItemArmor armorPiece = (ItemArmor) item;
                TheTitans.reflect.set(ItemArmor.class, armorPiece, value[armorPiece.armorType], "damageReduceAmount", "field_77879_b");
            }
        }
    }
    
    public void apply(final Item... items) {
        for (Item item : items) {
            if (this.toolMaterial != null && item instanceof ItemSword) {
                final ItemSword sword = (ItemSword) item;
                sword.setMaxDamage(this.durability);
                TheTitans.reflect.set(ItemSword.class, sword, this.damage, "field_150934_a");
            } else if (this.toolMaterial != null && item instanceof ItemTool) {
                final ItemTool tool = (ItemTool) item;
                tool.setMaxDamage(this.durability);
                tool.setHarvestLevel((String) TheTitans.reflect.get(ItemTool.class, tool, "toolClass"), this.harvestLevel);
                TheTitans.reflect.set(ItemTool.class, tool, this.efficiency, "efficiencyOnProperMaterial", "field_77864_a");
                TheTitans.reflect.set(ItemTool.class, tool, this.damage, "damageVsEntity", "field_77865_bY");
            } else if (this.armorMaterial != null && item instanceof ItemArmor) {
                final ItemArmor armorPiece = (ItemArmor) item;
                armorPiece.setMaxDamage(this.durability);
                TheTitans.reflect.set(ItemArmor.class, armorPiece, this.armor[armorPiece.armorType], "damageReduceAmount", "field_77879_b");
            }
        }
    }
    
    public Item.ToolMaterial getToolMaterial() {
        return this.toolMaterial;
    }
    
    public void setToolMaterial(final Item.ToolMaterial toolMaterial) {
        this.toolMaterial = toolMaterial;
        if (this.harvestLevel == 0) {
            this.harvestLevel = toolMaterial.getHarvestLevel();
        }
        else if (this.efficiency == 0.0f) {
            this.efficiency = toolMaterial.getEfficiencyOnProperMaterial();
        }
        else if (this.damage == 0.0f) {
            this.damage = toolMaterial.getDamageVsEntity();
        }
        else if (this.durability == 0) {
            this.durability = toolMaterial.getMaxUses();
        }
        else if (this.enchantability == 0) {
            this.enchantability = toolMaterial.getEnchantability();
        }
    }
    
    public void setToolMaterial(final String name, final int harvestLevel, final int durability, final float efficiency, final float damage, final int enchantability) {
        this.name = name;
        this.harvestLevel = harvestLevel;
        this.durability = durability;
        this.efficiency = efficiency;
        this.damage = damage;
        this.enchantability = enchantability;
        this.toolMaterial = EnumHelper.addToolMaterial(name, harvestLevel, durability, efficiency, damage, enchantability);
    }
    
    public ItemArmor.ArmorMaterial getArmorMaterial() {
        return this.armorMaterial;
    }
    
    public void setArmorMaterial(final ItemArmor.ArmorMaterial armorMaterial) {
        this.armorMaterial = armorMaterial;
        for (int i = 0; i < 3; ++i) {
            if (this.armor[i] == 0) {
                this.armor[i] = armorMaterial.getDamageReductionAmount(i);
            }
        }
        if (this.durability == 0) {
            this.durability = armorMaterial.getDurability(1);
        }
    }
    
    public void setArmorMaterial(final String name, final int durability, final int helmetArmor, final int chestplateArmor, final int leggingsArmor, final int bootsArmor, final int enchantability) {
        this.name = name;
        this.durability = durability;
        this.armor[0] = helmetArmor;
        this.armor[1] = chestplateArmor;
        this.armor[2] = leggingsArmor;
        this.armor[3] = bootsArmor;
        this.armorMaterial = EnumHelper.addArmorMaterial(name, durability, this.armor, enchantability);
    }
    
    public int getDurability() {
        return this.durability;
    }
    
    public void setDurability(final int durability) {
        this.durability = durability;
    }
    
    public float getEfficiency() {
        return this.efficiency;
    }
    
    public void setEfficiency(final int efficiency) {
        this.efficiency = (float)efficiency;
    }
    
    public int getHarvestLevel() {
        return this.harvestLevel;
    }
    
    public void setHarvestLevel(final int level) {
        this.harvestLevel = level;
    }
    
    public float getDamage() {
        return this.damage;
    }
    
    public void setDamage(final int damage) {
        this.damage = (float)damage;
    }
    
    public int getArmor(final int slot) {
        return this.armor[MathHelper.clamp_int(slot, 0, 3)];
    }
    
    public void setArmor(final int... armorValues) {
        for (int i = 0; i < 4 && i < armorValues.length; ++i) {
            this.armor[i] = armorValues[i];
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getEnchantability() {
        return this.enchantability;
    }
}
