// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelWitherMachineGun extends ModelBase
{
    public final ModelRenderer pole;
    public final ModelRenderer head2;
    public final ModelRenderer support;
    public final ModelRenderer base;
    public final ModelRenderer head1;
    
    public ModelWitherMachineGun() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        (this.head1 = new ModelRenderer(this, 32, 0)).setRotationPoint(-10.0f, 14.0f, 0.0f);
        this.head1.addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6, 0.0f);
        (this.base = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 26.0f, 0.0f);
        this.base.addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8, 0.0f);
        (this.head2 = new ModelRenderer(this, 32, 0)).setRotationPoint(10.0f, 14.0f, 0.0f);
        this.head2.addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6, 0.0f);
        (this.support = new ModelRenderer(this, 0, 16)).setRotationPoint(0.0f, 13.0f, 0.0f);
        this.support.addBox(-10.0f, 0.0f, -1.5f, 20, 3, 3, 0.0f);
        (this.pole = new ModelRenderer(this, 12, 22)).setRotationPoint(0.0f, 16.0f, 0.0f);
        this.pole.addBox(-1.5f, 0.0f, -1.5f, 3, 6, 3, 0.0f);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.head1.render(f5);
        this.base.render(f5);
        this.head2.render(f5);
        this.support.render(f5);
        this.pole.render(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
    
    public void setRotationAngles(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.head1.rotateAngleX = f4 / 57.295776f;
        this.head2.rotateAngleX = f4 / 57.295776f;
        this.head1.rotateAngleY = f3 / 57.295776f;
        this.head2.rotateAngleY = f3 / 57.295776f;
        this.support.rotateAngleX = f4 / 57.295776f;
        this.pole.rotateAngleY = f3 / 57.295776f / 2.0f;
    }
}
