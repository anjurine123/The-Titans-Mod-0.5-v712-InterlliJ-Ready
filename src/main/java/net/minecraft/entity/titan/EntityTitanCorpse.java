// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.util.StatCollector;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityTitanCorpse extends Entity
{
    public EntityTitanCorpse(final World worldIn) {
        super(worldIn);
        this.setSize(1.0f, 1.0f);
        this.preventEntitySpawning = true;
    }
    
    protected void entityInit() {
        this.dataWatcher.addObject(14, 0);
        this.dataWatcher.addObject(16, 0);
    }
    
    protected void readEntityFromNBT(final NBTTagCompound tagCompund) {
    }
    
    protected void writeEntityToNBT(final NBTTagCompound tagCompound) {
    }
    
    public int getCorpseType() {
        return this.dataWatcher.getWatchableObjectInt(14);
    }
    
    public void setCorpseType(final int type) {
        this.dataWatcher.updateObject(14, type);
    }
    
    public int getSubType() {
        return this.dataWatcher.getWatchableObjectInt(14);
    }
    
    public void setSubType(final int type) {
        this.dataWatcher.updateObject(14, type);
    }
    
    public String getCommandSenderName() {
        switch (this.getCorpseType()) {
            case 1: {
                return StatCollector.translateToLocal("entity.thetitans.SilverfishTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 2: {
                return StatCollector.translateToLocal("entity.thetitans.CaveSpiderTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 3: {
                return StatCollector.translateToLocal("entity.thetitans.SpiderTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 4: {
                return StatCollector.translateToLocal("entity.thetitans.SkeletonTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 5: {
                return StatCollector.translateToLocal("entity.thetitans.WitherSkeletonTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 6: {
                return StatCollector.translateToLocal("entity.thetitans.ZombieTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 7: {
                return StatCollector.translateToLocal("entity.thetitans.CreeperTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 8: {
                return StatCollector.translateToLocal("entity.thetitans.PigZombieTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 9: {
                return StatCollector.translateToLocal("entity.thetitans.BlazeTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 10: {
                return StatCollector.translateToLocal("entity.thetitans.EndermanTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            case 11: {
                return StatCollector.translateToLocal("entity.thetitans.GhastTitan." + this.getSubType() + ".name") + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
            default: {
                return "Titan" + StatCollector.translateToLocal("entity.TitanCorpse.name");
            }
        }
    }
    
    public void onUpdate() {
    }
    
    protected void collideWithNearbyEntities() {
    }
}
