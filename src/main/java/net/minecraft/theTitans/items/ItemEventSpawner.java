// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.misc.EntityWraith;
import net.minecraft.entity.misc.EntityUndeadOther;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.misc.EntityEvilGolem;
import net.minecraft.theTitans.common.events.EventObject;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Objects;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.util.IIcon;

public class ItemEventSpawner extends ItemBase
{
    private IIcon[] field_150920_d;
    public static final String[] item;
    
    public ItemEventSpawner() {
        super("event");
        this.setHasSubtypes(true);
        this.setMaxDamage(0);
        this.setCreativeTab(TheTitans.titansTab);
    }
    
    @SideOnly(Side.CLIENT)
    public IIcon getIconFromDamage(final int p_77617_1_) {
        final int j = MathHelper.clamp_int(p_77617_1_, 0, 6);
        return this.field_150920_d[j];
    }
    
    @SideOnly(Side.CLIENT)
    public void getSubItems(final Item p_150895_1_, final CreativeTabs p_150895_2_, final List p_150895_3_) {
        for (int i = 0; i < 7; ++i) {
            p_150895_3_.add(new ItemStack(p_150895_1_, 1, i));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack p_77636_1_) {
        return true;
    }
    
    public String getUnlocalizedName(final ItemStack p_77667_1_) {
        final int i = MathHelper.clamp_int(p_77667_1_.getItemDamage(), 0, 6);
        return super.getUnlocalizedName() + "." + ItemEventSpawner.item[i];
    }
    
    @SideOnly(Side.CLIENT)
    public void registerIcons(final IIconRegister p_94581_1_) {
        this.field_150920_d = new IIcon[ItemEventSpawner.item.length];
        for (int i = 0; i < ItemEventSpawner.item.length; ++i) {
            this.field_150920_d[i] = p_94581_1_.registerIcon(this.getIconString() + "_" + ItemEventSpawner.item[i]);
        }
    }
    
    public ItemStack onItemRightClick(final ItemStack p_77659_1_, final World p_77659_2_, final EntityPlayer p_77659_3_) {
        p_77659_3_.setItemInUse(p_77659_1_, this.getMaxItemUseDuration(p_77659_1_));
        Objects.requireNonNull(EventObject.create(p_77659_3_, p_77659_3_.worldObj, "zombie_hoard", 5.0, 256.0)).addMiniBosses(EntityEvilGolem.class).addCommon(EntityZombie.class, EntitySkeleton.class, EntityUndeadOther.class).addRare(EntityWraith.class).setTimeRange(false, false, true, true).start(0, 0, 50, new int[0]);
        return p_77659_1_;
    }
    
    public void onPlayerStoppedUsing(final ItemStack stack, final World worldIn, final EntityPlayer playerIn, final int p_77615_4_) {
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return EnumRarity.epic;
    }
    
    public EnumAction getItemUseAction(final ItemStack p_77661_1_) {
        return EnumAction.block;
    }
    
    public int getMaxItemUseDuration(final ItemStack p_77626_1_) {
        return 72000;
    }
    
    static {
        item = new String[] { "bone_with_flesh", "goltinum", "burning_sigal", "strange_egg", "dark_eye", "forbidden_crystal", "aetherial_beacon" };
    }
}
