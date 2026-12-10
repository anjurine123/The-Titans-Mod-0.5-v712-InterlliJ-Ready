// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.orespawnaddon;

import java.util.ArrayList;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Items;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.theTitans.init.TitansAchievments;
import com.google.common.collect.Lists;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import danger.orespawn.Kraken;
import danger.orespawn.PitchBlack;
import danger.orespawn.BetterFireball;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import java.util.Iterator;

import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntityCreeper;
import danger.orespawn.MyUtils;
import net.minecraft.entity.EntityList;
import net.minecraft.item.Item;
import java.util.List;
import danger.orespawn.PurplePower;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.potion.PotionEffect;
import danger.orespawn.GodzillaHead;
import net.minecraft.entity.EntityLiving;
import net.minecraft.theTitans.common.CommonProxy;
import net.minecraft.potion.Potion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import danger.orespawn.OreSpawnMain;
import net.minecraft.world.World;
import danger.orespawn.RenderInfo;
import danger.orespawn.MyEntityAIWanderALot;
import danger.orespawn.GenericTargetSorter;
import danger.orespawn.Godzilla;

public class EntityBurningMobzilla extends Godzilla
{
    private GenericTargetSorter TargetSorter;
    private final float moveSpeed;
    private int jumped;
    private int jump_timer;
    private int ticker;
    private int stream_count;
    private int head_found;
    private int large_unknown_detected;
    private MyEntityAIWanderALot wander;
    public int preventMeltDown;
    private RenderInfo renderdata;
    
    public EntityBurningMobzilla(final World par1World) {
        super(par1World);
        this.TargetSorter = null;
        this.moveSpeed = 0.8f;
        this.jumped = 0;
        this.jump_timer = 0;
        this.ticker = 0;
        this.stream_count = 24;
        this.head_found = 0;
        this.large_unknown_detected = 0;
        this.wander = null;
        this.preventMeltDown = 0;
        this.renderdata = new RenderInfo();
        if (OreSpawnMain.PlayNicely == 0) {
            this.setSize(9.9f, 25.0f);
        }
        else {
            this.setSize(2.475f, 6.25f);
        }
        this.experienceValue = 50000;
        this.wander = new MyEntityAIWanderALot(this, 15, 1.0);
        this.tasks.addTask(2, this.wander);
        this.TargetSorter = new GenericTargetSorter(this);
    }
    
    public boolean isBurning() {
        return this.preventMeltDown >= 300;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(this.mygetMaxHealth());
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(this.moveSpeed);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(OreSpawnMain.Godzilla_stats.attack * 500);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
    }
    
    protected void entityInit() {
        super.entityInit();
        if (this.renderdata == null) {
            this.renderdata = new RenderInfo();
        }
        this.renderdata.rf1 = 0.0f;
        this.renderdata.rf2 = 0.0f;
        this.renderdata.rf3 = 0.0f;
        this.renderdata.rf4 = 0.0f;
        this.renderdata.ri1 = 0;
        this.renderdata.ri2 = 0;
        this.renderdata.ri3 = 0;
        this.renderdata.ri4 = 0;
    }
    
    public RenderInfo getRenderInfo() {
        return this.renderdata;
    }
    
    public void setRenderInfo(final RenderInfo r) {
        this.renderdata.rf1 = r.rf1;
        this.renderdata.rf2 = r.rf2;
        this.renderdata.rf3 = r.rf3;
        this.renderdata.rf4 = r.rf4;
        this.renderdata.ri1 = r.ri1;
        this.renderdata.ri2 = r.ri2;
        this.renderdata.ri3 = r.ri3;
        this.renderdata.ri4 = r.ri4;
    }
    
    public int mygetMaxHealth() {
        return OreSpawnMain.Godzilla_stats.health * 1269;
    }
    
    public int getTotalArmorValue() {
        if (this.large_unknown_detected != 0) {
            return 25;
        }
        return 24;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return (this.getHealth() <= 1000.0f) ? 15728880 : super.getBrightnessForRender(p_70070_1_);
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.getHealth() <= 1000.0f) {
            ++this.preventMeltDown;
        }
        else {
            --this.preventMeltDown;
        }
        if (this.preventMeltDown < 0) {
            this.preventMeltDown = 0;
        }
        this.removePotionEffect(Potion.wither.id);
        this.removePotionEffect(Potion.poison.id);
        this.removePotionEffect(CommonProxy.bleeding.id);
        this.removePotionEffect(CommonProxy.creeperTitanRadiation.id);
        this.removePotionEffect(CommonProxy.advancedWither.id);
        this.removePotionEffect(CommonProxy.death.id);
        if (!this.worldObj.isRemote && this.preventMeltDown >= 400) {
            this.playSound("thetitans:funnyExplosion", 10000.0f, 0.5f);
            this.playSound("thetitans:titanland", 10000.0f, 1.0f);
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(1000.0, 300.0, 1000.0));
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity instanceof EntityLiving && !(entity instanceof Godzilla) && !(entity instanceof GodzillaHead)) {
                    ((EntityLiving) entity).addPotionEffect(new PotionEffect(Potion.wither.id, 10000, 10000));
                    ((EntityLiving) entity).addPotionEffect(new PotionEffect(Potion.poison.id, 10000, 10000));
                    ((EntityLiving) entity).addPotionEffect(new PotionEffect(ClientProxy.creeperTitanRadiation.id, 10000));
                    entity.attackEntityFrom(DamageSource.causeMobDamage(this), 20000.0f);
                    ((EntityLiving) entity).getHealth();
                    ((EntityLiving) entity).getMaxHealth();
                    ((EntityLiving) entity).setHealth(0.0f);
                    this.doLightningAttack((EntityLivingBase) entity);
                }
                if (entity instanceof EntityPlayer) {
                    this.doLightningAttack((EntityLivingBase) entity);
                    if (!((EntityPlayer) entity).capabilities.isCreativeMode) {
                        ((EntityPlayer) entity).addPotionEffect(new PotionEffect(Potion.wither.id, 10000, 10000));
                        ((EntityPlayer) entity).addPotionEffect(new PotionEffect(Potion.poison.id, 10000, 10000));
                        ((EntityPlayer) entity).addPotionEffect(new PotionEffect(ClientProxy.creeperTitanRadiation.id, 10000));
                        ((EntityPlayer) entity).addPotionEffect(new PotionEffect(Potion.hunger.id, 50, 100));
                        ((EntityPlayer) entity).setHealth(0.0f);
                    }
                }
            }
            int i = MathHelper.floor_double(this.boundingBox.minX - 50.0);
            final int j = MathHelper.floor_double(this.boundingBox.minY - 50.0);
            final int k = MathHelper.floor_double(this.boundingBox.minZ - 50.0);
            final int l = MathHelper.floor_double(this.boundingBox.maxX + 50.0);
            final int i2 = MathHelper.floor_double(this.boundingBox.maxY + 50.0);
            final int j2 = MathHelper.floor_double(this.boundingBox.maxZ + 50.0);
            for (int k2 = i; k2 <= l; ++k2) {
                for (int l2 = j; l2 <= i2; ++l2) {
                    for (int i3 = k; i3 <= j2; ++i3) {
                        final Block block = this.worldObj.getBlock(k2, l2, i3);
                        if (!block.isAir(this.worldObj, k2, l2, i3) && !block.equals(Blocks.bedrock)) {
                            this.worldObj.setBlockToAir(k2, l2, i3);
                        }
                    }
                }
            }
            final int i4 = MathHelper.floor_double(this.boundingBox.minX - 200.0);
            final int j3 = MathHelper.floor_double(this.boundingBox.minY - 50.0);
            final int k3 = MathHelper.floor_double(this.boundingBox.minZ - 200.0);
            final int l3 = MathHelper.floor_double(this.boundingBox.maxX + 200.0);
            final int i5 = MathHelper.floor_double(this.boundingBox.maxY + 200.0);
            final int j4 = MathHelper.floor_double(this.boundingBox.maxZ + 200.0);
            for (int k4 = i4; k4 <= l3; ++k4) {
                for (int l4 = j3; l4 <= i5; ++l4) {
                    for (int i6 = k3; i6 <= j4; ++i6) {
                        final Block block2 = this.worldObj.getBlock(k4, l4, i6);
                        if (!block2.isAir(this.worldObj, k4, l4, i6)) {
                            if (block2.equals(Blocks.leaves) | block2.equals(Blocks.leaves2) | block2.equals(Blocks.tallgrass) | block2.equals(Blocks.cocoa) | block2.equals(Blocks.red_mushroom) | block2.equals(Blocks.red_mushroom_block) | block2.equals(Blocks.melon_block) | block2.equals(Blocks.melon_stem) | block2.equals(Blocks.farmland) | block2.equals(Blocks.cactus) | block2.equals(Blocks.reeds) | block2.equals(Blocks.sapling) | block2.equals(Blocks.vine) | block2.equals(Blocks.waterlily) | block2.equals(Blocks.wheat) | block2.equals(Blocks.brown_mushroom) | block2.equals(Blocks.brown_mushroom_block) | block2.equals(Blocks.carrots) | block2.equals(Blocks.lit_pumpkin) | block2.equals(Blocks.double_plant)) {
                                this.worldObj.setBlockToAir(k4, l4, i6);
                            }
                            else if (block2.equals(Blocks.grass)) {
                                this.worldObj.setBlock(k4, l4, i6, Blocks.dirt);
                            }
                            else if (block2.equals(Blocks.red_flower) | block2.equals(Blocks.yellow_flower)) {
                                this.worldObj.setBlock(k4, l4, i6, Blocks.deadbush);
                            }
                        }
                    }
                }
            }
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            this.setDead();
        }
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(30.0, 30.0, 30.0));
        for (Object object : list) {
            final Entity entity = (Entity) object;
            if (entity instanceof EntityLiving && !(entity instanceof Godzilla) && !(entity instanceof GodzillaHead)) {
                ((EntityLiving) entity).addPotionEffect(new PotionEffect(Potion.poison.id, 10, 2));
                if (this.rand.nextInt(300) == 0) {
                    this.doLightningAttack((EntityLivingBase) entity);
                }
            }
            if (entity != null && entity.isEntityAlive() && entity instanceof PurplePower) {
                entity.setDead();
                entity.playSound("orespawn:trex_death", 0.25f, 1.5f);
            }
            if (entity instanceof EntityPlayer) {
                ((EntityPlayer) entity).addPotionEffect(new PotionEffect(Potion.poison.id, 10, 2));
                if (this.rand.nextInt(300) == 0) {
                    this.doLightningAttack((EntityLivingBase) entity);
                }
            }
            if (entity != null && entity.isEntityAlive() && entity instanceof PurplePower) {
                ((PurplePower) entity).setHealth(0.0f);
            }
        }
        final List<?> list2 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(10.0, 10.0, 10.0));
        for (Object o : list2) {
            final Entity entity2 = (Entity) o;
            if (entity2 instanceof EntityLiving && !(entity2 instanceof Godzilla) && !(entity2 instanceof GodzillaHead)) {
                entity2.setFire(5);
                if (this.rand.nextInt(100) == 0) {
                    this.doLightningAttack((EntityLivingBase) entity2);
                }
            }
            if (entity2 instanceof EntityPlayer) {
                entity2.setFire(5);
                if (this.rand.nextInt(100) == 0) {
                    this.doLightningAttack((EntityLivingBase) entity2);
                }
            }
        }
        final int m = MathHelper.floor_double(this.boundingBox.minX - 10.0);
        final int j5 = MathHelper.floor_double(this.boundingBox.minY - 10.0);
        final int k5 = MathHelper.floor_double(this.boundingBox.minZ - 10.0);
        final int l5 = MathHelper.floor_double(this.boundingBox.maxX + 10.0);
        final int i9 = MathHelper.floor_double(this.boundingBox.maxY + 10.0);
        final int j6 = MathHelper.floor_double(this.boundingBox.maxZ + 10.0);
        for (int k6 = m; k6 <= l5; ++k6) {
            for (int l6 = j5; l6 <= i9; ++l6) {
                for (int i10 = k5; i10 <= j6; ++i10) {
                    final Block block3 = this.worldObj.getBlock(k6, l6, i10);
                    if (!block3.isAir(this.worldObj, k6, l6, i10) && (block3.equals(Blocks.ice) || block3.equals(Blocks.packed_ice) || block3.equals(Blocks.water) || block3.equals(Blocks.flowing_water) || block3.equals(Blocks.snow) || block3.equals(Blocks.snow_layer))) {
                        this.worldObj.setBlockToAir(k6, l6, i10);
                        this.worldObj.playSoundEffect(k6, l6, i10, "random.fizz", 0.5f, 2.6f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.8f);
                        for (int y = 0; y < 8; ++y) {
                            this.worldObj.spawnParticle("largesmoke", k6 + this.rand.nextGaussian() * 0.5, l6 + this.rand.nextGaussian() * 0.5, i10 + this.rand.nextGaussian() * 0.5, 0.0, 0.0, 0.0);
                        }
                    }
                }
            }
        }
    }
    
    protected String getLivingSound() {
        if (this.worldObj.rand.nextBoolean()) {
            return "orespawn:godzilla_living";
        }
        return null;
    }
    
    protected String getHurtSound() {
        return "orespawn:alo_hurt";
    }
    
    protected String getDeathSound() {
        this.playSound("fire.fire", this.getSoundVolume(), 0.5f);
        this.playSound("liquid.lava", this.getSoundVolume(), 0.5f);
        this.playSound("random.fizz", this.getSoundVolume(), 0.5f);
        return "orespawn:godzilla_death";
    }
    
    protected float getSoundVolume() {
        return 10.0f;
    }
    
    protected float getSoundPitch() {
        return 0.95f;
    }
    
    protected Item getDropItem() {
        return null;
    }
    
    protected void jump() {
        super.jump();
        this.motionY += 0.1;
    }
    
    protected void jumpAtEntity(final EntityLivingBase e) {
        this.motionY += 1.5;
        this.posY += 1.7499999523162841;
        double d1 = e.posX - this.posX;
        final double d2 = e.posZ - this.posZ;
        final float d3 = (float)Math.atan2(d2, d1);
        this.rotationYaw = (float)(d3 * 180.0 / 3.141592653589793) - 90.0f;
        d1 = Math.sqrt(d1 * d1 + d2 * d2);
        this.motionX += d1 * 0.075 * Math.cos(d3);
        this.motionZ += d1 * 0.075 * Math.sin(d3);
        this.isAirBorne = true;
        this.getNavigator().setPath(null, 0.0);
    }
    
    private double getHorizontalDistanceSqToEntity(final Entity e) {
        final double d1 = e.posZ - this.posZ;
        final double d2 = e.posX - this.posX;
        return d1 * d1 + d2 * d2;
    }
    
    public double MygetDistanceSqToEntity(final Entity par1Entity) {
        final double d0 = this.posX - par1Entity.posX;
        double d2 = par1Entity.posY - this.posY;
        final double d3 = this.posZ - par1Entity.posZ;
        if (d2 > 0.0 && d2 < 20.0) {
            d2 = 0.0;
        }
        if (d2 > 20.0) {
            d2 -= 10.0;
        }
        return d0 * d0 + d2 * d2 + d3 * d3;
    }
    
    protected void updateAITasks() {
        EntityLivingBase e = null;
        int xzrange = 9;
        if (this.isDead) {
            return;
        }
        if (this.worldObj.isRemote) {
            return;
        }
        this.dataWatcher.updateObject(21, OreSpawnMain.PlayNicely);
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
        ++this.ticker;
        if (this.ticker > 30000) {
            this.ticker = 0;
        }
        if (this.ticker % 200 == 0) {
            this.stream_count = 100;
        }
        if (this.jump_timer > 0) {
            --this.jump_timer;
        }
        OreSpawnMain.godzilla_has_spawned = 1;
        if (this.worldObj.rand.nextInt(200) == 0) {
            this.setAttackTarget(null);
        }
        if (OreSpawnMain.PlayNicely == 0) {
            if (this.motionY < -0.95) {
                this.jumped = 1;
            }
            if (this.motionY < -1.5) {
                this.jumped = 2;
            }
            if (this.jumped != 0 && this.motionY > -0.1) {
                double df = 1.0;
                if (this.jumped == 2) {
                    df = 1.5;
                }
                this.doJumpDamage(this.posX, this.posY, this.posZ, 10.0, OreSpawnMain.Godzilla_stats.attack * 2 * df, 0);
                this.doJumpDamage(this.posX, this.posY, this.posZ, 15.0, OreSpawnMain.Godzilla_stats.attack * df, 0);
                this.doJumpDamage(this.posX, this.posY, this.posZ, 25.0, (double) OreSpawnMain.Godzilla_stats.attack / 2 * df, 0);
                this.jumped = 0;
            }
        }
        xzrange = 12;
        if (this.getAttacking() != 0) {
            xzrange = 16;
        }
        int k = -3 + this.ticker % 30;
        if (OreSpawnMain.PlayNicely == 0) {
            for (int i = -xzrange; i <= xzrange; ++i) {
                for (int j = -xzrange; j <= xzrange; ++j) {
                    final Block bid = this.worldObj.getBlock((int)this.posX + i, (int)this.posY + k, (int)this.posZ + j);
                    if (this.isCrushable(bid)) {
                        this.worldObj.setBlock((int)this.posX + i, (int)this.posY + k, (int)this.posZ + j, Blocks.air);
                        if (this.worldObj.rand.nextInt(15) == 1) {
                            this.dropItemRand(Item.getItemFromBlock(bid), 1);
                        }
                    }
                    else {
                        if (bid == Blocks.grass && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                            this.worldObj.setBlock((int)this.posX + i, (int)this.posY + k, (int)this.posZ + j, Blocks.dirt);
                        }
                        if (bid == Blocks.farmland && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                            this.worldObj.setBlock((int)this.posX + i, (int)this.posY + k, (int)this.posZ + j, Blocks.dirt);
                        }
                    }
                }
            }
        }
        for (int i = (int)(-this.width) - 6; i <= this.width + 6.0f; ++i) {
            for (int j = (int)(-this.width) - 6; j <= this.width + 6.0f; ++j) {
                for (int f = (int)(-this.height) - 6; f <= this.height + 6.0f; ++f) {
                    final Block bid2 = this.worldObj.getBlock((int)this.posX + i, (int)this.posY + f, (int)this.posZ + j);
                    if (bid2 == Blocks.ice || bid2 == Blocks.flowing_water) {
                        this.worldObj.playSoundEffect((int)this.posX + i, (int)this.posY + f, (int)this.posZ + j, "random.fizz", 0.5f, 2.6f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.8f);
                        for (int l = 0; l < 8; ++l) {
                            this.worldObj.spawnParticle("largesmoke", (int)this.posY + f + Math.random(), (int)this.posZ + j + Math.random(), (int)this.posZ + j + Math.random(), 0.0, 0.0, 0.0);
                        }
                        this.worldObj.setBlock((int)this.posX + i, (int)this.posY + f, (int)this.posZ + j, Blocks.air);
                    }
                }
            }
        }
        final double dx = this.posX + 16.0 * Math.sin(Math.toRadians(this.rotationYawHead));
        final double dz = this.posZ - 16.0 * Math.cos(Math.toRadians(this.rotationYawHead));
        k = -3 + this.ticker % 12;
        if (OreSpawnMain.PlayNicely == 0) {
            for (int m = -xzrange; m <= xzrange; ++m) {
                for (int j2 = -xzrange; j2 <= xzrange; ++j2) {
                    final Block bid3 = this.worldObj.getBlock((int)dx + m, (int)this.posY + k, (int)dz + j2);
                    if (this.isCrushable(bid3)) {
                        this.worldObj.setBlock((int)dx + m, (int)this.posY + k, (int)dz + j2, Blocks.air);
                        if (this.worldObj.rand.nextInt(15) == 1) {
                            this.dropItemRandAt(Item.getItemFromBlock(bid3), 1, dx, dz);
                        }
                    }
                    else {
                        if (bid3.equals(Blocks.ice) || bid3.equals(Blocks.packed_ice) || bid3.equals(Blocks.water) || bid3.equals(Blocks.flowing_water) || bid3.equals(Blocks.snow) || bid3.equals(Blocks.snow_layer)) {
                            this.worldObj.setBlockToAir((int)dx + m, (int)this.posY + k, (int)dz + j2);
                        }
                        if (bid3 == Blocks.grass && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                            this.worldObj.setBlock((int)dx + m, (int)this.posY + k, (int)dz + j2, Blocks.dirt);
                        }
                        if (bid3 == Blocks.farmland && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                            this.worldObj.setBlock((int)dx + m, (int)this.posY + k, (int)dz + j2, Blocks.dirt);
                        }
                    }
                }
            }
        }
        if (OreSpawnMain.PlayNicely == 0 && k == 0) {
            this.doJumpDamage(dx, this.posY, dz, 15.0, OreSpawnMain.Godzilla_stats.attack, 1);
            this.doJumpDamage(dx, this.posY, dz, 20.0, (double) OreSpawnMain.Godzilla_stats.attack / 2, 1);
        }
        if (this.worldObj.rand.nextInt(5 - this.large_unknown_detected) == 1) {
            e = this.getAttackTarget();
            if (OreSpawnMain.PlayNicely != 0) {
                e = null;
            }
            if (e != null) {
                if (!e.isEntityAlive()) {
                    this.setAttackTarget(null);
                    e = null;
                }
                else if (e instanceof Godzilla || e instanceof GodzillaHead) {
                    this.setAttackTarget(null);
                    e = null;
                }
            }
            if (e == null) {
                e = this.findSomethingToAttack();
                if (this.head_found == 0) {
                    final EntityLiving entityLiving = (EntityLiving)spawnCreature(this.worldObj, "MobzillaHead", this.posX, this.posY + 20.0, this.posZ);
                }
            }
            if (e != null) {
                this.wander.setBusy(1);
                this.faceEntity(e, 10.0f, 10.0f);
                if (this.worldObj.rand.nextInt(10) == 1 && this.MygetDistanceSqToEntity(e) > 300.0) {
                    this.doLightningAttack(e);
                }
                else if ((this.worldObj.rand.nextInt(20 - this.large_unknown_detected * 5) == 1 || e.posY > e.posY + 10.0) && this.jump_timer == 0) {
                    this.jumpAtEntity(e);
                    this.jump_timer = 30;
                }
                else if (this.MygetDistanceSqToEntity(e) < 320.0f + e.width / 2.0f * (e.width / 2.0f)) {
                    this.setAttacking(1);
                    this.getMoveHelper().setMoveTo(e.posX, e.posY, e.posZ, 3.0);
                    if (this.worldObj.rand.nextBoolean()) {
                        this.attackEntityAsMob(e);
                    }
                }
                else if (this.getHorizontalDistanceSqToEntity(e) > 625.0) {
                    if (this.stream_count > 0) {
                        this.setAttacking(1);
                        final double rr = Math.atan2(e.posZ - this.posZ, e.posX - this.posX);
                        final double rhdir = Math.toRadians((this.rotationYawHead + 90.0f) % 360.0f);
                        final double pi = 3.1415926545;
                        double rdd = Math.abs(rr - rhdir) % (pi * 2.0);
                        if (rdd > pi) {
                            rdd -= pi * 2.0;
                        }
                        rdd = Math.abs(rdd);
                        if (rdd < 0.5) {
                            this.firecanon(e);
                        }
                    }
                    else {
                        this.setAttacking(this.rand.nextBoolean() ? 1 : 0);
                    }
                }
                else {
                    this.setAttacking(this.rand.nextBoolean() ? 1 : 0);
                }
            }
            else {
                this.setAttacking(this.rand.nextBoolean() ? 1 : 0);
                this.wander.setBusy(0);
                this.stream_count = 24;
            }
        }
        if (this.worldObj.rand.nextInt(30) == 1 && this.getHealth() < this.mygetMaxHealth()) {
            this.heal(10.0f);
        }
    }
    
    public static Entity spawnCreature(final World par0World, final String par1, final double par2, final double par4, final double par6) {
        Entity var8 = null;
        var8 = EntityList.createEntityByName(par1, par0World);
        if (var8 != null) {
            var8.setLocationAndAngles(par2, par4, par6, par0World.rand.nextFloat() * 360.0f, 0.0f);
            par0World.spawnEntityInWorld(var8);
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
        if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
        }
        if (!this.getEntitySenses().canSee(par1EntityLiving)) {
            return false;
        }
        if (par1EntityLiving instanceof Godzilla) {
            return false;
        }
        if (par1EntityLiving instanceof GodzillaHead) {
            return false;
        }
        if (par1EntityLiving instanceof EntityCreeper) {
            return false;
        }
        if (par1EntityLiving instanceof EntityZombie) {
            return false;
        }
        if (par1EntityLiving instanceof EntitySpider) {
            return false;
        }
        if (par1EntityLiving instanceof EntitySkeleton) {
            return false;
        }
        if (par1EntityLiving instanceof EntityPlayer) {
            final EntityPlayer p = (EntityPlayer)par1EntityLiving;
            return !p.capabilities.isCreativeMode;
        }
        return true;
    }
    
    private boolean isVillagerTarget(final EntityLivingBase par1EntityLiving, final boolean par2) {
        return par1EntityLiving != null && par1EntityLiving != this && par1EntityLiving.isEntityAlive() && this.getEntitySenses().canSee(par1EntityLiving) && (par1EntityLiving instanceof EntityVillager || MyUtils.isRoyalty(par1EntityLiving));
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
            if (var8 != null && var8 != this && var8.isEntityAlive() && !(var8 instanceof Godzilla) && !(var8 instanceof GodzillaHead)) {
                DamageSource var9 = null;
                var9 = DamageSource.setExplosionSource(null);
                var9.setExplosion();
                var8.attackEntityFrom(var9, (float)damage / 2.0f);
                var8.attackEntityFrom(DamageSource.fall, (float)damage / 2.0f);
                this.worldObj.playSoundAtEntity(var8, "random.explode", 0.85f, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.5f);
                if (knock == 0) {
                    continue;
                }
                final double ks = 3.5;
                final double inair = 0.75;
                final float f3 = (float)Math.atan2(var8.posZ - this.posZ, var8.posX - this.posX);
                var8.addVelocity(Math.cos(f3) * ks, inair, Math.sin(f3) * ks);
                var8.setFire(100);
            }
        }
        return null;
    }
    
    private EntityLivingBase findSomethingToAttack() {
        if (OreSpawnMain.PlayNicely != 0) {
            this.head_found = 1;
            return null;
        }
        List<?> var5 = null;
        Iterator<?> var6 = null;
        Entity var7 = null;
        EntityLivingBase var8 = null;
        EntityLivingBase ret = null;
        int vf = 0;
        var5 = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, this.boundingBox.expand(100.0, 50.0, 100.0));
        if (var5 == null) {
            return null;
        }
        var5.sort(this.TargetSorter);
        var6 = var5.iterator();
        this.head_found = 0;
        while (var6.hasNext()) {
            var7 = (Entity)var6.next();
            var8 = (EntityLivingBase)var7;
            if (var8 instanceof GodzillaHead) {
                this.head_found = 1;
                var8.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(this.mygetMaxHealth());
            }
            if (vf == 0 && this.isVillagerTarget(var8, false)) {
                ret = var8;
                vf = 1;
            }
            if (ret == null && this.isSuitableTarget(var8, false)) {
                ret = var8;
            }
        }
        return ret;
    }
    
    public boolean getCanSpawnHere() {
        if (!this.isValidLightLevel()) {
            return false;
        }
        if (OreSpawnMain.godzilla_has_spawned != 0) {
            return false;
        }
        if (this.worldObj.rand.nextInt(40) != 1) {
            return false;
        }
        for (int k = -5; k <= 5; ++k) {
            for (int j = -5; j <= 5; ++j) {
                for (int i = 1; i < 23; ++i) {
                    final Block bid = this.worldObj.getBlock((int)this.posX + j, (int)this.posY + i, (int)this.posZ + k);
                    if (bid != Blocks.air) {
                        return false;
                    }
                }
            }
        }
        Godzilla target = null;
        target = (Godzilla)this.worldObj.findNearestEntityWithinAABB(Godzilla.class, this.boundingBox.expand(64.0, 16.0, 64.0), this);
        if (target != null) {
            return false;
        }
        if (!this.worldObj.isRemote) {
            OreSpawnMain.godzilla_has_spawned = 1;
        }
        return true;
    }
    
    private ItemStack dropItemRand(final Item index, final int par1) {
        EntityItem var3 = null;
        final ItemStack is = new ItemStack(index, par1, 0);
        var3 = new EntityItem(this.worldObj, this.posX + OreSpawnMain.OreSpawnRand.nextInt(10) - OreSpawnMain.OreSpawnRand.nextInt(10), this.posY + 4.0 + this.worldObj.rand.nextInt(10), this.posZ + OreSpawnMain.OreSpawnRand.nextInt(10) - OreSpawnMain.OreSpawnRand.nextInt(10), is);
        this.worldObj.spawnEntityInWorld((Entity) var3);
        return is;
    }
    
    private ItemStack dropItemRandAt(final Item index, final int par1, final double dx, final double dz) {
        EntityItem var3 = null;
        final ItemStack is = new ItemStack(index, par1, 0);
        var3 = new EntityItem(this.worldObj, dx + OreSpawnMain.OreSpawnRand.nextInt(10) - OreSpawnMain.OreSpawnRand.nextInt(10), this.posY + 4.0 + this.worldObj.rand.nextInt(6), dz + OreSpawnMain.OreSpawnRand.nextInt(10) - OreSpawnMain.OreSpawnRand.nextInt(10), is);
        this.worldObj.spawnEntityInWorld((Entity) var3);
        return is;
    }
    
    private boolean isCrushable(final Block bid) {
        return bid != null && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing") && bid != Blocks.grass && bid != Blocks.dirt && bid != Blocks.stone && bid != Blocks.farmland && bid != Blocks.water && bid != Blocks.flowing_water && bid != Blocks.lava && bid != Blocks.flowing_lava && bid != Blocks.bedrock && bid != Blocks.obsidian && bid != Blocks.sand && bid != Blocks.gravel && bid != Blocks.iron_block && bid != Blocks.diamond_block && bid != Blocks.emerald_block && bid != Blocks.gold_block && bid != Blocks.netherrack && bid != Blocks.end_stone && bid != OreSpawnMain.MyBlockAmethystBlock && bid != OreSpawnMain.MyBlockRubyBlock && bid != OreSpawnMain.MyBlockUraniumBlock && bid != OreSpawnMain.MyBlockTitaniumBlock && bid != OreSpawnMain.CrystalStone && bid != OreSpawnMain.CrystalGrass;
    }
    
    private void firecanon(final EntityLivingBase e) {
        final double yoff = 19.475;
        final double xzoff = 22.55;
        BetterFireball bf = null;
        final double cx = this.posX - xzoff * Math.sin(Math.toRadians(this.rotationYaw));
        final double cz = this.posZ + xzoff * Math.cos(Math.toRadians(this.rotationYaw));
        if (this.stream_count > 0) {
            final EntityTitanFireball gf = new EntityTitanFireball(this.worldObj, this, e.posX - cx, e.posY + e.height / 2.0f - (this.posY + yoff), e.posZ - cz);
            gf.setLocationAndAngles(cx, this.posY + yoff, cz, this.rotationYaw, 0.0f);
            gf.setPosition(cx, this.posY + yoff, cz);
            this.worldObj.playSoundAtEntity(this, "random.fuse", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
            this.worldObj.spawnEntityInWorld(gf);
            for (int i = 0; i < 9; ++i) {
                final float r1 = 5.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                final float r2 = 3.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                final float r3 = 5.0f * (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat());
                bf = new BetterFireball(this.worldObj, this, e.posX - cx + r1, e.posY + e.height / 2.0f - (this.posY + yoff) + r2, e.posZ - cz + r3);
                bf.setLocationAndAngles(cx, this.posY + yoff, cz, this.rotationYaw, 0.0f);
                bf.setPosition(cx, this.posY + yoff, cz);
                if (this.worldObj.rand.nextInt(2) == 1) {
                    bf.setReallyBig();
                }
                else {
                    bf.setBig();
                }
                this.worldObj.playSoundAtEntity(this, "random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
                this.worldObj.spawnEntityInWorld(bf);
            }
            --this.stream_count;
        }
    }
    
    public boolean attackEntityAsMob(final Entity par1Entity) {
        if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            final float s = par1Entity.height * par1Entity.width;
            if (s > 30.0f && !MyUtils.isRoyalty(par1Entity) && !(par1Entity instanceof Godzilla) && !(par1Entity instanceof GodzillaHead) && !(par1Entity instanceof PitchBlack) && !(par1Entity instanceof Kraken)) {
                final EntityLivingBase e = (EntityLivingBase)par1Entity;
                e.setHealth(e.getHealth() / 2.0f);
                if (e.height == 50.0f && e.width == 15.0f) {
                    e.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue((e.getMaxHealth() <= this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue()) ? 0.0 : (e.getMaxHealth() - this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue()));
                    e.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(this).setDamageBypassesArmor().setDamageIsAbsolute(), 40.0f);
                    e.addPotionEffect(new PotionEffect(ClientProxy.death.id, Integer.MAX_VALUE, 19));
                }
                e.attackEntityFrom(DamageSource.causeMobDamage(this), OreSpawnMain.Godzilla_stats.attack * 10.0f);
                this.large_unknown_detected = 1;
            }
        }
        if (par1Entity != null && par1Entity instanceof EntityDragon) {
            final EntityDragon dr = (EntityDragon)par1Entity;
            DamageSource var21 = null;
            var21 = DamageSource.setExplosionSource(null);
            var21.setExplosion();
            if (this.worldObj.rand.nextInt(6) == 1) {
                dr.attackEntityFromPart(dr.dragonPartHead, var21, (float)OreSpawnMain.Godzilla_stats.attack);
            }
            else {
                dr.attackEntityFromPart(dr.dragonPartBody, var21, (float)OreSpawnMain.Godzilla_stats.attack);
            }
        }
        if (super.attackEntityAsMob(par1Entity)) {
            if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
                par1Entity.hurtResistantTime = 0;
                final double ks = 3.2;
                double inair = 0.3;
                final float f3 = (float)Math.atan2(par1Entity.posZ - this.posZ, par1Entity.posX - this.posX);
                if (par1Entity.isDead || par1Entity instanceof EntityPlayer) {
                    inair *= 2.0;
                }
                par1Entity.addVelocity(Math.cos(f3) * ks, inair, Math.sin(f3) * ks);
            }
            return true;
        }
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource source, float par2) {
        if (ForgeHooks.onLivingAttack(this, source, par2)) {
            return false;
        }
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (this.worldObj.isRemote) {
            return false;
        }
        this.entityAge = 0;
        if (this.getHealth() <= 0.0f) {
            return false;
        }
        if (source.isFireDamage() && this.isPotionActive(Potion.fireResistance)) {
            return false;
        }
        if ((source == DamageSource.anvil || source == DamageSource.fallingBlock) && this.getEquipmentInSlot(4) != null) {
            this.getEquipmentInSlot(4).damageItem((int)(par2 * 4.0f + this.rand.nextFloat() * par2 * 2.0f), this);
            par2 *= 0.75f;
        }
        this.limbSwingAmount = 1.5f;
        boolean flag = true;
        if (this.hurtResistantTime > this.maxHurtResistantTime / 2.0f) {
            if (par2 <= this.lastDamage) {
                return false;
            }
            this.damageEntity(source, par2 - this.lastDamage);
            this.lastDamage = par2;
            flag = false;
        }
        else {
            this.lastDamage = par2;
            this.prevHealth = this.getHealth();
            this.hurtResistantTime = this.maxHurtResistantTime;
            this.damageEntity(source, par2);
            final int n = 10;
            this.maxHurtTime = n;
            this.hurtTime = n;
            if (this.getHealth() <= this.getMaxHealth() / 50.0f) {
                this.preventMeltDown += 20;
            }
        }
        this.attackedAtYaw = 0.0f;
        final Entity entity = source.getEntity();
        if (entity != null) {
            if (entity instanceof EntityLivingBase) {
                this.setRevengeTarget((EntityLivingBase)entity);
            }
            if (entity instanceof EntityPlayer) {
                this.recentlyHit = 100;
                this.attackingPlayer = (EntityPlayer)entity;
            }
            else if (entity instanceof EntityTameable) {
                final EntityTameable entitywolf = (EntityTameable)entity;
                if (entitywolf.isTamed()) {
                    this.recentlyHit = 100;
                    this.attackingPlayer = null;
                }
            }
        }
        if (flag) {
            this.worldObj.setEntityState(this, (byte)2);
            if (source != DamageSource.drown) {
                this.setBeenAttacked();
            }
            if (entity != null) {
                double d1;
                double d2;
                for (d1 = entity.posX - this.posX, d2 = entity.posZ - this.posZ; d1 * d1 + d2 * d2 < 1.0E-4; d1 = (Math.random() - Math.random()) * 0.01, d2 = (Math.random() - Math.random()) * 0.01) {}
                this.attackedAtYaw = (float)(Math.atan2(d2, d1) * 180.0 / 3.141592653589793) - this.rotationYaw;
                this.knockBack(entity, par2, d1, d2);
            }
            else {
                this.attackedAtYaw = (float)((int)(Math.random() * 2.0) * 180);
            }
        }
        if (this.getHealth() <= 0.0f) {
            final String s = this.getDeathSound();
            if (flag && s != null) {
                this.playSound(s, this.getSoundVolume(), this.getSoundPitch());
            }
            this.onDeath(source);
        }
        else {
            final String s = this.getHurtSound();
            if (flag && s != null) {
                this.playSound(s, this.getSoundVolume(), this.getSoundPitch());
            }
        }
        return true;
    }
    
    public void onStruckByLightning(final EntityLightningBolt par1EntityLightningBolt) {
    }
    
    private void doLightningAttack(final EntityLivingBase e) {
        if (e == null) {
            return;
        }
        final float var2 = 600.0f;
        e.attackEntityFrom(DamageSource.causeMobDamage(this), var2);
        e.attackEntityFrom(DamageSourceExtra.lightningBolt, var2 / 5.0f);
        e.attackEntityFrom(DamageSource.causeIndirectMagicDamage(this, this), var2 / 10.0f);
        e.setFire(5);
        for (int var3 = 0; var3 < 20; ++var3) {
            this.worldObj.spawnParticle("smoke", e.posX + this.rand.nextFloat() - this.rand.nextFloat(), e.posY + this.rand.nextFloat() - this.rand.nextFloat(), e.posZ + this.rand.nextFloat(), 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("largesmoke", e.posX + this.rand.nextFloat() - this.rand.nextFloat(), e.posY + this.rand.nextFloat() - this.rand.nextFloat(), e.posZ + this.rand.nextFloat() - this.rand.nextFloat(), 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("fireworksSpark", e.posX, e.posY, e.posZ, this.worldObj.rand.nextGaussian(), this.worldObj.rand.nextGaussian(), this.worldObj.rand.nextGaussian());
        }
        this.worldObj.playSoundAtEntity(e, "thetitans:funnyExplosion", 2.0f, 1.0f);
        this.worldObj.playSoundAtEntity(e, "random.explode", 0.5f, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.5f);
        if (!this.worldObj.isRemote) {
            this.worldObj.newExplosion(this, e.posX, e.posY, e.posZ, 6.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        }
        this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, e.posX, e.posY + 1.0, e.posZ));
        this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, this.posX, this.posY + 15.0, this.posZ));
    }
    
    protected void dropFewItems(final boolean par1, final int par2) {
        final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
        if (!listp.isEmpty()) {
            for (Object o : listp) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityPlayer) {
                    ((EntityPlayer) entity).triggerAchievement(TitansAchievments.tomoyuki1994Revenge);
                }
            }
        }
        for (int x = 0; x < 8; ++x) {
            final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 2.0, this.posZ);
            entitylargefireball.setPosition(this.posX, this.posY + 2.0, this.posZ);
            ++entitylargefireball.motionY;
            entitylargefireball.setXPCount(24000);
            this.worldObj.spawnEntityInWorld(entitylargefireball);
        }
        this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
        this.dropItemRand(Item.getItemFromBlock(TitanBlocks.withrenium_block), 64);
        ItemStack is = null;
        this.dropItemRand(Items.item_frame, 1);
        for (int var5 = 10 + this.worldObj.rand.nextInt(10), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(OreSpawnMain.MyGodzillaScale, 10);
        }
        for (int var5 = 20 + this.worldObj.rand.nextInt(30), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Item.getItemFromBlock(Blocks.fire), 10);
        }
        for (int var5 = 30 + this.worldObj.rand.nextInt(30), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Items.cooked_beef, 64);
        }
        for (int var5 = 10 + this.worldObj.rand.nextInt(10), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Items.bone, 10);
        }
        for (int var5 = 20 + this.worldObj.rand.nextInt(20), var6 = 0; var6 < var5; ++var6) {
            this.dropItemRand(Items.blaze_powder, 10);
        }
        for (int j = 50 + this.worldObj.rand.nextInt(50), var7 = 0; var7 < j; ++var7) {
            final int var8 = this.worldObj.rand.nextInt(80);
            switch (var8) {
                case 0: {
                    is = this.dropItemRand(OreSpawnMain.MyUltimateSword, 1);
                    break;
                }
                case 1: {
                    is = this.dropItemRand(Items.diamond, 1);
                    break;
                }
                case 2: {
                    is = this.dropItemRand(Item.getItemFromBlock(Blocks.diamond_block), 1);
                    break;
                }
                case 3: {
                    is = this.dropItemRand(Items.diamond_sword, 1);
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
                    is = this.dropItemRand(Items.diamond_shovel, 1);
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
                    is = this.dropItemRand(Items.diamond_pickaxe, 1);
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
                    is = this.dropItemRand(Items.diamond_axe, 1);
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
                    is = this.dropItemRand(Items.diamond_hoe, 1);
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
                    is = this.dropItemRand(Items.diamond_helmet, 1);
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
                    is = this.dropItemRand(Items.diamond_chestplate, 1);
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
                    is = this.dropItemRand(Items.diamond_leggings, 1);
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
                    is = this.dropItemRand(Items.diamond_boots, 1);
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
                    is = this.dropItemRand(OreSpawnMain.MyUltimateBow, 1);
                    break;
                }
                case 13: {
                    is = this.dropItemRand(OreSpawnMain.MyUltimateAxe, 1);
                    break;
                }
                case 14: {
                    is = this.dropItemRand(Items.iron_ingot, 1);
                    break;
                }
                case 15: {
                    is = this.dropItemRand(OreSpawnMain.MyUltimatePickaxe, 1);
                    break;
                }
                case 16: {
                    is = this.dropItemRand(Items.iron_sword, 1);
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
                    is = this.dropItemRand(Items.iron_shovel, 1);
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
                    is = this.dropItemRand(Items.iron_pickaxe, 1);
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
                    is = this.dropItemRand(Items.iron_axe, 1);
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
                    is = this.dropItemRand(Items.iron_hoe, 1);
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
                    is = this.dropItemRand(Items.iron_helmet, 1);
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
                    is = this.dropItemRand(Items.iron_chestplate, 1);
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
                    is = this.dropItemRand(Items.iron_leggings, 1);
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
                    is = this.dropItemRand(Items.iron_boots, 1);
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
                    is = this.dropItemRand(OreSpawnMain.MyUltimateShovel, 1);
                    break;
                }
                case 26: {
                    this.dropItemRand(Item.getItemFromBlock(Blocks.iron_block), 1);
                    break;
                }
                case 27: {
                    is = this.dropItemRand(Items.gold_nugget, 1);
                    break;
                }
                case 28: {
                    is = this.dropItemRand(Items.gold_ingot, 1);
                    break;
                }
                case 29: {
                    is = this.dropItemRand(Items.golden_carrot, 1);
                    break;
                }
                case 30: {
                    is = this.dropItemRand(Items.golden_sword, 1);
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
                    is = this.dropItemRand(Items.golden_shovel, 1);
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
                    is = this.dropItemRand(Items.golden_pickaxe, 1);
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
                    is = this.dropItemRand(Items.golden_axe, 1);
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
                    is = this.dropItemRand(Items.golden_hoe, 1);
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
                    is = this.dropItemRand(Items.golden_helmet, 1);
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
                    is = this.dropItemRand(Items.golden_chestplate, 1);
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
                    is = this.dropItemRand(Items.golden_leggings, 1);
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
                    is = this.dropItemRand(Items.golden_boots, 1);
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
                    this.dropItemRand(Items.golden_apple, 1);
                    break;
                }
                case 40: {
                    this.dropItemRand(Item.getItemFromBlock(Blocks.gold_block), 1);
                    break;
                }
                case 41: {
                    EntityItem var9 = null;
                    is = new ItemStack(Items.golden_apple, 1, 1);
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
                    is = this.dropItemRand(Item.getItemFromBlock(OreSpawnMain.MyBlockAmethystBlock), 1);
                    break;
                }
                case 53: {
                    is = this.dropItemRand(OreSpawnMain.AmethystHelmet, 1);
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
                case 54: {
                    is = this.dropItemRand(OreSpawnMain.AmethystBody, 1);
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
                case 55: {
                    is = this.dropItemRand(OreSpawnMain.AmethystLegs, 1);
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
                case 56: {
                    is = this.dropItemRand(OreSpawnMain.AmethystBoots, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.featherFalling, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 57: {
                    is = this.dropItemRand(OreSpawnMain.RubyHelmet, 1);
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
                case 58: {
                    is = this.dropItemRand(OreSpawnMain.RubyBody, 1);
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
                case 59: {
                    is = this.dropItemRand(OreSpawnMain.RubyLegs, 1);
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
                case 60: {
                    is = this.dropItemRand(OreSpawnMain.RubyBoots, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.featherFalling, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 61: {
                    is = this.dropItemRand(OreSpawnMain.MyRubySword, 1);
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
                case 62: {
                    is = this.dropItemRand(OreSpawnMain.MyRubyShovel, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 63: {
                    is = this.dropItemRand(OreSpawnMain.MyRubyPickaxe, 1);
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
                case 64: {
                    is = this.dropItemRand(OreSpawnMain.MyRubyAxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 65: {
                    is = this.dropItemRand(OreSpawnMain.MyRubyHoe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 66: {
                    is = this.dropItemRand(Item.getItemFromBlock(OreSpawnMain.MyBlockRubyBlock), 1);
                    break;
                }
                case 67: {
                    is = this.dropItemRand(OreSpawnMain.UltimateHelmet, 1);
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
                case 68: {
                    is = this.dropItemRand(OreSpawnMain.UltimateBody, 1);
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
                case 69: {
                    is = this.dropItemRand(OreSpawnMain.UltimateLegs, 1);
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
                case 70: {
                    is = this.dropItemRand(OreSpawnMain.UltimateBoots, 1);
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.featherFalling, 5 + this.worldObj.rand.nextInt(5));
                    }
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                        break;
                    }
                    break;
                }
                case 71: {
                    is = this.dropItemRand(OreSpawnMain.MyUltimateShovel, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 73: {
                    is = this.dropItemRand(OreSpawnMain.MyUltimatePickaxe, 1);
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
                case 74: {
                    is = this.dropItemRand(OreSpawnMain.MyUltimateAxe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
                case 75: {
                    is = this.dropItemRand(OreSpawnMain.MyUltimateHoe, 1);
                    if (this.worldObj.rand.nextInt(2) == 1) {
                        is.addEnchantment(Enchantment.unbreaking, 2 + this.worldObj.rand.nextInt(4));
                    }
                    if (this.worldObj.rand.nextInt(6) == 1) {
                        is.addEnchantment(Enchantment.efficiency, 1 + this.worldObj.rand.nextInt(5));
                        break;
                    }
                    break;
                }
            }
        }
    }
}
