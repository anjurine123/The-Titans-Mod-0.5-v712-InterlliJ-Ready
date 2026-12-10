// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.api;

import java.util.ArrayList;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.entity.titan.EntitySlimeTitan;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.common.events.EventObject;
import java.util.UUID;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public class GuiEntry
{
    public static final List<GuiEntry> instances;
    private final ResourceLocation texture;
    public int[] rgb;
    private final Object entry;
    private final UUID uuid;
    private double lastDamage;
    private double lastTotalDamage;
    private double prevMainValue;
    private double prevStaminaValue;
    public int ticksExisted;
    public int deathTicks;
    private int healTime;
    private int hurtTime;
    private final int shakeLength;
    private double mainIndicatorSmooth;
    private double secondaryIndicatorSmooth;
    private double staminaIndicatorSmooth;
    private double mainIndicator;
    private double staminaIndicator;
    private boolean renderStaminaBar;
    
    GuiEntry(final Object entry, final UUID uuid, final String texture, final boolean... flags) {
        this.rgb = new int[] { 255, 0, 0, 255, 135, 0 };
        this.entry = entry;
        this.uuid = uuid;
        if (texture == null) {
            if (entry instanceof EventObject) {
                this.texture = new ResourceLocation(TheTitans.getTextures("textures/gui", "eventbars/base.png"));
            }
            else if (entry instanceof EntityLivingBase && (entry instanceof EntityPlayer || TheTitans.checkFriendlyFire(Minecraft.getMinecraft().thePlayer, (Entity)entry, true))) {
                this.texture = new ResourceLocation(TheTitans.getTextures("textures/gui", "normalbars/base.png"));
            }
            else {
                this.texture = new ResourceLocation(TheTitans.getTextures("textures/gui", "titanbars/base.png"));
            }
        }
        else if (entry instanceof EventObject) {
            this.texture = new ResourceLocation(TheTitans.getTextures("textures/gui", "eventbars/" + texture + ".png"));
        }
        else if (entry instanceof EntityLivingBase && (entry instanceof EntityPlayer || TheTitans.checkFriendlyFire(Minecraft.getMinecraft().thePlayer, (Entity)entry, true))) {
            this.texture = new ResourceLocation(TheTitans.getTextures("textures/gui", "normalbars/" + texture + ".png"));
        }
        else {
            this.texture = new ResourceLocation(TheTitans.getTextures("textures/gui", "titanbars/" + texture + ".png"));
        }
        this.shakeLength = 40;
        for (int i = 0; i < flags.length; ++i) {
            switch (i) {
                case 0: {
                    this.renderStaminaBar = flags[0];
                    break;
                }
            }
        }
    }
    
    public static GuiEntry create(final Object entry, final UUID uuid, final boolean... flags) {
        return create(entry, uuid, null, flags);
    }
    
    public static GuiEntry create(final Object entry, final UUID uuid, final String texture, final boolean... flags) {
        GuiEntry.instances.add(new GuiEntry(entry, uuid, texture, flags));
        return GuiEntry.instances.get(GuiEntry.instances.size() - 1);
    }
    
    public static boolean contains(final UUID uuid) {
        for (final GuiEntry ent : GuiEntry.instances) {
            if (ent.isUUID(uuid.toString())) {
                return false;
            }
        }
        return true;
    }
    
    public void onUpdate() {
        if (this.entry instanceof EntityLivingBase) {
            final EntityLivingBase targetmob = (EntityLivingBase)this.entry;
            if (targetmob instanceof EntityWitherzilla) {
                this.setColor(40, 40, 40, targetmob.getRNG().nextInt(255), targetmob.getRNG().nextInt(255), targetmob.getRNG().nextInt(255));
            }
            if (targetmob instanceof EntityEnderColossus) {
                final EntityEnderColossus musamu = (EntityEnderColossus)targetmob;
                switch (musamu.getTitanVariant()) {
                    case 1: {
                        this.setColor(104, 201, 101, 156, 156, 156);
                        break;
                    }
                    case 2: {
                        this.setColor(255, 200, 24, 255, 0, 0);
                        break;
                    }
                    default: {
                        this.setColor(202, 3, 252, 252, 3, 252);
                        break;
                    }
                }
            }
            if (targetmob instanceof EntityGhastTitan) {
                final EntityGhastTitan gordon = (EntityGhastTitan)targetmob;
                switch (gordon.getTitanVariant()) {
                    case 1: {
                        this.setColor(167, 241, 229, 91, 229, 204);
                        break;
                    }
                    case 2: {
                        this.setColor(60, 48, 86, 48, 0, 53);
                        break;
                    }
                    default: {
                        this.setColor(255, 255, 255, 155, 155, 155);
                        break;
                    }
                }
            }
            if (targetmob instanceof EntitySnowGolemTitan) {
                if (targetmob.getHealth() > targetmob.getMaxHealth() * 0.5f) {
                    this.setColor(233, 255, 255, 255, 200, 0);
                }
                else if (targetmob.getHealth() > targetmob.getMaxHealth() * 0.25f) {
                    this.setColor(233, 255, 255, 255, 135, 0);
                }
                else {
                    this.setColor(233, 255, 255, 233, 255, 255);
                }
            }
            if (targetmob instanceof EntitySlimeTitan) {
                if (targetmob instanceof EntityMagmaCubeTitan) {
                    this.setColor(191, 54, 0, 41, 0, 0);
                }
                else {
                    this.setColor(88, 222, 75, 53, 138, 45);
                }
            }
            if (targetmob instanceof EntityBlazeTitan) {
                final EntityBlazeTitan helios = (EntityBlazeTitan)targetmob;
                switch (helios.getTitanVariant()) {
                    case 1: {
                        this.setColor(0, 153, 255, 0, 255, 255);
                        break;
                    }
                    case 2: {
                        this.setColor(0, 200, 0, 0, 50, 0);
                        break;
                    }
                    case 3: {
                        this.setColor(153, 102, 51, 102, 51, 0);
                        break;
                    }
                    case 4: {
                        this.setColor(49, 49, 49, 0, 0, 0);
                        break;
                    }
                    default: {
                        this.setColor(255, 50, 0, 255, 100, 0);
                        break;
                    }
                }
            }
            if (targetmob instanceof EntityZombieTitan) {
                final EntityZombieTitan zethos = (EntityZombieTitan)targetmob;
                switch (zethos.getTitanVariant()) {
                    case 1: {
                        this.setColor(104, 201, 101, 156, 156, 156);
                        break;
                    }
                    case 2: {
                        this.setColor(255, 200, 24, 255, 0, 0);
                        break;
                    }
                    case 3: {
                        this.setColor(89, 209, 0, 48, 115, 0);
                        break;
                    }
                    case 4: {
                        this.setColor(49, 49, 49, 0, 0, 0);
                        break;
                    }
                    default: {
                        this.setColor(28, 105, 24, 102, 57, 15);
                        break;
                    }
                }
            }
            if (targetmob instanceof EntityPigZombieTitan) {
                final EntityPigZombieTitan moccus = (EntityPigZombieTitan)targetmob;
                switch (moccus.getTitanVariant()) {
                    case 1: {
                        this.setColor(104, 201, 101, 156, 156, 156);
                        break;
                    }
                    case 2: {
                        this.setColor(255, 200, 24, 255, 0, 0);
                        break;
                    }
                    case 3: {
                        this.setColor(89, 209, 0, 48, 115, 0);
                        break;
                    }
                    case 4: {
                        this.setColor(49, 49, 49, 0, 0, 0);
                        break;
                    }
                    default: {
                        this.setColor(226, 156, 156, 28, 105, 24);
                        break;
                    }
                }
            }
            if (targetmob instanceof EntitySilverfishTitan) {
                final EntitySilverfishTitan wormy = (EntitySilverfishTitan)targetmob;
                switch (wormy.getTitanVariant()) {
                    case 1: {
                        this.setColor(224, 197, 117, 130, 117, 78);
                        break;
                    }
                    case 2: {
                        this.setColor(120, 250, 246, 0, 214, 207);
                        break;
                    }
                    case 3: {
                        this.setColor(0, 162, 255, 0, 107, 168);
                        break;
                    }
                    case 4: {
                        this.setColor(7, 219, 0, 1, 38, 0);
                        break;
                    }
                    case 5: {
                        this.setColor(220, 51, 0, 220, 0, 0);
                        break;
                    }
                    case 6: {
                        this.setColor(49, 49, 49, 0, 0, 0);
                        break;
                    }
                    default: {
                        this.setColor(156, 156, 156, 80, 80, 80);
                        break;
                    }
                }
            }
            if (targetmob instanceof EntitySpiderTitan) {
                final EntitySpiderTitan speeder = (EntitySpiderTitan)targetmob;
                switch (speeder.getTitanVariant()) {
                    case 1: {
                        this.setColor(143, 81, 46, 71, 38, 19);
                        break;
                    }
                    case 2: {
                        this.setColor(115, 84, 103, 56, 39, 50);
                        break;
                    }
                    case 3: {
                        this.setColor(145, 218, 255, 125, 160, 255);
                        break;
                    }
                    case 4: {
                        this.setColor(49, 49, 49, 0, 0, 0);
                        break;
                    }
                    default: {
                        this.setColor(89, 70, 59, 61, 52, 47);
                        break;
                    }
                }
            }
            if (targetmob instanceof EntityCreeperTitan) {
                final EntityCreeperTitan crepha = (EntityCreeperTitan)targetmob;
                switch (crepha.getTitanVariant()) {
                    case 1: {
                        if (crepha.getPowered()) {
                            this.setColor(94, 94, 94, 250, 11, 2);
                            break;
                        }
                        this.setColor(94, 94, 94, 137, 130, 103);
                        break;
                    }
                    case 2: {
                        if (crepha.getPowered()) {
                            this.setColor(255, 255, 255, 255, 255, 255);
                            break;
                        }
                        this.setColor(255, 255, 255, 214, 255, 255);
                        break;
                    }
                    case 3: {
                        if (crepha.getPowered()) {
                            this.setColor(188, 0, 212, 232, 56, 255);
                            break;
                        }
                        this.setColor(188, 0, 212, 148, 31, 163);
                        break;
                    }
                    case 4: {
                        if (crepha.getPowered()) {
                            this.setColor(49, 49, 49, 50, 0, 50);
                            break;
                        }
                        this.setColor(49, 49, 49, 0, 0, 0);
                        break;
                    }
                    default: {
                        if (crepha.getPowered()) {
                            this.setColor(0, 255, 0, 51, 204, 255);
                            break;
                        }
                        this.setColor(0, 255, 0, 0, 120, 0);
                        break;
                    }
                }
            }
            Label_2976: {
                if (targetmob instanceof EntitySkeletonTitan) {
                    final EntitySkeletonTitan skigga = (EntitySkeletonTitan)targetmob;
                    switch (skigga.getSkeletonType()) {
                        case 1: {
                            switch (skigga.getTitanVariant()) {
                                case 1: {
                                    this.setColor(115, 0, 0, 255, 165, 70);
                                    break Label_2976;
                                }
                                default: {
                                    this.setColor(60, 60, 60, 0, 0, 0);
                                    break Label_2976;
                                }
                            }
                        }
                        default: {
                            switch (skigga.getTitanVariant()) {
                                case 1: {
                                    this.setColor(210, 210, 180, 137, 130, 103);
                                    break Label_2976;
                                }
                                case 2: {
                                    this.setColor(230, 230, 230, 255, 0, 200);
                                    break Label_2976;
                                }
                                case 3: {
                                    this.setColor(60, 210, 180, 0, 80, 120);
                                    break Label_2976;
                                }
                                case 4: {
                                    this.setColor(49, 49, 49, 0, 0, 0);
                                    break Label_2976;
                                }
                                default: {
                                    this.setColor(230, 230, 230, 177, 177, 177);
                                    break Label_2976;
                                }
                            }
                        }
                    }
                }
            }
            if (targetmob.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyWindigo")) {
                this.setColor(100, 255, 255);
            }
            if (targetmob.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MySpikezilla")) {
                this.setColor(255, 122, 255);
            }
            if (targetmob.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyUrsaMAJOR")) {
                this.setColor(104, 57, 255);
            }
            if (targetmob.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyArcticScorpion")) {
                this.setColor(57, 255, 255);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("legends.Godzilla")) {
                this.setColor(40, 40, 40);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("legends.Herobrine")) {
                this.setColor(40, 120, 200);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("thetitans.OverlordScorpion")) {
                this.setColor(62, 0, 62);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("thetitans.MethuselahKraken")) {
                this.setColor(50, 0, 150);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("thetitans.BurningMobzilla")) {
                this.setColor(255, 122, 0);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("The King")) {
                this.setColor(200, 210, 200);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("The Queen")) {
                if (targetmob.getDataWatcher().getWatchableObjectInt(22) == 1) {
                    this.setColor(100 + (int)(MathHelper.cos(this.ticksExisted * 0.1f) * 20.0f), 0, 60);
                }
                else {
                    this.setColor(100, 255, 230);
                }
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Mobzilla")) {
                this.setColor(90, 70, 90);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Nightmare")) {
                this.setColor(10, 10, 10);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("The Kraken")) {
                this.setColor(60 + (int)(MathHelper.cos(this.ticksExisted * 0.001f) * 20.0f), 20, 60 - (int)(MathHelper.cos(this.ticksExisted * 0.001f) * 20.0f));
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Crab")) {
                this.setColor(255, 255, 50);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Emperor Scorpion")) {
                this.setColor(80, 0, 80);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Jumpy Bug")) {
                this.setColor(105, 40, 0);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Hercules Beetle")) {
                this.setColor(155, 50, 0);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Basilisk")) {
                this.setColor(0, 60, 0);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("T. Rex")) {
                this.setColor(0, 180, 0);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("CaterKiller")) {
                this.setColor(180, 40, 20);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Cephadrome")) {
                this.setColor(20, 160, 180);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Hammerhead")) {
                this.setColor(20, 80, 120);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Nastysaurus")) {
                this.setColor(160, 120, 80);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Sea Viper")) {
                this.setColor(20, 60, 200);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Vortex")) {
                this.setColor(80, 255, 80);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("Mantis")) {
                this.setColor(80, 255, 20);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantZombie")) {
                this.setColor(20, 180, 40);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantSkeleton")) {
                this.setColor(220, 220, 220);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantCreeper")) {
                this.setColor(80, 255, 0);
            }
            if (targetmob.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantEnderman")) {
                this.setColor(180, 0, 180);
            }
        }
        if (this.deathTicks > 0) {
            ++this.deathTicks;
        }
        if (this.hurtTime > 0) {
            --this.hurtTime;
        }
        if (this.healTime > 0) {
            --this.healTime;
        }
        if (this.hurtTime <= 0) {
            this.lastDamage = 0.0;
            this.lastTotalDamage = 0.0;
        }
        if (this.getCurrent(0) <= 0.0) {
            ++this.deathTicks;
        }
        else if (this.getCurrent(0) > 0.0 && this.deathTicks > 0) {
            this.deathTicks = 0;
        }
        if (this.getCurrent(0) < this.prevMainValue || this.getCurrent(2) < this.prevStaminaValue) {
            this.hurtTime = 120;
            this.lastDamage = Math.max(this.prevMainValue - this.getCurrent(0), 0.0);
            this.lastTotalDamage += this.lastDamage;
            this.prevMainValue = this.getCurrent(0);
            this.prevStaminaValue = this.getCurrent(2);
        }
        else if (this.getCurrent(0) != this.prevMainValue || this.getCurrent(2) != this.prevStaminaValue) {
            this.healTime = 120;
            this.prevMainValue = this.getCurrent(0);
            this.prevStaminaValue = this.getCurrent(2);
        }
        if (this.mainIndicator > this.getMax(0)) {
            this.mainIndicator = this.getCurrent(0);
        }
        else if (this.hurtTime <= 0 && this.mainIndicator > this.getCurrent(0)) {
            this.mainIndicator -= this.getMax(0) * 0.0015;
        }
        else if (this.mainIndicator < this.getCurrent(0)) {
            this.mainIndicator = this.getCurrent(0);
        }
        if (this.staminaIndicator > this.getMax(2)) {
            this.staminaIndicator = this.getCurrent(2);
        }
        else if (this.hurtTime <= 0 && this.staminaIndicator > this.getCurrent(2)) {
            this.staminaIndicator -= this.getMax(2) * 0.005;
        }
        else if (this.staminaIndicator < this.getCurrent(2)) {
            this.staminaIndicator = this.getCurrent(2);
        }
        if (this.mainIndicatorSmooth > this.getCurrent(0) && this.mainIndicatorSmooth < this.getMax(0)) {
            this.mainIndicatorSmooth -= this.getMax(0) * 0.0095;
        }
        else if (this.mainIndicatorSmooth < this.getCurrent(0)) {
            this.mainIndicatorSmooth += this.getMax(0) * 0.0095;
        }
        else {
            this.mainIndicatorSmooth = this.getCurrent(0);
        }
        if (this.secondaryIndicatorSmooth > this.getCurrent(1) && this.secondaryIndicatorSmooth < this.getMax(1)) {
            this.secondaryIndicatorSmooth -= this.getMax(1) * 0.0095;
        }
        else if (this.secondaryIndicatorSmooth < this.getCurrent(1)) {
            this.secondaryIndicatorSmooth += this.getMax(1) * 0.0095;
        }
        else {
            this.secondaryIndicatorSmooth = this.getCurrent(1);
        }
        if (this.staminaIndicatorSmooth > this.getCurrent(2) && this.staminaIndicatorSmooth < this.getMax(2)) {
            this.staminaIndicatorSmooth -= this.getMax(2) * 0.0095;
        }
        else if (this.staminaIndicatorSmooth < this.getCurrent(2)) {
            this.staminaIndicatorSmooth += this.getMax(2) * 0.0095;
        }
        else {
            this.staminaIndicatorSmooth = this.getCurrent(2);
        }
        if (this.ticksExisted % 20 == 0 && (this.entry == null || (this.entry instanceof Entity && ((Entity)this.entry).isDead) || !this.canRender(Minecraft.getMinecraft().thePlayer))) {
            ClientProxy.ingameGui.queueRemove(this.uuid.toString());
        }
        ++this.ticksExisted;
    }
    
    public double getLastDamage() {
        return this.lastDamage;
    }
    
    public double getLastTotalDamage() {
        return this.lastTotalDamage;
    }
    
    public double getIndicatorPerc(final int type) {
        switch (type) {
            case 1: {
                return this.staminaIndicator / this.getMax(type);
            }
            default: {
                return this.mainIndicator / this.getMax(type);
            }
        }
    }
    
    public double getIndicator(final int type) {
        switch (type) {
            case 1: {
                return this.staminaIndicator;
            }
            default: {
                return this.mainIndicator;
            }
        }
    }
    
    public double getCurrentPerc(final int type) {
        return this.getCurrent(type) / this.getMax(type);
    }
    
    public double getCurrent(final int type) {
        if (this.entry != null) {
            switch (type) {
                case 1: {
                    if (this.entry instanceof EntityLivingBase) {
                        return ((EntityLivingBase)this.entry).getAbsorptionAmount();
                    }
                    if (this.entry instanceof EventObject) {
                        return ((EventObject)this.entry).getAmountLeft();
                    }
                }
                case 2: {
                    if (this.entry instanceof EntityTitan) {
                        return ((EntityTitan)this.entry).isStunned ? 0.0 : ((EntityTitan)this.entry).getStamina();
                    }
                    break;
                }
                default: {
                    if (this.entry instanceof EntityLivingBase) {
                        return ((EntityLivingBase)this.entry).getHealth();
                    }
                    if (this.entry instanceof EventObject) {
                        return ((EventObject)this.entry).getAmountLeft();
                    }
                    break;
                }
            }
        }
        return Double.MAX_VALUE;
    }
    
    public double getMax(final int type) {
        if (this.entry != null) {
            switch (type) {
                case 1: {
                    if (this.entry instanceof EntityLivingBase) {
                        return ((EntityLivingBase)this.entry).getMaxHealth();
                    }
                    return 1020.0;
                }
                case 2: {
                    if (this.entry instanceof EntityTitan) {
                        return ((EntityTitan)this.entry).getMaxStamina();
                    }
                    break;
                }
                default: {
                    if (this.entry instanceof EntityLivingBase) {
                        return ((EntityLivingBase)this.entry).getMaxHealth();
                    }
                    if (this.entry instanceof EventObject) {
                        return ((EventObject)this.entry).getAmountMax();
                    }
                    break;
                }
            }
        }
        return Double.MAX_VALUE;
    }
    
    public double getCurrentPercSmooth(final int type) {
        return this.getCurrentSmooth(type) / this.getMax(type);
    }
    
    public double getCurrentSmooth(final int type) {
        if (this.entry == null) {
            return Double.MAX_VALUE;
        }
        switch (type) {
            case 1: {
                return this.secondaryIndicatorSmooth;
            }
            case 2: {
                return this.staminaIndicatorSmooth;
            }
            default: {
                return this.mainIndicatorSmooth;
            }
        }
    }
    
    public boolean is(final Class<?>... classes) {
        for (final Class<?> clazz : classes) {
            if (clazz.isAssignableFrom(this.entry.getClass())) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isUUID(final String uuid) {
        return this.uuid.toString().equals(uuid);
    }
    
    public boolean healed() {
        return this.entry != null && !(this.entry instanceof EventObject) && 120 - this.shakeLength < this.healTime;
    }
    
    public boolean damaged() {
        return this.entry != null && !(this.entry instanceof EventObject) && 120 - this.shakeLength < this.hurtTime;
    }
    
    public boolean canRender(final Entity entity) {
        if (this.entry != null) {
            if (this.entry instanceof EntityTitan) {
                return !((EntityTitan)this.entry).isDead && !((EntityTitan)this.entry).getWaiting() && !((EntityTitan)this.entry).isInvisible();
            }
            if (this.entry instanceof EntityLivingBase) {
                return !((EntityLivingBase)this.entry).isDead && !((EntityLivingBase)this.entry).isInvisible() && ((EntityLivingBase)this.entry).ticksExisted > 2 && ((EntityLivingBase)this.entry).isInRangeToRender3d(entity.posX, entity.posY, entity.posZ);
            }
            if (this.entry instanceof EventObject) {
                return ((EventObject)this.entry).canSee(entity);
            }
        }
        return false;
    }
    
    public boolean canRenderStamina() {
        return this.renderStaminaBar;
    }
    
    public GuiEntry setColor(final int... colors) {
        for (int i = 0; i < this.rgb.length && i < colors.length; ++i) {
            this.rgb[i] = colors[i];
        }
        return this;
    }
    
    public ResourceLocation getTexture() {
        return this.texture;
    }
    
    public Object getEntry() {
        return this.entry;
    }
    
    public int getHurtTime() {
        return this.hurtTime;
    }
    
    static {
        instances = new ArrayList<>();
    }
}
