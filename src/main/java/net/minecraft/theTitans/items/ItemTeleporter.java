// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.common.events.TeleporterNull;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemTeleporter extends ItemBase
{
    public ItemTeleporter() {
        super("teleporter");
        this.maxStackSize = 1;
    }
    
    public ItemStack onItemRightClick(final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn) {
        if (!worldIn.isRemote) {
            if (playerIn.worldObj.provider instanceof WorldProviderEnd) {
                final List<?> list = playerIn.worldObj.getEntitiesWithinAABB(EntityDragon.class, playerIn.boundingBox.expand(256.0, 256.0, 256.0));
                if (list != null && playerIn.timeUntilPortal <= 0) {
                    if (!list.isEmpty()) {
                        playerIn.addChatMessage(new ChatComponentText("I can't do that when the Ender Dragon's still here! Kill it first."));
                        playerIn.timeUntilPortal = 20;
                    }
                    else if (playerIn.posX < 5.0 && playerIn.posX > -5.0 && playerIn.posZ < 5.0 && playerIn.posZ > -5.0) {
                        playerIn.addChatMessage(new ChatComponentText("Master! More food is coming for you!"));
                        playerIn.motionY = 3.0;
                        MinecraftServer.getServer().getConfigurationManager().transferPlayerToDimension((EntityPlayerMP)playerIn, 200, new TeleporterNull((WorldServer)playerIn.worldObj));
                        playerIn.timeUntilPortal = 300;
                        playerIn.triggerAchievement(TitansAchievments.voidTime);
                        return itemStackIn;
                    }
                }
            }
            else if (playerIn.worldObj.provider instanceof WorldProviderHell) {
                playerIn.addChatMessage(new ChatComponentText("(You hear the distant crys of a long, forgotten voice. It's very ancient.)"));
            }
            else if (playerIn.worldObj.provider instanceof WorldProviderVoid) {
                playerIn.addChatMessage(new ChatComponentText("Stop talking to me and feed my Master!"));
            }
            else if (playerIn.worldObj.provider instanceof WorldProviderNowhere) {
                playerIn.addChatMessage(new ChatComponentText("Why have you brought me here? Get me out!"));
            }
            else {
                playerIn.addChatMessage(new ChatComponentText("(The ancient crys still abode. It's as if they are saying 'All things must End')"));
            }
            return itemStackIn;
        }
        itemStackIn.hasTagCompound();
        playerIn.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return itemStackIn;
    }
}
