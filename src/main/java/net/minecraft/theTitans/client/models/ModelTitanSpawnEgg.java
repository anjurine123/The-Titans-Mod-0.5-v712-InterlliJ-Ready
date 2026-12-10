// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelTitanSpawnEgg extends ModelBase
{
    public final ModelRenderer EggCore;
    public final ModelRenderer EggBottom;
    public final ModelRenderer EggSide1;
    public final ModelRenderer EggSide2;
    public final ModelRenderer EggSide3;
    public final ModelRenderer EggSide4;
    public final ModelRenderer EggTop;
    public final ModelRenderer Fire;
    public final ModelRenderer Rod1;
    public final ModelRenderer Rod2;
    public final ModelRenderer Rod3;
    public final ModelRenderer Rod4;
    public final ModelRenderer Item;
    public final ModelRenderer Fuzz;
    public final ModelRenderer Horn1;
    public final ModelRenderer Horn11;
    public final ModelRenderer Horn2;
    public final ModelRenderer Horn22;
    public final ModelRenderer EggTip;
    
    public ModelTitanSpawnEgg() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        (this.EggBottom = new ModelRenderer(this, 16, 0)).setRotationPoint(0.0f, 2.5f, 0.0f);
        this.EggBottom.addBox(-1.5f, 0.0f, -1.5f, 3, 1, 3, 0.0f);
        (this.EggSide2 = new ModelRenderer(this, 10, 12)).setRotationPoint(-2.5f, 0.0f, 0.0f);
        this.EggSide2.addBox(-1.0f, -1.5f, -1.5f, 1, 3, 3, 0.0f);
        (this.Horn2 = new ModelRenderer(this, 10, 4)).setRotationPoint(-6.0f, 0.0f, 0.0f);
        this.Horn2.addBox(0.0f, -0.5f, -0.5f, 3, 1, 1, 0.0f);
        (this.EggSide3 = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 0.0f, 2.5f);
        this.EggSide3.addBox(-1.5f, -1.5f, 0.0f, 3, 3, 1, 0.0f);
        (this.Rod4 = new ModelRenderer(this, 0, 56)).setRotationPoint(5.0f, 0.0f, -5.0f);
        this.Rod4.addBox(-0.5f, -3.5f, -0.5f, 1, 7, 1, 0.0f);
        (this.EggTip = new ModelRenderer(this, 50, 0)).setRotationPoint(0.0f, -3.0f, 0.0f);
        this.EggTip.addBox(-0.5f, -1.0f, -0.5f, 1, 1, 1, 0.0f);
        (this.Rod3 = new ModelRenderer(this, 0, 56)).setRotationPoint(-5.0f, 0.0f, -5.0f);
        this.Rod3.addBox(-0.5f, -3.5f, -0.5f, 1, 7, 1, 0.0f);
        (this.Horn22 = new ModelRenderer(this, 10, 6)).setRotationPoint(-5.5f, -0.5f, 0.0f);
        this.Horn22.addBox(-0.5f, -3.0f, -0.5f, 1, 3, 1, 0.0f);
        (this.EggSide1 = new ModelRenderer(this, 0, 12)).setRotationPoint(2.5f, 0.0f, 0.0f);
        this.EggSide1.addBox(0.0f, -1.5f, -1.5f, 1, 3, 3, 0.0f);
        (this.Fire = new ModelRenderer(this, 19, 49)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.Fire.addBox(-3.5f, -3.0f, -4.0f, 7, 7, 8, 0.0f);
        this.setRotateAngle(this.Fire, 0.0f, 0.7853982f, 0.0f);
        (this.Horn1 = new ModelRenderer(this, 10, 4)).setRotationPoint(3.5f, 0.0f, 0.0f);
        this.Horn1.addBox(0.0f, -0.5f, -0.5f, 3, 1, 1, 0.0f);
        (this.Item = new ModelRenderer(this, 0, 16)).setRotationPoint(-4.0f, 0.0f, 0.0f);
        this.Item.addBox(0.0f, -4.0f, -4.0f, 0, 4, 4, 0.0f);
        this.setRotateAngle(this.Item, 0.0f, 0.5235988f, 0.0f);
        (this.EggSide4 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 0.0f, -2.5f);
        this.EggSide4.addBox(-1.5f, -1.5f, -1.0f, 3, 3, 1, 0.0f);
        (this.Fuzz = new ModelRenderer(this, 44, 4)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.Fuzz.addBox(-5.0f, -5.5f, 0.0f, 10, 7, 0, 0.0f);
        (this.Rod1 = new ModelRenderer(this, 0, 56)).setRotationPoint(5.0f, 0.0f, 5.0f);
        this.Rod1.addBox(-0.5f, -3.5f, -0.5f, 1, 7, 1, 0.0f);
        (this.Horn11 = new ModelRenderer(this, 10, 6)).setRotationPoint(6.0f, -0.5f, 0.0f);
        this.Horn11.addBox(-0.5f, -3.0f, -0.5f, 1, 3, 1, 0.0f);
        (this.EggTop = new ModelRenderer(this, 40, 0)).setRotationPoint(0.0f, -2.5f, 0.0f);
        this.EggTop.addBox(-1.5f, -1.0f, -1.5f, 3, 1, 3, 0.0f);
        (this.EggCore = new ModelRenderer(this, 24, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.EggCore.addBox(-2.5f, -2.5f, -2.5f, 5, 5, 5, 0.0f);
        (this.Rod2 = new ModelRenderer(this, 0, 56)).setRotationPoint(-5.0f, 0.0f, 5.0f);
        this.Rod2.addBox(-0.5f, -3.5f, -0.5f, 1, 7, 1, 0.0f);
    }
    
    public void render(final float f5, final int eggtype) {
        this.EggCore.render(f5);
        this.EggBottom.render(f5);
        this.EggSide1.render(f5);
        this.EggSide2.render(f5);
        this.EggSide3.render(f5);
        this.EggSide4.render(f5);
        this.EggTop.render(f5);
        this.EggTip.render(f5);
        if (eggtype == 1) {
            final ModelRenderer fire = this.Fire;
            fire.rotateAngleY += f5;
        }
        if (eggtype == 3) {
            this.Fuzz.render(f5);
        }
        if (eggtype == 1 || eggtype == 2) {
            this.Fire.render(f5);
        }
        if (eggtype == 2) {
            this.Rod1.render(f5);
            this.Rod2.render(f5);
            this.Rod3.render(f5);
            this.Rod4.render(f5);
        }
        if (eggtype == 4) {
            this.Item.render(f5);
        }
        if (eggtype == 5) {
            this.Horn1.render(f5);
            this.Horn2.render(f5);
            this.Horn11.render(f5);
            this.Horn22.render(f5);
        }
    }
    
    public void render(final int eggtype, final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.EggCore.render(f5);
        this.EggBottom.render(f5);
        this.EggSide1.render(f5);
        this.EggSide2.render(f5);
        this.EggSide3.render(f5);
        this.EggSide4.render(f5);
        this.EggTop.render(f5);
        this.EggTip.render(f5);
        if (eggtype == 1) {
            this.Fire.rotateAngleY = -(f4 * 0.25f);
        }
        if (eggtype == 3) {
            this.Fuzz.render(f5);
        }
        if (eggtype == 1 || eggtype == 2) {
            this.Fire.render(f5);
        }
        if (eggtype == 2) {
            this.Rod1.render(f5);
            this.Rod2.render(f5);
            this.Rod3.render(f5);
            this.Rod4.render(f5);
        }
        if (eggtype == 4) {
            this.Item.render(f5);
        }
        if (eggtype == 5) {
            this.Horn1.render(f5);
            this.Horn2.render(f5);
            this.Horn11.render(f5);
            this.Horn22.render(f5);
        }
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
