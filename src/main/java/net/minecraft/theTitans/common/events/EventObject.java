// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.events;

import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.fml.relauncher.SideOnly;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.theTitans.common.network.NetworkHandler;
import net.minecraft.theTitans.common.network.packets.PacketRemoveBar;
import net.minecraft.theTitans.TheTitans;

import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.mrbt0907.utils.Maths;
import net.minecraft.world.World;
import java.util.UUID;
import java.util.List;

public class EventObject
{
    public static final List<EventObject> instances;
    protected UUID uuid;
    private boolean[] timesAllowed;
    public int time;
    public int ticksExisted;
    public World worldObj;
    protected String unlocalizedName;
    protected boolean enabled;
    protected boolean worldwide;
    protected double chance;
    public double range;
    public Maths.Vec position;
    private int[] entityLimit;
    private int[] entities;
    private int maxEntities;
    private int killed;
    private final List<Class<?>> bosses;
    private final List<Class<?>> miniBosses;
    private final List<Class<?>> commonEntities;
    private final List<Class<?>> uncommonEntities;
    private final List<Class<?>> rareEntities;
    private final List<Class<?>> specialEntities;
    
    EventObject(final Entity entity, final World worldObj, final String unlocalizedName, final double chance, final double range) {
        this.timesAllowed = new boolean[] { true, true, true, true };
        this.entityLimit = new int[] { 1, 1, 40, 20, 5, 5 };
        this.entities = new int[] { 0, 0, 0, 0, 0, 0 };
        this.bosses = new ArrayList<>();
        this.miniBosses = new ArrayList<>();
        this.commonEntities = new ArrayList<>();
        this.uncommonEntities = new ArrayList<>();
        this.rareEntities = new ArrayList<>();
        this.specialEntities = new ArrayList<>();
        if (entity == null) {
            this.worldwide = true;
        }
        else {
            this.position = new Maths.Vec(entity.posX, entity.posZ);
        }
        this.uuid = UUID.randomUUID();
        this.worldObj = worldObj;
        this.unlocalizedName = unlocalizedName;
        this.chance = chance;
        this.range = range;
    }
    
    public static EventObject create(final Entity entity, final World worldObj, final String unlocalizedName, final double chance, final double range) {
        final int dimensionID = worldObj.provider.dimensionId;
        EventObject.instances.add(new EventObject(entity, worldObj, unlocalizedName, chance, range));
        for (final EventObject event : EventObject.instances) {
            if (EventObject.instances.get(EventObject.instances.size() - 1).uuid.equals(event.uuid) && event.worldwide && EventObject.instances.get(EventObject.instances.size() - 1).worldwide && event.worldObj.provider.dimensionId == dimensionID) {
                EventObject.instances.remove(EventObject.instances.size() - 1);
                return null;
            }
        }
        return EventObject.instances.get(EventObject.instances.size() - 1);
    }
    
    public String getName() {
        return TheTitans.translate("event", this.unlocalizedName, new Object[0]);
    }
    
    public EventObject setUnlocalizedName(final String unlocalizedName) {
        this.unlocalizedName = unlocalizedName;
        return this;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public void start(final int bosses, final int minibosses, final int entities, final int... limits) {
        EventData.sendMessage(this.worldObj, TheTitans.translate("event", this.unlocalizedName + "_start_" + Maths.random(1, 5), new Object[0]));
        this.enabled = true;
        this.maxEntities = bosses * 30 + minibosses * 5 + entities;
        this.killed = 0;
        if (limits.length > 0) {
            System.arraycopy(limits, 0, this.entityLimit, 0, limits.length);
        }
    }
    
    public void stop() {
        EventData.sendMessage(this.worldObj, TheTitans.translate("event", this.unlocalizedName + "_stop_" + Maths.random(1, 5), new Object[0]));
        this.enabled = false;
        this.timesAllowed = new boolean[] { true, true, true, true };
        this.entityLimit = new int[] { 1, 1, 40, 20, 5, 5 };
        this.entities = new int[] { 0, 0, 0, 0, 0, 0 };
        this.maxEntities = 0;
        this.killed = 0;
        NetworkHandler.sendClientPacket(new PacketRemoveBar(this.uuid.toString()), new Object[0]);
        EventObject.instances.remove(this);
    }
    
    public void onUpdate(final Side side) {
        this.time = (int)(this.worldObj.getWorldTime() % 24000L / 6000L);
        if (this.enabled) {
            if (this.killed >= this.maxEntities) {
                this.stop();
            }
            if (!this.timesAllowed[this.time]) {
                this.stop();
            }
        }
        if (this.enabled) {
            if (side == Side.CLIENT) {
                this.onClientUpdate();
            }
            else if (side == Side.SERVER) {
                this.onServerUpdate();
            }
        }
        ++this.ticksExisted;
    }
    
    @SideOnly(Side.CLIENT)
    protected void onClientUpdate() {
    }
    
    protected void onServerUpdate() {
        if (this.ticksExisted % 10 == 0) {
            final List<?> players = this.worldObj.playerEntities;
            for (final Object player : players) {
                final Maths.Vec position = new Maths.Vec(((EntityPlayer)player).posX, ((EntityPlayer)player).posZ);
                if (!this.worldwide && this.position != null && position.distance(this.position) > this.range) {
                    break;
                }
                for (int i = 0; i < this.bosses.size(); ++i) {
                    if (Maths.chance(5.0E-4f)) {
                        final Maths.Vec offset = new Maths.Vec(Math.floor(position.vecX) + 0.5 + Maths.random(-32, 32), Math.floor(position.vecY) + 0.5 + Maths.random(-32, 32));
                        this.spawnEntity(0, Maths.random(this.bosses.size() - 1), offset.vecX, this.worldObj.getTopSolidOrLiquidBlock((int)offset.vecX, (int)offset.vecY), offset.vecY);
                        break;
                    }
                }
                for (int i = 0; i < this.miniBosses.size(); ++i) {
                    if (Maths.chance(0.01f)) {
                        final Maths.Vec offset = new Maths.Vec(Math.floor(position.vecX) + 0.5 + Maths.random(-32, 32), Math.floor(position.vecY) + 0.5 + Maths.random(-32, 32));
                        this.spawnEntity(1, Maths.random(this.miniBosses.size() - 1), offset.vecX, this.worldObj.getTopSolidOrLiquidBlock((int)offset.vecX, (int)offset.vecY), offset.vecY);
                        break;
                    }
                }
                for (int i = 0; i < this.commonEntities.size(); ++i) {
                    if (Maths.chance(0.3f)) {
                        final Maths.Vec offset = new Maths.Vec(Math.floor(position.vecX) + 0.5 + Maths.random(-32, 32), Math.floor(position.vecY) + 0.5 + Maths.random(-32, 32));
                        this.spawnEntity(2, Maths.random(this.commonEntities.size() - 1), offset.vecX, this.worldObj.getTopSolidOrLiquidBlock((int)offset.vecX, (int)offset.vecY), offset.vecY);
                        break;
                    }
                }
                for (int i = 0; i < this.uncommonEntities.size(); ++i) {
                    if (Maths.chance(0.075f)) {
                        final Maths.Vec offset = new Maths.Vec(Math.floor(position.vecX) + 0.5 + Maths.random(-32, 32), Math.floor(position.vecY) + 0.5 + Maths.random(-32, 32));
                        this.spawnEntity(3, Maths.random(this.uncommonEntities.size() - 1), offset.vecX, this.worldObj.getTopSolidOrLiquidBlock((int)offset.vecX, (int)offset.vecY), offset.vecY);
                        break;
                    }
                }
                for (int i = 0; i < this.rareEntities.size(); ++i) {
                    if (Maths.chance(0.001f)) {
                        final Maths.Vec offset = new Maths.Vec(Math.floor(position.vecX) + 0.5 + Maths.random(-32, 32), Math.floor(position.vecY) + 0.5 + Maths.random(-32, 32));
                        this.spawnEntity(4, Maths.random(this.rareEntities.size() - 1), offset.vecX, this.worldObj.getTopSolidOrLiquidBlock((int)offset.vecX, (int)offset.vecY), offset.vecY);
                        break;
                    }
                }
                for (int i = 0; i < this.specialEntities.size(); ++i) {
                    if (Maths.chance(0.025f)) {
                        final Maths.Vec offset = new Maths.Vec(Math.floor(position.vecX) + 0.5 + Maths.random(-32, 32), Math.floor(position.vecY) + 0.5 + Maths.random(-32, 32));
                        this.spawnEntity(5, Maths.random(this.specialEntities.size() - 1), offset.vecX, this.worldObj.getTopSolidOrLiquidBlock((int)offset.vecX, (int)offset.vecY), offset.vecY);
                        break;
                    }
                }
            }
        }
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    protected int getEntityValue(final int type) {
        switch (type) {
            case 0: {
                return 30;
            }
            case 1: {
                return 5;
            }
            case 5: {
                return 2;
            }
            default: {
                return 1;
            }
        }
    }
    
    public int getAmountMax() {
        return this.maxEntities;
    }
    
    public int getAmountLeft() {
        return this.maxEntities - this.killed;
    }
    
    public int getAmountDead() {
        return this.killed;
    }
    
    public int getAmountAlive() {
        return this.entities[0] * 30 + this.entities[1] * 5 + this.entities[2] + this.entities[3] + this.entities[4] + this.entities[5] * 2;
    }
    
    public boolean canSee(final Entity entity) {
        return this.enabled && entity.dimension == this.worldObj.provider.dimensionId && (this.worldwide || this.position.distance(entity.posX, entity.posZ) < this.range);
    }
    
    public EventObject setTimeRange(final boolean... flags) {
        System.arraycopy(flags, 0, this.timesAllowed, 0, flags.length);
        return this;
    }
    
    protected boolean spawnEntity(final int type, final int index, final double x, final double y, final double z) {
        List<Class<?>> list = null;
        switch (type) {
            case 0: {
                list = this.bosses;
                break;
            }
            case 1: {
                list = this.miniBosses;
                break;
            }
            case 2: {
                list = this.commonEntities;
                break;
            }
            case 3: {
                list = this.uncommonEntities;
                break;
            }
            case 4: {
                list = this.rareEntities;
                break;
            }
            case 5: {
                list = this.specialEntities;
                break;
            }
        }
        if (this.worldObj == null || list == null || list.isEmpty() || this.getAmountAlive() + this.getEntityValue(type) >= this.maxEntities || this.entities[type] >= this.entityLimit[type]) {
            return false;
        }
        Entity entity;
        try {
            entity = (Entity) list.get(MathHelper.clamp_int(index, 0, Math.max(list.size() - 1, 0))).getConstructor(World.class).newInstance(this.worldObj);
        }
        catch (final Exception e) {
            TheTitans.error("Entity from class " + list.get(MathHelper.clamp_int(index, 0, Math.max(list.size() - 1, 0))).getSimpleName() + " does not have the constructor Entity(World)", e);
            return false;
        }
        if (entity instanceof EntityLiving) {
            ((EntityLiving)entity).onSpawnWithEgg(null);
        }
        entity.setLocationAndAngles(x, y, z, 0.0f, 0.0f);
        entity.getEntityData().setString("TitanEvent", this.uuid.toString());
        if (entity instanceof EntityLiving) {
            ((EntityLiving)entity).setAttackTarget(this.worldObj.getClosestPlayer(this.position.vecX, this.worldObj.getTopSolidOrLiquidBlock((int)this.position.vecX, (int)this.position.vecY), this.position.vecY, this.range));
        }
        this.worldObj.spawnEntityInWorld(entity);
        final int[] entities = this.entities;
        ++entities[type];
        return true;
    }
    
    public boolean onDeath(final Entity entity) {
        if (!this.enabled || !entity.getEntityData().getString("TitanEvent").equals(this.uuid.toString())) {
            return false;
        }
        entity.getEntityData().setString("TitanEvent", "");
        for (int i = 0; i < 6; ++i) {
            switch (i) {
                case 0: {
                    for (final Class<?> clazz : this.bosses) {
                        if (this.entities[i] <= 0) {
                            break;
                        }
                        if (entity.getClass().equals(clazz)) {
                            final int[] entities = this.entities;
                            --entities[i];
                            this.killed += 30;
                            return true;
                        }
                    }
                    break;
                }
                case 1: {
                    for (final Class<?> clazz : this.miniBosses) {
                        if (this.entities[i] <= 0) {
                            break;
                        }
                        if (entity.getClass().equals(clazz)) {
                            final int[] entities2 = this.entities;
                            --entities2[i];
                            this.killed += 5;
                            return true;
                        }
                    }
                    break;
                }
                case 2: {
                    for (final Class<?> clazz : this.commonEntities) {
                        if (this.entities[i] <= 0) {
                            break;
                        }
                        if (entity.getClass().equals(clazz)) {
                            final int[] entities3 = this.entities;
                            --entities3[i];
                            ++this.killed;
                            return true;
                        }
                    }
                    break;
                }
                case 3: {
                    for (final Class<?> clazz : this.uncommonEntities) {
                        if (this.entities[i] <= 0) {
                            break;
                        }
                        if (entity.getClass().equals(clazz)) {
                            final int[] entities4 = this.entities;
                            --entities4[i];
                            ++this.killed;
                            return true;
                        }
                    }
                    break;
                }
                case 4: {
                    for (final Class<?> clazz : this.rareEntities) {
                        if (this.entities[i] <= 0) {
                            break;
                        }
                        if (entity.getClass().equals(clazz)) {
                            final int[] entities5 = this.entities;
                            --entities5[i];
                            ++this.killed;
                            return true;
                        }
                    }
                    break;
                }
                case 5: {
                    for (final Class<?> clazz : this.specialEntities) {
                        if (this.entities[i] <= 0) {
                            break;
                        }
                        if (entity.getClass().equals(clazz)) {
                            final int[] entities6 = this.entities;
                            --entities6[i];
                            this.killed += 2;
                            return true;
                        }
                    }
                    break;
                }
            }
        }
        return false;
    }
    
    public EventObject addBosses(final Class<?>... entities) {
        for (final Class<?> entity : entities) {
            if (entity != null && Entity.class.isAssignableFrom(entity)) {
                this.bosses.add(entity);
            }
        }
        return this;
    }
    
    public EventObject addMiniBosses(final Class<?>... entities) {
        for (final Class<?> entity : entities) {
            if (entity != null && Entity.class.isAssignableFrom(entity)) {
                this.miniBosses.add(entity);
            }
        }
        return this;
    }
    
    public EventObject addCommon(final Class<?>... entities) {
        for (final Class<?> entity : entities) {
            if (entity != null && Entity.class.isAssignableFrom(entity)) {
                this.commonEntities.add(entity);
            }
        }
        return this;
    }
    
    public EventObject addUncommon(final Class<?>... entities) {
        for (final Class<?> entity : entities) {
            if (entity != null && Entity.class.isAssignableFrom(entity)) {
                this.uncommonEntities.add(entity);
            }
        }
        return this;
    }
    
    public EventObject addRare(final Class<?>... entities) {
        for (final Class<?> entity : entities) {
            if (entity != null && Entity.class.isAssignableFrom(entity)) {
                this.rareEntities.add(entity);
            }
        }
        return this;
    }
    
    public EventObject addSpecial(final Class<?>... entities) {
        for (final Class<?> entity : entities) {
            if (entity != null && Entity.class.isAssignableFrom(entity)) {
                this.specialEntities.add(entity);
            }
        }
        return this;
    }
    
    public UUID getBarUUID() {
        return this.uuid;
    }
    
    static {
        instances = new ArrayList<>();
    }
}
