// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.network.packets;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

public class PacketPrintDebug implements IMessage, IMessageHandler<PacketPrintDebug, IMessage>
{
    public void fromBytes(final ByteBuf buffer) {
    }
    
    public void toBytes(final ByteBuf buffer) {
    }
    
    public PacketPrintDebug onMessage(final PacketPrintDebug message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            return this.onClientMessage(message, ctx);
        }
        return this.onServerMessage(message, ctx);
    }
    
    @SideOnly(Side.CLIENT)
    protected PacketPrintDebug onClientMessage(final PacketPrintDebug message, final MessageContext ctx) {
        TheTitans.logger.printErrors();
        return null;
    }
    
    protected PacketPrintDebug onServerMessage(final PacketPrintDebug message, final MessageContext ctx) {
        return null;
    }
}
