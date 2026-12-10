// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI.client;

import net.minecraft.client.model.ModelBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelRenderer;

@SideOnly(Side.CLIENT)
public class ModelJoint extends ModelRenderer
{
    private ModelRenderer model;
    
    public ModelJoint(final ModelBase base) {
        this(base, null);
        super.addChild(this.model = new ModelRenderer(base));
    }
    
    public ModelJoint(final ModelBase base, final int x, final int y) {
        this(base);
        (this.model = new ModelRenderer(base, x, y)).setTextureOffset(x, y);
        super.addChild(this.model);
    }
    
    public ModelJoint(final ModelBase base, final String name) {
        super(base, name);
        (this.model = new ModelRenderer(base, name)).setTextureOffset(0, 0);
        this.model.setTextureSize(base.textureWidth, base.textureHeight);
        super.addChild(this.model);
    }
    
    public ModelRenderer setModel(final ModelRenderer newModel) {
        this.childModels.remove(this.model);
        super.addChild(this.model = newModel);
        return this;
    }
    
    public ModelRenderer setTextureOffset(final int x, final int y) {
        if (this.model != null) {
            this.model.setTextureOffset(x, y);
        }
        return this;
    }
    
    public ModelRenderer setTextureSize(final int w, final int h) {
        if (this.model != null) {
            this.model.setTextureSize(w, h);
        }
        return this;
    }
    
    public ModelRenderer addBox(final String name, final float x, final float y, final float z, final int w, final int h, final int d) {
        this.model.addBox(name, x, y, z, w, h, d);
        return this;
    }
    
    public ModelRenderer addBox(final float x, final float y, final float z, final int w, final int h, final int d) {
        this.model.addBox(x, y, z, w, h, d);
        return this;
    }
    
    public void addBox(final float x, final float y, final float z, final int w, final int h, final int d, final float offset) {
        this.model.addBox(x, y, z, w, h, d, offset);
    }
    
    public void addChild(final ModelRenderer child) {
        this.model.addChild(child);
    }
    
    public ModelRenderer getModel() {
        return this.model;
    }
}
