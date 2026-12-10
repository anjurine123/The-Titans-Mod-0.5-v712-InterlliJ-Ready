// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.util.Vec3;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.util.DamageSource;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.EntityList;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.minion.EntityBlazeMinion;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.world.World;

public class EntityBlazeTitan extends EntityTitan implements ITitanHitbox
{
    private float heightOffset;
    private int heightOffsetUpdateTime;
    public boolean shouldBurn;
    public final EntityTitanPart head;
    public final EntityTitanPart[] rods;
    
    public EntityBlazeTitan(final World worldIn) {
        super(worldIn);
        this.heightOffset = 32.0f;
        this.rods = new EntityTitanPart[12];
        this.head = new EntityTitanPart(worldIn, this, "head", 8.0f, 8.0f);
        this.rods[0] = new EntityTitanPart(worldIn, this, "rod1", 2.0f, 8.0f);
        this.rods[1] = new EntityTitanPart(worldIn, this, "rod2", 2.0f, 8.0f);
        this.rods[2] = new EntityTitanPart(worldIn, this, "rod3", 2.0f, 8.0f);
        this.rods[3] = new EntityTitanPart(worldIn, this, "rod4", 2.0f, 8.0f);
        this.rods[4] = new EntityTitanPart(worldIn, this, "rod5", 2.0f, 8.0f);
        this.rods[5] = new EntityTitanPart(worldIn, this, "rod6", 2.0f, 8.0f);
        this.rods[6] = new EntityTitanPart(worldIn, this, "rod7", 2.0f, 8.0f);
        this.rods[7] = new EntityTitanPart(worldIn, this, "rod8", 2.0f, 8.0f);
        this.rods[8] = new EntityTitanPart(worldIn, this, "rod9", 2.0f, 8.0f);
        this.rods[9] = new EntityTitanPart(worldIn, this, "rod10", 2.0f, 8.0f);
        this.rods[10] = new EntityTitanPart(worldIn, this, "rod11", 2.0f, 8.0f);
        this.rods[11] = new EntityTitanPart(worldIn, this, "rod12", 2.0f, 8.0f);
        this.partArray.add(this.head);
        this.partArray.add(this.rods[0]);
        this.partArray.add(this.rods[1]);
        this.partArray.add(this.rods[2]);
        this.partArray.add(this.rods[3]);
        this.partArray.add(this.rods[4]);
        this.partArray.add(this.rods[5]);
        this.partArray.add(this.rods[6]);
        this.partArray.add(this.rods[7]);
        this.partArray.add(this.rods[8]);
        this.partArray.add(this.rods[9]);
        this.partArray.add(this.rods[10]);
        this.partArray.add(this.rods[11]);
        this.shouldParticlesBeUpward = true;
        this.setSize(this.getAreaMP(0.5f), this.getAreaMP(0.5f));
        this.experienceValue = 50000;
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityBlazeMinion.class, EntityBlazeTitan.class }));
        this.worldObj.spawnEntityInWorld(this.head);
        this.worldObj.spawnEntityInWorld(this.rods[0]);
        this.worldObj.spawnEntityInWorld(this.rods[1]);
        this.worldObj.spawnEntityInWorld(this.rods[2]);
        this.worldObj.spawnEntityInWorld(this.rods[3]);
        this.worldObj.spawnEntityInWorld(this.rods[4]);
        this.worldObj.spawnEntityInWorld(this.rods[5]);
        this.worldObj.spawnEntityInWorld(this.rods[6]);
        this.worldObj.spawnEntityInWorld(this.rods[7]);
        this.worldObj.spawnEntityInWorld(this.rods[8]);
        this.worldObj.spawnEntityInWorld(this.rods[9]);
        this.worldObj.spawnEntityInWorld(this.rods[10]);
        this.worldObj.spawnEntityInWorld(this.rods[11]);
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted > 5) {
            this.setSize(this.getAreaMP(0.5f), this.getAreaMP(0.5f));
            final EntityTitanPart head = this.head;
            final EntityTitanPart head2 = this.head;
            final float height = this.height;
            head2.width = height;
            head.height = height;
            for (int f = 0; f < 12; ++f) {
                this.rods[f].height = this.height;
                this.rods[f].width = this.width * 0.25f;
            }
            final float f2 = this.renderYawOffset * 3.1415927f / 180.0f;
            float f3 = this.ticksExisted * 3.1415927f * 0.008f + 0.15f;
            for (int i = 0; i < 4; ++i) {
                this.rods[i].setLocationAndAngles(this.posX - MathHelper.cos(f3 + f2) * (0.625f * this.getTitanSizeMultiplier()), this.posY - 0.25f * this.getTitanSizeMultiplier(), this.posZ - MathHelper.sin(f3 + f2) * (0.625f * this.getTitanSizeMultiplier()), 0.0f, 0.0f);
                f3 += 1.5f;
            }
            f3 = 0.7853982f + this.ticksExisted * 3.1415927f * -0.005f - 1.4f;
            for (int i = 4; i < 8; ++i) {
                this.rods[i].setLocationAndAngles(this.posX - MathHelper.cos(f3 + f2) * (0.4375f * this.getTitanSizeMultiplier()), this.posY - 0.625f * this.getTitanSizeMultiplier(), this.posZ - MathHelper.sin(f3 + f2) * (0.4375f * this.getTitanSizeMultiplier()), 0.0f, 0.0f);
                f3 += 1.5f;
            }
            f3 = 0.47123894f + this.ticksExisted * 3.1415927f * 0.003f - 0.8f;
            for (int i = 8; i < 12; ++i) {
                this.rods[i].setLocationAndAngles(this.posX - MathHelper.cos(f3 + f2) * (0.25f * this.getTitanSizeMultiplier()), this.posY - 1.0625f * this.getTitanSizeMultiplier(), this.posZ - MathHelper.sin(f3 + f2) * (0.25f * this.getTitanSizeMultiplier()), 0.0f, 0.0f);
                f3 += 1.5f;
            }
            this.head.setLocationAndAngles(this.posX, this.posY, this.posZ, 0.0f, 0.0f);
            for (int u = 0; u < this.getParticleCount(); ++u) {
                for (EntityTitanPart rod : this.rods) {
                    this.worldObj.spawnParticle(this.getParticles(), rod.posX + (this.rand.nextDouble() - 0.5) * rod.width, rod.posY + this.rand.nextDouble() * rod.height, rod.posZ + (this.rand.nextDouble() - 0.5) * rod.width, 0.0, 0.0, 0.0);
                }
            }
        }
        super.onHitboxUpdate();
    }
    
    @Override
    protected void applyEntityAI() {
        this.tasks.addTask(4, new AIFireballAttack());
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.BlazeTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 20.0;
    }
    
    public float getEyeHeight() {
        return 0.5f * this.height;
    }
    
    @Override
    public boolean isArmored() {
        return this.getTitanHealthD() <= this.getTitanMaxHealthD() / 8.0;
    }
    
    @Override
    protected void fall(final float p_70069_1_) {
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.rods[0].getClass() && p_70686_1_ != this.rods[1].getClass() && p_70686_1_ != this.rods[2].getClass() && p_70686_1_ != this.rods[3].getClass() && p_70686_1_ != this.rods[4].getClass() && p_70686_1_ != this.rods[5].getClass() && p_70686_1_ != this.rods[6].getClass() && p_70686_1_ != this.rods[7].getClass() && p_70686_1_ != this.rods[8].getClass() && p_70686_1_ != this.rods[9].getClass() && p_70686_1_ != this.rods[10].getClass() && p_70686_1_ != this.rods[11].getClass() && p_70686_1_ != EntityTitanFireball.class && p_70686_1_ != EntityBlazeMinion.class && p_70686_1_ != EntityBlazeTitan.class;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(250) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && super.getCanSpawnHere();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.BlazeTitanMinionSpawnrate;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte) 0);
    }
    
    @Override
    public int getParticleCount() {
        return 40;
    }
    
    @Override
    public String getParticles() {
        if (this.rand.nextInt(this.isWet() ? 2 : 6) == 0) {
            return "explode";
        }
        return "largesmoke";
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.AVERAGE;
    }
    
    protected String getLivingSound() {
        return "thetitans:titanBlazeBreathe";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanBlazeGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanBlazeDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    @Override
    public double getSpeed() {
        return 0.75 + this.getExtraPower() * 0.001;
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    @Override
    public void onLivingUpdate() {
        switch (this.getTitanVariant()) {
            case 0: {
                this.enactEffectAura(3, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()).offset(0.0, -8.0, 0.0));
                break;
            }
            case 3: {
                this.enactEffectAura(5, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()).offset(0.0, -8.0, 0.0));
                break;
            }
            case 4: {
                this.enactEffectAura(4, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()));
                break;
            }
        }
        if (this.getWaiting()) {
            final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 24.0);
            if (player != null && EventData.isTitanMode(this.worldObj)) {
                this.setWaiting(false);
                player.triggerAchievement(TitansAchievments.locateTitan);
            }
        }
        this.isAirBorne = true;
        this.onGround = false;
        if (this.worldObj.isRemote && this.deathTicks < this.getThreashHold()) {
            for (int i = 0; i < this.getParticleCount(); ++i) {
                this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY - this.getTitanSizeMultiplier() + this.rand.nextDouble() * this.getTitanSizeMultiplier(), this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
            }
            if (this.rand.nextInt(20) == 0) {
                for (int i = 0; i < 2; ++i) {
                    this.worldObj.spawnParticle("flame", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY - this.getTitanSizeMultiplier() + this.rand.nextDouble() * this.getTitanSizeMultiplier(), this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
                }
            }
        }
        for (int i = 0; i < 8; ++i) {
            final double d0 = this.posX + (this.rand.nextFloat() * this.getAreaMP(0.5f) - this.getAreaMP(0.25f));
            final double d2 = this.posY + (this.rand.nextFloat() * this.getAreaMP(1.75f) - this.height);
            final double d3 = this.posZ + (this.rand.nextFloat() * this.getAreaMP(0.5f) - this.getAreaMP(0.25f));
            if ((!this.worldObj.isRemote && (this.worldObj.getBlock((int)d0, (int)d2 + (int)this.getEyeHeight(), (int)d3).isOpaqueCube() || this.worldObj.getBlock((int)d0, (int)d2 + (int)this.getEyeHeight(), (int)d3).getMaterial().isLiquid())) || this.posY - this.getAreaMP(1.25f) <= 0.0) {
                this.setPosition(this.posX, this.posY + 0.1, this.posZ);
            }
        }
        for (int in = 0; in < 1000; ++in) {
            final double d0 = this.posX + (this.rand.nextFloat() * this.getAreaMP(0.5f) - this.getAreaMP(0.25f));
            final double d2 = this.posY + (this.rand.nextFloat() * this.getAreaMP(1.75f) - this.height);
            final double d3 = this.posZ + (this.rand.nextFloat() * this.getAreaMP(0.5f) - this.getAreaMP(0.25f));
            if ((!this.worldObj.isRemote && (this.worldObj.getBlock((int)d0, (int)d2, (int)d3).isOpaqueCube() || this.worldObj.getBlock((int)d0, (int)d2, (int)d3).getMaterial().isLiquid())) || this.posY - this.getAreaMP(1.25f) <= 0.0) {
                this.motionY = 0.25;
            }
        }
        if (this.worldObj.isRemote && this.rand.nextInt(48) == 0) {
            this.worldObj.playSound(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5, "fire.fire", 10.0f + this.rand.nextFloat(), this.rand.nextFloat() * 0.3f + 0.2f, false);
        }
        if (this.getAttackTarget() != null && !this.worldObj.isRemote) {
            this.faceEntity(this.getAttackTarget(), 5.0f, 180.0f);
            this.getMoveHelper().setMoveTo(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 20.0);
            if (this.posY < this.getAttackTarget().posY + this.getAreaMP(1.25f)) {
                if (this.motionY < 0.0) {
                    this.motionY = 0.0;
                }
                this.motionY += (0.8 - this.motionY) * 0.8;
            }
        }
        else if (!this.onGround && this.motionY < 0.0) {
            this.motionY *= 0.25;
        }
        super.onLivingUpdate();
    }
    
    @Override
    protected void updateAITasks() {
        --this.heightOffsetUpdateTime;
        if (this.heightOffsetUpdateTime <= 0) {
            this.heightOffsetUpdateTime = 300;
            this.heightOffset = 40.0f + (float)this.rand.nextGaussian() * 16.0f;
        }
        final EntityLivingBase entitylivingbase = this.getAttackTarget();
        if (entitylivingbase != null && entitylivingbase.posY + entitylivingbase.getEyeHeight() > this.posY + this.getEyeHeight() + this.heightOffset) {
            this.motionY += (0.9 - this.motionY) * 0.9;
            this.isAirBorne = true;
        }
        super.updateAITasks();
    }
    
    public void fall(final float distance, final float damageMultiplier) {
    }
    
    protected Item getDropItem() {
        return Items.blaze_rod;
    }
    
    public int getVerticalFaceSpeed() {
        return 180;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 32; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(18000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.blaze_rod));
                itembomb.setItemCount(24 + this.rand.nextInt(24 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.blaze_powder));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 6; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.coal));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.emerald));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.diamond));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 3; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.gold_ingot));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanItems.harcadium));
                itembomb.setItemCount(8 + this.rand.nextInt(8 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            if (this.rand.nextInt(5) == 0) {
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.bedrock));
                    itembomb.setItemCount(1);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
            if (this.rand.nextInt(5) == 0) {
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.bedrock));
                    itembomb.setItemCount(1);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
        }
    }
    
    public boolean func_70845_n() {
        return this.getTitanVariant() == 0 && (this.dataWatcher.getWatchableObjectByte(16) & 0x1) != 0x0;
    }
    
    public void func_70844_e(final boolean p_70844_1_) {
        byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        if (p_70844_1_) {
            b0 |= 0x1;
        }
        else {
            b0 &= 0xFFFFFFFE;
        }
        this.dataWatcher.updateObject(16, b0);
    }
    
    public boolean isBurning() {
        return this.func_70845_n() && this.hurtResistantTime < 20;
    }
    
    @Override
    protected boolean isValidLightLevel() {
        return true;
    }
    
    @Override
    public boolean handleLavaMovement() {
        return false;
    }
    
    protected void collideWithEntity(final Entity p_82167_1_) {
        p_82167_1_.applyEntityCollision((Entity) this);
    }
    
    @Override
    public StatBase getAchievement() {
        return TitansAchievments.blazetitan;
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntityBlazeMinion || source.getEntity() instanceof EntityBlazeTitan) {
            return false;
        }
        if (source.isFireDamage()) {
            this.heal(amount);
            return false;
        }
        return super.attackEntityFrom(source, amount);
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.blaze.death", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(9);
            entitytitan.setSubType(this.getTitanVariant());
        }
    }
    
    @Override
    public boolean attackEntityFromPart(final EntityTitanPart p_70965_1_, final DamageSource source, final float amount) {
        this.func_82195_e(source, amount);
        return true;
    }
    
    protected boolean func_82195_e(final DamageSource p_82195_1_, final float p_82195_2_) {
        return this.attackEntityFrom(p_82195_1_, p_82195_2_);
    }
    
    public World func_82194_d() {
        return this.worldObj;
    }
    
    @Override
    protected String getMinion() {
        return "thetitans.BlazeMinion";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
    
    class AIFireballAttack extends EntityAIBase
    {
        private final EntityBlazeTitan field_179469_a;
        private int field_179467_b;
        private int field_179468_c;
        
        public AIFireballAttack() {
            this.field_179469_a = EntityBlazeTitan.this;
            this.setMutexBits(4);
        }
        
        public boolean shouldExecute() {
            final EntityLivingBase entitylivingbase = this.field_179469_a.getAttackTarget();
            return entitylivingbase != null && entitylivingbase.isEntityAlive();
        }
        
        public void startExecuting() {
            this.field_179467_b = 0;
            if (this.field_179469_a.getTitanVariant() == 0) {
                this.field_179469_a.func_70844_e(true);
            }
        }
        
        public void resetTask() {
            this.field_179469_a.func_70844_e(false);
        }
        
        public void updateTask() {
            --this.field_179468_c;
            final EntityLivingBase entitylivingbase = this.field_179469_a.getAttackTarget();
            final double d0 = this.field_179469_a.getDistanceToEntity(entitylivingbase);
            if (d0 <= this.field_179469_a.getMeleeRange()) {
                if (this.field_179468_c <= 0) {
                    this.field_179468_c = 30;
                }
                if (this.field_179468_c == 18) {
                    final float f = (float)EntityBlazeTitan.this.getAttackValue(4.0);
                    final int i = this.field_179469_a.getKnockbackAmount();
                    this.field_179469_a.attackChoosenEntity(entitylivingbase, f, i);
                }
            }
            else if (d0 > this.field_179469_a.getMeleeRange()) {
                final double d2 = entitylivingbase.posX - this.field_179469_a.posX;
                final double d3 = entitylivingbase.posY - (this.field_179469_a.posY + this.field_179469_a.height * 0.5f);
                final double d4 = entitylivingbase.posZ - this.field_179469_a.posZ;
                if (this.field_179468_c <= 0) {
                    ++this.field_179467_b;
                    if (this.field_179467_b == 1) {
                        this.field_179468_c = (this.field_179469_a.isArmored() ? 10 : (20 + this.field_179469_a.getRNG().nextInt(40)));
                    }
                    else if (this.field_179467_b <= 4) {
                        this.field_179468_c = 6;
                    }
                    else {
                        this.field_179468_c = (this.field_179469_a.isArmored() ? 10 : (20 + this.field_179469_a.getRNG().nextInt(40)));
                        this.field_179467_b = 0;
                    }
                    if (this.field_179467_b > 1) {
                        final float f2 = MathHelper.sqrt_float(MathHelper.sqrt_double(d0)) * 0.75f;
                        this.field_179469_a.playSound("thetitans:titanGhastFireball", 100.0f, 1.1f);
                        for (int j = 0; j < 5; ++j) {
                            final EntityTitanFireball entitylargefireball = new EntityTitanFireball(this.field_179469_a.worldObj, this.field_179469_a, d2 + this.field_179469_a.getRNG().nextGaussian() * f2, d3, d4 + this.field_179469_a.getRNG().nextGaussian() * f2, 2);
                            final double d5 = 10.0;
                            final Vec3 vec3 = this.field_179469_a.getLook(1.0f);
                            entitylargefireball.posX = this.field_179469_a.posX + vec3.xCoord * d5;
                            entitylargefireball.posY = this.field_179469_a.posY + 4.0 + vec3.yCoord * d5;
                            entitylargefireball.posZ = this.field_179469_a.posZ + vec3.zCoord * d5;
                            this.field_179469_a.worldObj.spawnEntityInWorld(entitylargefireball);
                            entitylargefireball.setFireballID(2);
                            if (this.field_179469_a.getRNG().nextInt(50) == 0) {
                                entitylivingbase.attackEntityFrom(DamageSourceExtra.lightningBolt, 49.0f);
                                final float f3 = (float)EntityBlazeTitan.this.getAttackValue(4.0);
                                final int i2 = EntityBlazeTitan.this.getKnockbackAmount();
                                EntityBlazeTitan.this.attackChoosenEntity(entitylivingbase, f3, i2);
                                this.field_179469_a.worldObj.addWeatherEffect(new EntityGammaLightning(this.field_179469_a.worldObj, this.field_179469_a.posX, this.field_179469_a.posY + this.field_179469_a.getEyeHeight(), this.field_179469_a.posZ, 1.0f, 0.8f, 0.0f));
                                this.field_179469_a.worldObj.addWeatherEffect(new EntityGammaLightning(this.field_179469_a.worldObj, entitylivingbase.posX, entitylivingbase.posY, entitylivingbase.posZ, 1.0f, 0.8f, 0.0f));
                            }
                        }
                    }
                }
            }
            else {
                this.field_179469_a.getNavigator().clearPathEntity();
            }
            super.updateTask();
        }
    }
}
