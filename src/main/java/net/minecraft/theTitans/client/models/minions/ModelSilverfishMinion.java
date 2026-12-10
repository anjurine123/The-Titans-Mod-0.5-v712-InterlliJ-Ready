// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models.minions;

import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelSilverfishMinion extends ModelBase
{
    private final ModelRenderer[] silverfishBodyParts;
    private final ModelRenderer[] silverfishWings;
    private static final int[][] silverfishBoxLength;
    private static final int[][] silverfishTexturePositions;
    
    public ModelSilverfishMinion() {
        this(0.0f);
    }
    
    public ModelSilverfishMinion(final float fl) {
        this.silverfishBodyParts = new ModelRenderer[7];
        float[] field_78170_c = new float[7];
        float f = -3.5f;
        for (int i = 0; i < this.silverfishBodyParts.length; ++i) {
            (this.silverfishBodyParts[i] = new ModelRenderer(this, ModelSilverfishMinion.silverfishTexturePositions[i][0], ModelSilverfishMinion.silverfishTexturePositions[i][1])).addBox(ModelSilverfishMinion.silverfishBoxLength[i][0] * -0.5f, 0.0f, ModelSilverfishMinion.silverfishBoxLength[i][2] * -0.5f, ModelSilverfishMinion.silverfishBoxLength[i][0], ModelSilverfishMinion.silverfishBoxLength[i][1], ModelSilverfishMinion.silverfishBoxLength[i][2], fl);
            this.silverfishBodyParts[i].setRotationPoint(0.0f, (float)(24 - ModelSilverfishMinion.silverfishBoxLength[i][1]), f);
            field_78170_c[i] = f;
            if (i < this.silverfishBodyParts.length - 1) {
                f += (ModelSilverfishMinion.silverfishBoxLength[i][2] + ModelSilverfishMinion.silverfishBoxLength[i + 1][2]) * 0.5f;
            }
        }
        this.silverfishWings = new ModelRenderer[3];
        (this.silverfishWings[0] = new ModelRenderer(this, 20, 0)).addBox(-5.0f, 0.0f, ModelSilverfishMinion.silverfishBoxLength[2][2] * -0.5f, 10, 8, ModelSilverfishMinion.silverfishBoxLength[2][2], fl);
        this.silverfishWings[0].setRotationPoint(0.0f, 16.0f, field_78170_c[2]);
        (this.silverfishWings[1] = new ModelRenderer(this, 20, 11)).addBox(-3.0f, 0.0f, ModelSilverfishMinion.silverfishBoxLength[4][2] * -0.5f, 6, 4, ModelSilverfishMinion.silverfishBoxLength[4][2], fl);
        this.silverfishWings[1].setRotationPoint(0.0f, 20.0f, field_78170_c[4]);
        (this.silverfishWings[2] = new ModelRenderer(this, 20, 18)).addBox(-3.0f, 0.0f, ModelSilverfishMinion.silverfishBoxLength[4][2] * -0.5f, 6, 5, ModelSilverfishMinion.silverfishBoxLength[1][2], fl);
        this.silverfishWings[2].setRotationPoint(0.0f, 19.0f, field_78170_c[1]);
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        for (ModelRenderer silverfishBodyPart : this.silverfishBodyParts) {
            silverfishBodyPart.render(p_78088_7_);
        }
        for (ModelRenderer silverfishWing : this.silverfishWings) {
            silverfishWing.render(p_78088_7_);
        }
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        float f1 = 0.0f;
        if (p_78087_7_ instanceof EntityCreature) {
            final EntityCreature fish = (EntityCreature)p_78087_7_;
            f1 = fish.limbSwingAmount;
            if (f1 >= 0.9f) {
                f1 = 0.9f;
            }
            if (fish.onGround) {
                p_78087_3_ *= f1;
            }
            if (f1 <= 0.0f) {
                p_78087_3_ = 3.5f;
            }
        }
        for (int i = 0; i < this.silverfishBodyParts.length; ++i) {
            this.silverfishBodyParts[i].rotateAngleY = MathHelper.cos(p_78087_3_ * 0.9f + i * 0.15f * 3.1415927f) * 3.1415927f * 0.05f * (1 + Math.abs(i - 2));
            this.silverfishBodyParts[i].rotationPointX = MathHelper.sin(p_78087_3_ * 0.9f + i * 0.15f * 3.1415927f) * 3.1415927f * 0.2f * Math.abs(i - 2);
        }
        this.silverfishWings[0].rotateAngleY = this.silverfishBodyParts[2].rotateAngleY;
        this.silverfishWings[1].rotateAngleY = this.silverfishBodyParts[4].rotateAngleY;
        this.silverfishWings[1].rotationPointX = this.silverfishBodyParts[4].rotationPointX;
        this.silverfishWings[2].rotateAngleY = this.silverfishBodyParts[1].rotateAngleY;
        this.silverfishWings[2].rotationPointX = this.silverfishBodyParts[1].rotationPointX;
    }
    
    static {
        silverfishBoxLength = new int[][] { { 3, 2, 2 }, { 4, 3, 2 }, { 6, 4, 3 }, { 3, 3, 3 }, { 2, 2, 3 }, { 2, 1, 2 }, { 1, 1, 2 } };
        silverfishTexturePositions = new int[][] { { 0, 0 }, { 0, 4 }, { 0, 9 }, { 0, 16 }, { 0, 22 }, { 11, 0 }, { 13, 4 } };
    }
}
