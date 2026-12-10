// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.api;

import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.client.audio.MovingSound;

public class SoundMoving extends MovingSound
{
    private final Entity entity;
    protected final int soundLength;
    public int ticksExisted;
    
    public SoundMoving(final Entity entity, final String sound, final float volume, final float pitch, final int soundLength) {
        super(new ResourceLocation(sound));
        this.entity = entity;
        this.volume = volume;
        this.soundLength = soundLength;
        this.repeat = true;
        this.field_147663_c = pitch;
        this.xPosF = (float)entity.posX;
        this.yPosF = (float)entity.posY;
        this.zPosF = (float)entity.posZ;
    }
    
    public void update() {
        if (this.soundLength < this.ticksExisted) {
            this.donePlaying = true;
        }
        this.xPosF = (float)this.entity.posX;
        this.yPosF = (float)this.entity.posY;
        this.zPosF = (float)this.entity.posZ;
        ++this.ticksExisted;
    }
}
