// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class ItemSacredBow extends ItemNormalBow
{
    public static final String[] bowPullIconNameArray = new String[] {"pulling_0"};

    public ItemSacredBow(final String materialName, final ToolMaterial material) {
        super(materialName, material, Items.arrow, EntityArrow.class, 1.0f, new String[0]);
    }

    @SideOnly(Side.CLIENT)
    public void registerIcons(final IIconRegister p_94581_1_) {
        this.itemIcon = p_94581_1_.registerIcon(TheTitans.getTextures(this.getUnlocalizedName().substring(5) + "_standby"));
        this.iconArray = new IIcon[ItemSacredBow.bowPullIconNameArray.length];
        for (int i = 0; i < ItemSacredBow.bowPullIconNameArray.length; ++i) {
            this.iconArray[i] = p_94581_1_.registerIcon(TheTitans.getTextures(this.getUnlocalizedName().substring(5) + "_" + ItemSacredBow.bowPullIconNameArray[i]));
        }
    }

    @SideOnly(Side.CLIENT)
    public IIcon getIcon(final ItemStack stack, final int renderPass, final EntityPlayer player, final ItemStack usingItem, final int useRemaining) {
        if (usingItem == null) {
            return this.itemIcon;
        }
        final int ticksInUse = stack.getMaxItemUseDuration() - useRemaining;
        if (ticksInUse > 0) {
            return this.iconArray[0];
        }
        return this.itemIcon;
    }

    @Override
    protected float getDamage() {
        return 10f;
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
        newArrow.setDamage(10.0);
        newArrow.setThrowableHeading(newArrow.motionX, newArrow.motionY, newArrow.motionZ, this.arrowSpeed * speedMultiplier * 1.5f, 1.0f);
        return newArrow;
    }
}
