// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.orespawnaddon;

import net.minecraft.entity.effect.EntityLightningBolt;
import java.util.Iterator;

import danger.orespawn.Scorpion;
import danger.orespawn.EnderReaper;
import danger.orespawn.EnderKnight;
import net.minecraft.entity.monster.EntityEnderman;
import java.lang.reflect.Field;
import net.minecraft.entity.EntityCreature;
import net.minecraft.potion.Potion;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.EntityLiving;
import net.minecraft.potion.PotionEffect;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import danger.orespawn.Kraken;
import danger.orespawn.PitchBlack;
import danger.orespawn.GodzillaHead;
import danger.orespawn.Godzilla;
import net.minecraft.entity.deity.EntityDeity;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.entity.projectile.EntityTitanFireball;
import java.util.ArrayList;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.Lists;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.List;
import danger.orespawn.QueenHead;
import danger.orespawn.KingHead;
import danger.orespawn.MyUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityList;
import danger.orespawn.PurplePower;
import danger.orespawn.OreSpawnMain;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import danger.orespawn.GenericTargetSorter;
import danger.orespawn.EmperorScorpion;

public class EntityOverlordScorpion extends EmperorScorpion
{
    private GenericTargetSorter TargetSorter;
    private int stream_count;
    private int stream_count_l;
    private int stream_count_i;
    
    public EntityOverlordScorpion(final World par1World) {
        super(par1World);
        this.TargetSorter = null;
        this.stream_count = 0;
        this.stream_count_l = 0;
        this.stream_count_i = 0;
        this.setSize(7.0f, 3.0f);
        this.getNavigator().setAvoidsWater(true);
        this.fireResistance = 100;
        this.isImmuneToFire = true;
        this.TargetSorter = new GenericTargetSorter(this);
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(48.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(this.mygetMaxHealth() * 684.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.375);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(OreSpawnMain.EmperorScorpion_stats.attack * 235);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
    }
    
    protected boolean canDespawn() {
        return false;
    }
    
    public int getTotalArmorValue() {
        return 24;
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.setSize(7.0f, 3.0f);
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(20.0, 20.0, 20.0));
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null && entity.isEntityAlive() && (entity instanceof PurplePower || entity.getClass() == EntityList.stringToClassMapping.get("MyDarkness"))) {
                    final double mx = this.posX - entity.posX;
                    final double my = this.posY + 15.0 - entity.posY;
                    final double mz = this.posZ - entity.posZ;
                    final float f2 = MathHelper.sqrt_double(mx * mx + my * my + mz * mz);
                    entity.motionX += mx / f2;
                    entity.motionY += my / f2;
                    entity.motionZ += mz / f2;
                    entity.attackEntityFrom(DamageSource.generic, 10.0f);
                    entity.hurtResistantTime = 0;
                    this.setHealth(this.getHealth() + 10.0f);
                    entity.playSound("orespawn:trex_death", 0.25f, 1.5f);
                    if (this.getDistanceSqToEntity(entity) <= 100.0) {
                        entity.setDead();
                        this.setHealth(this.getHealth() + ((EntityLivingBase) entity).getHealth());
                    }
                }
            }
        }
        final List<?> list2 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(20.0, 20.0, 20.0));
        if (list2 != null && !list2.isEmpty()) {
            for (Object o : list2) {
                final Entity entity2 = (Entity) o;
                if (entity2 != null && entity2.isEntityAlive() && MyUtils.isRoyalty(entity2) && !(entity2 instanceof PurplePower) && !(entity2 instanceof KingHead) && !(entity2 instanceof QueenHead)) {
                    final double mx2 = this.posX - entity2.posX;
                    final double my2 = this.posY + 5.0 - (entity2.posY + entity2.getEyeHeight());
                    final double mz2 = this.posZ - entity2.posZ;
                    final short short1 = (short) this.getDistanceToEntity(entity2);
                    for (int f3 = 0; f3 < short1; ++f3) {
                        final double d9 = f3 / (short1 - 1.0);
                        final double d10 = this.posX + mx2 * -d9;
                        final double d11 = this.posY + my2 * -d9;
                        final double d12 = this.posZ + mz2 * -d9;
                        this.worldObj.spawnParticle("fireworksSpark", d10, d11, d12, entity2.motionX, entity2.motionY, entity2.motionZ);
                    }
                }
            }
        }
    }
    
    protected String getHurtSound() {
        return "orespawn:king_hit";
    }
    
    protected String getDeathSound() {
        return "orespawn:trex_death";
    }
    
    protected float getSoundVolume() {
        return 5.0f;
    }
    
    protected float getSoundPitch() {
        return 0.999f;
    }
    
    protected Item getDropItem() {
        return Items.beef;
    }
    
    private ItemStack dropItemRand(final Item index, final int par1) {
        EntityItem var3 = null;
        final ItemStack is = new ItemStack(index, par1, 0);
        var3 = new EntityItem(this.worldObj, this.posX + this.rand.nextInt(5) - this.rand.nextInt(5), this.posY + 1.0, this.posZ + this.rand.nextInt(5) - this.rand.nextInt(5), is);
        this.worldObj.spawnEntityInWorld((Entity) var3);
        return is;
    }
    
    protected void dropFewItems(final boolean par1, final int par2) {
        final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
        if (!listp.isEmpty()) {
            for (Object o : listp) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityPlayer) {
                    ((EntityPlayer) entity).triggerAchievement(TitansAchievments.operationOverlord);
                }
            }
        }
        for (int x = 0; x < 4; ++x) {
            final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 2.0, this.posZ);
            entitylargefireball.setPosition(this.posX, this.posY + 2.0, this.posZ);
            ++entitylargefireball.motionY;
            entitylargefireball.setXPCount(12000);
            this.worldObj.spawnEntityInWorld(entitylargefireball);
        }
        this.dropItemRand(Item.getItemFromBlock(TitanBlocks.harcadium_block), 24);
        for (int j = 64 + this.worldObj.rand.nextInt(32), var4 = 0; var4 < j; ++var4) {
            this.dropItemRand(Item.getItemFromBlock(Blocks.obsidian), 1);
        }
        for (int j = 24 + this.worldObj.rand.nextInt(24), var4 = 0; var4 < j; ++var4) {
            this.dropItemRand(Items.beef, 1);
        }
        for (int j = 8 + this.worldObj.rand.nextInt(8), var4 = 0; var4 < j; ++var4) {
            this.dropItemRand(Items.diamond, 1);
        }
        for (int j = 5 + this.worldObj.rand.nextInt(5), var4 = 0; var4 < j; ++var4) {
            final int var5 = this.worldObj.rand.nextInt(20);
            switch (var5) {
                case 0: {
                    final ItemStack is = this.dropItemRand(TitanItems.voidSword, 1);
                    break;
                }
                case 1: {
                    final ItemStack is = this.dropItemRand(TitanItems.harcadium, 1);
                    break;
                }
                case 2: {
                    final ItemStack is = this.dropItemRand(Item.getItemFromBlock(TitanBlocks.harcadium_block), 1);
                    break;
                }
                case 3: {
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumSword, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.baneOfArthropods, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.knockback, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.looting, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 10 + this.worldObj.rand.nextInt(10));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fireAspect, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.sharpness, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 4: {
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumSpade, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 12 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 12 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 5: {
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumPickaxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 12 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 12 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.fortune, 12 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 6: {
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumAxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 12 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 12 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 7: {
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumHoe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 12 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 12 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 8: {
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumHelmet, 1);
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
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumChestplate, 1);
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
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumLeggings, 1);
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
                    final ItemStack is = this.dropItemRand(TitanItems.harcadiumBoots, 1);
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
                    this.dropItemRand(TitanItems.harcadiumBow, 1);
                    break;
                }
            }
        }
    }
    
    private void firecanon(final EntityLivingBase e) {
        final double yoff = 3.0;
        final double xzoff = 9.0;
        EntityTitanFireball bf = null;
        final double cx = this.posX - xzoff * Math.sin(Math.toRadians(this.rotationYaw));
        final double cz = this.posZ + xzoff * Math.cos(Math.toRadians(this.rotationYaw));
        if (this.stream_count > 0) {
            bf = new EntityTitanFireball(this.worldObj, this, e.posX - cx, e.posY + 0.5, e.posZ - cz);
            bf.setLocationAndAngles(cx, this.posY + yoff, cz, this.rotationYaw, 0.0f);
            bf.setPosition(cx, this.posY + yoff, cz);
            this.worldObj.playSoundAtEntity(this, "random.fuse", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
            this.worldObj.spawnEntityInWorld(bf);
            bf.setFireballID(8);
            for (int i = 0; i < 2; ++i) {
                final float r1 = 5.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                final float r2 = 3.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                final float r3 = 5.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                bf = new EntityTitanFireball(this.worldObj, this, e.posX - cx + r1, e.posY + e.height / 4.0f - (this.posY + yoff) + r2, e.posZ - cz + r3);
                bf.setLocationAndAngles(cx, this.posY + yoff, cz, this.rotationYaw, 0.0f);
                bf.setPosition(cx, this.posY + yoff, cz);
                this.worldObj.playSoundAtEntity(this, "random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
                this.worldObj.spawnEntityInWorld(bf);
                bf.setFireballID(8);
            }
            --this.stream_count;
        }
    }
    
    private void firecanonl(final EntityLivingBase e) {
        final double yoff = 3.0;
        final double xzoff = 9.0;
        double var3 = 0.0;
        double var4 = 0.0;
        double var5 = 0.0;
        float var6 = 0.0f;
        final double cx = this.posX - xzoff * Math.sin(Math.toRadians(this.rotationYaw));
        final double cz = this.posZ + xzoff * Math.cos(Math.toRadians(this.rotationYaw));
        if (this.stream_count_l > 0) {
            this.worldObj.playSoundAtEntity(this, "random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
            for (int i = 0; i < 2; ++i) {
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                final EntityThunderboltShot lb = new EntityThunderboltShot(this.worldObj, cx, this.posY + yoff, cz);
                lb.setLocationAndAngles(cx, this.posY + yoff, cz, 0.0f, 0.0f);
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
        final double yoff = 3.0;
        final double xzoff = 9.0;
        double var3 = 0.0;
        double var4 = 0.0;
        double var5 = 0.0;
        float var6 = 0.0f;
        final double cx = this.posX - xzoff * Math.sin(Math.toRadians(this.rotationYaw));
        final double cz = this.posZ + xzoff * Math.cos(Math.toRadians(this.rotationYaw));
        if (this.stream_count_i > 0) {
            this.worldObj.playSoundAtEntity(this, "random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
            for (int i = 0; i < 2; ++i) {
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                this.worldObj.rand.nextFloat();
                final EntityIceBall lb = new EntityIceBall(this.worldObj, cx, this.posY + yoff, cz);
                lb.setLocationAndAngles(cx, this.posY + yoff, cz, 0.0f, 0.0f);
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
    
    public boolean interact(final EntityPlayer par1EntityPlayer) {
        return false;
    }
    
    public boolean attackEntityAsMob(final Entity par1Entity) {
        final double ks = 3.2;
        double inair = 0.3;
        int var2 = 6;
        final boolean var3 = par1Entity.attackEntityFrom(DamageSource.causeMobDamage(this), (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
        if (var3 && par1Entity instanceof EntityLivingBase) {
            final float s = par1Entity.height * par1Entity.width;
            if (MyUtils.isRoyalty(par1Entity)) {
                try {
                    ReflectionHelper.findField(par1Entity.getClass(), new String[] { "hurt_timer" }).setInt(this, 0);
                    par1Entity.hurtResistantTime = 0;
                }
                catch (final Exception ex) {}
                par1Entity.attackEntityFrom(DamageSource.causeMobDamage(this).setDamageBypassesArmor(), (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue() * 10.0f);
            }
            if (s > 30.0f && !(par1Entity instanceof EntityDeity) && !(par1Entity instanceof EntityPlayer) && !par1Entity.getClass().getCanonicalName().startsWith("net.minecraft.entity.orespawnaddon") && !par1Entity.getClass().getCanonicalName().startsWith("danger.orespawn") && !MyUtils.isRoyalty(par1Entity) && !(par1Entity instanceof Godzilla) && !(par1Entity instanceof GodzillaHead) && !(par1Entity instanceof PitchBlack) && !(par1Entity instanceof Kraken)) {
                final EntityLivingBase e = (EntityLivingBase)par1Entity;
                if (e.height == 50.0f && e.width == 15.0f) {
                    e.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue((e.getMaxHealth() <= this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue()) ? 0.0 : (e.getMaxHealth() - this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue()));
                    e.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(this).setDamageBypassesArmor().setDamageIsAbsolute(), 40.0f);
                    e.addPotionEffect(new PotionEffect(ClientProxy.death.id, Integer.MAX_VALUE, 19));
                }
                e.setHealth(e.getHealth() - (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
                e.attackEntityFrom(DamageSource.causeMobDamage(this), (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue() * 10.0f);
            }
            this.getLookHelper().setLookPositionWithEntity(par1Entity, 180.0f, 40.0f);
            if (par1Entity.getClass() == EntityList.stringToClassMapping.get("Emperor Scorpion")) {
                ((EntityLiving)par1Entity).setAttackTarget(null);
                this.setAttackTarget(null);
            }
            if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
                var2 = 12;
            }
            if (this.worldObj.rand.nextInt(2) == 0) {
                ((EntityLivingBase)par1Entity).addPotionEffect(new PotionEffect(Potion.poison.id, var2 * 20, 0));
                ((EntityLivingBase)par1Entity).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, var2 * 20, 0));
                ((EntityLivingBase)par1Entity).addPotionEffect(new PotionEffect(Potion.blindness.id, var2 * 20, 0));
                ((EntityLivingBase)par1Entity).addPotionEffect(new PotionEffect(Potion.wither.id, var2 * 20, 0));
            }
            final float f3 = (float)Math.atan2(par1Entity.posZ - this.posZ, par1Entity.posX - this.posX);
            if (par1Entity.isDead || par1Entity instanceof EntityPlayer) {
                inair *= 2.0;
            }
            par1Entity.addVelocity(Math.cos(f3) * ks, inair, Math.sin(f3) * ks);
        }
        return var3;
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
        if (!this.worldObj.isRemote && this.getAttackTarget() != null && this.ticksExisted % 30 == 0 && this.worldObj.rand.nextInt(6) == 0) {
            final float rotationYawHead = this.rotationYawHead;
            this.rotationYaw = rotationYawHead;
            this.renderYawOffset = rotationYawHead;
            this.motionY += 1.25;
            this.posY += 1.5499999523162842;
            double d1 = this.getAttackTarget().posX - this.posX;
            final double d2 = this.getAttackTarget().posZ - this.posZ;
            final float d3 = (float)Math.atan2(d2, d1);
            this.faceEntity(this.getAttackTarget(), 10.0f, (float)this.getVerticalFaceSpeed());
            d1 = Math.sqrt(d1 * d1 + d2 * d2);
            if (this.getDistanceSqToEntity(this.getAttackTarget()) > (10.0f + this.getAttackTarget().width / 2.0f) * (10.0f + this.getAttackTarget().width / 2.0f) + 45.0) {
                this.motionX += d1 * 0.05 * Math.cos(d3);
                this.motionZ += d1 * 0.05 * Math.sin(d3);
            }
        }
        final Field hurt_timer = ReflectionHelper.findField(EmperorScorpion.class, new String[] { "hurt_timer" });
        try {
            hurt_timer.setInt(this, hurt_timer.getInt(this) - 1);
        }
        catch (final Exception e) {
            this.setDead();
        }
        EntityLivingBase e2 = null;
        this.entityToAttack = null;
        if (this.isDead) {
            return;
        }
        this.stepHeight = 2.0f;
        if (this.ticksExisted % 200 == 0) {
            this.stream_count = 200;
        }
        if (this.ticksExisted % 60 == 0) {
            this.stream_count_l = 5;
        }
        if (this.ticksExisted % 50 == 0) {
            this.stream_count_i = 8;
        }
        if (this.worldObj.rand.nextInt(4) == 0) {
            e2 = this.getAttackTarget();
            if (e2 != null && (!e2.isEntityAlive() || e2 == this)) {
                this.setAttackTarget(null);
                e2 = null;
            }
            if (this.worldObj.rand.nextInt(100) == 0) {
                this.setAttackTarget(null);
            }
            if (e2 == null) {
                e2 = this.findSomethingToAttack();
            }
            if (e2 != null) {
                this.faceEntity(e2, 10.0f, 10.0f);
                if (this.getDistanceSqToEntity(e2) < (14.0f + e2.width / 2.0f) * (14.0f + e2.width / 2.0f)) {
                    this.setAttacking(1);
                    if (this.worldObj.rand.nextInt(2) == 0) {
                        this.attackEntityAsMob(e2);
                        if (!this.worldObj.isRemote) {
                            this.worldObj.playSoundAtEntity(e2, (this.rand.nextInt(2) == 0) ? "orespawn:scorpion_attack" : "orespawn:scorpion_living", this.getSoundVolume(), 1.0f);
                        }
                    }
                }
                else {
                    this.getMoveHelper().setMoveTo(e2.posX, e2.posY, e2.posZ, 2.4);
                    if (this.getDistanceSqToEntity(e2) > 512.0 && !this.worldObj.isRemote) {
                        if (this.stream_count > 0) {
                            final double rr = Math.atan2(e2.posZ - this.posZ, e2.posX - this.posX);
                            final double rhdir = Math.toRadians((this.rotationYawHead + 90.0f) % 360.0f);
                            final double pi = 3.1415926545;
                            double rdd = Math.abs(rr - rhdir) % (pi * 2.0);
                            if (rdd > pi) {
                                rdd -= pi * 2.0;
                            }
                            rdd = Math.abs(rdd);
                            if (rdd < 0.5) {
                                this.firecanon(e2);
                                if (this.stream_count <= 160) {
                                    this.firecanon(e2);
                                }
                                if (this.stream_count <= 100) {
                                    this.firecanon(e2);
                                }
                                if (this.stream_count <= 100) {
                                    this.firecanon(e2);
                                }
                            }
                        }
                        if (this.stream_count_i > 0) {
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
                        if (this.stream_count_l > 0) {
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
                }
                if (this.worldObj.rand.nextInt(20) == 1) {
                    final EntityCreature newent = (EntityCreature)spawnCreature(this.worldObj, "Emperor Scorpion", (this.posX + e2.posX) / 2.0 + this.worldObj.rand.nextInt(5) - this.worldObj.rand.nextInt(5), (this.posY + e2.posY) / 2.0 + 1.01, (this.posZ + e2.posZ) / 2.0 + this.worldObj.rand.nextInt(5) - this.worldObj.rand.nextInt(5));
                    newent.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(700.0);
                    newent.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(70.0);
                    newent.heal(newent.getMaxHealth());
                    newent.setAttackTarget(e2);
                }
            }
            else {
                this.setAttacking(0);
            }
        }
        if (this.worldObj.rand.nextInt(50) == 1) {
            this.heal(2.0f);
        }
    }
    
    public static Entity spawnCreature(final World par0World, final String par1, final double par2, final double par4, final double par6) {
        Entity var8 = null;
        var8 = EntityList.createEntityByName(par1, par0World);
        if (var8 != null) {
            var8.setLocationAndAngles(par2, par4, par6, par0World.rand.nextFloat() * 360.0f, 0.0f);
            par0World.spawnEntityInWorld(var8);
            var8.getEntityData().setBoolean("Summon", true);
            ((EntityLiving)var8).playLivingSound();
        }
        return var8;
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
        if (!this.getEntitySenses().canSee(par1EntityLiving)) {
            return false;
        }
        if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
        }
        if (par1EntityLiving instanceof EntityEnderman) {
            return false;
        }
        if (par1EntityLiving instanceof EnderKnight) {
            return false;
        }
        if (par1EntityLiving instanceof EnderReaper) {
            return false;
        }
        if (par1EntityLiving instanceof Scorpion) {
            return false;
        }
        if (par1EntityLiving instanceof EmperorScorpion) {
            return false;
        }
        if (par1EntityLiving instanceof PurplePower) {
            return false;
        }
        if (par1EntityLiving instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)par1EntityLiving;
            return !p.capabilities.isCreativeMode;
        }
        return true;
    }
    
    private EntityLivingBase findSomethingToAttack() {
        if (OreSpawnMain.PlayNicely != 0) {
            return null;
        }
        final List<?> var5 = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, this.boundingBox.expand(80.0, 80.0, 80.0));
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
    
    public boolean attackEntityFrom(final DamageSource par1DamageSource, float par2) {
        if (par1DamageSource.getEntity() != null) {
            final Entity e = par1DamageSource.getEntity();
            if (par2 >= 1000.0f && e.getClass() == EntityList.stringToClassMapping.get("legends.Godzilla")) {
                par2 = 1000.0f;
            }
            final float prevhealth = this.getHealth();
            if (super.attackEntityFrom(par1DamageSource, par2) && e instanceof EntityLivingBase) {
                this.setAttackTarget((EntityLivingBase)e);
                this.setTarget(e);
            }
            return true;
        }
        return false;
    }
}
