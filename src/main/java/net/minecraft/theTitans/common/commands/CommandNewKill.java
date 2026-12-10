// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.commands;

import net.minecraft.util.DamageSource;
import java.util.List;

import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandNewKill extends CommandBase
{
    public String getCommandName() {
        return "kill";
    }
    
    public int getRequiredPermissionLevel() {
        return 0;
    }
    
    public String getCommandUsage(final ICommandSender p_71518_1_) {
        return "commands.kill.usage";
    }
    
    public void processCommand(final ICommandSender p_71515_1_, String[] p_71515_2_) {
        final EntityPlayerMP entityplayermp = getCommandSenderAsPlayer(p_71515_1_);
        if (p_71515_2_.length > 0) {
            int killed = 0;
            boolean forced = false;
            if (p_71515_2_.length > 1 && p_71515_2_[p_71515_2_.length - 1].equals("true")) {
                forced = true;
                final String[] arg = new String[p_71515_2_.length - 1];
                System.arraycopy(p_71515_2_, 0, arg, 0, p_71515_2_.length - 1);
                p_71515_2_ = arg;
            }
            final List<?> list = entityplayermp.worldObj.loadedEntityList;
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    final String join = String.join(" ", p_71515_2_);
                    switch (join) {
                        case "all": {
                            if (entity.isEntityAlive() && !(entity instanceof EntityPlayerMP)) {
                                this.kill(entity, forced);
                                ++killed;
                                break;
                            }
                            break;
                        }
                        case "players": {
                            if (entity.isEntityAlive() && entity instanceof EntityPlayerMP) {
                                this.kill(entity, forced);
                                ++killed;
                                break;
                            }
                            break;
                        }
                        case "mobs": {
                            if (entity.isEntityAlive() && !(entity instanceof EntityPlayerMP) && entity instanceof EntityLivingBase) {
                                this.kill(entity, forced);
                                ++killed;
                                break;
                            }
                            break;
                        }
                        case "hostile": {
                            if (entity.isEntityAlive() && !(entity instanceof EntityPlayerMP) && entity instanceof EntityMob) {
                                this.kill(entity, forced);
                                ++killed;
                                break;
                            }
                            break;
                        }
                        case "passive": {
                            if (entity.isEntityAlive() && !(entity instanceof EntityPlayerMP) && entity instanceof EntityAnimal) {
                                this.kill(entity, forced);
                                ++killed;
                                break;
                            }
                            break;
                        }
                        case "neutral": {
                            if (entity.isEntityAlive() && !(entity instanceof EntityPlayerMP) && (entity instanceof EntityTameable || entity instanceof EntityGolem)) {
                                this.kill(entity, forced);
                                ++killed;
                                break;
                            }
                            break;
                        }
                        case "items": {
                            if (entity instanceof EntityItem || entity instanceof EntityXPOrb) {
                                this.kill(entity, true);
                                ++killed;
                                break;
                            }
                            break;
                        }
                        default: {
                            if (entity.isEntityAlive() && entity.getCommandSenderName().equals(String.join(" ", p_71515_2_))) {
                                this.kill(entity, forced);
                                ++killed;
                                break;
                            }
                            break;
                        }
                    }
                }
                if (killed < 1) {
                    p_71515_1_.addChatMessage(new ChatComponentTranslation("commands.kill.fail.b", new Object[0]));
                }
                else {
                    p_71515_1_.addChatMessage(new ChatComponentTranslation("commands.kill.success", new Object[] { killed }));
                }
            }
            else {
                p_71515_1_.addChatMessage(new ChatComponentTranslation("commands.kill.fail.a", new Object[0]));
            }
        }
        else {
            p_71515_1_.addChatMessage(new ChatComponentTranslation("commands.kill.usage", new Object[0]));
        }
    }
    
    private void kill(final Entity entity, final boolean forced) {
        if (forced) {
            entity.isDead = true;
        }
        else {
            entity.attackEntityFrom(DamageSource.outOfWorld, Float.MAX_VALUE);
        }
    }
}
