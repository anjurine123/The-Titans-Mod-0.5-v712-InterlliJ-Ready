// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.EntityLivingBase;
import net.mrbt0907.utils.Maths;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.EnumAction;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.util.EnumChatFormatting;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class ItemTitanSword extends ItemNormalSword
{
    protected int useTicks;
    protected int serverTicks;
    @SideOnly(Side.CLIENT)
    protected int clientTicks;
    private int uses;
    protected final ToolMaterial material;
    
    public ItemTitanSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
        this.material = material;
        this.uses = 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        super.addInformation(p_77624_1_, p_77624_2_, p_77624_3_, p_77624_4_);
        if (p_77624_1_.getItem() instanceof ItemTitanSword) {
            p_77624_3_.add(EnumChatFormatting.BLUE + "+" + String.format("%.0f Titan Damage (vs non Titans)", this.getDamage() * TheTitans.getBonusDamageVSGiantMobs(false)));
            p_77624_3_.add(EnumChatFormatting.BLUE + "+" + String.format("%.0f Titan Damage (vs Titans)", this.getDamage() * TheTitans.getBonusDamageVSGiantMobs(true)));
        }
    }
    
    public EnumAction getItemUseAction(final ItemStack p_77661_1_) {
        return EnumAction.bow;
    }
    
    public void onUpdate(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (worldIn.isRemote) {
            ++this.clientTicks;
        }
        else {
            ++this.serverTicks;
        }
        if (entityIn != null && this.uses > 0) {
            final Maths.Vec3 vector = new Maths.Vec3(entityIn.motionX, entityIn.motionY, entityIn.motionZ);
            if (worldIn.isRemote && this.clientTicks % 2 == 0) {
                for (int i = 0; i < 3; ++i) {
                    worldIn.spawnParticle("largesmoke", entityIn.posX + Maths.random(-0.05, 0.05), entityIn.posY + Maths.random(-0.05, 0.05), entityIn.posZ + Maths.random(-0.05, 0.05), -(vector.vecX * 0.25), -(vector.vecY * 0.25), -(vector.vecZ * 0.25));
                }
            }
            if (entityIn.isInWater() || entityIn.onGround) {
                this.uses = 0;
            }
            if (entityIn instanceof EntityLivingBase && (this.serverTicks % 3 == 0 || this.uses == 0)) {
                this.killRight((EntityLivingBase)entityIn, stack);
            }
        }
        super.onUpdate(stack, worldIn, entityIn, itemSlot, isSelected);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityPlayer player, final int count) {
        if (player == null || player.isDead) {
            return;
        }
        ++this.useTicks;
    }
    
    private void kill(final EntityLivingBase entityLiving, final ItemStack stack, final double multiplier) {
        if (!entityLiving.worldObj.isRemote) {
            final Vec3 vec3 = entityLiving.getLook(1.0f);
            final double dx = vec3.xCoord * this.getRange() * 0.95;
            final double dy = entityLiving.getEyeHeight() + vec3.yCoord * this.getRange() * 0.95;
            final double dz = vec3.zCoord * this.getRange() * 0.95;
            final List<?> list1 = entityLiving.worldObj.getEntitiesWithinAABBExcludingEntity(entityLiving, entityLiving.boundingBox.expand(this.getRange() * multiplier, this.getRange() * 0.5 * multiplier, this.getRange() * multiplier).offset(dx, dy, dz));
            if (list1 != null && !list1.isEmpty()) {
                stack.damageItem(1, entityLiving);
                for (Object o : list1) {
                    final Entity entity1 = (Entity) o;
                    if (entity1 instanceof EntityTNTPrimed && !entity1.isEntityInvulnerable()) {
                        entity1.worldObj.newExplosion(entityLiving, entity1.posX, entity1.posY, entity1.posZ, 4.0f, false, false);
                        entity1.setDead();
                    } else if (entity1 instanceof EntityFireball && !entity1.isEntityInvulnerable()) {
                        entity1.worldObj.newExplosion(entityLiving, entity1.posX, entity1.posY, entity1.posZ, 0.0f, false, false);
                        entity1.setDead();
                    } else if (entity1 instanceof EntityLivingBase && entity1.isEntityAlive() && entity1 != entityLiving && entityLiving instanceof EntityPlayer && !TheTitans.checkFriendlyFire((EntityPlayer) entityLiving, entity1, true)) {
                        this.hitEntity(stack, (EntityLivingBase) entity1, entityLiving);
                    }
                }
            }
        }
    }
    
    private void killRight(final EntityLivingBase entityLiving, final ItemStack stack) {
        if (!entityLiving.worldObj.isRemote) {
            final Maths.Vec3 vector = new Maths.Vec3(entityLiving.motionX, entityLiving.motionY, entityLiving.motionZ);
            if (vector.speed() / this.getDashSpeed() > 0.25) {
                this.kill(entityLiving, stack, 0.35);
            }
            this.serverTicks = 0;
        }
        else {
            this.clientTicks = 0;
        }
    }
    
    private void killLeft(final EntityLivingBase entityLiving, final ItemStack stack) {
        if (!entityLiving.worldObj.isRemote) {
            this.kill(entityLiving, stack, 1.0);
            this.serverTicks = 0;
        }
        else {
            this.clientTicks = 0;
        }
        this.useTicks = 0;
    }
    
    public void onPlayerStoppedUsing(final ItemStack p_77615_1_, final World p_77615_2_, final EntityPlayer p_77615_3_, final int p_77615_4_) {
        if (this.uses < this.getMaxUses()) {
            final Vec3 vector = p_77615_3_.getLook(1.0f);
            final float usePerc = 1.0f - 0.75f * MathHelper.clamp_float((float)(p_77615_4_ - (this.getMaxItemUseDuration(p_77615_1_) - this.getUseTime())), 0.0f, 1.0f);
            ++this.uses;
            if (p_77615_3_.isSneaking()) {
                p_77615_3_.motionX = -this.getDashSpeed() * vector.xCoord * usePerc * 0.75;
                p_77615_3_.motionY = -this.getDashSpeed() * vector.yCoord * usePerc * 0.75;
                p_77615_3_.motionZ = -this.getDashSpeed() * vector.zCoord * usePerc * 0.75;
            }
            else {
                p_77615_3_.motionX = this.getDashSpeed() * vector.xCoord * usePerc;
                p_77615_3_.motionY = this.getDashSpeed() * vector.yCoord * usePerc;
                p_77615_3_.motionZ = this.getDashSpeed() * vector.zCoord * usePerc;
            }
            if (p_77615_2_.isRemote) {
                p_77615_3_.playSound("thetitans:titanSwing", 10.0f, 0.75f + 0.25f * Math.min(usePerc, 1.0f));
            }
        }
    }
    
    @Override
    public boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (target != null && !TheTitans.isQuackos(target)) {
            final Maths.Vec3 vector = new Maths.Vec3(attacker.motionX, attacker.motionY, attacker.motionZ);
            float perc = MathHelper.clamp_float((float)vector.speed() / (float)this.getDashSpeed(), 1.0f, 2.0f);
            if (target.hurtResistantTime > this.getHurtTime() * 2) {
                target.hurtResistantTime = this.getHurtTime() * 2;
            }
            if (attacker.motionY < -0.25) {
                perc += 1.5f;
            }
            float percentage = 1.0f;
            if (target instanceof EntityTitan || target.getEyeHeight() >= 6.0f) {
                float damageAmount = this.getDamage() * (TheTitans.getBonusDamageVSGiantMobs(target instanceof EntityTitan) * perc);
                damageAmount *= TheTitans.getBonusDamageVSGiantMobs(false);
                target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), damageAmount);
                target.playSound("thetitans:titanpunch", 10.0f, 1.0f);
                target.motionY += 0.5;
            }
            else if (target instanceof IMinion && TheTitans.isHeraldLevel(((IMinion)target).getMinionType())) {
                switch (((IMinion)target).getMinionType()) {
                    case LORD: {
                        percentage = TheTitans.getBonusDamageVSGiantMobs(true) * 0.1f;
                        break;
                    }
                    case GRANDMASTER: {
                        percentage = TheTitans.getBonusDamageVSGiantMobs(true) * 0.01f;
                        break;
                    }
                    case ARBITRATOR: {
                        percentage = TheTitans.getBonusDamageVSGiantMobs(true) * 0.001f;
                        break;
                    }
                    default: {
                        percentage = TheTitans.getBonusDamageVSGiantMobs(true) * 1.0E-4f;
                        break;
                    }
                }
                target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), this.getDamage() * percentage * perc);
                target.playSound("thetitans:titanpunch", 10.0f, 1.1f);
                target.hurtResistantTime = 0;
            }
            else {
                target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), this.getDamage() * perc);
            }
        }
        return true;
    }
    
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        if (entityLiving.worldObj.isRemote) {
            entityLiving.playSound("thetitans:titanSwing", 10.0f, 0.75f + 0.25f * Math.min(this.clientTicks / (float)this.getUseTime(), 1.0f));
        }
        this.killLeft(entityLiving, stack);
        return false;
    }
    
    protected double getRange() {
        return 7.0;
    }
    
    protected double getDashSpeed() {
        return 4.0;
    }
    
    protected int getUseTime() {
        return 20;
    }
    
    protected int getHurtTime() {
        return 20;
    }
    
    public float getDamage() {
        return this.material.getDamageVsEntity() + 4.0f;
    }
    
    protected int getMaxUses() {
        return 4;
    }
}
