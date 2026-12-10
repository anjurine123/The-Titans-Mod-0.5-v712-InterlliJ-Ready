// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.commands;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.titan.EntityTitanSpirit;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.Entity;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandClearMinions extends CommandBase
{
    public String getCommandName() {
        return "clearMinions";
    }
    
    public int getRequiredPermissionLevel() {
        return 0;
    }
    
    public String getCommandUsage(final ICommandSender p_71518_1_) {
        return "commands.killminions.usage";
    }
    
    public void processCommand(final ICommandSender p_71515_1_, final String[] p_71515_2_) {
        final EntityPlayerMP entityplayermp = getCommandSenderAsPlayer(p_71515_1_);
        p_71515_1_.addChatMessage(new ChatComponentTranslation("commands.killminions.processing", new Object[0]));
        final List<?> list = entityplayermp.worldObj.loadedEntityList;
        if (!list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null && !(entity instanceof EntityTitan) && !(entity instanceof IBossDisplayData) && (!entity.isEntityAlive() || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.SkeletonPart") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.SpiderPig") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.CreeperMinionEgg") || entity instanceof IMinion || entity instanceof EntityGhast || entity instanceof EntitySlime || entity instanceof EntityFallingBlock || entity instanceof EntityWaterMob || entity instanceof EntityMob || entity instanceof EntityAnimal && !(entity instanceof EntityWolf) || entity instanceof EntityAmbientCreature || entity.getClass().getCanonicalName().startsWith("danger.orespawn") || entity instanceof EntityFireball || entity instanceof EntityTNTPrimed || entity instanceof EntityItem || entity instanceof EntityXPOrb || entity instanceof IProjectile)) {
                    entity.setDead();
                }
                if (entity instanceof EntityItem) {
                    entity.setDead();
                }
                if (entity != null && entity.isEntityAlive() && entity instanceof EntityTitanSpirit) {
                    ((EntityTitanSpirit) entity).setVesselHunting(false);
                }
            }
        }
        p_71515_1_.addChatMessage(new ChatComponentTranslation("commands.killminions.success", new Object[0]));
    }
}
