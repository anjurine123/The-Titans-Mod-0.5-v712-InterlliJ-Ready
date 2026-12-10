// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import java.util.List;
import net.minecraft.entity.projectile.EntityHomingWitherSkull;
import net.minecraft.util.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityChaff extends Entity
{
    public int lifespan;
    
    public EntityChaff(final World worldIn) {
        super(worldIn);
        this.setSize(1.0f, 1.0f);
        this.preventEntitySpawning = true;
    }
    
    protected void entityInit() {
        this.dataWatcher.addObject(8, this.lifespan);
    }
    
    protected void readEntityFromNBT(final NBTTagCompound tagCompund) {
    }
    
    protected void writeEntityToNBT(final NBTTagCompound tagCompound) {
    }
    
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.dataWatcher.updateObject(8, this.lifespan);
        MathHelper.floor_double(this.posX);
        MathHelper.floor_double(this.posY);
        MathHelper.floor_double(this.posZ);
        final float f = (this.rand.nextFloat() - 0.5f) * 16.0f;
        final float f2 = (this.rand.nextFloat() - 0.5f) * 16.0f;
        final float f3 = (this.rand.nextFloat() - 0.5f) * 16.0f;
        this.worldObj.spawnParticle("smoke", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        this.worldObj.spawnParticle("explode", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        ++this.lifespan;
        if (this.lifespan == 1) {
            this.playSound("thetitans:chaffDeployment", 5.0f, 1.0f);
        }
        if (this.lifespan == 300) {
            this.setDead();
        }
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(24.0, 24.0, 24.0));
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity instanceof EntityHomingWitherSkull) {
                    ((EntityHomingWitherSkull) entity).assginedEntity = null;
                }
            }
        }
    }
    
    protected void collideWithNearbyEntities() {
    }
}
