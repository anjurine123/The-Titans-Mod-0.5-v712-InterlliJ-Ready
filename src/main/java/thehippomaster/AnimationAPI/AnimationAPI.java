// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.Entity;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.relauncher.Side;
import thehippomaster.AnimationAPI.packet.PacketAnim;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.Mod;

@Mod(modid = "TitansAnimationAPI", name = "TitansAnimationAPI", version = "1.2.4")
public class AnimationAPI
{
    @Mod.Instance("AnimationAPI")
    public static AnimationAPI instance;
    @SidedProxy(clientSide = "thehippomaster.AnimationAPI.client.ClientProxy", serverSide = "thehippomaster.AnimationAPI.CommonProxy")
    public static CommonProxy proxy;
    public static SimpleNetworkWrapper wrapper;
    public static final String[] fTimer;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent e) {
        (AnimationAPI.wrapper = NetworkRegistry.INSTANCE.newSimpleChannel("AnimAPI")).registerMessage((Class)PacketAnim.Handler.class, (Class)PacketAnim.class, 0, Side.CLIENT);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent e) {
        AnimationAPI.proxy.initTimer();
    }
    
    public static boolean isClient() {
        return FMLCommonHandler.instance().getSide().isClient();
    }
    
    public static boolean isEffectiveClient() {
        return FMLCommonHandler.instance().getEffectiveSide().isClient();
    }
    
    public static void sendAnimPacket(final IAnimatedEntity entity, final int animID) {
        if (isEffectiveClient()) {
            return;
        }
        entity.setAnimID(animID);
        AnimationAPI.wrapper.sendToAll(new PacketAnim((byte)animID, ((Entity)entity).getEntityId()));
    }
    
    static {
        fTimer = new String[] { "field_71428_T", "S", "timer" };
    }
}
