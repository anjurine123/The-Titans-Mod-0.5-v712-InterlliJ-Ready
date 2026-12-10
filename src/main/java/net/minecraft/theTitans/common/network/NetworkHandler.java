// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.network;

import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayerMP;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.common.network.packets.PacketWorldData;
import net.minecraft.theTitans.common.network.packets.PacketPlayerAlive;
import net.minecraft.theTitans.common.network.packets.PacketPrintDebug;
import net.minecraft.theTitans.common.network.packets.PacketRemoveBar;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkHandler
{
    public static final SimpleNetworkWrapper instance;
    private static int ID;
    
    public static void preInit() {
        register(PacketRemoveBar.class);
        register(PacketPrintDebug.class);
        register(PacketPlayerAlive.class);
        register(PacketWorldData.class, Side.CLIENT);
    }
    
    public static boolean sendClientPacket(final IMessage message, final Object... targets) {
        if (message == null) {
            return false;
        }
        if (targets.length > 0 && targets[0] != null) {
            if (targets[0] instanceof Integer) {
                NetworkHandler.instance.sendToDimension(message, (int)targets[0]);
            }
            else {
                if (!(targets[0] instanceof EntityPlayerMP)) {
                    return false;
                }
                NetworkHandler.instance.sendTo(message, (EntityPlayerMP)targets[0]);
            }
        }
        else {
            NetworkHandler.instance.sendToAll(message);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean sendServerPacket(final IMessage message) {
        if (message == null) {
            return false;
        }
        NetworkHandler.instance.sendToServer(message);
        return true;
    }
    
    private static <T extends IMessage & IMessageHandler<T, IMessage>> void register(final Class<T> packetXHandler) {
        register(packetXHandler, packetXHandler, (Side) null);
    }
    
    private static <T extends IMessage & IMessageHandler<T, IMessage>> void register(final Class<T> packetXHandler, final Side... side) {
        register(packetXHandler, packetXHandler, side);
    }
    
    private static <T extends IMessage> void register(final Class<? extends IMessageHandler<T, IMessage>> handler, final Class<T> packet, final Side... side) {
        if (side[0] == null) {
            NetworkHandler.instance.registerMessage((Class)handler, (Class)packet, NetworkHandler.ID++, Side.CLIENT);
            NetworkHandler.instance.registerMessage((Class)handler, (Class)packet, NetworkHandler.ID++, Side.SERVER);
            return;
        }
        NetworkHandler.instance.registerMessage((Class)handler, (Class)packet, NetworkHandler.ID++, side[0]);
    }
    
    static {
        instance = NetworkRegistry.INSTANCE.newSimpleChannel(TheTitans.MODID);
        NetworkHandler.ID = -1;
    }
}
