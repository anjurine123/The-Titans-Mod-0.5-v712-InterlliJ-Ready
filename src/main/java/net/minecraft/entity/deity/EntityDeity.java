// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.deity;

import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.titan.EnumTitanStatus;
import net.minecraft.entity.god.EnumGodStatus;
import net.minecraft.util.MathHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.EntityCreature;

public class EntityDeity extends EntityCreature implements IDeity, IBossDisplayData
{
    public int deathTicks;
    private static final IAttribute deityMaxHealth;
    private static final IAttribute deityHealth;
    
    public EntityDeity(final World p_i1602_1_) {
        super(p_i1602_1_);
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(Double.MAX_VALUE);
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.attackDamage);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(512.0);
        this.getAttributeMap().registerAttribute(EntityDeity.deityMaxHealth);
        this.getAttributeMap().registerAttribute(EntityDeity.deityHealth);
    }
    
    @SideOnly(Side.CLIENT)
    public float getShadowSize() {
        return 0.0f;
    }
    
    public boolean isEntityAlive() {
        return this.getTitanHealth() > 0.0f;
    }
    
    public void setHealth(final float p_70606_1_) {
        this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.getTitanHealth(), 0.0f, this.getTitanMaxHealth()));
    }
    
    public final double getTitanHealthD() {
        return this.getEntityAttribute(EntityDeity.deityHealth).getBaseValue();
    }
    
    protected void despawnEntity() {
        this.entityAge = 0;
    }
    
    public int getTalkInterval() {
        return 120;
    }
    
    public final float getTitanHealth() {
        double total = 0.0;
        double totalMax = 0.0;
        double multiplier = 0.0;
        int multiplierIter = 10;
        total += this.getEntityAttribute(EntityDeity.deityHealth).getBaseValue();
        totalMax += this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue();
        if (this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue() > 0.0) {
            multiplier += MathHelper.clamp_double(this.getEntityAttribute(EntityDeity.deityHealth).getBaseValue() / this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue(), 0.0, 1.0);
        }
        else {
            --multiplierIter;
        }
        if (totalMax >= 3.4028234663852886E38) {
            return (float)(3.4028234663852886E38 * (multiplier / multiplierIter));
        }
        return (float)total;
    }
    
    protected void setTitanHealth(final double value) {
        this.getEntityAttribute(EntityDeity.deityHealth).setBaseValue(MathHelper.clamp_double(value, 0.0, this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue()));
    }
    
    public final float getTitanMaxHealth() {
        double totalMax = 0.0;
        totalMax += this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue();
        if (totalMax >= 3.4028234663852886E38) {
            return Float.MAX_VALUE;
        }
        return (float)totalMax;
    }
    
    public final double getTitanMaxHealthD() {
        return this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue();
    }
    
    protected void setTitanMaxHealth(final double value) {
        this.getEntityAttribute(EntityDeity.deityMaxHealth).setBaseValue(MathHelper.clamp_double(value, 0.0, Double.MAX_VALUE));
    }
    
    public void heal(final double value) {
        double health = MathHelper.clamp_double(value, 0.0, Double.MAX_VALUE);
        double healthLeft = 0.0;
        healthLeft = this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue() - (this.getEntityAttribute(EntityDeity.deityHealth).getBaseValue() + health);
        if (this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue() > 0.0) {
            if (health > 0.0) {
                if (healthLeft >= 0.0) {
                    this.getEntityAttribute(EntityDeity.deityHealth).setBaseValue(MathHelper.clamp_double(health + this.getEntityAttribute(EntityDeity.deityHealth).getBaseValue(), 0.0, this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue()));
                }
                else {
                    this.getEntityAttribute(EntityDeity.deityHealth).setBaseValue(this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue());
                    health = -healthLeft;
                }
            }
            else {
                this.getEntityAttribute(EntityDeity.deityHealth).setBaseValue(0.0);
            }
        }
    }
    
    public void hurt(final double value) {
        if (this.isEntityInvulnerable()) {
            return;
        }
        double health = MathHelper.clamp_double(value, 0.0, this.cap());
        double healthLeft = 0.0;
        healthLeft = this.getEntityAttribute(EntityDeity.deityHealth).getBaseValue() - health;
        if (this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue() > 0.0) {
            if (health > 0.0) {
                if (healthLeft >= 0.0) {
                    this.getEntityAttribute(EntityDeity.deityHealth).setBaseValue(MathHelper.clamp_double(this.getEntityAttribute(EntityDeity.deityHealth).getBaseValue() - health, 0.0, this.getEntityAttribute(EntityDeity.deityMaxHealth).getBaseValue()));
                }
                else {
                    this.getEntityAttribute(EntityDeity.deityHealth).setBaseValue(0.0);
                    health = -healthLeft;
                }
            }
            else {
                this.getEntityAttribute(EntityDeity.deityHealth).setBaseValue(0.0);
            }
        }
    }
    
    protected double cap() {
        return 0.0;
    }
    
    public boolean shouldCrush() {
        return false;
    }
    
    public EnumDeityType getDeityType() {
        return null;
    }
    
    public EnumGodStatus getGodStatus() {
        return null;
    }
    
    public EnumTitanStatus getTitanStatus() {
        return null;
    }
    
    public int getNameColor() {
        return 16777215;
    }
    
    static {
        deityMaxHealth = new RangedAttribute("deity.maxHealth", 2000.0, 0.0, Double.MAX_VALUE).setDescription("Max Health").setShouldWatch(true);
        deityHealth = new RangedAttribute("deity.health", 2000.0, 0.0, Double.MAX_VALUE).setDescription("Health").setShouldWatch(true);
    }
}
