// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common;

import java.util.HashMap;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.world.World;
import java.util.List;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.ChunkCoordIntPair;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import java.util.Map;
import net.minecraftforge.common.ForgeChunkManager;

public class ChunkLoadingEvent implements ForgeChunkManager.LoadingCallback
{
    public static ChunkLoadingEvent instance;
    public static Map<Entity, ForgeChunkManager.Ticket> ticketList;
    public static Map<Entity, ArrayList<ChunkCoordIntPair>> chunkList;
    public static boolean hasReportedIssue;
    
    public static void init() {
        ChunkLoadingEvent.instance = new ChunkLoadingEvent();
        MinecraftForge.EVENT_BUS.register(ChunkLoadingEvent.instance);
        ForgeChunkManager.setForcedChunkLoadingCallback(TheTitans.modInstance, ChunkLoadingEvent.instance);
    }
    
    public static void updateLoaded(final Entity mob) {
        final ArrayList<ChunkCoordIntPair> dragonChunks = new ArrayList<>();
        for (int xx = (int)mob.posX / 16 - 2; xx <= (int)mob.posX / 16 + 2; ++xx) {
            for (int zz = (int)mob.posZ / 16 - 2; zz <= (int)mob.posZ / 16 + 2; ++zz) {
                dragonChunks.add(new ChunkCoordIntPair(xx, zz));
            }
        }
        if (ChunkLoadingEvent.chunkList.containsKey(mob) && dragonChunks.hashCode() == ChunkLoadingEvent.chunkList.get(mob).hashCode()) {
            return;
        }
        if (ChunkLoadingEvent.ticketList.containsKey(mob)) {
            final ForgeChunkManager.Ticket ticket = ChunkLoadingEvent.ticketList.get(mob);
            ForgeChunkManager.releaseTicket(ticket);
        }
        final ForgeChunkManager.Ticket ticket = ForgeChunkManager.requestTicket(TheTitans.modInstance, mob.worldObj, ForgeChunkManager.Type.ENTITY);
        if (ticket != null) {
            ticket.bindEntity(mob);
            ticket.setChunkListDepth(25);
            ChunkLoadingEvent.ticketList.put(mob, ticket);
        }
        for (final ChunkCoordIntPair pos : dragonChunks) {
            ForgeChunkManager.forceChunk(ticket, pos);
        }
        ChunkLoadingEvent.chunkList.put(mob, dragonChunks);
    }
    
    public static void stopLoading(final Entity guardian) {
        if (!ChunkLoadingEvent.ticketList.containsKey(guardian)) {
            return;
        }
        final ForgeChunkManager.Ticket ticket = ChunkLoadingEvent.ticketList.get(guardian);
        ForgeChunkManager.releaseTicket(ticket);
        ChunkLoadingEvent.ticketList.remove(guardian);
    }
    
    public void ticketsLoaded(final List<ForgeChunkManager.Ticket> tickets, final World world) {
        if (!tickets.isEmpty()) {
            for (final ForgeChunkManager.Ticket ticket : tickets) {
                ForgeChunkManager.releaseTicket(ticket);
            }
        }
    }
    
    static {
        ChunkLoadingEvent.ticketList = new HashMap<>();
        ChunkLoadingEvent.chunkList = new HashMap<>();
        ChunkLoadingEvent.hasReportedIssue = false;
    }
}
