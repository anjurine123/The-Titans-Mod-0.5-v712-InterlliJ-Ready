// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI.client;

import net.minecraft.util.MathHelper;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.client.model.ModelRenderer;
import java.util.HashMap;
import thehippomaster.AnimationAPI.IAnimatedEntity;
import net.minecraft.client.model.ModelBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Animator
{
    private int tempTick;
    private int prevTempTick;
    private boolean correctAnim;
    private final ModelBase mainModel;
    private IAnimatedEntity animEntity;
    private final HashMap<ModelRenderer, Transform> transformMap;
    private final HashMap<ModelRenderer, Transform> prevTransformMap;
    public static final float PI = 3.1415927f;
    
    public Animator(final ModelBase model) {
        this.tempTick = 0;
        this.correctAnim = false;
        this.mainModel = model;
        this.transformMap = new HashMap<>();
        this.prevTransformMap = new HashMap<>();
    }
    
    public IAnimatedEntity getEntity() {
        return this.animEntity;
    }
    
    public void update(final IAnimatedEntity entity) {
        final int n = 0;
        this.prevTempTick = n;
        this.tempTick = n;
        this.correctAnim = false;
        this.animEntity = entity;
        this.transformMap.clear();
        this.prevTransformMap.clear();
        for (int i = 0; i < this.mainModel.boxList.size(); ++i) {
            final ModelRenderer box = (ModelRenderer) this.mainModel.boxList.get(i);
            box.rotateAngleX = 0.0f;
            box.rotateAngleY = 0.0f;
            box.rotateAngleZ = 0.0f;
        }
    }
    
    public boolean setAnim(final int animID) {
        final int n = 0;
        this.prevTempTick = n;
        this.tempTick = n;
        return this.correctAnim = (this.animEntity.getAnimID() == animID);
    }
    
    public void startPhase(final int duration) {
        if (!this.correctAnim) {
            return;
        }
        this.prevTempTick = this.tempTick;
        this.tempTick += duration;
    }
    
    public void setStationaryPhase(final int duration) {
        this.startPhase(duration);
        this.endPhase(true);
    }
    
    public void resetPhase(final int duration) {
        this.startPhase(duration);
        this.endPhase();
    }
    
    public void rotate(final ModelRenderer box, final float x, final float y, final float z) {
        if (!this.correctAnim) {
            return;
        }
        if (!this.transformMap.containsKey(box)) {
            this.transformMap.put(box, new Transform(x, y, z));
        }
        else {
            this.transformMap.get(box).addRot(x, y, z);
        }
    }
    
    public void move(final ModelRenderer box, final float x, final float y, final float z) {
        if (!this.correctAnim) {
            return;
        }
        if (!this.transformMap.containsKey(box)) {
            this.transformMap.put(box, new Transform(x, y, z, 0.0f, 0.0f, 0.0f));
        }
        else {
            this.transformMap.get(box).addOffset(x, y, z);
        }
    }
    
    public void endPhase() {
        this.endPhase(false);
    }
    
    private void endPhase(final boolean stationary) {
        if (!this.correctAnim) {
            return;
        }
        final int animTick = this.animEntity.getAnimTick();
        if (animTick >= this.prevTempTick && animTick < this.tempTick) {
            if (stationary) {
                for (final ModelRenderer box : this.prevTransformMap.keySet()) {
                    final Transform transform = this.prevTransformMap.get(box);
                    box.rotateAngleX += transform.rotX;
                    box.rotateAngleY += transform.rotY;
                    box.rotateAngleZ += transform.rotZ;
                    box.rotationPointX += transform.offsetX;
                    box.rotationPointY += transform.offsetY;
                    box.rotationPointZ += transform.offsetZ;
                }
            }
            else {
                final float tick = (animTick - this.prevTempTick + AnimationAPI.proxy.getPartialTick()) / (this.tempTick - this.prevTempTick);
                final float inc = MathHelper.sin(tick * 3.1415927f / 2.0f);
                final float dec = 1.0f - inc;
                for (final ModelRenderer box2 : this.prevTransformMap.keySet()) {
                    final Transform transform2 = this.prevTransformMap.get(box2);
                    box2.rotateAngleX += dec * transform2.rotX;
                    box2.rotateAngleY += dec * transform2.rotY;
                    box2.rotateAngleZ += dec * transform2.rotZ;
                    box2.rotationPointX += dec * transform2.offsetX;
                    box2.rotationPointY += dec * transform2.offsetY;
                    box2.rotationPointZ += dec * transform2.offsetZ;
                }
                for (final ModelRenderer box2 : this.transformMap.keySet()) {
                    final Transform transform2 = this.transformMap.get(box2);
                    box2.rotateAngleX += inc * transform2.rotX;
                    box2.rotateAngleY += inc * transform2.rotY;
                    box2.rotateAngleZ += inc * transform2.rotZ;
                    box2.rotationPointX += inc * transform2.offsetX;
                    box2.rotationPointY += inc * transform2.offsetY;
                    box2.rotationPointZ += inc * transform2.offsetZ;
                }
            }
        }
        if (!stationary) {
            this.prevTransformMap.clear();
            this.prevTransformMap.putAll(this.transformMap);
            this.transformMap.clear();
        }
    }
}
