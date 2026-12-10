// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI.client;

import cpw.mods.fml.client.FMLClientHandler;
import net.minecraft.world.World;
import cpw.mods.fml.relauncher.ReflectionHelper;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Timer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import thehippomaster.AnimationAPI.CommonProxy;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy
{
    private Timer mcTimer;
    
    @Override
    public void initTimer() {
        this.mcTimer = (Timer)ReflectionHelper.getPrivateValue((Class)Minecraft.class, (Object)Minecraft.getMinecraft(), AnimationAPI.fTimer);
    }
    
    @Override
    public float getPartialTick() {
        return this.mcTimer.renderPartialTicks;
    }
    
    @Override
    public World getWorldClient() {
        return FMLClientHandler.instance().getWorldClient();
    }
}
