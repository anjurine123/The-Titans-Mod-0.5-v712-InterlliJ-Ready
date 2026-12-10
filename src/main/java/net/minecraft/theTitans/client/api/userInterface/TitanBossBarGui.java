// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.api.userInterface;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.titan.og.EntityOgSkeletonTitan;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.client.api.GuiEntry;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.util.Timer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.theTitans.items.ItemDemontiumArmor;
import net.minecraft.theTitans.items.ItemHarcadiumArmor;
import net.minecraft.theTitans.items.ItemWithreniumArmor;
import net.minecraft.theTitans.items.ItemVoidArmor;
import net.minecraft.theTitans.items.ItemAdminiumArmor;
import net.minecraft.potion.Potion;
import net.minecraft.util.MathHelper;
import net.mrbt0907.utils.Maths;
import org.lwjgl.opengl.GL11;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

import java.util.List;
import java.util.Objects;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.misc.EntityEvilGolem;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.titan.og.EntityOgZombieTitan;
import net.minecraft.entity.titan.og.EntityOgPigZombieTitan;
import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.entity.deity.EntityDeity;
import cpw.mods.fml.common.Loader;
import net.minecraft.theTitans.common.events.EventObject;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.Entity;
import net.minecraft.theTitans.items.ItemTitanArmor;
import net.minecraftforge.client.GuiIngameForge;
import net.minecraft.theTitans.common.configs.TitanConfig;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.profiler.Profiler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public class TitanBossBarGui extends Gui
{
    private final Minecraft mc;
    private final Profiler profiler;
    public String removeUUID;
    
    public TitanBossBarGui(final Minecraft mc) {
        this.mc = mc;
        if (mc != null) {
            this.profiler = mc.mcProfiler;
        }
        else {
            this.profiler = null;
        }
    }
    
    public void queueRemove(final String uuid) {
        this.removeUUID = uuid;
    }

    @SubscribeEvent
    public void onRenderOverlay(final RenderGameOverlayEvent.Pre event) {
        if (event.type != RenderGameOverlayEvent.ElementType.HOTBAR || this.mc.playerController.enableEverythingIsScrewedUpMode()) {
            return;
        }
        final boolean isCanceled = event.isCanceled();
        Objects.requireNonNull(this.profiler).startSection("titanOnRenderOverlay_Health");
        if (isCanceled) {
            event.setCanceled(false);
        }
        final FontRenderer fr = this.mc.fontRenderer;
        final ScaledResolution res = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
        final String outstring = null;
        if (GuiEntry.instances.isEmpty() || !GuiEntry.instances.get(0).getEntry().equals(this.mc.thePlayer)) {
            GuiEntry.instances.clear();
            GuiEntry.create(this.mc.thePlayer, this.mc.thePlayer.getUniqueID(), false);
        }
        this.profiler.endStartSection("titanOnRenderOverlay_Boss");
        GuiIngameForge.renderBossHealth = (TitanConfig.textures != 1);
        int offset = 0;
        int offsetB = 0;
        for (int i = 0; i < GuiEntry.instances.size(); ++i) {
            if (GuiEntry.instances.get(i).isUUID(this.removeUUID)) {
                this.removeUUID = null;
                GuiEntry.instances.remove(i);
            }
            else {
                GuiEntry.instances.get(i).onUpdate();
                if (i == 0) {
                    boolean canRender = false;
                    for (int ii = 0; ii < 4; ++ii) {
                        if (TitanConfig.useTitanBarPerm || this.mc.thePlayer.getMaxHealth() >= 200.0f) {
                            canRender = true;
                            break;
                        }
                        if (this.mc.thePlayer.getCurrentArmor(i) != null && this.mc.thePlayer.getCurrentArmor(i).getItem() instanceof ItemTitanArmor && !this.mc.thePlayer.capabilities.isCreativeMode) {
                            canRender = true;
                            break;
                        }
                    }
                    if (GuiIngameForge.renderArmor == canRender) {
                        GuiIngameForge.renderArmor = !canRender;
                    }
                    if (GuiIngameForge.renderHealth == canRender) {
                        GuiIngameForge.renderHealth = !canRender;
                    }
                    if (canRender) {
                        this.renderMainPlayerBar(fr, GuiEntry.instances.get(i));
                    }
                }
                else if (GuiEntry.instances.get(i).canRender(this.mc.thePlayer) && !(GuiEntry.instances.get(i).getEntry() instanceof EntityVillager)) {
                    if (GuiEntry.instances.get(i).getEntry() instanceof EntityLivingBase && TheTitans.checkFriendlyFire(this.mc.thePlayer, (Entity)GuiEntry.instances.get(i).getEntry(), true)) {
                        if (offsetB < res.getScaledHeight() / 30) {
                            this.renderPlayerBar(fr, offsetB, GuiEntry.instances.get(i));
                            ++offsetB;
                        }
                    }
                    else if (TitanConfig.textures == 1 && offset < res.getScaledHeight() / 60) {
                        this.renderNewBar(fr, offset, GuiEntry.instances.get(i));
                        ++offset;
                    }
                }
            }
        }
        final List<Entity> entities = this.mc.theWorld.loadedEntityList;
        final List<EventObject> events = EventObject.instances;
        if (this.mc.thePlayer != null && this.mc.thePlayer.ticksExisted % 20 == 0 && entities != null && !entities.isEmpty() || !events.isEmpty()) {
            for (final Entity entity : Objects.requireNonNull(entities)) {
                if (entity != null && entity.ticksExisted > 0 && !entity.isDead && entity instanceof EntityLivingBase && GuiEntry.contains(entity.getUniqueID())) {
                    if (entity.equals(this.mc.thePlayer)) {
                        continue;
                    }
                    if (false && Loader.isModLoaded("OreSpawn") && TheTitans.isAnOreSpawnBoss(entity) && !entity.getEntityData().getBoolean("Summon")) {
                        GuiEntry.create(entity, entity.getUniqueID(), false);
                    }
                    if (false && Loader.isModLoaded("MLPMod") && TheTitans.isMythicalCreaturesBoss(entity)) {
                        GuiEntry.create(entity, entity.getUniqueID(), false);
                    }
                    if (Loader.isModLoaded("MutantCreatures") && TheTitans.isAMutant(entity)) {
                        GuiEntry.create(entity, entity.getUniqueID(), false);
                    }
                    if (entity instanceof EntityDeity) {
                        final EntityDeity titan = (EntityDeity)entity;
                        if (titan.isDead) {
                            continue;
                        }
                        GuiEntry.create(titan, titan.getUniqueID(), true);
                    }
                    else if (entity instanceof IMinion && ((IMinion)entity).getMinionType() == EnumMinionType.LORD) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(55, 55, 55);
                    }
                    else if (entity instanceof IMinion && ((IMinion)entity).getMaster() == null && ((IMinion)entity).getMinionType() == EnumMinionType.GRANDMASTER) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(255, 255, 255);
                    }
                    else if (entity instanceof IMinion && ((IMinion)entity).getMaster() == null && ((IMinion)entity).getMinionType() == EnumMinionType.ARBITRATOR) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(2, 2, 255);
                    }
                    else if (entity instanceof IMinion && ((IMinion)entity).getMaster() == null && ((IMinion)entity).getMinionType() == EnumMinionType.TEMPLAR) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(255, 2, 2);
                    }
                    else if (!entity.isDead && TheTitans.checkFriendlyFire(this.mc.thePlayer, entity, true)) {
                        GuiEntry.create(entity, entity.getUniqueID(), false);
                    }
                    else if (entity instanceof EntityOgPigZombieTitan) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(233, 166, 166);
                    }
                    else if (entity instanceof EntityOgZombieTitan) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(28, 105, 24);
                    }
                    else if (entity instanceof EntityOgSkeletonTitan) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(230, 230, 230);
                    }
                    else if (entity instanceof EntityWither) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(66, 66, 66);
                    }
                    else if (entity instanceof EntityDragon) {
                        GuiEntry.create(entity, entity.getUniqueID(), false).setColor(202, 0, 252);
                    }
                    else if (entity instanceof IBossDisplayData && !(entity instanceof IEntityAdditionalSpawnData)) {
                        GuiEntry.create(entity, entity.getUniqueID(), false);
                    }
                    else {
                        if (!(entity instanceof EntityEvilGolem)) {
                            continue;
                        }
                        switch (((EntityEvilGolem)entity).getMobType()) {
                            case 1: {
                                GuiEntry.create(entity, entity.getUniqueID(), false).setColor(58, 58, 58);
                                continue;
                            }
                            case 2: {
                                GuiEntry.create(entity, entity.getUniqueID(), false).setColor(178, 178, 28);
                                continue;
                            }
                            case 3: {
                                GuiEntry.create(entity, entity.getUniqueID(), false).setColor(178, 0, 222);
                                continue;
                            }
                            case 4: {
                                GuiEntry.create(entity, entity.getUniqueID(), false).setColor(89, 70, 59);
                                continue;
                            }
                            default: {
                                GuiEntry.create(entity, entity.getUniqueID(), false).setColor(38, 125, 34);
                                continue;
                            }
                        }
                    }
                }
            }
            for (final EventObject eve : events) {
                if (eve != null && GuiEntry.contains(eve.getBarUUID())) {
                    GuiEntry.create(eve, eve.getBarUUID(), null, false);
                }
            }
        }
        this.mc.renderEngine.bindTexture(Gui.icons);
        if (event.isCanceled() != isCanceled) {
            event.setCanceled(isCanceled);
        }

        this.profiler.endSection();
    }
    
    private void renderMainPlayerBar(final FontRenderer fr, final GuiEntry entry) {
        GL11.glPushMatrix();
        GL11.glEnable(2977);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        final ScaledResolution res = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
        final int shakeX = (int)(entry.damaged() ? (Maths.random(-5, 5) * MathHelper.clamp_float((float)(entry.getLastDamage() / (entry.getMax(0) / 5.0)), 0.1f, 1.0f)) : 0.0f);
        final int shakeY = (int)(entry.damaged() ? (Maths.random(-5, 5) * MathHelper.clamp_float((float)(entry.getLastDamage() / (entry.getMax(0) / 5.0)), 0.1f, 1.0f)) : 0.0f);
        final int width = res.getScaledWidth() / 2 - 95 + shakeX;
        final int height = res.getScaledHeight() - 40 + shakeY;
        this.mc.getTextureManager().bindTexture(entry.getTexture());
        if (entry.damaged() || entry.getCurrent(0) <= 0.0) {
            this.drawTexturedModalRect(width, height, 0, (TitanConfig.barTextures == 1) ? 63 : 18, 90, 9);
        }
        else if (entry.healed()) {
            this.drawTexturedModalRect(width, height, 0, (TitanConfig.barTextures == 1) ? 72 : 27, 90, 9);
        }
        else {
            this.drawTexturedModalRect(width, height, 0, (TitanConfig.barTextures == 1) ? 54 : 9, 90, 9);
        }
        if (entry.getIndicator(0) > entry.getCurrent(0)) {
            this.color(new float[0]);
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 45 : 0, 90, 9, (float)entry.getIndicatorPerc(0));
        }
        if (entry.getCurrent(0) > 0.0) {
            if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.advancedWither)) {
                this.color(0.0f, 0.0f, 0.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.creeperTitanRadiation)) {
                this.color(0.0f, 128.0f, 0.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.electricJudgment)) {
                this.color(255.0f, 200.0f, 0.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(Potion.poison)) {
                this.color(55.0f, 100.0f, 0.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(Potion.wither)) {
                this.color(55.0f, 10.0f, 10.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.bleeding)) {
                this.color(155.0f, 0.0f, 0.0f);
            }
            else {
                this.color(255.0f, 0.0f, 0.0f);
            }
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 45 : 0, 90, 9, (float)entry.getCurrentPercSmooth(0));
            this.color(255.0f, 255.0f, 255.0f, 175.0f);
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 81 : 36, 90, 9, (float)entry.getCurrentPercSmooth(0));
        }
        if (entry.getCurrent(1) > 0.0) {
            if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.advancedWither)) {
                this.color(10.0f, 10.0f, 0.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.creeperTitanRadiation)) {
                this.color(10.0f, 128.0f, 0.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.electricJudgment)) {
                this.color(255.0f, 255.0f, 50.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(Potion.poison)) {
                this.color(75.0f, 100.0f, 0.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(Potion.wither)) {
                this.color(55.0f, 55.0f, 10.0f);
            }
            else if (((EntityPlayer)entry.getEntry()).isPotionActive(ClientProxy.bleeding)) {
                this.color(200.0f, 155.0f, 0.0f);
            }
            else {
                this.color(255.0f, 255.0f, 0.0f);
            }
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 45 : 0, 90, 9, (float)entry.getCurrentPercSmooth(1));
            this.color(255.0f, 255.0f, 255.0f, 175.0f);
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 81 : 36, 90, 9, (float)entry.getCurrentPercSmooth(1));
        }
        this.color(new float[0]);
        float armor = 0.0f;
        float armorResist = 0.0f;
        int armorType = -1;
        final int[] armors = new int[5];
        for (int i = 0; i < 4; ++i) {
            if (((EntityPlayer)entry.getEntry()).getCurrentArmor(i) != null && ((EntityPlayer)entry.getEntry()).getCurrentArmor(i).getItem() instanceof ItemTitanArmor) {
                final ItemTitanArmor item = (ItemTitanArmor)((EntityPlayer)entry.getEntry()).getCurrentArmor(i).getItem();
                armor += item.getTitanArmor();
                armorResist += item.getTitanResistance();
                if (item instanceof ItemAdminiumArmor) {
                    if (armorType < 5) {
                        armorType = 5;
                    }
                    final int n = 0;
                    ++armors[n];
                }
                else if (item instanceof ItemVoidArmor) {
                    if (armorType < 4) {
                        armorType = 4;
                    }
                    final int n2 = 1;
                    ++armors[n2];
                }
                else if (item instanceof ItemWithreniumArmor) {
                    if (armorType < 3) {
                        armorType = 3;
                    }
                    final int n3 = 2;
                    ++armors[n3];
                }
                else if (item instanceof ItemHarcadiumArmor) {
                    if (armorType < 2) {
                        armorType = 2;
                    }
                    final int n4 = 3;
                    ++armors[n4];
                }
                else if (item instanceof ItemDemontiumArmor) {
                    if (armorType < 1) {
                        armorType = 1;
                    }
                    final int n5 = 4;
                    ++armors[n5];
                }
            }
        }
        if (armorType > -1) {
            int offsetA = 0;
            int offsetB = 0;
            if (armors[0] > 0) {
                offsetA = 5 - armors[0];
            }
            else if (armors[1] > 0) {
                offsetA = 5 - armors[1];
            }
            else if (armors[2] > 0) {
                offsetA = 5 - armors[2];
            }
            else if (armors[3] > 0) {
                offsetA = 5 - armors[3];
            }
            else if (armors[4] > 0) {
                offsetA = 5 - armors[4];
            }
            if (armorResist <= 0.05f) {
                offsetB = 1;
            }
            else if (armorResist <= 0.2f) {
                offsetB = 2;
            }
            this.drawTexturedModalRect(width + 3 + shakeX, height + shakeY - 10, 90 + 9 * offsetA, armorType * 9, 9, 9);
            this.drawTexturedModalRect(width + 55 + shakeX, height + shakeY - 10, 90 + 9 * offsetB, armorType * 9, 9, 9);
            String output = this.parseFloat(armor);
            fr.drawStringWithShadow(output, width + 10 + shakeX + output.length(), height + shakeY - 9, -2039584);
            output = armorResist * 100.0f + "%";
            fr.drawStringWithShadow(output, width + 58 + shakeX + output.length(), height + shakeY - 9, -2039584);
        }
        else {
            int offsetA = 0;
            armor = (float)((EntityPlayer)entry.getEntry()).getTotalArmorValue();
            int offsetB = 0;
            while (armor > 0.0f && offsetA < 10) {
                if (armor > 1.0f) {
                    offsetB = 1;
                    armor -= 2.0f;
                }
                else {
                    offsetB = 3;
                    --armor;
                }
                this.drawTexturedModalRect(width + offsetA * 9 + shakeX, height + shakeY - ((entry.getCurrent(1) > 0.0) ? 16 : 9), 90 + 9 * offsetB, 0, 9, 9);
                ++offsetA;
            }
            armor = (float)((EntityPlayer)entry.getEntry()).getTotalArmorValue();
            if (armor > 0.0f) {
                fr.drawStringWithShadow("Armor: " + armor, width + 45 - fr.getStringWidth("Armor: " + armor) / 2, height + shakeY - ((entry.getCurrent(1) > 0.0) ? 24 : 16), 16777215);
            }
        }
        String output = this.parseFloat((float)entry.getCurrent(0)) + ((entry.getCurrent(0) < entry.getMax(0)) ? (" / " + this.parseFloat((float)entry.getMax(0))) : "");
        fr.drawStringWithShadow(output, width + 45 - fr.getStringWidth(output) / 2, height + 1, (entry.getCurrent(0) > 0.0) ? 12566463 : 16777215);
        if ((float)entry.getCurrent(1) > 0.0f) {
            output = this.parseFloat((float)entry.getCurrent(1));
            fr.drawStringWithShadow(output, width + 45 - fr.getStringWidth(output) / 2, height - 7, 16776960);
        }
        this.color(new float[0]);
        GL11.glDisable(3042);
        GL11.glDisable(2977);
        GL11.glPopMatrix();
    }
    
    private void renderPlayerBar(final FontRenderer fr, final int offset, final GuiEntry entry) {
        GL11.glPushMatrix();
        GL11.glScalef(0.75f, 0.75f, 0.75f);
        GL11.glEnable(2977);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        final int shakeX = (int)(entry.damaged() ? (Maths.random(-5, 5) * MathHelper.clamp_float((float)(entry.getLastDamage() / (entry.getMax(0) / 5.0)), 0.1f, 1.0f)) : 0.0f);
        final int shakeY = (int)(entry.damaged() ? (Maths.random(-5, 5) * MathHelper.clamp_float((float)(entry.getLastDamage() / (entry.getMax(0) / 5.0)), 0.1f, 1.0f)) : 0.0f);
        final int width = 12 + shakeX;
        final int height = 10 + offset * 28 + shakeY;
        this.mc.getTextureManager().bindTexture(entry.getTexture());
        if (entry.damaged() || entry.getCurrent(0) <= 0.0) {
            this.drawTexturedModalRect(width, height, 0, (TitanConfig.barTextures == 1) ? 63 : 18, 90, 9);
        }
        else if (entry.healed()) {
            this.drawTexturedModalRect(width, height, 0, (TitanConfig.barTextures == 1) ? 72 : 27, 90, 9);
        }
        else {
            this.drawTexturedModalRect(width, height, 0, (TitanConfig.barTextures == 1) ? 54 : 9, 90, 9);
        }
        if (entry.getIndicator(0) > entry.getCurrent(0)) {
            this.color(new float[0]);
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 45 : 0, 90, 9, (float)entry.getIndicatorPerc(0));
        }
        if (entry.getCurrent(0) > 0.0) {
            if (((EntityLivingBase)entry.getEntry()).isPotionActive(Potion.wither)) {
                this.color(55.0f, 10.0f, 10.0f);
            }
            else if (((EntityLivingBase)entry.getEntry()).isPotionActive(Potion.poison)) {
                this.color(55.0f, 100.0f, 0.0f);
            }
            else if (entry.getEntry() instanceof EntityTameable || entry.getEntry() instanceof EntityHorse) {
                this.color(55.0f, 155.0f, 255.0f);
            }
            else if (entry.getEntry() instanceof EntityGolem) {
                this.color(65.0f, 122.0f, 255.0f);
            }
            else if (entry.getEntry() instanceof EntityPlayer) {
                this.color(255.0f, 0.0f, 0.0f);
            }
            else {
                this.color(55.0f, 200.0f, 0.0f);
            }
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 45 : 0, 90, 9, (float)entry.getCurrentPercSmooth(0));
            this.color(255.0f, 255.0f, 255.0f, 175.0f);
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 81 : 36, 90, 9, (float)entry.getCurrentPercSmooth(0));
        }
        if (entry.getCurrent(1) > 0.0) {
            if (((EntityLivingBase)entry.getEntry()).isPotionActive(Potion.wither)) {
                this.color(55.0f, 55.0f, 10.0f);
            }
            else if (((EntityLivingBase)entry.getEntry()).isPotionActive(Potion.poison)) {
                this.color(55.0f, 155.0f, 0.0f);
            }
            else if (entry.getEntry() instanceof EntityTameable) {
                this.color(55.0f, 255.0f, 255.0f);
            }
            else if (entry.getEntry() instanceof EntityPlayer) {
                this.color(255.0f, 200.0f, 0.0f);
            }
            else {
                this.color(150.0f, 200.0f, 0.0f);
            }
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 45 : 0, 90, 9, (float)entry.getCurrentPercSmooth(1));
            this.color(255.0f, 255.0f, 255.0f, 175.0f);
            this.drawBar(width, height, 0, (TitanConfig.barTextures == 1) ? 81 : 36, 90, 9, (float)entry.getCurrentPercSmooth(1));
        }
        this.color(new float[0]);
        int offsetA = 0;
        int armor = ((EntityLivingBase)entry.getEntry()).getTotalArmorValue();
        int offsetB = 0;
        while (armor > 0 && offsetA < 10) {
            if (armor > 1) {
                offsetB = 1;
                armor -= 2;
            }
            else {
                offsetB = 3;
                --armor;
            }
            this.drawTexturedModalRect(width + offsetA * 9 + shakeX, height + shakeY + 10, 90 + 9 * offsetB, 0, 9, 9);
            ++offsetA;
        }
        String output = this.parseFloat((float)entry.getCurrent(0) + (float)entry.getCurrent(1)) + ((entry.getCurrent(0) < entry.getMax(0)) ? (" / " + this.parseFloat((float)entry.getMax(0))) : "");
        fr.drawStringWithShadow(output, width + 45 - fr.getStringWidth(output) / 2, height + 1, (entry.getCurrent(0) > 0.0) ? -2039584 : -2097152);
        if (entry.is(Entity.class)) {
            output = ((Entity)entry.getEntry()).getCommandSenderName();
        }
        else {
            output = "Unknown";
        }
        fr.drawStringWithShadow(output, width + 45 - fr.getStringWidth(output) / 2, height - 8, -4144960);
        this.color(new float[0]);
        GL11.glDisable(3042);
        GL11.glDisable(2977);
        GL11.glPopMatrix();
    }
    
    private void renderBar(final ResourceLocation texture, final EntityDeity titan, final String outstring, final FontRenderer fr, final boolean flag, final float gfHealth, int barWidth, final int barHeight, final int y, int u, final int v, final int offset, final int namey, final int color) {
        barWidth -= titan.deathTicks;
        u += titan.deathTicks / 2;
        if (flag && barWidth > 0) {
            final Timer timer = new Timer(20.0f);
            final ScaledResolution res = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
            final int width = res.getScaledWidth();
            final int barWidthFilled = (int)(gfHealth * (barWidth + 1));
            final int x = width / 2 - barWidth / 2;
            this.mc.getTextureManager().bindTexture(texture);
            GL11.glEnable(2977);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            this.drawTexturedModalRect(x, y, u, v, barWidth, barHeight);
            if (barWidthFilled > 0) {
                this.drawTexturedModalRect(x, y, u, v + barHeight, barWidthFilled, barHeight);
            }
            if (titan instanceof EntityCreeperTitan && ((EntityCreeperTitan)titan).getPowered()) {
                this.drawTexturedModalRect(x, y, u + titan.ticksExisted * (titan.isEntityAlive() ? 3 : 1) + (int)timer.elapsedPartialTicks, v + barHeight * 4, barWidth, barHeight);
            }
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            fr.drawStringWithShadow(outstring, width / 2 - fr.getStringWidth(outstring) / 2 - offset, namey, color);
            String health = "";
            health = this.parseFloat(titan.getTitanHealth());
            fr.drawStringWithShadow(health, width / 2 - fr.getStringWidth(health) / 2, namey - 10, 12369084);
            GL11.glDisable(3042);
            GL11.glDisable(2977);
        }
    }
    
    private void renderNewBar(final FontRenderer fr, final int offset, final GuiEntry entry) {
        GL11.glPushMatrix();
        GL11.glEnable(2977);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        final ScaledResolution res = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
        final int shakeX = (int)(entry.damaged() ? (Maths.random(-5, 5) * MathHelper.clamp_float((float)(entry.getLastDamage() / (entry.getMax(0) / 100.0)), 0.1f, 1.0f)) : 0.0f);
        final int shakeY = (int)(entry.damaged() ? (Maths.random(-5, 5) * MathHelper.clamp_float((float)(entry.getLastDamage() / (entry.getMax(0) / 100.0)), 0.1f, 1.0f)) : 0.0f);
        final int width = res.getScaledWidth() / 2 - 104 + shakeX;
        final int height = offset * 26 + shakeY;
        final float size = entry.canRenderStamina() ? MathHelper.clamp_float((600.0f - entry.deathTicks) / 260.0f - 0.8f, 0.0f, 1.0f) : 0.0f;
        this.mc.getTextureManager().bindTexture(entry.getTexture());
        this.drawTexturedModalRect(width, height, 0, 0, 208, 30);
        if (entry.canRenderStamina() && entry.deathTicks < 150) {
            this.drawMirroredBar(width + 25, height + 20, 0, 62, 80, 3, size);
        }
        if (entry.getIndicator(0) > entry.getCurrent(0)) {
            this.color(new float[0]);
            this.drawBar(width + 2, height + 14, 0, 45, 204, 5, (float)entry.getIndicatorPerc(0));
            this.drawBar(width + 2, height + 14, 0, 40, 204, 5, (float)entry.getIndicatorPerc(0));
        }
        if (entry.getCurrent(0) > 0.0) {
            this.color((float)entry.rgb[0], (float)entry.rgb[1], (float)entry.rgb[2]);
            this.drawBar(width + 2, height + 14, 0, 35, 204, 5, (float)entry.getCurrentPerc(0));
            this.color(new float[0]);
            this.drawBar(width + 2, height + 14, 0, 30, 204, 5, (float)entry.getCurrentPerc(0));
        }
        if (entry.canRenderStamina() && entry.getIndicator(1) > entry.getCurrent(2)) {
            this.color(new float[0]);
            this.drawMirroredBar(width + 25, height + 20, 0, 53, 80, 3, (float)(entry.getIndicatorPerc(2) * size));
            this.drawMirroredBar(width + 25, height + 20, 0, 50, 80, 3, (float)(entry.getIndicatorPerc(2) * size));
        }
        if (entry.canRenderStamina() && entry.getCurrent(2) > 0.0) {
            this.color((float)entry.rgb[3], (float)entry.rgb[4], (float)entry.rgb[5]);
            this.drawMirroredBar(width + 25, height + 20, 0, 53, 80, 3, (float)(entry.getCurrentPerc(2) * size));
            this.color(new float[0]);
            this.drawMirroredBar(width + 25, height + 20, 0, 50, 80, 3, (float)(entry.getCurrentPerc(2) * size));
        }
        int color = 12632256;
        if (entry.getEntry() instanceof IDeity) {
            color = ((IDeity)entry.getEntry()).getNameColor();
        }
        if (entry.getEntry() instanceof IMinion) {
            color = TheTitans.getMinionColors(((IMinion)entry.getEntry()).getMinionTypeInt());
        }
        if (entry.getEntry() instanceof EntityWither) {
            color = 3223857;
        }
        if (entry.getEntry() instanceof EntityDragon) {
            color = 11796735;
        }
        String output;
        if (entry.is(Entity.class)) {
            output = EnumChatFormatting.BOLD + "" + EnumChatFormatting.ITALIC + ((Entity)entry.getEntry()).getCommandSenderName();
        }
        else if (entry.is(EventObject.class)) {
            output = ((EventObject)entry.getEntry()).getName();
        }
        else {
            output = "Unknown";
        }
        fr.drawStringWithShadow(output, width + 104 - fr.getStringWidth(output) / 2, height + 5, color);
        output = this.parseFloat((float)entry.getCurrent(0));
        fr.drawStringWithShadow(output, width + 104 - fr.getStringWidth(output) / 2, height + 14, 8553090);
        if (entry.getLastTotalDamage() != 0.0) {
            output = this.parseFloat((float)entry.getLastTotalDamage());
            fr.drawStringWithShadow((entry.getLastTotalDamage() >= entry.getMax(0)) ? ((entry.getLastTotalDamage() >= entry.getMax(0) + entry.getMax(0) * 0.1) ? "Overkill" : "Killed") : output, width + 200 - fr.getStringWidth(output) / 2 + entry.getHurtTime() / 8, height + 4, -4186112);
        }
        if (entry.getEntry() instanceof EntityTitan) {
            int moodcolor = 11842740;
            switch (((EntityTitan)entry.getEntry()).getMood()) {
                case -10: {
                    moodcolor = 8388608;
                    break;
                }
            }
            if (((EntityTitan)entry.getEntry()).isEntityAlive()) {
                fr.drawStringWithShadow("Mood: " + StatCollector.translateToLocal("acro.state." + ((EntityTitan)entry.getEntry()).getMood()), width + 104 - fr.getStringWidth(output) / 2, height + 23, moodcolor);
            }
        }
        this.color(new float[0]);
        GL11.glDisable(3042);
        GL11.glDisable(2977);
        GL11.glPopMatrix();
    }
    
    public static void showTitan(final int p_147046_0_, final int p_147046_1_, final int p_147046_2_, final EntityLivingBase p_147046_5_) {
        GL11.glEnable(2903);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_147046_0_, (float)p_147046_1_, 50.0f);
        GL11.glScalef((float)(-p_147046_2_), (float)p_147046_2_, (float)p_147046_2_);
        GL11.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
        if (p_147046_0_ == 700) {
            GL11.glRotatef(-90.0f, 0.0f, 1.0f, 0.0f);
        }
        final float f2 = p_147046_5_.renderYawOffset;
        final float f3 = p_147046_5_.rotationYaw;
        final float f4 = p_147046_5_.rotationPitch;
        final float f5 = p_147046_5_.prevRotationYawHead;
        final float f6 = p_147046_5_.rotationYawHead;
        GL11.glRotatef(135.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.enableStandardItemLighting();
        GL11.glRotatef(-135.0f, 0.0f, 1.0f, 0.0f);
        p_147046_5_.renderYawOffset = 0.0f;
        p_147046_5_.rotationYaw = 0.0f;
        p_147046_5_.rotationPitch = 0.0f;
        p_147046_5_.rotationYawHead = 0.0f;
        GL11.glTranslatef(p_147046_5_.prevRotationYawHead = 0.0f, p_147046_5_.yOffset, 0.0f);
        RenderManager.instance.renderEntityWithPosYaw(p_147046_5_, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        p_147046_5_.renderYawOffset = f2;
        p_147046_5_.rotationYaw = f3;
        p_147046_5_.rotationPitch = f4;
        p_147046_5_.prevRotationYawHead = f5;
        p_147046_5_.rotationYawHead = f6;
        GL11.glPopMatrix();
        RenderHelper.disableStandardItemLighting();
        GL11.glDisable(32826);
        OpenGlHelper.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glDisable(3553);
        OpenGlHelper.setActiveTexture(OpenGlHelper.defaultTexUnit);
    }
    
    private String parseFloat(final float value) {
        String input;
        if (value >= 1.0E36f) {
            input = "Infinity (" + (int)Math.floor(value / Float.MAX_VALUE * 100.0f) + "%)";
        }
        else if (value >= 1.0E33f) {
            input = Math.floor(value * 1.0E-32f) * 0.10000000149011612 + " Decillion";
        }
        else if (value >= 1.0E30f) {
            input = Math.floor(value * 1.0E-29f) / 10.0 + " Nonillion";
        }
        else if (value >= 1.0E27f) {
            input = Math.floor(value * 1.0E-26f) / 10.0 + " Octillion";
        }
        else if (value >= 1.0E24f) {
            input = Math.floor(value * 1.0E-23f) / 10.0 + " Septillion";
        }
        else if (value >= 1.0E21f) {
            input = Math.floor(value * 1.0E-20f) / 10.0 + " Sextillion";
        }
        else if (value >= 9.9999998E17f) {
            input = Math.floor(value * 1.0E-17f) / 10.0 + " Quintillion";
        }
        else if (value >= 9.9999999E14f) {
            input = Math.floor(value * 1.0E-14f) / 10.0 + " Quadrillion";
        }
        else if (value >= 1.0E12f) {
            input = Math.floor(value * 1.0E-11f) / 10.0 + " Trillion";
        }
        else if (value >= 1.0E9f) {
            input = Math.floor(value * 1.0E-8f) / 10.0 + " Billion";
        }
        else if (value >= 1000000.0f) {
            input = Math.floor(value * 1.0E-5f) / 10.0 + " Million";
        }
        else {
            input = (int)Math.floor(value) + "";
        }
        return input;
    }
    
    private void drawBar(final int x, final int y, final int u, final int v, final int width, final int height, float amount) {
        amount = MathHelper.clamp_float(amount, 0.0f, 1.0f);
        this.drawTexturedModalRect(x, y, u, v, (int)(width * amount), height);
    }
    
    private void drawMirroredBar(final int x, final int y, final int u, final int v, final int width, final int height, float amount) {
        amount = MathHelper.clamp_float(amount, 0.0f, 1.0f);
        this.drawTexturedModalRect(x + (int)(width - width * amount), y, u + (int)(width - width * amount), v, (int)(width * amount), height);
        this.drawTexturedModalRect(x + width, y, width, v, (int)(width * amount), height);
    }
    
    private void color(final float... values) {
        int index = 0;
        final float[] rgba = { 255.0f, 255.0f, 255.0f, 255.0f };
        for (int i = 0; i < values.length && index < 4; ++index, ++i) {
            rgba[index] = values[i];
        }
        GL11.glColor4f(MathHelper.clamp_float(rgba[0] / 255.0f, 0.0f, 1.0f), MathHelper.clamp_float(rgba[1] / 255.0f, 0.0f, 1.0f), MathHelper.clamp_float(rgba[2] / 255.0f, 0.0f, 1.0f), MathHelper.clamp_float(rgba[3] / 255.0f, 0.0f, 1.0f));
    }
}
