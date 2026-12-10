// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.potion.PotionEffect;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.EntityLivingBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

public class ItemObsidianSword extends ItemNormalSword
{
    public ItemObsidianSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
    }
    
    @Override
    public boolean isSpecialty(final Entity entity) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        p_77624_3_.add("Causes hit enemies to start bleeding due to it's sharpness.");
        p_77624_3_.add("Repeated attacks cause increased effects.");
        p_77624_3_.add("Golems, Blazes and Skeletons are immune.");
    }
    
    @Override
    public boolean hitEntity(final ItemStack item, final EntityLivingBase victim, final EntityLivingBase attacker) {
        if (!(victim instanceof EntityGolem) && !(victim instanceof EntityBlaze) && !(victim instanceof EntitySkeleton) && !victim.isEntityUndead()) {
            if (victim.isPotionActive(ClientProxy.bleeding)) {
                victim.addPotionEffect(new PotionEffect(ClientProxy.bleeding.id, victim.getActivePotionEffect(ClientProxy.bleeding).getDuration() + 200));
            }
            else {
                victim.addPotionEffect(new PotionEffect(ClientProxy.bleeding.id, 200));
            }
        }
        return super.hitEntity(item, victim, attacker);
    }
}
