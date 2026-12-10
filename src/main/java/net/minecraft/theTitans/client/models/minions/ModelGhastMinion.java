// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models.minions;

import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import java.util.Random;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelGhastMinion extends ModelBase
{
    final ModelRenderer body;
    final ModelRenderer[] tentacles;
    
    public ModelGhastMinion() {
        this(0.0f);
    }
    
    public ModelGhastMinion(final float fl) {
        this.tentacles = new ModelRenderer[9];
        final byte b0 = -16;
        (this.body = new ModelRenderer(this, 0, 0)).addBox(-8.0f, -8.0f, -8.0f, 16, 16, 16, fl);
        final ModelRenderer body = this.body;
        body.rotationPointY += 24 + b0;
        final Random random = new Random(1660L);
        for (int i = 0; i < this.tentacles.length; ++i) {
            this.tentacles[i] = new ModelRenderer(this, 0, 0);
            final float f = ((i % 3 - (float) i / 3 % 2 * 0.5f + 0.25f) / 2.0f * 2.0f - 1.0f) * 5.0f;
            final float f2 = ((float) i / 3 / 2.0f * 2.0f - 1.0f) * 5.0f;
            final int j = random.nextInt(7) + 8;
            this.tentacles[i].addBox(-1.0f, 0.0f, -1.0f, 2, j, 2, fl);
            this.tentacles[i].rotationPointX = f;
            this.tentacles[i].rotationPointZ = f2;
            this.body.addChild(this.tentacles[i]);
        }
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        for (int i = 0; i < this.tentacles.length; ++i) {
            this.tentacles[i].rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * 0.3f + i) + 0.4f;
            this.tentacles[i].rotationPointY = 7.0f;
        }
        this.body.rotateAngleY = p_78087_4_ / 57.295776f;
        this.body.rotateAngleX = p_78087_5_ / 57.295776f;
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        this.body.render(p_78088_7_);
    }
}
