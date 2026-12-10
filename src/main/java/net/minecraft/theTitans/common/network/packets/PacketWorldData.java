// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.network.packets;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.client.Minecraft;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

public class PacketWorldData implements IMessage, IMessageHandler<PacketWorldData, IMessage>
{
    protected String name;
    protected boolean truth;
    
    public PacketWorldData() {
    }
    
    public PacketWorldData(final String name, final boolean truth) {
        this.name = name;
        this.truth = truth;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.name = ByteBufUtils.readUTF8String(buffer);
        this.truth = buffer.readBoolean();
    }
    
    public void toBytes(final ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, this.name);
        buffer.writeBoolean(this.truth);
    }
    
    public PacketWorldData onMessage(final PacketWorldData message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            return this.onClientMessage(message, ctx);
        }
        return this.onServerMessage(message, ctx);
    }
    
    @SideOnly(Side.CLIENT)
    protected PacketWorldData onClientMessage(final PacketWorldData message, final MessageContext ctx) {
        if (Minecraft.getMinecraft().theWorld != null) {
            EventData.setBool(Minecraft.getMinecraft().theWorld, message.name, message.truth);
        }
        return null;
    }
    
    protected PacketWorldData onServerMessage(final PacketWorldData message, final MessageContext ctx) {
        return null;
    }
}
