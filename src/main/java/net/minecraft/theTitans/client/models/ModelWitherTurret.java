// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelWitherTurret extends ModelBase
{
    private final ModelRenderer Pole1;
    private final ModelRenderer Pole2;
    private final ModelRenderer Head;
    
    public ModelWitherTurret(final float f) {
        this.textureWidth = 64;
        this.textureHeight = 64;
        (this.Pole1 = new ModelRenderer(this, 0, 22)).addBox(-1.5f, -10.0f, -1.5f, 3, 10, 3, f);
        this.Pole1.setRotationPoint(0.0f, 24.0f, 0.0f);
        (this.Pole2 = new ModelRenderer(this, 0, 22)).addBox(-1.5f, -10.0f, -1.5f, 3, 10, 3, f);
        this.Pole2.setRotationPoint(0.0f, 14.0f, 0.0f);
        (this.Head = new ModelRenderer(this, 0, 0)).addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8, f);
        this.Head.setRotationPoint(0.0f, 2.0f, 0.0f);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Pole1.render(f5);
        this.Pole2.render(f5);
        this.Head.render(f5);
    }
    
    public void setRotationAngles(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Head.rotateAngleY = f3 / 57.295776f;
        this.Head.rotateAngleX = f4 / 57.295776f;
    }
}
