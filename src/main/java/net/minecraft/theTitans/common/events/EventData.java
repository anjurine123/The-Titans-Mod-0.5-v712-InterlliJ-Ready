// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.events;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.potion.Potion;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.items.ItemTitanArmor;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class EventData
{
    public static TitanSavedData saveInstance;
    public static WorldServer deleteWorld;
    
    public static boolean isPreTitanMode(final World worldObj) {
        return !getBool(worldObj, "PreTitanComplete") && !getBool(worldObj, "TitanComplete") && !getBool(worldObj, "PostTitanComplete");
    }
    
    public static boolean isTitanMode(final World worldObj) {
        return !getBool(worldObj, "TitanComplete") && !getBool(worldObj, "PostTitanComplete") && getBool(worldObj, "PreTitanComplete");
    }
    
    public static boolean isPostTitanMode(final World worldObj) {
        return !getBool(worldObj, "PostTitanComplete") && getBool(worldObj, "TitanComplete") && getBool(worldObj, "PreTitanComplete");
    }
    
    public static boolean isEndGame(final World worldObj) {
        return getBool(worldObj, "PostTitanComplete") && getBool(worldObj, "TitanComplete") && getBool(worldObj, "PreTitanComplete");
    }
    
    public static boolean getBool(final World worldObj, final String key) {
        if (EventData.saveInstance == null) {
            EventData.saveInstance = TitanSavedData.getStorageData(worldObj);
            TheTitans.error("saveInstance returned null. saveInstance should of been initialized first", new NullPointerException());
            return false;
        }
        return EventData.saveInstance.getBoolean(worldObj, key);
    }
    
    public static void setBool(final World worldObj, final String key, final boolean flag) {
        if (EventData.saveInstance == null) {
            EventData.saveInstance = TitanSavedData.getStorageData(worldObj);
            TheTitans.error("saveInstance returned null. saveInstance should of been initialized first", new NullPointerException());
            return;
        }
        EventData.saveInstance.setBoolean(worldObj, key, flag);
    }
    
    public static void sendMessage(final World worldObj, final String message) {
        if (!worldObj.isRemote && !worldObj.playerEntities.isEmpty()) {
            sendMessage(worldObj, message, worldObj.playerEntities.toArray());
        }
    }
    
    public static void sendMessage(final World worldObj, final String message, final Object... players) {
        if (!worldObj.isRemote) {
            for (Object player : players) {
                if (player != null && player instanceof EntityPlayer) {
                    ((EntityPlayer) player).addChatMessage(new ChatComponentTranslation(message, new Object[0]));
                }
            }
        }
    }
    
    public static void queueDeleteWorld(final String message) {
        final MinecraftServer server = MinecraftServer.getServer();
        TheTitans.reflect.set(MinecraftServer.class, server, true, "worldIsBeingDeleted", "field_71290_O");
        server.initiateShutdown();
        EventData.deleteWorld = server.worldServers[0];
        TheTitans.info("Stopping server");
        if (server.func_147137_ag() != null) {
            server.func_147137_ag().terminateEndpoints();
        }
        if (server.getConfigurationManager() != null) {
            TheTitans.info("Remove players");
            for (int i = 0; i < server.getConfigurationManager().playerEntityList.size(); ++i) {
                ((EntityPlayerMP)server.getConfigurationManager().playerEntityList.get(i)).playerNetServerHandler.kickPlayerFromServer(I18n.format(message, new Object[0]));
            }
        }
        if (server.worldServers != null) {
            for (int i = 0; i < server.worldServers.length; ++i) {
                final WorldServer worldserver = server.worldServers[i];
                MinecraftForge.EVENT_BUS.post(new WorldEvent.Unload(worldserver));
                worldserver.flush();
            }
        }
        if (server.getPlayerUsageSnooper().isSnooperRunning()) {
            server.getPlayerUsageSnooper().stopSnooper();
        }
    }
    
    public static void deleteWorld(final WorldServer world) {
        EventData.deleteWorld = null;
        if (world == null) {
            return;
        }
        TheTitans.debug("Attempting to delete " + world.getWorldInfo().getWorldName());
        final MinecraftServer server = (MinecraftServer)TheTitans.reflect.get(WorldServer.class, world, "mcServer", "field_73061_a");
        server.getActiveAnvilConverter().flushCache();
        if (!server.getActiveAnvilConverter().deleteWorldDirectory(world.getSaveHandler().getWorldDirectoryName())) {
            TheTitans.warn("Deletion Failed. Retrying...");
            EventData.deleteWorld = world;
        }
    }
    
    public static void damageEntity(final EntityLivingBase entity, final DamageSource source, float damage) {
        float armor = 0.0f;
        if (damage >= entity.getHealth()) {
            damage = entity.getHealth() - 0.01f;
        }
        if (damage > 0.0f) {
            if (entity instanceof EntityPlayer) {
                for (int i = 1; i <= 4; ++i) {
                    final ItemStack stack = entity.getEquipmentInSlot(i);
                    if (stack != null) {
                        stack.setItemDamage((int)Math.min(stack.getItemDamage() + damage / 100.0, stack.getMaxDamage()));
                        if (stack.getItem() instanceof ItemTitanArmor) {
                            damage *= ((ItemTitanArmor)stack.getItem()).getTitanResistance();
                            armor += ((ItemTitanArmor)stack.getItem()).getTitanArmor();
                        }
                    }
                }
                if (armor > 24.0f) {
                    damage /= armor + 1.0f;
                }
                else {
                    final float j = 25.0f - armor;
                    final float f1 = damage * j;
                    damage = f1 / 25.0f;
                }
            }
            damage = applyArmorCalculations(entity, source, damage);
            final float f2;
            damage = (f2 = applyPotionDamageCalculations(entity, source, damage));
            damage = Math.max(damage - entity.getAbsorptionAmount(), 0.0f);
            entity.setAbsorptionAmount(entity.getAbsorptionAmount() - (f2 - damage));
            if (damage != 0.0f) {
                final float f3 = entity.getHealth();
                entity.setHealth(f3 - damage);
                entity.func_110142_aN().func_94547_a(source, f3, damage);
                entity.setAbsorptionAmount(entity.getAbsorptionAmount() - damage);
                if (!entity.isEntityAlive() && entity.getHealth() <= 0.0f) {
                    entity.onDeath(source);
                    entity.worldObj.setEntityState(entity, (byte)3);
                }
            }
        }
    }
    
    protected static float applyArmorCalculations(final EntityLivingBase entity, final DamageSource p_70655_1_, float damage) {
        if (!p_70655_1_.isUnblockable()) {
            final float armor = (float)entity.getTotalArmorValue();
            if (armor > 24.0f) {
                damage /= armor + 1.0f;
            }
            else {
                final float i = 25.0f - armor;
                final float f1 = damage * i;
                damage = f1 / 25.0f;
            }
        }
        return damage;
    }
    
    protected static float applyPotionDamageCalculations(final EntityLivingBase entity, final DamageSource p_70672_1_, float p_70672_2_) {
        if (p_70672_1_.isDamageAbsolute()) {
            return p_70672_2_;
        }
        if (entity.isPotionActive(Potion.resistance) && p_70672_1_ != DamageSource.outOfWorld) {
            final int i = (entity.getActivePotionEffect(Potion.resistance).getAmplifier() + 1) * 5;
            final int j = 25 - i;
            final float f1 = p_70672_2_ * j;
            p_70672_2_ = f1 / 25.0f;
        }
        if (p_70672_2_ <= 0.0f) {
            return 0.0f;
        }
        int i = EnchantmentHelper.getEnchantmentModifierDamage(entity.getLastActiveItems(), p_70672_1_);
        if (i > 20) {
            i = 20;
        }
        if (i > 0) {
            final int j = 25 - i;
            final float f1 = p_70672_2_ * j;
            p_70672_2_ = f1 / 25.0f;
        }
        return p_70672_2_;
    }
}
