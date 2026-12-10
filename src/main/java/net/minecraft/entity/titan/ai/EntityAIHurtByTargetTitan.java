// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.ai;

import java.util.List;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAITarget;

public class EntityAIHurtByTargetTitan extends EntityAITarget
{
    final boolean entityCallsForHelp;
    private final Class<?>[] classesTargeted;
    
    public EntityAIHurtByTargetTitan(final EntityCreature creatureIn, final boolean entityCallsForHelpIn, final Class<?>... targetClassesIn) {
        super(creatureIn, false);
        this.entityCallsForHelp = entityCallsForHelpIn;
        this.classesTargeted = targetClassesIn;
        this.setMutexBits(1);
    }
    
    public boolean shouldExecute() {
        return this.taskOwner.getAITarget() != null && this.taskOwner.canAttackClass(this.taskOwner.getAITarget().getClass());
    }
    
    public void startExecuting() {
        this.taskOwner.setAttackTarget(this.taskOwner.getAITarget());
        this.taskOwner.func_142015_aE();
        if (this.entityCallsForHelp) {
            for (final Class<?> oclass : this.classesTargeted) {
                final double d0 = this.getTargetDistance();
                final List<? extends EntityCreature> list = this.taskOwner.worldObj.getEntitiesWithinAABB(this.taskOwner.getClass(), AxisAlignedBB.getBoundingBox(this.taskOwner.posX, this.taskOwner.posY, this.taskOwner.posZ, this.taskOwner.posX + 1.0, this.taskOwner.posY + 1.0, this.taskOwner.posZ + 1.0).expand(d0, d0, d0));
                for (final EntityCreature entitycreature : list) {
                    if (entitycreature.getClass() == oclass && this.taskOwner != entitycreature && entitycreature.getAttackTarget() == null && this.taskOwner.getAITarget() != null && entitycreature.canAttackClass(this.taskOwner.getAITarget().getClass())) {
                        try {
                            ReflectionHelper.findField(entitycreature.getClass(), new String[] { "randomSoundDelay" }).setInt(entitycreature, entitycreature.getRNG().nextInt(40));
                        }
                        catch (final Exception e) {
                            entitycreature.playLivingSound();
                        }
                        entitycreature.setAttackTarget(this.taskOwner.getAITarget());
                    }
                }
            }
        }
        super.startExecuting();
    }
}
