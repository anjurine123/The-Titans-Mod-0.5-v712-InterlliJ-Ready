// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI.client;

import net.minecraft.client.renderer.GLAllocation;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.model.ModelBase;
import net.minecraftforge.client.model.IModelCustom;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelRenderer;

@SideOnly(Side.CLIENT)
public class ModelObjRenderer extends ModelRenderer
{
    public final IModelCustom model;
    private float theScale;
    private int displayList;
    private boolean compiled;
    
    public ModelObjRenderer(final ModelBase bass) {
        this(bass, null, 1.0f);
    }
    
    public ModelObjRenderer(final ModelBase bass, final IModelCustom shape) {
        this(bass, shape, 1.0f);
    }
    
    public ModelObjRenderer(final ModelBase bass, final IModelCustom shape, final float scale) {
        super(bass);
        this.theScale = scale;
        this.model = shape;
    }
    
    public void setScale(final float scale) {
        this.theScale = scale;
    }
    
    public void render(final float scale) {
        if (!this.isHidden && this.showModel) {
            if (!this.compiled) {
                this.compileDisplayList(scale);
            }
            GL11.glTranslatef(this.offsetX, this.offsetY, this.offsetZ);
            if (this.rotateAngleX == 0.0f && this.rotateAngleY == 0.0f && this.rotateAngleZ == 0.0f) {
                if (this.rotationPointX == 0.0f && this.rotationPointY == 0.0f && this.rotationPointZ == 0.0f) {
                    GL11.glPushMatrix();
                    GL11.glScalef(this.theScale, this.theScale, this.theScale);
                    GL11.glCallList(this.displayList);
                    GL11.glPopMatrix();
                    if (this.childModels != null) {
                        for (Object childModel : this.childModels) {
                            ((ModelObjRenderer) childModel).render(scale);
                        }
                    }
                }
                else {
                    GL11.glTranslatef(this.rotationPointX * scale, this.rotationPointY * scale, this.rotationPointZ * scale);
                    GL11.glPushMatrix();
                    GL11.glScalef(this.theScale, this.theScale, this.theScale);
                    GL11.glCallList(this.displayList);
                    GL11.glPopMatrix();
                    if (this.childModels != null) {
                        for (Object childModel : this.childModels) {
                            ((ModelObjRenderer) childModel).render(scale);
                        }
                    }
                    GL11.glTranslatef(-this.rotationPointX * scale, -this.rotationPointY * scale, -this.rotationPointZ * scale);
                }
            }
            else {
                GL11.glPushMatrix();
                GL11.glTranslatef(this.rotationPointX * scale, this.rotationPointY * scale, this.rotationPointZ * scale);
                if (this.rotateAngleZ != 0.0f) {
                    GL11.glRotatef(this.rotateAngleZ * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.rotateAngleY != 0.0f) {
                    GL11.glRotatef(this.rotateAngleY * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.rotateAngleX != 0.0f) {
                    GL11.glRotatef(this.rotateAngleX * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
                GL11.glPushMatrix();
                GL11.glScalef(this.theScale, this.theScale, this.theScale);
                GL11.glCallList(this.displayList);
                GL11.glPopMatrix();
                if (this.childModels != null) {
                    for (Object childModel : this.childModels) {
                        ((ModelObjRenderer) childModel).render(scale);
                    }
                }
                GL11.glPopMatrix();
            }
            GL11.glTranslatef(-this.offsetX, -this.offsetY, -this.offsetZ);
        }
    }
    
    public void renderWithRotation(final float scale) {
        if (!this.isHidden && this.showModel) {
            if (!this.compiled) {
                this.compileDisplayList(scale);
            }
            GL11.glPushMatrix();
            GL11.glTranslatef(this.rotationPointX * scale, this.rotationPointY * scale, this.rotationPointZ * scale);
            if (this.rotateAngleY != 0.0f) {
                GL11.glRotatef(this.rotateAngleY * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (this.rotateAngleX != 0.0f) {
                GL11.glRotatef(this.rotateAngleX * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
            if (this.rotateAngleZ != 0.0f) {
                GL11.glRotatef(this.rotateAngleZ * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            GL11.glPushMatrix();
            GL11.glScalef(this.theScale, this.theScale, this.theScale);
            GL11.glCallList(this.displayList);
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
    }
    
    protected void compileDisplayList(final float scale) {
        GL11.glNewList(this.displayList = GLAllocation.generateDisplayLists(1), 4864);
        GL11.glPushMatrix();
        GL11.glScalef(0.76f, 0.76f, 0.76f);
        GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
        this.model.renderAll();
        GL11.glPopMatrix();
        GL11.glEndList();
        this.compiled = true;
    }
}
