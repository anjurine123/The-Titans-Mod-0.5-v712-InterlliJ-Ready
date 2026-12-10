// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.network.packets;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

public class PacketPlayerAlive implements IMessage, IMessageHandler<PacketPlayerAlive, IMessage>
{
    protected String username;
    
    public PacketPlayerAlive() {
    }
    
    public PacketPlayerAlive(final String username) {
        this.username = username;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.username = ByteBufUtils.readUTF8String(buffer);
    }
    
    public void toBytes(final ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, this.username);
    }
    
    public PacketPlayerAlive onMessage(final PacketPlayerAlive message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            return this.onClientMessage(message, ctx);
        }
        return this.onServerMessage(message, ctx);
    }
    
    @SideOnly(Side.CLIENT)
    protected PacketPlayerAlive onClientMessage(final PacketPlayerAlive message, final MessageContext ctx) {
        if (message.username.equals(Minecraft.getMinecraft().thePlayer.getCommandSenderName())) {
            Minecraft.getMinecraft().thePlayer.isDead = false;
            Minecraft.getMinecraft().thePlayer.deathTime = -1;
            return null;
        }
        for (final Object object : Minecraft.getMinecraft().theWorld.playerEntities) {
            if (object != null && object instanceof EntityPlayer && ((EntityPlayer)object).getCommandSenderName().equals(message.username)) {
                ((EntityPlayer)object).isDead = false;
                ((EntityPlayer)object).deathTime = -1;
                break;
            }
        }
        return null;
    }
    
    protected PacketPlayerAlive onServerMessage(final PacketPlayerAlive message, final MessageContext ctx) {
        return null;
    }
}
