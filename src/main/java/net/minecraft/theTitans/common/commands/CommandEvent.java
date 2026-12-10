// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.commands;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.misc.EntityWraith;
import net.minecraft.entity.misc.EntityUndeadOther;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.misc.EntityEvilGolem;
import net.minecraft.theTitans.common.events.EventObject;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

import java.util.Objects;

public class CommandEvent extends CommandBase
{
    public String getCommandName() {
        return "event";
    }
    
    public int getRequiredPermissionLevel() {
        return 2;
    }
    
    public String getCommandUsage(final ICommandSender p_71518_1_) {
        return "command.thetitans.event.usage";
    }
    
    public void processCommand(final ICommandSender p_71515_1_, final String[] p_71515_2_) {
        final EntityPlayerMP entityplayermp = getCommandSenderAsPlayer(p_71515_1_);
        if (p_71515_2_.length > 0) {
            final String lowerCase = p_71515_2_[0].toLowerCase();
            switch (lowerCase) {
                case "zombiehoard": {
                    Objects.requireNonNull(EventObject.create(entityplayermp, entityplayermp.worldObj, "zombie_hoard", 5.0, 256.0)).addMiniBosses(EntityEvilGolem.class).addCommon(EntityZombie.class, EntitySkeleton.class, EntityUndeadOther.class).addRare(EntityWraith.class).setTimeRange(false, false, true, true).start(0, 0, 50, new int[0]);
                    break;
                }
                case "spiderhoard": {
                    Objects.requireNonNull(EventObject.create(entityplayermp, entityplayermp.worldObj, "spider_hoard", 5.0, 256.0)).addCommon(EntitySpider.class).addRare(EntityWraith.class).start(0, 0, 200, new int[0]);
                    break;
                }
            }
        }
    }
}
