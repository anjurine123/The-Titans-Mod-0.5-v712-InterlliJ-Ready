// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.util.IIcon;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.Item;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class ItemTitanBow extends ItemNormalBow
{
    protected int useTicks;
    protected int serverTicks;
    @SideOnly(Side.CLIENT)
    protected int clientTicks;
    
    public ItemTitanBow(final String materialName, final ToolMaterial material, final Item arrowItem, final Class<? extends EntityArrow> arrow, final float arrowSpeed, final String... information) {
        super(materialName, material, arrowItem, arrow, arrowSpeed, information);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(final ItemStack stack, final int renderPass, final EntityPlayer player, final ItemStack usingItem, final int useRemaining) {
        if (usingItem == null) {
            return this.itemIcon;
        }
        final int ticksInUse = this.clientTicks;
        final float ticksMult = 3.0f - 2.0f * Math.min(this.useTicks / (float)this.getMaxBowDuration(), 1.0f);
        if (ticksInUse > (int)(this.getMaxItemUseDuration() * 0.75 * ticksMult)) {
            return this.iconArray[2];
        }
        if (ticksInUse > (int)(this.getMaxItemUseDuration() * 0.35 * ticksMult)) {
            return this.iconArray[1];
        }
        if (ticksInUse > 0) {
            return this.iconArray[0];
        }
        return this.itemIcon;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityPlayer player, final int count) {
        if (player == null || player.isDead) {
            return;
        }
        ++this.useTicks;
        if (player.worldObj.isRemote) {
            ++this.clientTicks;
            if (this.clientTicks >= (int)(this.getMaxItemUseDuration() * (3.0f - 2.0f * Math.min((this.getMaxItemUseDuration(stack) - count) / (float)this.getMaxBowDuration(), 1.0f)))) {
                this.clientTicks = 0;
            }
        }
        else {
            ++this.serverTicks;
            if (this.serverTicks >= (int)(this.getMaxItemUseDuration() * (3.0f - 2.0f * Math.min((this.getMaxItemUseDuration(stack) - count) / (float)this.getMaxBowDuration(), 1.0f)))) {
                this.serverTicks = 0;
                this.onFire(stack, player.worldObj, player, 0);
            }
        }
    }
    
    @Override
    public void onPlayerStoppedUsing(final ItemStack p_77615_1_, final World p_77615_2_, final EntityPlayer p_77615_3_, final int p_77615_4_) {
        if (p_77615_2_.isRemote) {
            this.clientTicks = 0;
        }
        else {
            this.serverTicks = 0;
        }
        this.useTicks = 0;
    }
    
    public boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (target != null) {
            if (target.hurtResistantTime > 15) {
                target.hurtResistantTime = 15;
            }
            if (target.height >= 7.0f || target instanceof EntityTitan) {
                target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), this.getDamage());
                target.playSound("thetitans:titanpunch", 10.0f, 1.0f);
            }
            else {
                target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), this.getDamage() / 100.0f);
            }
        }
        return true;
    }
    
    public int getMaxBowDuration() {
        return 100;
    }
    
    public int getMaxItemUseDuration() {
        return 10;
    }
}
