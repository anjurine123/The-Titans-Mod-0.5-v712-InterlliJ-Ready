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

public class ItemTeleporter2 extends ItemBase
{
    public ItemTeleporter2() {
        super("teleporter2");
        this.maxStackSize = 1;
    }
    
    public ItemStack onItemRightClick(final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn) {
        if (!worldIn.isRemote) {
            if (playerIn.worldObj.provider instanceof WorldProviderEnd) {
                final List<?> list = playerIn.worldObj.getEntitiesWithinAABB(EntityDragon.class, playerIn.boundingBox.expand(256.0, 256.0, 256.0));
                if (list != null && playerIn.timeUntilPortal <= 0) {
                    if (!list.isEmpty()) {
                        playerIn.addChatMessage(new ChatComponentText("(The Ender Dragon is blocking the use of the Item)"));
                        playerIn.timeUntilPortal = 20;
                    }
                    else if (playerIn.posX < 5.0 && playerIn.posX > -5.0 && playerIn.posZ < 5.0 && playerIn.posZ > -5.0) {
                        playerIn.addChatMessage(new ChatComponentText("(A rush of energy surges through you as you are sent to another realm.)"));
                        playerIn.motionY = 3.0;
                        MinecraftServer.getServer().getConfigurationManager().transferPlayerToDimension((EntityPlayerMP)playerIn, 201, new TeleporterNull((WorldServer)playerIn.worldObj));
                        playerIn.timeUntilPortal = 300;
                        playerIn.triggerAchievement(TitansAchievments.nowhereTime);
                        return itemStackIn;
                    }
                }
            }
            else if (playerIn.worldObj.provider instanceof WorldProviderHell) {
                playerIn.addChatMessage(new ChatComponentText("(All you hear is the sounds of the Nether.)"));
            }
            else if (playerIn.worldObj.provider instanceof WorldProviderVoid) {
                playerIn.addChatMessage(new ChatComponentText("(Some great all-powerful force stops you from leaving.)"));
            }
            else if (playerIn.worldObj.provider instanceof WorldProviderNowhere) {
                playerIn.addChatMessage(new ChatComponentText("(The item fails to function.)"));
            }
            else {
                playerIn.addChatMessage(new ChatComponentText("(The item appears to resinate with quantum energy.)"));
            }
        }
        itemStackIn.hasTagCompound();
        playerIn.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return itemStackIn;
    }
}
