// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.commands;

import net.minecraft.theTitans.client.api.userInterface.EnumPostMode;
import net.minecraft.theTitans.client.api.userInterface.GuiDialogueTip;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.common.network.NetworkHandler;
import net.minecraft.theTitans.common.network.packets.PacketWorldData;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandTitans extends CommandBase
{
    public String getCommandName() {
        return "quickenTitansProgress";
    }
    
    public int getRequiredPermissionLevel() {
        return 2;
    }
    
    public String getCommandUsage(final ICommandSender p_71518_1_) {
        return "commands.quickenprogress.usage";
    }
    
    public void processCommand(final ICommandSender sender, final String[] args) {
        final EntityPlayerMP player = getCommandSenderAsPlayer(sender);
        final World world = player.worldObj;
        if (!EventData.getBool(world, "PostDragon")) {
            EventData.saveInstance.setBoolean(world, "PostDragon", true);
            NetworkHandler.sendClientPacket(new PacketWorldData("PostDragon", true), new Object[0]);
            TheTitans.debug("The world is now post ender dragon");
            EventData.sendMessage(world, TheTitans.translateMult("event", "pretitan.postdragon", 5, new Object[0]));
        }
        if (!EventData.getBool(world, "PostWither")) {
            EventData.saveInstance.setBoolean(world, "PostWither", true);
            NetworkHandler.sendClientPacket(new PacketWorldData("PostWither", true), new Object[0]);
            TheTitans.debug("The world is now post wither");
            EventData.sendMessage(world, TheTitans.translateMult("event", "pretitan.postwither", 5, new Object[0]));
        }
        if (!EventData.isTitanMode(world)) {
            EventData.saveInstance.setBoolean(world, "PreTitanComplete", true);
            NetworkHandler.sendClientPacket(new PacketWorldData("PreTitanComplete", true), new Object[0]);
            TheTitans.debug("The world can now spawn and awaken titans");
            String context = TheTitans.translateMult("event", "pretitan.complete", 5, new Object[0]);
            GuiDialogueTip.init();
            GuiDialogueTip.preTitan.emit(new String[]{TheTitans.translateMult("event", "pretitan.postdragon", 5, new Object[0]), TheTitans.translateMult("event", "pretitan.postwither", 5, new Object[0]), context}, 0, EnumPostMode.INALL);
            EventData.sendMessage(world, context);
            EventData.sendMessage(world, "Pre Titan mode has been skipped.");
            world.playBroadcastSound(1018, (int)player.posX, (int)player.posY, (int)player.posZ, 0);
        }
        else {
            EventData.sendMessage(world, "You already are in Post Titan mode.");
        }
    }
    
    private void progress(final EntityPlayerMP player, final String name, final boolean flag) {
        EventData.setBool(player.worldObj, name, flag);
        NetworkHandler.sendClientPacket(new PacketWorldData(name, flag), new Object[0]);
        player.addChatMessage(new ChatComponentText(TheTitans.translate("commands", "titans.success", name, flag)));
    }
}
