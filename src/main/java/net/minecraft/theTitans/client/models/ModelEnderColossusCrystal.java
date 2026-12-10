// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelEnderColossusCrystal extends ModelBase
{
    private final ModelRenderer cube;
    private final ModelRenderer glass;
    
    public ModelEnderColossusCrystal(final float p_i1170_1_, final boolean p_i1170_2_) {
        this.glass = new ModelRenderer(this, "glass");
        this.glass.setTextureOffset(0, 0).addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        this.cube = new ModelRenderer(this, "cube");
        this.cube.setTextureOffset(32, 0).addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8);
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        GL11.glPushMatrix();
        GL11.glScalef(2.0f, 2.0f, 2.0f);
        GL11.glTranslatef(0.0f, -0.5f, 0.0f);
        GL11.glRotatef(p_78088_3_, 0.0f, 1.0f, 0.0f);
        GL11.glTranslatef(0.0f, 0.8f + p_78088_4_, 0.0f);
        GL11.glRotatef(60.0f, 0.7071f, 0.0f, 0.7071f);
        this.glass.render(p_78088_7_);
        final float f6 = 0.875f;
        GL11.glScalef(f6, f6, f6);
        GL11.glRotatef(60.0f, 0.7071f, 0.0f, 0.7071f);
        GL11.glRotatef(p_78088_3_, 0.0f, 1.0f, 0.0f);
        this.glass.render(p_78088_7_);
        GL11.glScalef(f6, f6, f6);
        GL11.glRotatef(60.0f, 0.7071f, 0.0f, 0.7071f);
        GL11.glRotatef(p_78088_3_, 0.0f, 1.0f, 0.0f);
        this.cube.render(p_78088_7_);
        GL11.glPopMatrix();
    }
}
