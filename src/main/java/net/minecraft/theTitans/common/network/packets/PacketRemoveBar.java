// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.network.packets;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

public class PacketRemoveBar implements IMessage, IMessageHandler<PacketRemoveBar, IMessage>
{
    private String uuid;
    
    public PacketRemoveBar() {
    }
    
    public PacketRemoveBar(final String uuid) {
        this.uuid = uuid;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.uuid = ByteBufUtils.readUTF8String(buffer);
    }
    
    public void toBytes(final ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, this.uuid);
    }
    
    public PacketRemoveBar onMessage(final PacketRemoveBar message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            return this.onClientMessage(message, ctx);
        }
        return this.onServerMessage(message, ctx);
    }
    
    @SideOnly(Side.CLIENT)
    protected PacketRemoveBar onClientMessage(final PacketRemoveBar message, final MessageContext ctx) {
        TheTitans.debug("Removing bar: " + message.uuid);
        ClientProxy.ingameGui.queueRemove(message.uuid);
        return null;
    }
    
    protected PacketRemoveBar onServerMessage(final PacketRemoveBar message, final MessageContext ctx) {
        return null;
    }
}
