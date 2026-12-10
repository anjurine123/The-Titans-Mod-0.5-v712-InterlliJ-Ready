// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI.packet;

import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;
import thehippomaster.AnimationAPI.AnimationAPI;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import cpw.mods.fml.common.network.simpleimpl.IMessage;

public class PacketAnim implements IMessage
{
    private byte animID;
    private int entityID;
    
    public PacketAnim() {
    }
    
    public PacketAnim(final byte anim, final int entity) {
        this.animID = anim;
        this.entityID = entity;
    }
    
    public void toBytes(final ByteBuf buffer) {
        buffer.writeByte(this.animID);
        buffer.writeInt(this.entityID);
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.animID = buffer.readByte();
        this.entityID = buffer.readInt();
    }
    
    public static class Handler implements IMessageHandler<PacketAnim, IMessage>
    {
        public IMessage onMessage(final PacketAnim packet, final MessageContext ctx) {
            final World world = AnimationAPI.proxy.getWorldClient();
            final IAnimatedEntity entity = (IAnimatedEntity)world.getEntityByID(packet.entityID);
            if (entity != null && packet.animID != -1) {
                entity.setAnimID(packet.animID);
                if (packet.animID == 0) {
                    entity.setAnimTick(0);
                }
            }
            return null;
        }
    }
}
