// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import net.minecraft.world.World;
import net.minecraft.item.EnumAction;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;

public class ItemVoidHoe extends ItemNormalHoe
{
    private final float field_150934_a;
    private final ToolMaterial field_150933_b;
    
    public ItemVoidHoe(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
        this.field_150934_a = material.getDamageVsEntity();
        this.field_150933_b = material;
    }
    
    public float func_150931_i() {
        return this.field_150933_b.getDamageVsEntity() - 4.0f;
    }
    
    @Override
    public Multimap<String, AttributeModifier> getItemAttributeModifiers() {
        final Multimap<String, AttributeModifier> multimap = super.getItemAttributeModifiers();
        multimap.put(SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName(), new AttributeModifier(ItemVoidHoe.field_111210_e, "Weapon modifier", this.field_150934_a - 4.0, 0));
        return multimap;
    }
    
    public boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        stack.damageItem(1, attacker);
        if (target != null) {
            if (target instanceof EntityLiving && target.worldObj.isRemote) {
                ((EntityLiving)target).spawnExplosionParticle();
            }
            if (target instanceof EntityTitan) {
                target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), 5000.0f);
                target.playSound("thetitans:titanpunch", 10.0f, 1.0f);
            }
            else if (!(target instanceof EntityPlayer) && !(target instanceof EntityGolem)) {
                attacker.worldObj.removeEntity(target);
                target.playSound("random.fizz", 1.0f, 0.5f);
                attacker.addPotionEffect(new PotionEffect(Potion.field_76443_y.id, 1, 3, false));
                attacker.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(attacker.getMaxHealth() + target.getMaxHealth());
                attacker.heal(target.getMaxHealth());
                if (target instanceof EntityMob && target.getAttributeMap().getAttributeInstance(SharedMonsterAttributes.attackDamage) != null) {
                    attacker.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue((float)attacker.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue() + (float)target.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue());
                }
            }
        }
        return true;
    }
    
    public EnumAction getItemUseAction(final ItemStack p_77661_1_) {
        return EnumAction.block;
    }
    
    public boolean onItemUse(final ItemStack p_77648_1_, final EntityPlayer p_77648_2_, final World p_77648_3_, final int p_77648_4_, final int p_77648_5_, final int p_77648_6_, final int p_77648_7_, final float p_77648_8_, final float p_77648_9_, final float p_77648_10_) {
        if (!p_77648_2_.canPlayerEdit(p_77648_4_, p_77648_5_, p_77648_6_, p_77648_7_, p_77648_1_)) {
            return false;
        }
        final UseHoeEvent event = new UseHoeEvent(p_77648_2_, p_77648_1_, p_77648_3_, p_77648_4_, p_77648_5_, p_77648_6_);
        if (MinecraftForge.EVENT_BUS.post(event)) {
            return false;
        }
        if (event.getResult() == Event.Result.ALLOW) {
            p_77648_1_.damageItem(1, p_77648_2_);
            return true;
        }
        final Block block = p_77648_3_.getBlock(p_77648_4_, p_77648_5_, p_77648_6_);
        if (p_77648_7_ == 0 || !p_77648_3_.getBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_).isAir(p_77648_3_, p_77648_4_, p_77648_5_ + 1, p_77648_6_) || (block != Blocks.grass && block != Blocks.dirt && block != Blocks.sponge && block != Blocks.mycelium && block != Blocks.gravel)) {
            return false;
        }
        final Block block2 = Blocks.farmland;
        p_77648_3_.playSoundEffect(p_77648_4_ + 0.5f, p_77648_5_ + 0.5f, p_77648_6_ + 0.5f, block2.stepSound.getStepResourcePath(), (block.stepSound.getVolume() + 1.0f) / 2.0f, block.stepSound.getPitch() * 0.8f);
        p_77648_3_.playSoundEffect(p_77648_4_ + 0.5f, p_77648_5_ + 0.5f, p_77648_6_ + 0.5f, block2.stepSound.getStepResourcePath(), (block2.stepSound.getVolume() + 1.0f) / 2.0f, block2.stepSound.getPitch() * 0.8f);
        if (p_77648_3_.isRemote) {
            return true;
        }
        p_77648_3_.setBlock(p_77648_4_, p_77648_5_, p_77648_6_, block2);
        p_77648_1_.damageItem(1, p_77648_2_);
        return true;
    }
    
    public boolean func_150897_b(final Block p_150897_1_) {
        return p_150897_1_ == Blocks.farmland;
    }
}
