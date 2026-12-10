// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.orespawnaddon;

import danger.orespawn.AttackSquid;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.block.Block;
import java.lang.reflect.Field;
import net.minecraft.util.MathHelper;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.effect.EntityLightningBolt;
import cpw.mods.fml.relauncher.ReflectionHelper;
import java.util.Iterator;
import java.util.List;
import danger.orespawn.GhostSkelly;
import danger.orespawn.Ghost;

import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import danger.orespawn.PitchBlack;
import danger.orespawn.GodzillaHead;
import danger.orespawn.Godzilla;
import danger.orespawn.MyUtils;
import java.util.ArrayList;
import net.minecraft.init.Blocks;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Items;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.Lists;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityList;
import net.minecraft.theTitans.common.CommonProxy;
import net.minecraft.potion.Potion;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import danger.orespawn.OreSpawnMain;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ChunkCoordinates;
import danger.orespawn.GenericTargetSorter;
import danger.orespawn.Kraken;

public class EntityMethuselahKraken extends Kraken
{
    private GenericTargetSorter TargetSorter;
    private ChunkCoordinates currentFlightTarget;
    private EntityLivingBase caught;
    private int newtarget;
    private int release;
    private int weather_set;
    private int long_enough;
    private int call_reinforcements;
    private final boolean hit_by_player;
    private int straight_down;
    private int stream_count_l;
    private int stream_count_i;
    
    public EntityMethuselahKraken(final World par1World) {
        super(par1World);
        this.TargetSorter = null;
        this.currentFlightTarget = null;
        this.caught = null;
        this.newtarget = 0;
        this.release = 0;
        this.weather_set = 10;
        this.long_enough = 3600;
        this.call_reinforcements = 0;
        this.hit_by_player = false;
        this.straight_down = 1;
        this.stream_count_l = 0;
        this.stream_count_i = 0;
        if (OreSpawnMain.PlayNicely == 0) {
            this.setSize(8.0f, 30.0f);
        }
        else {
            this.setSize(2.6666667f, 10.0f);
        }
        this.getNavigator().setAvoidsWater(false);
        this.experienceValue = 25000;
        this.fireResistance = 120;
        this.isImmuneToFire = true;
        this.TargetSorter = new GenericTargetSorter(this);
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(this.mygetMaxHealth() * 752.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.3700000047683716);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(OreSpawnMain.Kraken_stats.attack * 370.0);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
    }
    
    public int getTotalArmorValue() {
        return 24;
    }
    
    protected boolean isAIEnabled() {
        return true;
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.noClip = true;
        if (OreSpawnMain.PlayNicely == 0) {
            this.setSize(8.0f, 30.0f);
        }
        else {
            this.setSize(2.6666667f, 10.0f);
        }
        this.removePotionEffect(Potion.wither.id);
        this.removePotionEffect(Potion.poison.id);
        this.removePotionEffect(CommonProxy.bleeding.id);
        this.removePotionEffect(CommonProxy.creeperTitanRadiation.id);
        this.removePotionEffect(CommonProxy.advancedWither.id);
        this.removePotionEffect(CommonProxy.death.id);
    }
    
    public static Entity spawnCreature(final World par0World, final String par1, final double par2, final double par4, final double par6) {
        Entity var8 = null;
        var8 = EntityList.createEntityByName(par1, par0World);
        if (var8 != null) {
            var8.setLocationAndAngles(par2, par4, par6, par0World.rand.nextFloat() * 360.0f, 0.0f);
            par0World.spawnEntityInWorld(var8);
            ((EntityLiving)var8).playLivingSound();
        }
        return var8;
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (this.isDead) {
            return;
        }
        if (this.currentFlightTarget == null) {
            this.currentFlightTarget = new ChunkCoordinates((int)this.posX, (int)(this.posY - 10.0), (int)this.posZ);
        }
        else if (this.posY < this.currentFlightTarget.posY) {
            this.motionY *= 0.9;
        }
        else {
            this.motionY *= 0.5;
        }
        if (this.weather_set > 0 && OreSpawnMain.PlayNicely == 0) {
            --this.weather_set;
            if (this.weather_set == 0 && !this.worldObj.isRemote) {
                final WorldInfo worldinfo = this.worldObj.getWorldInfo();
                if (!this.worldObj.isRaining()) {
                    worldinfo.setRainTime(300);
                    worldinfo.setThunderTime(300);
                    worldinfo.setRaining(true);
                    worldinfo.setThundering(true);
                }
                else {
                    worldinfo.setRainTime(300);
                    worldinfo.setThunderTime(300);
                }
                this.weather_set = 100;
            }
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound par1NBTTagCompound) {
        super.writeEntityToNBT(par1NBTTagCompound);
        par1NBTTagCompound.setInteger("LongEnough", this.long_enough);
    }
    
    public void readEntityFromNBT(final NBTTagCompound par1NBTTagCompound) {
        super.readEntityFromNBT(par1NBTTagCompound);
        this.long_enough = par1NBTTagCompound.getInteger("LongEnough");
    }
    
    protected String getLivingSound() {
        return "orespawn:kraken_living";
    }
    
    protected String getHurtSound() {
        return "orespawn:king_hit";
    }
    
    protected String getDeathSound() {
        return "orespawn:trex_death";
    }
    
    protected float getSoundVolume() {
        return 10.0f;
    }
    
    protected float getSoundPitch() {
        return 0.95f;
    }
    
    private ItemStack dropItemRand(final Item index, final int par1) {
        EntityItem var3 = null;
        final ItemStack is = new ItemStack(index, par1, 0);
        var3 = new EntityItem(this.worldObj, this.posX + OreSpawnMain.OreSpawnRand.nextInt(12) - OreSpawnMain.OreSpawnRand.nextInt(12), this.posY + 2.0, this.posZ + OreSpawnMain.OreSpawnRand.nextInt(12) - OreSpawnMain.OreSpawnRand.nextInt(12), is);
        this.worldObj.spawnEntityInWorld((Entity) var3);
        return is;
    }
    
    protected void dropFewItems(final boolean par1, final int par2) {
        final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
        if (!listp.isEmpty()) {
            for (Object o : listp) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityPlayer) {
                    ((EntityPlayer) entity).triggerAchievement(TitansAchievments.oldestOfAll);
                }
            }
        }
        for (int x = 0; x < 6; ++x) {
            final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 2.0, this.posZ);
            entitylargefireball.setPosition(this.posX, this.posY + 2.0, this.posZ);
            ++entitylargefireball.motionY;
            entitylargefireball.setXPCount(18000);
            this.worldObj.spawnEntityInWorld(entitylargefireball);
        }
        ItemStack is = null;
        this.dropItemRand(Item.getItemFromBlock(TitanBlocks.harcadium_block), 48);
        for (int var5 = 120 + this.worldObj.rand.nextInt(120), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Items.dye, 1);
        }
        for (int var5 = 100 + this.worldObj.rand.nextInt(100), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Items.gold_ingot, 1);
        }
        for (int var5 = 100 + this.worldObj.rand.nextInt(100), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Items.golden_carrot, 1);
        }
        for (int var5 = 100 + this.worldObj.rand.nextInt(100), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Items.golden_apple, 1);
        }
        for (int j = 25 + this.worldObj.rand.nextInt(25), var7 = 0; var7 < j; ++var7) {
            final int var8 = this.worldObj.rand.nextInt(53);
            switch (var8) {
                case 0: {
                    is = this.dropItemRand(TitanItems.voidAxe, 1);
                    break;
                }
                case 1: {
                    is = this.dropItemRand(TitanItems.harcadiumNugget, 1);
                    break;
                }
                case 2: {
                    is = this.dropItemRand(Item.getItemFromBlock(TitanBlocks.harcadium_block), 1);
                    break;
                }
                case 3: {
                    is = this.dropItemRand(TitanItems.harcadiumSword, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.baneOfArthropods, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.knockback, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.looting, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireAspect, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 4: {
                    is = this.dropItemRand(TitanItems.harcadiumSpade, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 5: {
                    is = this.dropItemRand(TitanItems.harcadiumPickaxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fortune, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 6: {
                    is = this.dropItemRand(TitanItems.harcadiumAxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 7: {
                    is = this.dropItemRand(TitanItems.harcadiumHoe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 8: {
                    is = this.dropItemRand(TitanItems.harcadiumHelmet, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.respiration, 1 + this.worldObj.rand.nextInt(2));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.aquaAffinity, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 9: {
                    is = this.dropItemRand(TitanItems.harcadiumChestplate, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 10: {
                    is = this.dropItemRand(TitanItems.harcadiumLeggings, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 11: {
                    is = this.dropItemRand(TitanItems.harcadiumBoots, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.featherFalling, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 12: {
                    is = this.dropItemRand(TitanItems.harcadiumBow, 1);
                    break;
                }
                case 13: {
                    is = this.dropItemRand(TitanItems.diamondApple, 1);
                    break;
                }
                case 14: {
                    is = this.dropItemRand(Items.diamond, 1);
                    break;
                }
                case 15: {
                    is = this.dropItemRand(TitanItems.voidPickaxe, 1);
                    break;
                }
                case 16: {
                    is = this.dropItemRand(TitanItems.steelSword, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.baneOfArthropods, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.knockback, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.looting, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireAspect, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 17: {
                    is = this.dropItemRand(TitanItems.steelSpade, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 18: {
                    is = this.dropItemRand(TitanItems.steelPickaxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fortune, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 19: {
                    is = this.dropItemRand(TitanItems.steelAxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 20: {
                    is = this.dropItemRand(TitanItems.steelHoe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 21: {
                    is = this.dropItemRand(TitanItems.steelHelmet, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.respiration, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.aquaAffinity, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 22: {
                    is = this.dropItemRand(TitanItems.steelChestplate, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 23: {
                    is = this.dropItemRand(TitanItems.steelLeggings, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 24: {
                    is = this.dropItemRand(TitanItems.steelBoots, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.featherFalling, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 25: {
                    is = this.dropItemRand(TitanItems.voidSpade, 1);
                    break;
                }
                case 27: {
                    is = this.dropItemRand(TitanItems.pleasantBladeSeed, 1);
                    break;
                }
                case 28: {
                    is = this.dropItemRand(TitanItems.malgrumSeeds, 1);
                    break;
                }
                case 29: {
                    is = this.dropItemRand(TitanItems.diamondCookie, 1);
                    break;
                }
                case 30: {
                    is = this.dropItemRand(TitanItems.bronzeSword, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.baneOfArthropods, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.knockback, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.looting, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireAspect, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 31: {
                    is = this.dropItemRand(TitanItems.bronzeSpade, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 32: {
                    is = this.dropItemRand(TitanItems.bronzePickaxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fortune, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 33: {
                    is = this.dropItemRand(TitanItems.bronzeAxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 34: {
                    is = this.dropItemRand(TitanItems.bronzeHoe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 35: {
                    is = this.dropItemRand(TitanItems.bronzeHelmet, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.respiration, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.aquaAffinity, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 36: {
                    is = this.dropItemRand(TitanItems.bronzeChestplate, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 37: {
                    is = this.dropItemRand(TitanItems.bronzeLeggings, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 38: {
                    is = this.dropItemRand(TitanItems.bronzeBoots, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.featherFalling, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 39: {
                    this.dropItemRand(TitanItems.diamondPumpkinPie, 1);
                    break;
                }
                case 40: {
                    this.dropItemRand(Item.getItemFromBlock(TitanBlocks.harcadium_block), 1);
                    break;
                }
                case 41: {
                    EntityItem var9 = null;
                    is = new ItemStack(TitanItems.diamondApple, 1, 1);
                    var9 = new EntityItem(this.worldObj, this.posX + OreSpawnMain.OreSpawnRand.nextInt(3) - OreSpawnMain.OreSpawnRand.nextInt(3), this.posY + 1.0, this.posZ + OreSpawnMain.OreSpawnRand.nextInt(3) - OreSpawnMain.OreSpawnRand.nextInt(3), is);
                    this.worldObj.spawnEntityInWorld((Entity) var9);
                    break;
                }
                case 42: {
                    is = this.dropItemRand(OreSpawnMain.MyExperienceSword, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.baneOfArthropods, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.knockback, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.looting, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireAspect, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 43: {
                    is = this.dropItemRand(OreSpawnMain.ExperienceHelmet, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.respiration, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.aquaAffinity, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 44: {
                    is = this.dropItemRand(OreSpawnMain.ExperienceBody, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 45: {
                    is = this.dropItemRand(OreSpawnMain.ExperienceLegs, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.protection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.blastProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.projectileProtection, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 46: {
                    is = this.dropItemRand(OreSpawnMain.ExperienceBoots, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.featherFalling, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 47: {
                    is = this.dropItemRand(OreSpawnMain.MyAmethystSword, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.baneOfArthropods, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.knockback, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.looting, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireAspect, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 48: {
                    is = this.dropItemRand(OreSpawnMain.MyAmethystShovel, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 49: {
                    is = this.dropItemRand(OreSpawnMain.MyAmethystPickaxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fortune, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 50: {
                    is = this.dropItemRand(OreSpawnMain.MyAmethystAxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 51: {
                    is = this.dropItemRand(OreSpawnMain.MyAmethystHoe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 52: {
                    is = this.dropItemRand(Item.getItemFromBlock(Blocks.diamond_block), 1);
                    break;
                }
            }
        }
    }
    
    protected boolean canDespawn() {
        return false;
    }
    
    public boolean attackEntityAsMob(final Entity par1Entity) {
        if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            final float s = par1Entity.height * par1Entity.width;
            if (s > 30.0f && !MyUtils.isRoyalty(par1Entity) && !(par1Entity instanceof Godzilla) && !(par1Entity instanceof GodzillaHead) && !(par1Entity instanceof PitchBlack) && !(par1Entity instanceof Kraken)) {
                final EntityLivingBase e = (EntityLivingBase)par1Entity;
                if (e.height == 50.0f && e.width == 15.0f) {
                    e.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue((e.getMaxHealth() <= this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue()) ? 0.0 : (e.getMaxHealth() - this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue()));
                    e.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(this).setDamageBypassesArmor().setDamageIsAbsolute(), 40.0f);
                    e.addPotionEffect(new PotionEffect(ClientProxy.death.id, Integer.MAX_VALUE, 19));
                }
                e.setHealth(e.getHealth() / 2.0f);
                e.attackEntityFrom(DamageSource.causeMobDamage(this), (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue() * 10.0f);
            }
        }
        if (par1Entity != null && par1Entity instanceof EntityDragon) {
            final EntityDragon dr = (EntityDragon)par1Entity;
            DamageSource var21 = null;
            var21 = DamageSource.setExplosionSource(null);
            var21.setExplosion();
            if (this.worldObj.rand.nextInt(6) == 1) {
                dr.attackEntityFromPart(dr.dragonPartHead, var21, (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
            }
            else {
                dr.attackEntityFromPart(dr.dragonPartBody, var21, (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
            }
        }
        assert par1Entity != null;
        final boolean var22 = par1Entity.attackEntityFrom(DamageSource.causeMobDamage(this), (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
        if (var22 && this.caught == null) {
            final double ks = 3.3;
            double inair = 0.25;
            final float f3 = (float)Math.atan2(par1Entity.posZ - this.posZ, par1Entity.posX - this.posX);
            inair += this.worldObj.rand.nextFloat() * 0.25f;
            if (par1Entity.isDead || par1Entity instanceof EntityPlayer) {
                inair *= 1.5;
            }
            par1Entity.addVelocity(Math.cos(f3) * ks, inair, Math.sin(f3) * ks);
        }
        return var22;
    }
    
    private EntityLivingBase doJumpDamage(final double X, final double Y, final double Z, final double dist, final double damage, final int knock) {
        final AxisAlignedBB bb = AxisAlignedBB.getBoundingBox(X - dist, Y - 10.0, Z - dist, X + dist, Y + 10.0, Z + dist);
        final List<?> var5 = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, bb);
        var5.sort(this.TargetSorter);
        final Iterator<?> var6 = var5.iterator();
        Entity var7 = null;
        EntityLivingBase var8 = null;
        while (var6.hasNext()) {
            var7 = (Entity)var6.next();
            var8 = (EntityLivingBase)var7;
            if (var8 != null && var8 != this && var8.isEntityAlive() && !MyUtils.isRoyalty(var8) && !(var8 instanceof Ghost) && !(var8 instanceof GhostSkelly)) {
                DamageSource var9 = null;
                var9 = DamageSource.setExplosionSource(null);
                var9.setExplosion();
                var8.attackEntityFrom(var9, (float)damage / 2.0f);
                var8.attackEntityFrom(DamageSource.fall, (float)damage / 2.0f);
                this.worldObj.playSoundAtEntity(var8, "random.explode", 1.0f, 0.5f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.25f);
                if (knock == 0) {
                    continue;
                }
                final double ks = 2.75;
                final double inair = 0.65;
                final float f3 = (float)Math.atan2(var8.posZ - this.posZ, var8.posX - this.posX);
                var8.addVelocity(Math.cos(f3) * ks, inair, Math.sin(f3) * ks);
            }
        }
        return null;
    }
    
    protected void updateAITasks() {
        this.worldObj.theProfiler.startSection("sensing");
        this.getEntitySenses().clearSensingCache();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("targetSelector");
        this.targetTasks.onUpdateTasks();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("goalSelector");
        this.tasks.onUpdateTasks();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("navigation");
        this.getNavigator().onUpdateNavigation();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("mob tick");
        this.updateAITick();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("controls");
        this.worldObj.theProfiler.startSection("move");
        this.getMoveHelper().onUpdateMoveHelper();
        this.worldObj.theProfiler.endStartSection("look");
        this.getLookHelper().onUpdateLook();
        this.worldObj.theProfiler.endStartSection("jump");
        this.getJumpHelper().doJump();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.endSection();
        final Field hurt_timer = ReflectionHelper.findField(Kraken.class, new String[] { "hurt_timer" });
        try {
            hurt_timer.setInt(this, hurt_timer.getInt(this) - 1);
        }
        catch (final Exception e) {
            this.setDead();
        }
        int xdir = 1;
        int zdir = 1;
        int keep_trying = 50;
        if (this.isDead) {
            return;
        }
        if (this.ticksExisted % 50 == 0) {
            this.stream_count_l = 64;
        }
        if (this.ticksExisted % 80 == 0) {
            this.stream_count_i = 8;
        }
        if (this.long_enough > 0) {
            --this.long_enough;
        }
        EntityLivingBase e2 = null;
        this.entityToAttack = null;
        if (this.worldObj.rand.nextInt(2) == 0) {
            e2 = this.getAttackTarget();
            if (e2 != null && !e2.isEntityAlive()) {
                this.setAttackTarget(null);
                e2 = null;
            }
            if (this.worldObj.rand.nextInt(100) == 0) {
                this.setAttackTarget(null);
            }
            if (e2 == null) {
                e2 = this.findSomethingToAttack();
            }
            if (e2 != null && !this.worldObj.isRemote) {
                this.faceEntity(e2, 10.0f, 10.0f);
                if (this.getDistanceSqToEntity(e2) < 600.0f + e2.width / 2.0f * (e2.width / 2.0f)) {
                    this.setAttacking(1);
                    if (this.worldObj.rand.nextInt(2) == 0) {
                        this.attackEntityAsMob(e2);
                        if (this.worldObj.rand.nextInt(2) == 1) {
                            this.doJumpDamage(this.posX, this.posY, this.posZ, 15.0, OreSpawnMain.Kraken_stats.attack, 0);
                        }
                    }
                }
                else {
                    if (this.worldObj.rand.nextInt(65) == 1) {
                        final float var2 = 100.0f;
                        e2.attackEntityFrom(DamageSource.causeMobDamage(this), var2);
                        e2.setFire(5);
                        this.worldObj.playSoundAtEntity(e2, "random.explode", 0.5f, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.5f);
                        if (!this.worldObj.isRemote) {
                            this.worldObj.createExplosion(this, e2.posX, e2.posY, e2.posZ, 3.0f, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                        }
                        this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, e2.posX, e2.posY + 1.0, e2.posZ));
                        this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, this.posX, this.posY - 30.0, this.posZ));
                    }
                    if (this.stream_count_i > 0 && this.caught == null) {
                        final double rr = Math.atan2(e2.posZ - this.posZ, e2.posX - this.posX);
                        final double rhdir = Math.toRadians((this.rotationYawHead + 90.0f) % 360.0f);
                        final double pi = 3.1415926545;
                        double rdd = Math.abs(rr - rhdir) % (pi * 2.0);
                        if (rdd > pi) {
                            rdd -= pi * 2.0;
                        }
                        rdd = Math.abs(rdd);
                        if (rdd < 0.5) {
                            this.firecanoni(e2);
                        }
                    }
                    if (this.stream_count_l > 0 && this.caught == null) {
                        final double rr = Math.atan2(e2.posZ - this.posZ, e2.posX - this.posX);
                        final double rhdir = Math.toRadians((this.rotationYawHead + 90.0f) % 360.0f);
                        final double pi = 3.1415926545;
                        double rdd = Math.abs(rr - rhdir) % (pi * 2.0);
                        if (rdd > pi) {
                            rdd -= pi * 2.0;
                        }
                        rdd = Math.abs(rdd);
                        if (rdd < 0.5) {
                            this.firecanonl(e2);
                        }
                    }
                }
                if (this.worldObj.rand.nextInt(120) == 1 || this.worldObj.rand.nextInt(20) == 1) {
                    final EntityCreature newent = (EntityCreature)spawnCreature(this.worldObj, "The Kraken", (this.posX + e2.posX) / 2.0 + this.worldObj.rand.nextInt(5) - this.worldObj.rand.nextInt(5), (this.posY + e2.posY) / 2.0 + 30.01, (this.posZ + e2.posZ) / 2.0 + this.worldObj.rand.nextInt(5) - this.worldObj.rand.nextInt(5));
                    newent.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(2000.0);
                    newent.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(80.0);
                    newent.heal(80000.0f);
                    newent.setAttackTarget(e2);
                }
            }
            else {
                this.setAttacking(0);
            }
        }
        if (this.worldObj.rand.nextInt(35) == 1) {
            this.heal(5.0f);
        }
        this.dataWatcher.updateObject(21, OreSpawnMain.PlayNicely);
        if (this.worldObj.rand.nextInt(100) == 1 && OreSpawnMain.PlayNicely == 0) {
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX, this.posY - 30.0, this.posZ, 0.0f, 0.75f, 1.0f));
        }
        if (this.currentFlightTarget == null) {
            this.currentFlightTarget = new ChunkCoordinates((int)this.posX, (int)this.posY, (int)this.posZ);
        }
        if (this.newtarget != 0 || this.rand.nextInt(250) == 1 || this.currentFlightTarget.getDistanceSquared((int)this.posX, (int)this.posY, (int)this.posZ) < 9.1f) {
            int ground_dist = 0;
            this.newtarget = 0;
            for (ground_dist = 0; ground_dist <= 35; ++ground_dist) {
                final Block bid = this.worldObj.getBlock((int)this.posX, (int)this.posY - ground_dist, (int)this.posZ);
                if (bid != Blocks.air) {
                    this.straight_down = 0;
                    break;
                }
            }
            zdir = this.worldObj.rand.nextInt(6) + 12;
            xdir = this.worldObj.rand.nextInt(6) + 12;
            ground_dist = 35 - ground_dist;
            for (Block bid = Blocks.stone; bid != Blocks.air && keep_trying != 0; --keep_trying) {
                if (this.worldObj.rand.nextInt(2) == 0) {
                    zdir = -zdir;
                }
                if (this.worldObj.rand.nextInt(2) == 0) {
                    xdir = -xdir;
                }
                if (this.straight_down != 0) {
                    xdir = (zdir = 0);
                }
                this.currentFlightTarget.set((int)this.posX + xdir, (int)this.posY + ground_dist + this.rand.nextInt(4) - 3, (int)this.posZ + zdir);
                bid = this.worldObj.getBlock(this.currentFlightTarget.posX, this.currentFlightTarget.posY, this.currentFlightTarget.posZ);
                if (bid == Blocks.air && !this.canSeeTarget(this.currentFlightTarget.posX, this.currentFlightTarget.posY, this.currentFlightTarget.posZ)) {
                    bid = Blocks.stone;
                }
            }
            if (this.long_enough <= 0 || (this.posY < 200.0 && this.getHealth() < (float) this.mygetMaxHealth() / 4)) {
                this.currentFlightTarget.set(this.currentFlightTarget.posX, this.currentFlightTarget.posY + 10, this.currentFlightTarget.posZ);
                if (this.hit_by_player && this.call_reinforcements == 0 && this.getHealth() < (float) this.mygetMaxHealth() / 8 && this.posY > 130.0) {
                    this.call_reinforcements = 1;
                    for (int i = 0; i < 50; ++i) {
                        final EntityCreature newent2 = (EntityCreature)spawnCreature(this.worldObj, "The Kraken", this.posX + this.worldObj.rand.nextInt(100) - this.worldObj.rand.nextInt(100), 170.0, this.posZ + this.worldObj.rand.nextInt(100) - this.worldObj.rand.nextInt(100));
                    }
                }
            }
        }
        else if (this.caught == null && this.worldObj.rand.nextInt(4) == 1 && OreSpawnMain.PlayNicely == 0) {
            EntityPlayer target = null;
            target = (EntityPlayer)this.worldObj.findNearestEntityWithinAABB(EntityPlayer.class, this.boundingBox.expand(80.0, 80.0, 80.0), this);
            if (target != null) {
                if (!target.capabilities.isCreativeMode) {
                    if (this.getEntitySenses().canSee(target)) {
                        this.currentFlightTarget.set((int)target.posX, (int)target.posY + 30, (int)target.posZ);
                        this.attackWithSomething(target);
                    }
                }
                else {
                    target = null;
                }
            }
            if (target == null && this.worldObj.rand.nextInt(2) == 0) {
                e2 = this.getAttackTarget();
                if (e2 != null) {
                    this.currentFlightTarget.set((int)e2.posX, (int)e2.posY + 30, (int)e2.posZ);
                    this.attackWithSomething(e2);
                }
            }
        }
        if (this.caught != null) {
            if (!this.caught.isDead) {
                this.currentFlightTarget.set((int)this.posX + xdir, 250, (int)this.posZ + zdir);
                if (this.posY > 200.0) {
                    this.release = 1;
                }
                if (this.caught instanceof EntityPlayerMP) {
                    final EntityPlayerMP player = (EntityPlayerMP)this.caught;
                    player.mcServer.getConfigurationManager().sendPacketToAllPlayers(new S12PacketEntityVelocity(player));
                }
                this.caught.motionX = 0.0;
                this.caught.motionZ = 0.0;
                this.caught.motionY = 0.0;
                this.caught.setPosition(this.posX, this.posY - 2.0 - this.caught.getEyeHeight(), this.posZ);
                final EntityLivingBase caught = this.caught;
                final EntityLivingBase caught2 = this.caught;
                final float rotationYaw = this.rotationYaw;
                caught2.rotationYaw = rotationYaw;
                caught.renderYawOffset = rotationYaw;
                this.attackEntityAsMob(this.caught);
                this.doJumpDamage(this.posX, this.posY, this.posZ, 40.0, this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue(), 0);
                if (this.release != 0 || this.worldObj.rand.nextInt(250) == 1 || (this.getAttackTarget() != null && this.caught != this.getAttackTarget())) {
                    this.caught = null;
                    this.newtarget = 1;
                    this.release = 0;
                }
            }
            else {
                this.caught = null;
                this.newtarget = 1;
                this.release = 0;
            }
        }
        final double var3 = this.currentFlightTarget.posX - this.posX;
        final double var4 = this.currentFlightTarget.posY - this.posY;
        final double var5 = this.currentFlightTarget.posZ - this.posZ;
        this.motionX += (Math.signum(var3) * 0.5 - this.motionX) * 0.5;
        this.motionY += (Math.signum(var4) * 0.5 - this.motionY) * 0.5;
        this.motionZ += (Math.signum(var5) * 0.5 - this.motionZ) * 0.5;
        final float var6 = (float)(Math.atan2(this.motionZ, this.motionX) * 180.0 / 3.141592653589793) - 90.0f;
        float var7 = MathHelper.wrapAngleTo180_float(var6 - this.rotationYaw);
        this.moveForward = 0.4f;
        if (Math.abs(this.motionX) + Math.abs(this.motionZ) < 0.15) {
            var7 = 0.0f;
        }
        final float n = this.rotationYaw + var7 / 5.0f;
        this.rotationYaw = n;
        this.renderYawOffset = n;
        double obstruction_factor = 0.0;
        double dx = 0.0;
        double dz = 0.0;
        final int dist = 10;
        for (int k = -40; k < 36; k += 2) {
            for (int j = 1; j < dist; j += 2) {
                dx = j * Math.cos(Math.toRadians(this.rotationYaw + 90.0f));
                dz = j * Math.sin(Math.toRadians(this.rotationYaw + 90.0f));
                final Block bid2 = this.worldObj.getBlock((int)(this.posX + dx), (int)this.posY + k, (int)(this.posZ + dz));
                if (bid2 != Blocks.air) {
                    obstruction_factor += 0.1;
                }
            }
        }
        this.motionY += obstruction_factor * 0.08;
        this.posY += obstruction_factor * 0.08;
        if (this.posY > 256.0 && !this.isNoDespawnRequired()) {
            this.setDead();
        }
    }
    
    public boolean isNoDespawnRequired() {
        return true;
    }
    
    private void attackWithSomething(final EntityLivingBase par1) {
        if (this.caught != null) {
            return;
        }
        double dist = (this.posX - par1.posX) * (this.posX - par1.posX);
        dist += (this.posZ - par1.posZ) * (this.posZ - par1.posZ);
        dist += (this.posY - par1.posY - 30.0) * (this.posY - par1.posY - 30.0);
        if (dist < 60.0) {
            this.caught = par1;
            this.release = 0;
            this.setAttacking(1);
        }
    }
    
    private void firecanonl(final EntityLivingBase e) {
        final double yoff = -4.0 - this.rand.nextDouble() * 22.0;
        final double xzoff = 2.0;
        double var3 = 0.0;
        double var4 = 0.0;
        double var5 = 0.0;
        float var6 = 0.0f;
        final double cx = this.posX - xzoff * Math.sin(Math.toRadians(this.rotationYaw));
        final double cz = this.posZ + xzoff * Math.cos(Math.toRadians(this.rotationYaw));
        if (this.stream_count_l > 0) {
            this.worldObj.playSoundAtEntity(this, "random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
            for (int i = 0; i < 10; ++i) {
                final float r = 8.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                final EntityIceBall lb = new EntityIceBall(this.worldObj, cx, this.posY + yoff, cz);
                lb.setLocationAndAngles(cx + r, this.posY + yoff, cz + r, 0.0f, 0.0f);
                var3 = e.posX - lb.posX;
                var4 = e.posY + 0.25 - lb.posY;
                var5 = e.posZ - lb.posZ;
                var6 = MathHelper.sqrt_double(var3 * var3 + var5 * var5) * 0.2f;
                lb.setThrowableHeading(var3, var4 + var6, var5, 1.25f, 9.0f);
                lb.motionX *= 3.0;
                lb.motionY *= 3.0;
                lb.motionZ *= 3.0;
                this.worldObj.spawnEntityInWorld(lb);
            }
            --this.stream_count_l;
        }
    }
    
    private void firecanoni(final EntityLivingBase e) {
        final double yoff = -12.0;
        final double xzoff = 2.0;
        double var3 = 0.0;
        double var4 = 0.0;
        double var5 = 0.0;
        float var6 = 0.0f;
        final double cx = this.posX - xzoff * Math.sin(Math.toRadians(this.rotationYaw));
        final double cz = this.posZ + xzoff * Math.cos(Math.toRadians(this.rotationYaw));
        if (this.stream_count_i > 0) {
            this.worldObj.playSoundAtEntity(this, "random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
            for (int i = 0; i < 3; ++i) {
                final float r = 8.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                final EntityIceBall lb = new EntityIceBall(this.worldObj, cx, this.posY + yoff, cz);
                lb.setLocationAndAngles(cx + r, this.posY + yoff, cz + r, 0.0f, 0.0f);
                var3 = e.posX - lb.posX;
                var4 = e.posY + 0.25 - lb.posY;
                var5 = e.posZ - lb.posZ;
                var6 = MathHelper.sqrt_double(var3 * var3 + var5 * var5) * 0.2f;
                lb.setThrowableHeading(var3, var4 + var6, var5, 1.25f, 9.0f);
                lb.motionX *= 3.0;
                lb.motionY *= 3.0;
                lb.motionZ *= 3.0;
                this.worldObj.spawnEntityInWorld(lb);
            }
            --this.stream_count_i;
        }
    }
    
    private boolean isSuitableTarget(final EntityLivingBase par1EntityLiving, final boolean par2) {
        if (par1EntityLiving == null) {
            return false;
        }
        if (par1EntityLiving == this) {
            return false;
        }
        if (!par1EntityLiving.isEntityAlive()) {
            return false;
        }
        if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
        }
        if (!this.getEntitySenses().canSee(par1EntityLiving)) {
            return false;
        }
        if (par1EntityLiving instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)par1EntityLiving;
            return !p.capabilities.isCreativeMode && !p.capabilities.isFlying;
        }
        return !(par1EntityLiving instanceof EntitySquid) && !(par1EntityLiving instanceof AttackSquid) && !(par1EntityLiving instanceof Kraken);
    }
    
    private EntityLivingBase findSomethingToAttack() {
        if (OreSpawnMain.PlayNicely != 0) {
            return null;
        }
        final List<?> var5 = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, this.boundingBox.expand(80.0, 160.0, 80.0));
        var5.sort(this.TargetSorter);
        final Iterator<?> var6 = var5.iterator();
        Entity var7 = null;
        EntityLivingBase var8 = null;
        while (var6.hasNext()) {
            var7 = (Entity)var6.next();
            var8 = (EntityLivingBase)var7;
            if (this.isSuitableTarget(var8, false)) {
                this.setAttackTarget(var8);
                return var8;
            }
        }
        return null;
    }
    
    public void onStruckByLightning(final EntityLightningBolt par1EntityLightningBolt) {
    }
    
    public boolean attackEntityFrom(final DamageSource par1DamageSource, final float par2) {
        if (!par1DamageSource.getDamageType().equals("cactus") && !par1DamageSource.getDamageType().equals("drown") && super.attackEntityFrom(par1DamageSource, par2)) {
            final Entity e = par1DamageSource.getEntity();
            if (e != null && e instanceof EntityLivingBase) {
                this.setAttackTarget((EntityLivingBase)e);
                this.setTarget(e);
            }
            return true;
        }
        return false;
    }
}
