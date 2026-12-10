// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.misc.EntityImmortalItem;
import net.minecraft.util.Vec3;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.BlockOre;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.IGrowable;
import net.minecraft.util.MathHelper;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.entity.Entity;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.Item;

public class ItemAdminiumHoe extends ItemNormalHoe
{
    private final float field_150934_a;
    private final ToolMaterial field_150933_b;
    
    public ItemAdminiumHoe(final String unlocalizedName, final ToolMaterial material) {
        super(unlocalizedName, material, -1, -1);
        this.field_150934_a = material.getDamageVsEntity();
        this.field_150933_b = material;
    }
    
    public float func_150931_i() {
        return this.field_150933_b.getDamageVsEntity() - 4.0f;
    }
    
    @Override
    public Multimap<String, AttributeModifier> getItemAttributeModifiers() {
        final Multimap<String, AttributeModifier> multimap = super.getItemAttributeModifiers();
        multimap.put(SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName(), new AttributeModifier(ItemAdminiumHoe.field_111210_e, "Weapon modifier", this.field_150934_a - 4.0, 0));
        return multimap;
    }
    
    public boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        stack.damageItem(1, attacker);
        if (target != null && (target.height >= 6.0f || target instanceof EntityTitan || !target.onGround)) {
            target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker), 1.0E9f);
            target.playSound("thetitans:titanpunch", 10.0f, 1.0f);
        }
        return true;
    }
    
    public EnumAction getItemUseAction(final ItemStack p_77661_1_) {
        return EnumAction.none;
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
        return true;
    }
    
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        if (entityLiving instanceof EntityPlayer) {
            for (int i1 = 0; i1 < 4; ++i1) {
                final Vec3 vec3 = entityLiving.getLook(1.0f);
                final double dx = (i1 == 0) ? vec3.xCoord : (vec3.xCoord * i1);
                final double dy = (i1 == 0) ? (entityLiving.getEyeHeight() + vec3.yCoord) : (entityLiving.getEyeHeight() + vec3.yCoord * i1);
                final double dz = (i1 == 0) ? vec3.zCoord : (vec3.zCoord * i1);
                final int y = MathHelper.floor_double(entityLiving.posY + dy);
                final int x = MathHelper.floor_double(entityLiving.posX + dx);
                final int z = MathHelper.floor_double(entityLiving.posZ + dz);
                if (!entityLiving.worldObj.isAirBlock(x, y, z)) {
                    entityLiving.worldObj.playAuxSFXAtEntity(null, 1012, x, y, z, 0);
                }
                if (!entityLiving.worldObj.isRemote && !entityLiving.worldObj.isAirBlock(x, y, z)) {
                    stack.damageItem(2, entityLiving);
                    final Block block = entityLiving.worldObj.getBlock(x, y, z);
                    if ((block instanceof IGrowable && !(block instanceof BlockGrass)) || block.getMaterial() == Material.circuits || block instanceof BlockOre) {
                        entityLiving.worldObj.func_147480_a(x, y, z, true);
                    }
                    else {
                        final int l = entityLiving.worldObj.getBlockMetadata(x, y, z);
                        entityLiving.worldObj.playAuxSFX(2001, x, y, z, Block.getIdFromBlock(block) + (l << 12));
                        final EntityItem entityitem = new EntityItem(entityLiving.worldObj, x, y, z, new ItemStack(Item.getItemFromBlock(block), 1, l));
                        entityLiving.worldObj.spawnEntityInWorld(entityitem);
                        entityLiving.worldObj.setBlockToAir(x, y, z);
                    }
                }
            }
        }
        return false;
    }
    
    public boolean func_150897_b(final Block p_150897_1_) {
        return p_150897_1_ == Blocks.farmland;
    }
    
    public boolean isDamageable() {
        return false;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return new EntityImmortalItem(world, location, itemstack);
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        super.setDamage(stack, 0);
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return TheTitans.godly;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return true;
    }
}
