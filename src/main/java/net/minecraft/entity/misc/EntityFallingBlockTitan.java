// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.DamageSource;

import java.util.ArrayList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.BlockFalling;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.entity.item.EntityFallingBlock;

public class EntityFallingBlockTitan extends EntityFallingBlock
{
    private Block field_145811_e;
    public int field_145814_a;
    public int field_145812_b;
    public boolean field_145813_c;
    private boolean field_145808_f;
    private boolean field_145809_g;
    private int field_145815_h;
    private float field_145816_i;
    public NBTTagCompound field_145810_d;
    
    public EntityFallingBlockTitan(final World p_i1706_1_) {
        super(p_i1706_1_);
        this.field_145813_c = true;
        this.field_145815_h = 40;
        this.field_145816_i = 2.0f;
    }
    
    public EntityFallingBlockTitan(final World p_i45318_1_, final double p_i45318_2_, final double p_i45318_4_, final double p_i45318_6_, final Block p_i45318_8_) {
        this(p_i45318_1_, p_i45318_2_, p_i45318_4_, p_i45318_6_, p_i45318_8_, 0);
    }
    
    public EntityFallingBlockTitan(final World p_i45319_1_, final double p_i45319_2_, final double p_i45319_4_, final double p_i45319_6_, final Block p_i45319_8_, final int p_i45319_9_) {
        super(p_i45319_1_);
        this.field_145813_c = true;
        this.field_145815_h = 40;
        this.field_145816_i = 2.0f;
        this.field_145811_e = p_i45319_8_;
        this.field_145814_a = p_i45319_9_;
        this.preventEntitySpawning = true;
        this.setSize(0.98f, 0.98f);
        this.yOffset = this.height / 2.0f;
        this.setPosition(p_i45319_2_, p_i45319_4_, p_i45319_6_);
        this.prevPosX = p_i45319_2_;
        this.prevPosY = p_i45319_4_;
        this.prevPosZ = p_i45319_6_;
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    protected void entityInit() {
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public void onUpdate() {
        this.field_145809_g = true;
        this.ignoreFrustumCheck = false;
        if (this.field_145811_e.getMaterial() == Material.air) {
            this.field_145811_e = Blocks.sand;
        }
        else {
            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
            ++this.field_145812_b;
            this.motionY -= 0.03999999910593033;
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.9800000190734863;
            this.motionY *= 0.9800000190734863;
            this.motionZ *= 0.9800000190734863;
            if (this.field_145812_b > 10) {
                final int i = MathHelper.floor_double(this.posX);
                final int j = MathHelper.floor_double(this.posY);
                final int k = MathHelper.floor_double(this.posZ);
                if (this.onGround || this.posY < 1.0) {
                    this.motionX *= 0.699999988079071;
                    this.motionZ *= 0.699999988079071;
                    this.motionY *= -0.5;
                    if (this.worldObj.getBlock(i, j, k) != Blocks.piston_extension) {
                        if (this.worldObj.getClosestPlayerToEntity(this, 32.0) != null) {
                            this.playSound("thetitans:titanPress", 2.0f, 1.0f + this.rand.nextFloat() * 0.25f);
                        }
                        this.setDead();
                        if (!this.field_145808_f && (this.worldObj.canPlaceEntityOnSide(this.field_145811_e, i, j, k, true, 1, null, null) || this.posY < 1.0) && !BlockFalling.func_149831_e(this.worldObj, i, j - 1, k) && this.worldObj.setBlock(i, j, k, this.field_145811_e, this.field_145814_a, 3)) {
                            if (this.field_145811_e instanceof BlockFalling) {
                                ((BlockFalling)this.field_145811_e).func_149828_a(this.worldObj, i, j, k, this.field_145814_a);
                            }
                            if (this.field_145810_d != null && this.field_145811_e instanceof ITileEntityProvider) {
                                final TileEntity tileentity = this.worldObj.getTileEntity(i, j, k);
                                if (tileentity != null) {
                                    final NBTTagCompound nbttagcompound = new NBTTagCompound();
                                    tileentity.writeToNBT(nbttagcompound);
                                    for (final Object s : this.field_145810_d.func_150296_c()) {
                                        final NBTBase nbtbase = this.field_145810_d.getTag((String) s);
                                        if (!s.equals("x") && !s.equals("y") && !s.equals("z")) {
                                            nbttagcompound.setTag((String) s, nbtbase.copy());
                                        }
                                    }
                                    tileentity.readFromNBT(nbttagcompound);
                                    tileentity.markDirty();
                                }
                            }
                        }
                        else if (this.field_145813_c && this.field_145808_f) {
                            this.entityDropItem(new ItemStack(this.field_145811_e, 1, this.field_145811_e.damageDropped(this.field_145814_a)), 0.0f);
                        }
                    }
                }
                else if (j < 1 || j > 256 || this.field_145812_b > 1000) {
                    this.entityDropItem(new ItemStack(this.field_145811_e, 1, this.field_145811_e.damageDropped(this.field_145814_a)), 0.0f);
                    this.fall((float)this.field_145812_b);
                    this.setDead();
                }
            }
        }
    }
    
    protected void fall(final float p_70069_1_) {
        if (this.field_145809_g) {
            final int i = MathHelper.ceiling_float_int(p_70069_1_ - 1.0f);
            if (i > 0) {
                final ArrayList<Entity> arraylist = new ArrayList<Entity>(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(1.0, 1.0, 1.0)));
                final boolean flag = this.field_145811_e == Blocks.anvil;
                final DamageSource damagesource = flag ? DamageSource.anvil : DamageSource.fallingBlock;
                for (final Entity entity : arraylist) {
                    entity.hurtResistantTime = 0;
                    if (!entity.noClip) {
                        entity.attackEntityFrom(damagesource, Math.min((float)MathHelper.floor_float(i * this.field_145816_i), this.field_145815_h * 10.0f));
                    }
                    if (this.field_145811_e == Blocks.fire) {
                        entity.setFire(20);
                    }
                }
                if (flag && this.rand.nextFloat() < 0.05000000074505806 + i * 0.05) {
                    int j = this.field_145814_a >> 2;
                    final int k = this.field_145814_a & 0x3;
                    if (++j > 2) {
                        this.field_145808_f = true;
                    }
                    else {
                        this.field_145814_a = (k | j << 2);
                    }
                }
            }
        }
    }
    
    protected void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        p_70014_1_.setByte("Tile", (byte)Block.getIdFromBlock(this.field_145811_e));
        p_70014_1_.setInteger("TileID", Block.getIdFromBlock(this.field_145811_e));
        p_70014_1_.setByte("Data", (byte)this.field_145814_a);
        p_70014_1_.setByte("Time", (byte)this.field_145812_b);
        p_70014_1_.setBoolean("DropItem", this.field_145813_c);
        p_70014_1_.setBoolean("HurtEntities", this.field_145809_g);
        p_70014_1_.setFloat("FallHurtAmount", this.field_145816_i);
        p_70014_1_.setInteger("FallHurtMax", this.field_145815_h);
        if (this.field_145810_d != null) {
            p_70014_1_.setTag("TileEntityData", this.field_145810_d);
        }
    }
    
    protected void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        if (p_70037_1_.hasKey("TileID", 99)) {
            this.field_145811_e = Block.getBlockById(p_70037_1_.getInteger("TileID"));
        }
        else {
            this.field_145811_e = Block.getBlockById(p_70037_1_.getByte("Tile") & 0xFF);
        }
        this.field_145814_a = (p_70037_1_.getByte("Data") & 0xFF);
        this.field_145812_b = (p_70037_1_.getByte("Time") & 0xFF);
        if (p_70037_1_.hasKey("HurtEntities", 99)) {
            this.field_145809_g = p_70037_1_.getBoolean("HurtEntities");
            this.field_145816_i = p_70037_1_.getFloat("FallHurtAmount");
            this.field_145815_h = p_70037_1_.getInteger("FallHurtMax");
        }
        else if (this.field_145811_e == Blocks.anvil) {
            this.field_145809_g = true;
        }
        if (p_70037_1_.hasKey("DropItem", 99)) {
            this.field_145813_c = p_70037_1_.getBoolean("DropItem");
        }
        if (p_70037_1_.hasKey("TileEntityData", 10)) {
            this.field_145810_d = p_70037_1_.getCompoundTag("TileEntityData");
        }
        if (this.field_145811_e.getMaterial() == Material.air) {
            this.field_145811_e = Blocks.sand;
        }
    }
    
    public void func_145806_a(final boolean p_145806_1_) {
        this.field_145809_g = p_145806_1_;
    }
    
    public void addEntityCrashInfo(final CrashReportCategory p_85029_1_) {
        super.addEntityCrashInfo(p_85029_1_);
        p_85029_1_.addCrashSection("Immitating block ID", Block.getIdFromBlock(this.field_145811_e));
        p_85029_1_.addCrashSection("Immitating block data", this.field_145814_a);
    }
    
    @SideOnly(Side.CLIENT)
    public float getShadowSize() {
        return 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public World func_145807_e() {
        return this.worldObj;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderOnFire() {
        return false;
    }
    
    public Block func_145805_f() {
        return this.field_145811_e;
    }
    
    public boolean isClient() {
        return this.worldObj.isRemote;
    }
    
    public boolean isServer() {
        return !this.worldObj.isRemote;
    }
}
