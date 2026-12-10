// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models.minions;

import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelBlazeMinion extends ModelBase
{
    private final ModelRenderer[] blazeSticks;
    private final ModelRenderer blazeHead;
    
    public ModelBlazeMinion() {
        this(0.0f);
    }
    
    public ModelBlazeMinion(final float overlay) {
        this.blazeSticks = new ModelRenderer[12];
        for (int i = 0; i < this.blazeSticks.length; ++i) {
            (this.blazeSticks[i] = new ModelRenderer(this, 0, 16)).addBox(0.0f, 0.0f, 0.0f, 2, 8, 2, overlay);
        }
        (this.blazeHead = new ModelRenderer(this, 0, 0)).addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8, overlay + ((overlay > 0.01f) ? 0.5f : 0.0f));
    }
    
    public int func_78104_a() {
        return 8;
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        this.blazeHead.render(p_78088_7_);
        for (ModelRenderer blazeStick : this.blazeSticks) {
            blazeStick.render(p_78088_7_);
        }
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        float f6 = p_78087_3_ * 3.1415927f * -0.1f;
        for (int i = 0; i < 4; ++i) {
            this.blazeSticks[i].rotationPointY = -2.0f + MathHelper.cos((i * 2 + p_78087_3_) * 0.25f);
            this.blazeSticks[i].rotationPointX = MathHelper.cos(f6) * 9.0f;
            this.blazeSticks[i].rotationPointZ = MathHelper.sin(f6) * 9.0f;
            f6 += 1.5f;
        }
        f6 = 0.7853982f + p_78087_3_ * 3.1415927f * 0.03f;
        for (int i = 4; i < 8; ++i) {
            this.blazeSticks[i].rotationPointY = 2.0f + MathHelper.cos((i * 2 + p_78087_3_) * 0.25f);
            this.blazeSticks[i].rotationPointX = MathHelper.cos(f6) * 7.0f;
            this.blazeSticks[i].rotationPointZ = MathHelper.sin(f6) * 7.0f;
            f6 += 1.5f;
        }
        f6 = 0.47123894f + p_78087_3_ * 3.1415927f * -0.05f;
        for (int i = 8; i < 12; ++i) {
            this.blazeSticks[i].rotationPointY = 11.0f + MathHelper.cos((i * 1.5f + p_78087_3_) * 0.5f);
            this.blazeSticks[i].rotationPointX = MathHelper.cos(f6) * 5.0f;
            this.blazeSticks[i].rotationPointZ = MathHelper.sin(f6) * 5.0f;
            f6 += 1.5f;
        }
        this.blazeHead.rotateAngleY = p_78087_4_ / 57.295776f;
        this.blazeHead.rotateAngleX = p_78087_5_ / 57.295776f;
    }
}
