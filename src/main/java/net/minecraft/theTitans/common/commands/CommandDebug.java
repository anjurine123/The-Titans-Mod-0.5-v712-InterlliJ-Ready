// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.commands;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.common.network.NetworkHandler;
import net.minecraft.theTitans.common.network.packets.PacketPrintDebug;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandDebug extends CommandBase
{
    public String getCommandName() {
        return "debugger";
    }
    
    public int getRequiredPermissionLevel() {
        return 2;
    }
    
    public String getCommandUsage(final ICommandSender p_71518_1_) {
        return "command.thetitans.debugger.usage";
    }
    
    public void processCommand(final ICommandSender p_71515_1_, final String[] p_71515_2_) {
        final EntityPlayerMP entityplayermp = getCommandSenderAsPlayer(p_71515_1_);
        if (p_71515_2_.length > 0) {
            final String lowerCase = p_71515_2_[0].toLowerCase();
            switch (lowerCase) {
                case "print": {
                    NetworkHandler.sendClientPacket(new PacketPrintDebug(), entityplayermp);
                    break;
                }
                default: {
                    TheTitans.reflect.view(p_71515_2_);
                    break;
                }
            }
        }
    }
}
