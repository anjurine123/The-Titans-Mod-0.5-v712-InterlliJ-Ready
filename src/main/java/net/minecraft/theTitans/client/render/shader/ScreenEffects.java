package net.minecraft.theTitans.client.render.shader;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.theTitans.client.api.userInterface.GuiDialogueTip;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class ScreenEffects {
    private boolean initialized = false;

    private int brightnessShader;
    private int distortionShader;

    private int uniformDiffuseSampler;
    private int uniformMultiplier;

    private int uniformBitmap;
    private int uniformBrightness;



    public void init() throws IOException {
        {
            Map<String, String> paramMap = new HashMap<>();
            paramMap.put("uniformDiffuseSampler", "bitmap");
            paramMap.put("uniformMultiplier", "distort");
            distortionShader = createProgramShader("distortion", paramMap);
        }
        {
            Map<String, String> paramMap = new HashMap<>();
            paramMap.put("uniformBitmap", "bitmap");
            paramMap.put("uniformBrightness", "brightness");
            brightnessShader = createProgramShader("brightness", paramMap);
        }
    }

    private int createProgramShader(String name, Map<String, String> params) throws IOException {
        int vertShader = 0;
        int fragShader = 0;
        int shaderProgram;

        try {
            vertShader = loadShader("/assets/thetitans/shaders/" + name + ".vsh", GL20.GL_VERTEX_SHADER);
            fragShader = loadShader("/assets/thetitans/shaders/" + name + ".fsh", GL20.GL_FRAGMENT_SHADER);

            shaderProgram = GL20.glCreateProgram();
            GL20.glAttachShader(shaderProgram, vertShader);
            GL20.glAttachShader(shaderProgram, fragShader);
            GL20.glLinkProgram(shaderProgram);

            if (GL20.glGetProgrami(shaderProgram, GL20.GL_LINK_STATUS) == GL11.GL_FALSE) {
                throw new RuntimeException("Shader link error: " +
                        GL20.glGetProgramInfoLog(shaderProgram, 1024));
            }

            for (Map.Entry<String, String> entry : params.entrySet()) {
                Field field = getClass().getDeclaredField(entry.getKey());
                field.setAccessible(true);
                field.set(this, GL20.glGetUniformLocation(shaderProgram, entry.getValue()));
            }
            initialized = true;
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        } finally {
            if (vertShader != 0) GL20.glDeleteShader(vertShader);
            if (fragShader != 0) GL20.glDeleteShader(fragShader);
        }
        return shaderProgram;
    }

    @SubscribeEvent
    public void onRender(RenderGameOverlayEvent.Post event) {
        Minecraft mc = Minecraft.getMinecraft();

        GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS);
        GL11.glPushMatrix();

        Distortion : {
            if (EntityWitherzilla.theGod != null) {
                if (event.type != RenderGameOverlayEvent.ElementType.ALL || !initialized)
                    break Distortion;
                Map<Integer, Object> paramMap = new HashMap<>();
                paramMap.put(uniformDiffuseSampler, 0);
                paramMap.put(uniformMultiplier, 0.3f);
                addDisplay(distortionShader, paramMap);
            }
        }

        Brightness : {
            if (GuiDialogueTip.preTitan.incomplete) {
                if (event.type != RenderGameOverlayEvent.ElementType.TEXT || !initialized)
                    break Brightness;
                Map<Integer, Object> paramMap = new HashMap<>();
                paramMap.put(uniformBitmap, 0);
                paramMap.put(uniformBrightness, GuiDialogueTip.preTitan.shaderAmount);
                addDisplay(brightnessShader, paramMap);
                GuiDialogueTip.preTitan.render();
            }
        }

        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    private void addDisplay(int shader, Map<Integer, Object> params) {
        Minecraft mc = Minecraft.getMinecraft();
        Framebuffer fb = mc.getFramebuffer();

        GL20.glUseProgram(shader);

        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, fb.framebufferTexture);
        for (Map.Entry<Integer, Object> entry : params.entrySet()) {
            switch (entry.getValue().getClass().getSimpleName()) {
                case "FloatBuffer":
                    GL20.glUniform1(entry.getKey(), (FloatBuffer) entry.getValue());
                    break;
                case "IntBuffer":
                    GL20.glUniform1(entry.getKey(), (IntBuffer) entry.getValue());
                    break;
                case "Integer":
                    GL20.glUniform1i(entry.getKey(), (int) entry.getValue());
                    break;
                case "Float":
                    GL20.glUniform1f(entry.getKey(), (float) entry.getValue());
                    break;
            }
        }

        ScaledResolution sr = new ScaledResolution(mc, mc.displayWidth, mc.displayHeight);
        int w = sr.getScaledWidth();
        int h = sr.getScaledHeight();

        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, w, 0.0, h, -1.0, 1.0);

        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();

        Tessellator tess = Tessellator.instance;
        tess.startDrawingQuads();
        tess.setColorRGBA(255, 255, 255, 255);
        tess.addVertexWithUV(0.0, 0.0, 0.0, 0.0, 0.0);
        tess.addVertexWithUV(w, 0.0, 0.0, 1.0, 0.0);
        tess.addVertexWithUV(w, h, 0.0, 1.0, 1.0);
        tess.addVertexWithUV(0.0, h, 0.0, 0.0, 1.0);

        tess.draw();

        GL11.glPopMatrix();
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glPopMatrix();
        GL11.glMatrixMode(GL11.GL_MODELVIEW);

        GL20.glUseProgram(0);
    }

    private int loadShader(String path, int type) throws IOException {
        InputStream in = getClass().getResourceAsStream(path);
        if (in == null) {
            throw new IOException("Shader not found: " + path);
        }

        String code = IOUtils.toString(in, StandardCharsets.UTF_8);
        int shader = GL20.glCreateShader(type);
        GL20.glShaderSource(shader, code);
        GL20.glCompileShader(shader);

        if (GL20.glGetShaderi(shader, GL20.GL_COMPILE_STATUS) == GL11.GL_FALSE) {
            String log = GL20.glGetShaderInfoLog(shader, 1024);
            GL20.glDeleteShader(shader);
            throw new RuntimeException("Shader compile error: " + log);
        }
        return shader;
    }
}