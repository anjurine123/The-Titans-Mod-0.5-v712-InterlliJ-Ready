// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.events;

import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.World;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldSavedData;

import java.util.Objects;

public class TitanSavedData extends WorldSavedData
{
    private NBTTagCompound data;
    public static final String DATA_NAME = "thetitans_TitanData";
    private boolean preTitanComplete;
    private boolean titanComplete;
    private boolean postTitanComplete;
    private final boolean[] postEvent;
    private boolean postEnderDragon;
    private boolean postWither;
    private boolean postTwilight;
    private boolean postEmperorSkulling;
    private boolean postFirstTemplar;
    private boolean postFirstArbitrator;
    private boolean postFirstGrandmaster;
    private boolean postFirstLord;
    private boolean postFirstOGTitan;
    private boolean postFirstTitan;
    private boolean postFirstLesserTitan;
    private boolean postFirstAverageTitan;
    private boolean postFirstGreaterTitan;
    private boolean postWitherzilla;
    private boolean postWitherzillaOmega;
    private boolean postExecutorDragon;
    private boolean postExecutorDragonOmega;
    
    public TitanSavedData() {
        super("thetitans_TitanData");
        this.data = new NBTTagCompound();
        this.postEvent = new boolean[10];
        TheTitans.debug("Initializing TitanSavedData()");
    }
    
    public TitanSavedData(final String s) {
        super(s);
        this.data = new NBTTagCompound();
        this.postEvent = new boolean[10];
        TheTitans.debug("Initializing TitanSavedData(String)");
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.data = compound.getCompoundTag("TitansData");
        for (int i = 0; i < this.postEvent.length; ++i) {
            this.postEvent[i] = this.data.getBoolean("PostEvent" + i);
        }
        this.preTitanComplete = this.data.getBoolean("PreTitanComplete");
        this.titanComplete = this.data.getBoolean("TitanComplete");
        this.postTitanComplete = this.data.getBoolean("PostTitanComplete");
        this.postEnderDragon = this.data.getBoolean("PostDragon");
        this.postWither = this.data.getBoolean("PostWither");
        this.postTwilight = this.data.getBoolean("PostTwilight");
        this.postEmperorSkulling = this.data.getBoolean("PostKrabs");
        this.postFirstTemplar = this.data.getBoolean("TemplarKilled");
        this.postFirstArbitrator = this.data.getBoolean("ArbitratorKilled");
        this.postFirstGrandmaster = this.data.getBoolean("GrandmasterKilled");
        this.postFirstLord = this.data.getBoolean("PostLord");
        this.postFirstTitan = this.data.getBoolean("PostFirstTitan");
        this.postFirstOGTitan = this.data.getBoolean("PostFirstOGTitan");
        this.postFirstLesserTitan = this.data.getBoolean("FirstLesserTitanDefeated");
        this.postFirstAverageTitan = this.data.getBoolean("FirstAverageTitanDefeated");
        this.postFirstGreaterTitan = this.data.getBoolean("FirstGreaterTitanDefeated");
        this.postWitherzilla = this.data.getBoolean("PostWitherzilla");
        this.postWitherzillaOmega = this.data.getBoolean("PostWitherzillaOmega");
        this.postExecutorDragon = this.data.getBoolean("PostExecutorDragon");
        this.postExecutorDragonOmega = this.data.getBoolean("PostExecutorDragonOmega");
    }
    
    public void writeToNBT(final NBTTagCompound compound) {
        compound.setTag("TitansData", this.data);
        for (int i = 0; i < this.postEvent.length; ++i) {
            compound.setBoolean("PostEvent" + i, this.postEvent[i]);
        }
        compound.setBoolean("PreTitanComplete", this.preTitanComplete);
        compound.setBoolean("TitanComplete", this.titanComplete);
        compound.setBoolean("PostTitanComplete", this.postTitanComplete);
        compound.setBoolean("PostDragon", this.postEnderDragon);
        compound.setBoolean("PostWither", this.postWither);
        compound.setBoolean("PostTwilight", this.postTwilight);
        compound.setBoolean("PostKrabs", this.postEmperorSkulling);
        compound.setBoolean("TemplarKilled", this.postFirstTemplar);
        compound.setBoolean("ArbitratorKilled", this.postFirstArbitrator);
        compound.setBoolean("GrandmasterKilled", this.postFirstGrandmaster);
        compound.setBoolean("PostLord", this.postFirstLord);
        compound.setBoolean("PostFirstTitan", this.postFirstTitan);
        compound.setBoolean("PostFirstOGTitan", this.postFirstOGTitan);
        compound.setBoolean("FirstLesserTitanDefeated", this.postFirstLesserTitan);
        compound.setBoolean("FirstAverageTitanDefeated", this.postFirstAverageTitan);
        compound.setBoolean("FirstGreaterTitanDefeated", this.postFirstGreaterTitan);
        compound.setBoolean("PostWitherzilla", this.postWitherzilla);
        compound.setBoolean("PostWitherzillaOmega", this.postWitherzillaOmega);
        compound.setBoolean("PostExecutorDragon", this.postExecutorDragon);
        compound.setBoolean("PostExecutorDragonOmega", this.postExecutorDragonOmega);
    }
    
    public NBTTagCompound getData() {
        return this.data;
    }
    
    public static TitanSavedData getStorageData(final World world) {
        if (world != null) {
            final MapStorage storage = world.mapStorage;
            TitanSavedData instance = (TitanSavedData)storage.loadData(TitanSavedData.class, "thetitans_TitanData");
            if (instance == null) {
                TheTitans.debug("Creating a new instance of TitanSavedData as data returned null");
                instance = new TitanSavedData();
                storage.setData("thetitans_TitanData", instance);
            }
            return instance;
        }
        TheTitans.fatal("The world given was null", new NullPointerException());
        return null;
    }
    
    public boolean getBoolean(final World world, final String key) {
        return this.data.getBoolean(key);
    }
    
    public void setBoolean(final World world, final String key, final boolean flag) {
        final TitanSavedData instance = getStorageData(world);
        switch (key) {
            case "PostDragon": {
                Objects.requireNonNull(instance).postEnderDragon = flag;
                break;
            }
            case "PostWither": {
                Objects.requireNonNull(instance).postWither = flag;
                break;
            }
            case "PostTwilight": {
                Objects.requireNonNull(instance).postTwilight = flag;
                break;
            }
            case "PostKrabs": {
                Objects.requireNonNull(instance).postEmperorSkulling = flag;
                break;
            }
            case "TemplarKilled": {
                Objects.requireNonNull(instance).postFirstTemplar = flag;
                break;
            }
            case "ArbitratorKilled": {
                Objects.requireNonNull(instance).postFirstArbitrator = flag;
                break;
            }
            case "GrandmasterKilled": {
                Objects.requireNonNull(instance).postFirstGrandmaster = flag;
                break;
            }
            case "PostLord": {
                Objects.requireNonNull(instance).postFirstLord = flag;
                break;
            }
            case "PostFirstTitan": {
                Objects.requireNonNull(instance).postFirstTitan = flag;
                break;
            }
            case "PostFirstOGTitan": {
                Objects.requireNonNull(instance).postFirstOGTitan = flag;
                break;
            }
            case "FirstLesserTitanDefeated": {
                Objects.requireNonNull(instance).postFirstLesserTitan = flag;
                break;
            }
            case "FirstAverageTitanDefeated": {
                Objects.requireNonNull(instance).postFirstAverageTitan = flag;
                break;
            }
            case "FirstGreaterTitanDefeated": {
                Objects.requireNonNull(instance).postFirstGreaterTitan = flag;
                break;
            }
            case "PostWitherzilla": {
                Objects.requireNonNull(instance).postWitherzilla = flag;
                break;
            }
            case "PostWitherzillaOmega": {
                Objects.requireNonNull(instance).postWitherzillaOmega = flag;
                break;
            }
            case "PostExecutorDragon": {
                Objects.requireNonNull(instance).postExecutorDragon = flag;
                break;
            }
            case "PostExecutorDragonOmega": {
                Objects.requireNonNull(instance).postExecutorDragonOmega = flag;
                break;
            }
            case "PreTitanComplete": {
                Objects.requireNonNull(instance).preTitanComplete = flag;
                break;
            }
            case "TitanComplete": {
                Objects.requireNonNull(instance).titanComplete = flag;
                break;
            }
            case "PostTitanComplete": {
                Objects.requireNonNull(instance).postTitanComplete = flag;
                break;
            }
            case "PostEventZombie": {
                Objects.requireNonNull(instance).postEvent[0] = flag;
                break;
            }
            case "PostEventSpeeder": {
                Objects.requireNonNull(instance).postEvent[1] = flag;
                break;
            }
            case "PostEventTiag": {
                Objects.requireNonNull(instance).postEvent[2] = flag;
                break;
            }
            case "PostEventSiege": {
                Objects.requireNonNull(instance).postEvent[3] = flag;
                break;
            }
            case "PostEventNether": {
                Objects.requireNonNull(instance).postEvent[4] = flag;
                break;
            }
            case "PostEventEnd": {
                Objects.requireNonNull(instance).postEvent[5] = flag;
                break;
            }
            case "PostEventAwake": {
                Objects.requireNonNull(instance).postEvent[6] = flag;
                break;
            }
            case "PostEventRumble": {
                Objects.requireNonNull(instance).postEvent[7] = flag;
                break;
            }
            case "PostEventTrueEnd": {
                Objects.requireNonNull(instance).postEvent[8] = flag;
                break;
            }
            case "PostEventFinalEnd": {
                Objects.requireNonNull(instance).postEvent[9] = flag;
                break;
            }
            default: {
                TheTitans.warn("The key \"" + key + "\" does not exist. Skipping setBoolean()...");
                return;
            }
        }
        this.data.setBoolean(key, flag);
        instance.markDirty();
        TheTitans.debug("Set boolean " + key + " to " + flag);
    }
}
