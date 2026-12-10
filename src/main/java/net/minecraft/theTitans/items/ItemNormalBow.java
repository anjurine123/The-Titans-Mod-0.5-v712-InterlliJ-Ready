// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.init.Items;
import net.minecraftforge.event.entity.player.ArrowNockEvent;
import net.minecraft.util.Vec3;
import net.minecraft.stats.StatList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.ArrowLooseEvent;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.theTitans.TheTitans;
import java.util.ArrayList;
import net.minecraft.stats.StatBase;
import java.util.List;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.Item;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;
import net.minecraft.item.ItemBow;

public class ItemNormalBow extends ItemBow
{
    @SideOnly(Side.CLIENT)
    protected IIcon[] iconArray;
    protected final float arrowSpeed;
    protected final Item arrowItem;
    protected final Class<? extends EntityArrow> arrow;
    private final List<String> information;
    protected StatBase achievement;

    public ItemNormalBow(final String materialName, final ToolMaterial material, final Item arrowItem, final Class<? extends EntityArrow> arrow, final float arrowSpeed, final String... information) {
        this.information = new ArrayList<>();
        this.setUnlocalizedName(materialName + "_bow");
        this.setCreativeTab(TheTitans.titanWeaponsTab);
        this.arrowSpeed = arrowSpeed;
        this.arrow = arrow;
        this.arrowItem = arrowItem;
        this.setMaxDamage(material.getMaxUses());
        this.setFull3D();
    }
    
    public ItemNormalBow(final String materialName, final ToolMaterial material, final float arrowSpeed, final String... information) {
        this(materialName, material, null, null, arrowSpeed, information);
    }
    
    public ItemNormalBow(final String materialName, final ToolMaterial material, final String... information) {
        this(materialName, material, null, null, 1.0f, information);
    }
    
    public ItemNormalBow(final String materialName, final ToolMaterial material, final float arrowSpeed) {
        this(materialName, material, null, null, arrowSpeed, new String[0]);
    }
    
    public ItemNormalBow(final String materialName, final ToolMaterial material) {
        this(materialName, material, null, null, 1.0f, new String[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerIcons(final IIconRegister p_94581_1_) {
        this.itemIcon = p_94581_1_.registerIcon(TheTitans.getTextures(this.getUnlocalizedName().substring(5) + "_standby"));
        this.iconArray = new IIcon[ItemNormalBow.bowPullIconNameArray.length];
        for (int i = 0; i < ItemNormalBow.bowPullIconNameArray.length; ++i) {
            this.iconArray[i] = p_94581_1_.registerIcon(TheTitans.getTextures(this.getUnlocalizedName().substring(5) + "_" + ItemNormalBow.bowPullIconNameArray[i]));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(final ItemStack stack, final int renderPass, final EntityPlayer player, final ItemStack usingItem, final int useRemaining) {
        if (usingItem == null) {
            return this.itemIcon;
        }
        final int ticksInUse = stack.getMaxItemUseDuration() - useRemaining;
        if (ticksInUse > 17) {
            return this.iconArray[2];
        }
        if (ticksInUse > 13) {
            return this.iconArray[1];
        }
        if (ticksInUse > 0) {
            return this.iconArray[0];
        }
        return this.itemIcon;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        super.addInformation(p_77624_1_, p_77624_2_, p_77624_3_, p_77624_4_);
        p_77624_3_.addAll(this.information);
    }
    
    public void onUpdate(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (entityIn instanceof EntityPlayer) {
            ((EntityPlayer)entityIn).triggerAchievement(this.achievement);
        }
        super.onUpdate(stack, worldIn, entityIn, itemSlot, isSelected);
    }
    
    public void onPlayerStoppedUsing(final ItemStack p_77615_1_, final World p_77615_2_, final EntityPlayer p_77615_3_, final int p_77615_4_) {
        this.onFire(p_77615_1_, p_77615_2_, p_77615_3_, p_77615_4_);
    }
    
    public void onFire(final ItemStack stack, final World worldIn, final EntityPlayer playerIn, final int useTime) {
        int j = stack.getMaxItemUseDuration() - useTime;
        final ArrowLooseEvent event = new ArrowLooseEvent(playerIn, stack, j);
        if (MinecraftForge.EVENT_BUS.post(event)) {
            return;
        }
        j = event.charge;
        final boolean flag = playerIn.capabilities.isCreativeMode || EnchantmentHelper.getEnchantmentLevel(Enchantment.infinity.effectId, stack) > 0;
        if (flag || (this.getArrowItem() != null && playerIn.inventory.hasItem(this.getArrowItem()))) {
            float f = j / 20.0f;
            f = (f * f + f * 2.0f) / 3.0f;
            if (f < 0.1) {
                return;
            }
            if (f > 1.0f || this instanceof ItemSacredBow) {
                f = 1.0f;
            }
            final EntityArrow entityarrow = this.getArrow(worldIn, playerIn, f * 2.0f);
            if (entityarrow == null) {
                return;
            }
            if (f == 1.0f) {
                entityarrow.setIsCritical(true);
            }
            final int k = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, stack);
            if (k > 0) {
                entityarrow.setDamage(entityarrow.getDamage() + k + this.getDamage());
            }
            int l = EnchantmentHelper.getEnchantmentLevel(Enchantment.punch.effectId, stack);
            if (entityarrow instanceof EntityHarcadiumArrow) {
                entityarrow.setDamage(entityarrow.getDamage() + k + this.getDamage());
                ++l;
                if (((EntityHarcadiumArrow)entityarrow).getArrowType() == 1) {
                    l += 2;
                }
            }
            if (l > 0) {
                entityarrow.setKnockbackStrength(l * 3);
            }
            if (EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, stack) > 0) {
                entityarrow.setFire(500);
            }
            stack.damageItem(1, playerIn);
            worldIn.playSoundAtEntity(playerIn, "random.bow", 1.0f, 1.0f / (ItemNormalBow.itemRand.nextFloat() * 0.4f + 1.2f) + f * 0.5f);
            if (flag) {
                entityarrow.canBePickedUp = 2;
            }
            else {
                playerIn.inventory.consumeInventoryItem(this.getArrowItem());
            }
            playerIn.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            if (!worldIn.isRemote) {
                worldIn.spawnEntityInWorld(entityarrow);
                final Vec3 vec3 = playerIn.getLook(1.0f);
                entityarrow.posX = playerIn.posX + vec3.xCoord;
                entityarrow.posY = playerIn.posY + vec3.yCoord + 1.5;
                entityarrow.posZ = playerIn.posZ + vec3.zCoord;
            }
        }
    }
    
    public ItemNormalBow setAchievement(final StatBase achievement) {
        this.achievement = achievement;
        return this;
    }
    
    public StatBase getAchievement() {
        return this.achievement;
    }
    
    public ItemStack onItemRightClick(final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn) {
        final ArrowNockEvent event = new ArrowNockEvent(playerIn, itemStackIn);
        if (MinecraftForge.EVENT_BUS.post(event)) {
            return event.result;
        }
        if (playerIn.capabilities.isCreativeMode || playerIn.inventory.hasItem(this.getArrowItem())) {
            playerIn.setItemInUse(itemStackIn, itemStackIn.getMaxItemUseDuration());
        }
        return itemStackIn;
    }
    
    public ItemNormalBow addInfo(final String... information) {
        if (information.length > 0) {
            for (String s : information) {
                if (s != null) {
                    this.information.add(s);
                }
            }
        }
        return this;
    }
    
    protected Item getArrowItem() {
        return (this.arrowItem == null) ? Items.arrow : this.arrowItem;
    }
    
    protected float getDamage() {
        return 1.0f;
    }
    
    protected EntityArrow getArrow(final World world, final EntityPlayer player, final float speedMultiplier) {
        if (this.arrow == null) {
            return new EntityArrow(world, player, this.arrowSpeed * speedMultiplier);
        }
        EntityArrow newArrow;
        try {
            newArrow = this.arrow.getConstructor(World.class, EntityLivingBase.class, Float.TYPE).newInstance(world, player, 1.0f);
        }
        catch (final Exception e) {
            newArrow = new EntityArrow(world, player, this.arrowSpeed * speedMultiplier);
            TheTitans.error("Attempted to use an entity that does not extend EntityArrow(World, EntityLivingBase, float)", e);
        }
        if (newArrow instanceof EntityHarcadiumArrow) {
            newArrow.setDamage(200000.0);
            if (this.getArrowItem() instanceof ItemVoidArrow) {
                newArrow.setDamage(2.0E8);
                ((EntityHarcadiumArrow)newArrow).setArrowType(2);
            }
            if (this.getArrowItem() instanceof ItemWithreniumArrow) {
                newArrow.setDamage(1.5E7);
                ((EntityHarcadiumArrow)newArrow).setArrowType(1);
            }
        }
        newArrow.setThrowableHeading(newArrow.motionX, newArrow.motionY, newArrow.motionZ, this.arrowSpeed * speedMultiplier * 1.5f, 1.0f);
        return newArrow;
    }
}
