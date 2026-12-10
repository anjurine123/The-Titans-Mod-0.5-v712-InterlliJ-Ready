// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.network.packets;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

public class PacketBase implements IMessage, IMessageHandler<PacketBase, IMessage>
{
    protected int test;
    
    public PacketBase() {
    }
    
    public PacketBase(final int value) {
        this.test = value;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.test = buffer.readInt();
    }
    
    public void toBytes(final ByteBuf buffer) {
        buffer.writeInt(this.test);
    }
    
    public PacketBase onMessage(final PacketBase message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            return this.onClientMessage(message, ctx);
        }
        return this.onServerMessage(message, ctx);
    }
    
    @SideOnly(Side.CLIENT)
    protected PacketBase onClientMessage(final PacketBase message, final MessageContext ctx) {
        return null;
    }
    
    protected PacketBase onServerMessage(final PacketBase message, final MessageContext ctx) {
        return null;
    }
}
