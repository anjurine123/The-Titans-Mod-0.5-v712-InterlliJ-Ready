// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.configs;

import org.apache.logging.log4j.LogManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C15PacketClientSettings;

import java.io.PrintWriter;
import java.io.FileWriter;
import cpw.mods.fml.client.FMLClientHandler;
import java.util.ArrayList;
import java.lang.reflect.Type;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import net.minecraft.client.stream.TwitchStream;
import net.minecraft.client.gui.GuiNewChat;
import org.lwjgl.opengl.Display;
import org.lwjgl.input.Mouse;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.resources.I18n;
import net.minecraft.world.EnumDifficulty;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.client.settings.KeyBinding;
import com.google.common.collect.Maps;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import java.io.File;
import net.minecraft.client.audio.SoundCategory;
import java.util.Map;
import java.lang.reflect.ParameterizedType;
import com.google.gson.Gson;
import org.apache.logging.log4j.Logger;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.settings.GameSettings;

@SideOnly(Side.CLIENT)
public class TitanGameSettings extends GameSettings
{
    private static final Logger logger;
    private static final Gson gson;
    private static final ParameterizedType typeListString;
    private static final String[] GUISCALES;
    private static final String[] PARTICLES;
    private static final String[] AMBIENT_OCCLUSIONS;
    private static final String[] field_152391_aS;
    private static final String[] field_152392_aT;
    private static final String[] field_152393_aU;
    private static final String[] field_152394_aV;
    private final Map<SoundCategory, Object> mapSoundLevels;
    private File optionsFile;
    
    public TitanGameSettings(final Minecraft p_i1016_1_, final File p_i1016_2_) {
        this.chatVisibility = EntityPlayer.EnumChatVisibility.FULL;
        this.chatColours = true;
        this.chatLinks = true;
        this.chatLinksPrompt = true;
        this.chatOpacity = 1.0f;
        this.snooperEnabled = true;
        this.enableVsync = true;
        this.pauseOnLostFocus = true;
        this.showCape = true;
        this.heldItemTooltips = true;
        this.chatScale = 1.0f;
        this.chatWidth = 1.0f;
        this.chatHeightUnfocused = 0.44366196f;
        this.chatHeightFocused = 1.0f;
        this.showInventoryAchievementHint = true;
        this.mipmapLevels = 4;
        this.anisotropicFiltering = 1;
        this.mapSoundLevels = Maps.newEnumMap((Class)SoundCategory.class);
        this.field_152400_J = 0.5f;
        this.field_152401_K = 1.0f;
        this.field_152402_L = 1.0f;
        this.field_152403_M = 0.5412844f;
        this.field_152404_N = 0.31690142f;
        this.field_152405_O = 1;
        this.field_152406_P = true;
        this.field_152407_Q = "";
        this.field_152408_R = 0;
        this.field_152409_S = 0;
        this.field_152410_T = 0;
        this.keyBindForward = new KeyBinding("key.forward", 17, "key.categories.movement");
        this.keyBindLeft = new KeyBinding("key.left", 30, "key.categories.movement");
        this.keyBindBack = new KeyBinding("key.back", 31, "key.categories.movement");
        this.keyBindRight = new KeyBinding("key.right", 32, "key.categories.movement");
        this.keyBindJump = new KeyBinding("key.jump", 57, "key.categories.movement");
        this.keyBindSneak = new KeyBinding("key.sneak", 42, "key.categories.movement");
        this.keyBindInventory = new KeyBinding("key.inventory", 18, "key.categories.inventory");
        this.keyBindUseItem = new KeyBinding("key.use", -99, "key.categories.gameplay");
        this.keyBindDrop = new KeyBinding("key.drop", 16, "key.categories.gameplay");
        this.keyBindAttack = new KeyBinding("key.attack", -100, "key.categories.gameplay");
        this.keyBindPickBlock = new KeyBinding("key.pickItem", -98, "key.categories.gameplay");
        this.keyBindSprint = new KeyBinding("key.sprint", 29, "key.categories.gameplay");
        this.keyBindChat = new KeyBinding("key.chat", 20, "key.categories.multiplayer");
        this.keyBindPlayerList = new KeyBinding("key.playerlist", 15, "key.categories.multiplayer");
        this.keyBindCommand = new KeyBinding("key.command", 53, "key.categories.multiplayer");
        this.keyBindScreenshot = new KeyBinding("key.screenshot", 60, "key.categories.misc");
        this.keyBindTogglePerspective = new KeyBinding("key.togglePerspective", 63, "key.categories.misc");
        this.keyBindSmoothCamera = new KeyBinding("key.smoothCamera", 0, "key.categories.misc");
        this.field_152395_am = new KeyBinding("key.fullscreen", 87, "key.categories.misc");
        this.field_152396_an = new KeyBinding("key.streamStartStop", 64, "key.categories.stream");
        this.field_152397_ao = new KeyBinding("key.streamPauseUnpause", 65, "key.categories.stream");
        this.field_152398_ap = new KeyBinding("key.streamCommercial", 0, "key.categories.stream");
        this.field_152399_aq = new KeyBinding("key.streamToggleMic", 0, "key.categories.stream");
        this.keyBindsHotbar = new KeyBinding[] { new KeyBinding("key.hotbar.1", 2, "key.categories.inventory"), new KeyBinding("key.hotbar.2", 3, "key.categories.inventory"), new KeyBinding("key.hotbar.3", 4, "key.categories.inventory"), new KeyBinding("key.hotbar.4", 5, "key.categories.inventory"), new KeyBinding("key.hotbar.5", 6, "key.categories.inventory"), new KeyBinding("key.hotbar.6", 7, "key.categories.inventory"), new KeyBinding("key.hotbar.7", 8, "key.categories.inventory"), new KeyBinding("key.hotbar.8", 9, "key.categories.inventory"), new KeyBinding("key.hotbar.9", 10, "key.categories.inventory") };
        this.keyBindings = (KeyBinding[])ArrayUtils.addAll(new KeyBinding[] { this.keyBindAttack, this.keyBindUseItem, this.keyBindForward, this.keyBindLeft, this.keyBindBack, this.keyBindRight, this.keyBindJump, this.keyBindSneak, this.keyBindDrop, this.keyBindInventory, this.keyBindChat, this.keyBindPlayerList, this.keyBindPickBlock, this.keyBindCommand, this.keyBindScreenshot, this.keyBindTogglePerspective, this.keyBindSmoothCamera, this.keyBindSprint, this.field_152396_an, this.field_152397_ao, this.field_152398_ap, this.field_152399_aq, this.field_152395_am }, (Object[])this.keyBindsHotbar);
        this.difficulty = EnumDifficulty.NORMAL;
        this.lastServer = "";
        this.noclipRate = 1.0f;
        this.debugCamRate = 1.0f;
        this.fovSetting = 70.0f;
        this.language = "en_US";
        this.forceUnicodeFont = false;
        this.mc = p_i1016_1_;
        this.optionsFile = new File(p_i1016_2_, "options.txt");
        Options.RENDER_DISTANCE.setValueMax(64.0f);
        this.renderDistanceChunks = (p_i1016_1_.isJava64bit() ? 12 : 8);
        this.loadOptions();
    }
    
    public TitanGameSettings() {
        this.chatVisibility = EntityPlayer.EnumChatVisibility.FULL;
        this.chatColours = true;
        this.chatLinks = true;
        this.chatLinksPrompt = true;
        this.chatOpacity = 1.0f;
        this.snooperEnabled = true;
        this.enableVsync = true;
        this.pauseOnLostFocus = true;
        this.showCape = true;
        this.heldItemTooltips = true;
        this.chatScale = 1.0f;
        this.chatWidth = 1.0f;
        this.chatHeightUnfocused = 0.44366196f;
        this.chatHeightFocused = 1.0f;
        this.showInventoryAchievementHint = true;
        this.mipmapLevels = 4;
        this.anisotropicFiltering = 1;
        this.mapSoundLevels = Maps.newEnumMap((Class)SoundCategory.class);
        this.field_152400_J = 0.5f;
        this.field_152401_K = 1.0f;
        this.field_152402_L = 1.0f;
        this.field_152403_M = 0.5412844f;
        this.field_152404_N = 0.31690142f;
        this.field_152405_O = 1;
        this.field_152406_P = true;
        this.field_152407_Q = "";
        this.field_152408_R = 0;
        this.field_152409_S = 0;
        this.field_152410_T = 0;
        this.keyBindForward = new KeyBinding("key.forward", 17, "key.categories.movement");
        this.keyBindLeft = new KeyBinding("key.left", 30, "key.categories.movement");
        this.keyBindBack = new KeyBinding("key.back", 31, "key.categories.movement");
        this.keyBindRight = new KeyBinding("key.right", 32, "key.categories.movement");
        this.keyBindJump = new KeyBinding("key.jump", 57, "key.categories.movement");
        this.keyBindSneak = new KeyBinding("key.sneak", 42, "key.categories.movement");
        this.keyBindInventory = new KeyBinding("key.inventory", 18, "key.categories.inventory");
        this.keyBindUseItem = new KeyBinding("key.use", -99, "key.categories.gameplay");
        this.keyBindDrop = new KeyBinding("key.drop", 16, "key.categories.gameplay");
        this.keyBindAttack = new KeyBinding("key.attack", -100, "key.categories.gameplay");
        this.keyBindPickBlock = new KeyBinding("key.pickItem", -98, "key.categories.gameplay");
        this.keyBindSprint = new KeyBinding("key.sprint", 29, "key.categories.gameplay");
        this.keyBindChat = new KeyBinding("key.chat", 20, "key.categories.multiplayer");
        this.keyBindPlayerList = new KeyBinding("key.playerlist", 15, "key.categories.multiplayer");
        this.keyBindCommand = new KeyBinding("key.command", 53, "key.categories.multiplayer");
        this.keyBindScreenshot = new KeyBinding("key.screenshot", 60, "key.categories.misc");
        this.keyBindTogglePerspective = new KeyBinding("key.togglePerspective", 63, "key.categories.misc");
        this.keyBindSmoothCamera = new KeyBinding("key.smoothCamera", 0, "key.categories.misc");
        this.field_152395_am = new KeyBinding("key.fullscreen", 87, "key.categories.misc");
        this.field_152396_an = new KeyBinding("key.streamStartStop", 64, "key.categories.stream");
        this.field_152397_ao = new KeyBinding("key.streamPauseUnpause", 65, "key.categories.stream");
        this.field_152398_ap = new KeyBinding("key.streamCommercial", 0, "key.categories.stream");
        this.field_152399_aq = new KeyBinding("key.streamToggleMic", 0, "key.categories.stream");
        this.keyBindsHotbar = new KeyBinding[] { new KeyBinding("key.hotbar.1", 2, "key.categories.inventory"), new KeyBinding("key.hotbar.2", 3, "key.categories.inventory"), new KeyBinding("key.hotbar.3", 4, "key.categories.inventory"), new KeyBinding("key.hotbar.4", 5, "key.categories.inventory"), new KeyBinding("key.hotbar.5", 6, "key.categories.inventory"), new KeyBinding("key.hotbar.6", 7, "key.categories.inventory"), new KeyBinding("key.hotbar.7", 8, "key.categories.inventory"), new KeyBinding("key.hotbar.8", 9, "key.categories.inventory"), new KeyBinding("key.hotbar.9", 10, "key.categories.inventory") };
        this.keyBindings = (KeyBinding[])ArrayUtils.addAll(new KeyBinding[] { this.keyBindAttack, this.keyBindUseItem, this.keyBindForward, this.keyBindLeft, this.keyBindBack, this.keyBindRight, this.keyBindJump, this.keyBindSneak, this.keyBindDrop, this.keyBindInventory, this.keyBindChat, this.keyBindPlayerList, this.keyBindPickBlock, this.keyBindCommand, this.keyBindScreenshot, this.keyBindTogglePerspective, this.keyBindSmoothCamera, this.keyBindSprint, this.field_152396_an, this.field_152397_ao, this.field_152398_ap, this.field_152399_aq, this.field_152395_am }, (Object[])this.keyBindsHotbar);
        this.difficulty = EnumDifficulty.NORMAL;
        this.lastServer = "";
        this.noclipRate = 1.0f;
        this.debugCamRate = 1.0f;
        this.fovSetting = 70.0f;
        this.language = "en_US";
        this.forceUnicodeFont = false;
    }
    
    public static String getKeyDisplayString(final int p_74298_0_) {
        return (p_74298_0_ < 0) ? I18n.format("key.mouseButton", new Object[] { p_74298_0_ + 101 }) : Keyboard.getKeyName(p_74298_0_);
    }
    
    public static boolean isKeyDown(final KeyBinding p_100015_0_) {
        return p_100015_0_.getKeyCode() != 0 && ((p_100015_0_.getKeyCode() < 0) ? Mouse.isButtonDown(p_100015_0_.getKeyCode() + 100) : Keyboard.isKeyDown(p_100015_0_.getKeyCode()));
    }
    
    public void setOptionKeyBinding(final KeyBinding p_151440_1_, final int p_151440_2_) {
        p_151440_1_.setKeyCode(p_151440_2_);
        this.saveOptions();
    }
    
    public void setOptionFloatValue(final Options p_74304_1_, final float p_74304_2_) {
        if (p_74304_1_ == Options.SENSITIVITY) {
            this.mouseSensitivity = p_74304_2_;
        }
        if (p_74304_1_ == Options.FOV) {
            this.fovSetting = p_74304_2_;
        }
        if (p_74304_1_ == Options.GAMMA) {
            this.gammaSetting = p_74304_2_;
        }
        if (p_74304_1_ == Options.FRAMERATE_LIMIT) {
            this.limitFramerate = (int)p_74304_2_;
        }
        if (p_74304_1_ == Options.CHAT_OPACITY) {
            this.chatOpacity = p_74304_2_;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }
        if (p_74304_1_ == Options.CHAT_HEIGHT_FOCUSED) {
            this.chatHeightFocused = p_74304_2_;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }
        if (p_74304_1_ == Options.CHAT_HEIGHT_UNFOCUSED) {
            this.chatHeightUnfocused = p_74304_2_;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }
        if (p_74304_1_ == Options.CHAT_WIDTH) {
            this.chatWidth = p_74304_2_;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }
        if (p_74304_1_ == Options.CHAT_SCALE) {
            this.chatScale = p_74304_2_;
            this.mc.ingameGUI.getChatGUI().refreshChat();
        }
        if (p_74304_1_ == Options.ANISOTROPIC_FILTERING) {
            final int i = this.anisotropicFiltering;
            this.anisotropicFiltering = (int)p_74304_2_;
            if (i != p_74304_2_) {
                this.mc.getTextureMapBlocks().setAnisotropicFiltering(this.anisotropicFiltering);
                this.mc.scheduleResourcesRefresh();
            }
        }
        if (p_74304_1_ == Options.MIPMAP_LEVELS) {
            final int i = this.mipmapLevels;
            this.mipmapLevels = (int)p_74304_2_;
            if (i != p_74304_2_) {
                this.mc.getTextureMapBlocks().setMipmapLevels(this.mipmapLevels);
                this.mc.scheduleResourcesRefresh();
            }
        }
        if (p_74304_1_ == Options.RENDER_DISTANCE) {
            this.renderDistanceChunks = (int)p_74304_2_;
        }
        if (p_74304_1_ == Options.STREAM_BYTES_PER_PIXEL) {
            this.field_152400_J = p_74304_2_;
        }
        if (p_74304_1_ == Options.STREAM_VOLUME_MIC) {
            this.field_152401_K = p_74304_2_;
            this.mc.func_152346_Z().func_152915_s();
        }
        if (p_74304_1_ == Options.STREAM_VOLUME_SYSTEM) {
            this.field_152402_L = p_74304_2_;
            this.mc.func_152346_Z().func_152915_s();
        }
        if (p_74304_1_ == Options.STREAM_KBPS) {
            this.field_152403_M = p_74304_2_;
        }
        if (p_74304_1_ == Options.STREAM_FPS) {
            this.field_152404_N = p_74304_2_;
        }
    }
    
    public void setOptionValue(final Options p_74306_1_, final int p_74306_2_) {
        switch (p_74306_1_) {
            case INVERT_MOUSE: {
                this.invertMouse = !this.invertMouse;
                break;
            }
            case GUI_SCALE: {
                this.guiScale = (this.guiScale + p_74306_2_ & 0x3);
                break;
            }
            case PARTICLES: {
                this.particleSetting = (this.particleSetting + p_74306_2_) % 3;
                break;
            }
            case VIEW_BOBBING: {
                this.viewBobbing = !this.viewBobbing;
                break;
            }
            case RENDER_CLOUDS: {
                this.clouds = !this.clouds;
                break;
            }
            case FORCE_UNICODE_FONT: {
                this.forceUnicodeFont = !this.forceUnicodeFont;
                this.mc.fontRenderer.setUnicodeFlag(this.mc.getLanguageManager().isCurrentLocaleUnicode() || this.forceUnicodeFont);
                break;
            }
            case ADVANCED_OPENGL: {
                this.advancedOpengl = !this.advancedOpengl;
                this.mc.renderGlobal.loadRenderers();
                break;
            }
            case FBO_ENABLE: {
                this.fboEnable = !this.fboEnable;
                break;
            }
            case ANAGLYPH: {
                this.anaglyph = !this.anaglyph;
                this.mc.refreshResources();
                break;
            }
            case DIFFICULTY: {
                int dif = this.difficulty.getDifficultyId() + p_74306_2_;
                if (dif >= EnumDifficulty.values().length) {
                    dif = 0;
                }
                this.difficulty = EnumDifficulty.values()[dif];
                break;
            }
            case GRAPHICS: {
                this.fancyGraphics = !this.fancyGraphics;
                this.mc.renderGlobal.loadRenderers();
                break;
            }
            case AMBIENT_OCCLUSION: {
                this.ambientOcclusion = (this.ambientOcclusion + p_74306_2_) % 3;
                this.mc.renderGlobal.loadRenderers();
                break;
            }
            case CHAT_VISIBILITY: {
                this.chatVisibility = EntityPlayer.EnumChatVisibility.getEnumChatVisibility((this.chatVisibility.getChatVisibility() + p_74306_2_) % 3);
                break;
            }
            case STREAM_COMPRESSION: {
                this.field_152405_O = (this.field_152405_O + p_74306_2_) % 3;
                break;
            }
            case STREAM_SEND_METADATA: {
                this.field_152406_P = !this.field_152406_P;
                break;
            }
            case STREAM_CHAT_ENABLED: {
                this.field_152408_R = (this.field_152408_R + p_74306_2_) % 3;
                break;
            }
            case STREAM_CHAT_USER_FILTER: {
                this.field_152409_S = (this.field_152409_S + p_74306_2_) % 3;
                break;
            }
            case STREAM_MIC_TOGGLE_BEHAVIOR: {
                this.field_152410_T = (this.field_152410_T + p_74306_2_) % 2;
                break;
            }
            case CHAT_COLOR: {
                this.chatColours = !this.chatColours;
                break;
            }
            case CHAT_LINKS: {
                this.chatLinks = !this.chatLinks;
                break;
            }
            case CHAT_LINKS_PROMPT: {
                this.chatLinksPrompt = !this.chatLinksPrompt;
                break;
            }
            case SNOOPER_ENABLED: {
                this.snooperEnabled = !this.snooperEnabled;
                break;
            }
            case SHOW_CAPE: {
                this.showCape = !this.showCape;
                break;
            }
            case TOUCHSCREEN: {
                this.touchscreen = !this.touchscreen;
                break;
            }
            case USE_FULLSCREEN: {
                this.fullScreen = !this.fullScreen;
                if (this.mc.isFullScreen() != this.fullScreen) {
                    this.mc.toggleFullscreen();
                    break;
                }
                break;
            }
            case ENABLE_VSYNC: {
                Display.setVSyncEnabled(this.enableVsync = !this.enableVsync);
                break;
            }
        }
        this.saveOptions();
    }
    
    public float getOptionFloatValue(final Options p_74296_1_) {
        return (p_74296_1_ == Options.FOV) ? this.fovSetting : ((p_74296_1_ == Options.GAMMA) ? this.gammaSetting : ((p_74296_1_ == Options.SATURATION) ? this.saturation : ((p_74296_1_ == Options.SENSITIVITY) ? this.mouseSensitivity : ((p_74296_1_ == Options.CHAT_OPACITY) ? this.chatOpacity : ((p_74296_1_ == Options.CHAT_HEIGHT_FOCUSED) ? this.chatHeightFocused : ((p_74296_1_ == Options.CHAT_HEIGHT_UNFOCUSED) ? this.chatHeightUnfocused : ((p_74296_1_ == Options.CHAT_SCALE) ? this.chatScale : ((p_74296_1_ == Options.CHAT_WIDTH) ? this.chatWidth : ((p_74296_1_ == Options.FRAMERATE_LIMIT) ? ((float)this.limitFramerate) : ((p_74296_1_ == Options.ANISOTROPIC_FILTERING) ? ((float)this.anisotropicFiltering) : ((p_74296_1_ == Options.MIPMAP_LEVELS) ? ((float)this.mipmapLevels) : ((p_74296_1_ == Options.RENDER_DISTANCE) ? ((float)this.renderDistanceChunks) : ((p_74296_1_ == Options.STREAM_BYTES_PER_PIXEL) ? this.field_152400_J : ((p_74296_1_ == Options.STREAM_VOLUME_MIC) ? this.field_152401_K : ((p_74296_1_ == Options.STREAM_VOLUME_SYSTEM) ? this.field_152402_L : ((p_74296_1_ == Options.STREAM_KBPS) ? this.field_152403_M : ((p_74296_1_ == Options.STREAM_FPS) ? this.field_152404_N : 0.0f)))))))))))))))));
    }
    
    public boolean getOptionOrdinalValue(final Options p_74308_1_) {
        switch (SwitchOptions.optionIds[p_74308_1_.ordinal()]) {
            case 1: {
                return this.invertMouse;
            }
            case 2: {
                return this.viewBobbing;
            }
            case 3: {
                return this.anaglyph;
            }
            case 4: {
                return this.advancedOpengl;
            }
            case 5: {
                return this.fboEnable;
            }
            case 6: {
                return this.clouds;
            }
            case 7: {
                return this.chatColours;
            }
            case 8: {
                return this.chatLinks;
            }
            case 9: {
                return this.chatLinksPrompt;
            }
            case 10: {
                return this.snooperEnabled;
            }
            case 11: {
                return this.fullScreen;
            }
            case 12: {
                return this.enableVsync;
            }
            case 13: {
                return this.showCape;
            }
            case 14: {
                return this.touchscreen;
            }
            case 15: {
                return this.field_152406_P;
            }
            case 16: {
                return this.forceUnicodeFont;
            }
            default: {
                return false;
            }
        }
    }
    
    private static String getTranslation(final String[] p_74299_0_, int p_74299_1_) {
        if (p_74299_1_ < 0 || p_74299_1_ >= p_74299_0_.length) {
            p_74299_1_ = 0;
        }
        return I18n.format(p_74299_0_[p_74299_1_], new Object[0]);
    }
    
    public String getKeyBinding(final Options p_74297_1_) {
        final String s = I18n.format(p_74297_1_.getEnumString(), new Object[0]) + ": ";
        if (p_74297_1_.getEnumFloat()) {
            final float f1 = this.getOptionFloatValue(p_74297_1_);
            final float f2 = p_74297_1_.normalizeValue(f1);
            return (p_74297_1_ == Options.SENSITIVITY) ? ((f2 == 0.0f) ? (s + I18n.format("options.sensitivity.min", new Object[0])) : ((f2 == 1.0f) ? (s + I18n.format("options.sensitivity.max", new Object[0])) : (s + (int)(f2 * 200.0f) + "%"))) : ((p_74297_1_ == Options.FOV) ? ((f1 == 70.0f) ? (s + I18n.format("options.fov.min", new Object[0])) : ((f1 == 110.0f) ? (s + I18n.format("options.fov.max", new Object[0])) : (s + (int)f1))) : ((p_74297_1_ == Options.FRAMERATE_LIMIT) ? ((f1 == p_74297_1_.getValueMax()) ? (s + I18n.format("options.framerateLimit.max", new Object[0])) : (s + (int)f1 + " fps")) : ((p_74297_1_ == Options.GAMMA) ? ((f2 == 0.0f) ? (s + I18n.format("options.gamma.min", new Object[0])) : ((f2 == 1.0f) ? (s + I18n.format("options.gamma.max", new Object[0])) : (s + "+" + (int)(f2 * 100.0f) + "%"))) : ((p_74297_1_ == Options.SATURATION) ? (s + (int)(f2 * 400.0f) + "%") : ((p_74297_1_ == Options.CHAT_OPACITY) ? (s + (int)(f2 * 90.0f + 10.0f) + "%") : ((p_74297_1_ == Options.CHAT_HEIGHT_UNFOCUSED) ? (s + GuiNewChat.func_146243_b(f2) + "px") : ((p_74297_1_ == Options.CHAT_HEIGHT_FOCUSED) ? (s + GuiNewChat.func_146243_b(f2) + "px") : ((p_74297_1_ == Options.CHAT_WIDTH) ? (s + GuiNewChat.func_146233_a(f2) + "px") : ((p_74297_1_ == Options.RENDER_DISTANCE) ? (s + (int)f1 + " chunks") : ((p_74297_1_ == Options.ANISOTROPIC_FILTERING) ? ((f1 == 1.0f) ? (s + I18n.format("options.off", new Object[0])) : (s + (int)f1)) : ((p_74297_1_ == Options.MIPMAP_LEVELS) ? ((f1 == 0.0f) ? (s + I18n.format("options.off", new Object[0])) : (s + (int)f1)) : ((p_74297_1_ == Options.STREAM_FPS) ? (s + TwitchStream.func_152948_a(f2) + " fps") : ((p_74297_1_ == Options.STREAM_KBPS) ? (s + TwitchStream.func_152946_b(f2) + " Kbps") : ((p_74297_1_ == Options.STREAM_BYTES_PER_PIXEL) ? (s + String.format("%.3f bpp", TwitchStream.func_152947_c(f2))) : ((f2 == 0.0f) ? (s + I18n.format("options.off", new Object[0])) : (s + (int)(f2 * 100.0f) + "%"))))))))))))))));
        }
        if (p_74297_1_.getEnumBoolean()) {
            final boolean flag = this.getOptionOrdinalValue(p_74297_1_);
            return flag ? (s + I18n.format("options.on", new Object[0])) : (s + I18n.format("options.off", new Object[0]));
        }
        if (p_74297_1_ == Options.DIFFICULTY) {
            return s + I18n.format(this.difficulty.getDifficultyResourceKey(), new Object[0]);
        }
        if (p_74297_1_ == Options.GUI_SCALE) {
            return s + getTranslation(TitanGameSettings.GUISCALES, this.guiScale);
        }
        if (p_74297_1_ == Options.CHAT_VISIBILITY) {
            return s + I18n.format(this.chatVisibility.getResourceKey(), new Object[0]);
        }
        if (p_74297_1_ == Options.PARTICLES) {
            return s + getTranslation(TitanGameSettings.PARTICLES, this.particleSetting);
        }
        if (p_74297_1_ == Options.AMBIENT_OCCLUSION) {
            return s + getTranslation(TitanGameSettings.AMBIENT_OCCLUSIONS, this.ambientOcclusion);
        }
        if (p_74297_1_ == Options.STREAM_COMPRESSION) {
            return s + getTranslation(TitanGameSettings.field_152391_aS, this.field_152405_O);
        }
        if (p_74297_1_ == Options.STREAM_CHAT_ENABLED) {
            return s + getTranslation(TitanGameSettings.field_152392_aT, this.field_152408_R);
        }
        if (p_74297_1_ == Options.STREAM_CHAT_USER_FILTER) {
            return s + getTranslation(TitanGameSettings.field_152393_aU, this.field_152409_S);
        }
        if (p_74297_1_ == Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
            return s + getTranslation(TitanGameSettings.field_152394_aV, this.field_152410_T);
        }
        if (p_74297_1_ != Options.GRAPHICS) {
            return s;
        }
        if (this.fancyGraphics) {
            return s + I18n.format("options.graphics.fancy", new Object[0]);
        }
        return s + I18n.format("options.graphics.fast", new Object[0]);
    }
    
    public void loadOptions() {
        try {
            if (!this.optionsFile.exists()) {
                return;
            }
            final BufferedReader bufferedreader = new BufferedReader(new FileReader(this.optionsFile));
            String s = "";
            this.mapSoundLevels.clear();
            while ((s = bufferedreader.readLine()) != null) {
                try {
                    final String[] astring = s.split(":");
                    final String s2 = astring[0];
                    switch (s2) {
                        case "mouseSensitivity": {
                            this.mouseSensitivity = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "invertYMouse": {
                            this.invertMouse = astring[1].equals("true");
                            continue;
                        }
                        case "gamma": {
                            this.gammaSetting = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "saturation": {
                            this.saturation = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "fov": {
                            this.fovSetting = this.parseFloat(astring[1]) * 40.0f + 70.0f;
                            continue;
                        }
                        case "renderDistance": {
                            this.renderDistanceChunks = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "guiScale": {
                            this.guiScale = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "particles": {
                            this.particleSetting = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "bobView": {
                            this.viewBobbing = astring[1].equals("true");
                            continue;
                        }
                        case "anaglyph3d": {
                            this.anaglyph = astring[1].equals("true");
                            continue;
                        }
                        case "advancedOpengl": {
                            this.advancedOpengl = astring[1].equals("true");
                            continue;
                        }
                        case "maxFps": {
                            this.limitFramerate = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "fboEnable": {
                            this.fboEnable = astring[1].equals("true");
                            continue;
                        }
                        case "difficulty": {
                            this.difficulty = EnumDifficulty.values()[Integer.parseInt(astring[1])];
                            continue;
                        }
                        case "fancyGraphics": {
                            this.fancyGraphics = astring[1].equals("true");
                            continue;
                        }
                        case "ao": {
                            if (astring[1].equals("true")) {
                                this.ambientOcclusion = 2;
                                continue;
                            }
                            if (astring[1].equals("false")) {
                                this.ambientOcclusion = 0;
                                continue;
                            }
                            this.ambientOcclusion = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "clouds": {
                            this.clouds = astring[1].equals("true");
                            continue;
                        }
                        case "resourcePacks": {
                            this.resourcePacks = TitanGameSettings.gson.fromJson(s.substring(s.indexOf(58) + 1), TitanGameSettings.typeListString);
                            if (this.resourcePacks == null) {
                                this.resourcePacks = new ArrayList();
                                continue;
                            }
                            continue;
                        }
                        case "lastServer": {
                            if (astring.length >= 2) {
                                this.lastServer = s.substring(s.indexOf(58) + 1);
                                continue;
                            }
                            continue;
                        }
                        case "lang": {
                            if (astring.length >= 2) {
                                this.language = astring[1];
                                continue;
                            }
                            continue;
                        }
                        case "chatVisibility": {
                            this.chatVisibility = EntityPlayer.EnumChatVisibility.getEnumChatVisibility(Integer.parseInt(astring[1]));
                            continue;
                        }
                        case "chatColors": {
                            this.chatColours = astring[1].equals("true");
                            continue;
                        }
                        case "chatLinks": {
                            this.chatLinks = astring[1].equals("true");
                            continue;
                        }
                        case "chatLinksPrompt": {
                            this.chatLinksPrompt = astring[1].equals("true");
                            continue;
                        }
                        case "chatOpacity": {
                            this.chatOpacity = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "snooperEnabled": {
                            this.snooperEnabled = astring[1].equals("true");
                            continue;
                        }
                        case "fullscreen": {
                            this.fullScreen = astring[1].equals("true");
                            continue;
                        }
                        case "enableVsync": {
                            this.enableVsync = astring[1].equals("true");
                            continue;
                        }
                        case "hideServerAddress": {
                            this.hideServerAddress = astring[1].equals("true");
                            continue;
                        }
                        case "advancedItemTooltips": {
                            this.advancedItemTooltips = astring[1].equals("true");
                            continue;
                        }
                        case "pauseOnLostFocus": {
                            this.pauseOnLostFocus = astring[1].equals("true");
                            continue;
                        }
                        case "showCape": {
                            this.showCape = astring[1].equals("true");
                            continue;
                        }
                        case "touchscreen": {
                            this.touchscreen = astring[1].equals("true");
                            continue;
                        }
                        case "overrideHeight": {
                            this.overrideHeight = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "overrideWidth": {
                            this.overrideWidth = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "heldItemTooltips": {
                            this.heldItemTooltips = astring[1].equals("true");
                            continue;
                        }
                        case "chatHeightFocused": {
                            this.chatHeightFocused = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "chatHeightUnfocused": {
                            this.chatHeightUnfocused = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "chatScale": {
                            this.chatScale = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "chatWidth": {
                            this.chatWidth = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "showInventoryAchievementHint": {
                            this.showInventoryAchievementHint = astring[1].equals("true");
                            continue;
                        }
                        case "mipmapLevels": {
                            this.mipmapLevels = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "anisotropicFiltering": {
                            this.anisotropicFiltering = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "streamBytesPerPixel": {
                            this.field_152400_J = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "streamMicVolume": {
                            this.field_152401_K = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "streamSystemVolume": {
                            this.field_152402_L = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "streamKbps": {
                            this.field_152403_M = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "streamFps": {
                            this.field_152404_N = this.parseFloat(astring[1]);
                            continue;
                        }
                        case "streamCompression": {
                            this.field_152405_O = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "streamSendMetadata": {
                            this.field_152406_P = astring[1].equals("true");
                            continue;
                        }
                        case "streamPreferredServer": {
                            if (astring.length >= 2) {
                                this.field_152407_Q = s.substring(s.indexOf(58) + 1);
                                continue;
                            }
                            continue;
                        }
                        case "streamChatEnabled": {
                            this.field_152408_R = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "streamChatUserFilter": {
                            this.field_152409_S = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "streamMicToggleBehavior": {
                            this.field_152410_T = Integer.parseInt(astring[1]);
                            continue;
                        }
                        case "forceUnicodeFont": {
                            this.forceUnicodeFont = astring[1].equals("true");
                            continue;
                        }
                        default: {
                            for (final KeyBinding keybinding : this.keyBindings) {
                                if (astring[0].equals("key_" + keybinding.getKeyDescription())) {
                                    keybinding.setKeyCode(Integer.parseInt(astring[1]));
                                }
                            }
                            for (final SoundCategory soundcategory : SoundCategory.values()) {
                                if (astring[0].equals("soundCategory_" + soundcategory.getCategoryName())) {
                                    this.mapSoundLevels.put(soundcategory, this.parseFloat(astring[1]));
                                }
                            }
                            continue;
                        }
                    }
                }
                catch (final Exception exception) {
                    TitanGameSettings.logger.warn("Skipping bad option: " + s);
                }
            }
            KeyBinding.resetKeyBindingArrayAndHash();
            bufferedreader.close();
        }
        catch (final Exception exception2) {
            TitanGameSettings.logger.error("Failed to load options", exception2);
        }
    }
    
    private float parseFloat(final String p_74305_1_) {
        return p_74305_1_.equals("true") ? 1.0f : (p_74305_1_.equals("false") ? 0.0f : Float.parseFloat(p_74305_1_));
    }
    
    public void saveOptions() {
        if (FMLClientHandler.instance().isLoading()) {
            return;
        }
        try {
            final PrintWriter printwriter = new PrintWriter(new FileWriter(this.optionsFile));
            printwriter.println("invertYMouse:" + this.invertMouse);
            printwriter.println("mouseSensitivity:" + this.mouseSensitivity);
            printwriter.println("fov:" + (this.fovSetting - 70.0f) / 40.0f);
            printwriter.println("gamma:" + this.gammaSetting);
            printwriter.println("saturation:" + this.saturation);
            printwriter.println("renderDistance:" + this.renderDistanceChunks);
            printwriter.println("guiScale:" + this.guiScale);
            printwriter.println("particles:" + this.particleSetting);
            printwriter.println("bobView:" + this.viewBobbing);
            printwriter.println("anaglyph3d:" + this.anaglyph);
            printwriter.println("advancedOpengl:" + this.advancedOpengl);
            printwriter.println("maxFps:" + this.limitFramerate);
            printwriter.println("fboEnable:" + this.fboEnable);
            printwriter.println("difficulty:" + this.difficulty.getDifficultyId());
            printwriter.println("fancyGraphics:" + this.fancyGraphics);
            printwriter.println("ao:" + this.ambientOcclusion);
            printwriter.println("clouds:" + this.clouds);
            printwriter.println("resourcePacks:" + TitanGameSettings.gson.toJson(this.resourcePacks));
            printwriter.println("lastServer:" + this.lastServer);
            printwriter.println("lang:" + this.language);
            printwriter.println("chatVisibility:" + this.chatVisibility.getChatVisibility());
            printwriter.println("chatColors:" + this.chatColours);
            printwriter.println("chatLinks:" + this.chatLinks);
            printwriter.println("chatLinksPrompt:" + this.chatLinksPrompt);
            printwriter.println("chatOpacity:" + this.chatOpacity);
            printwriter.println("snooperEnabled:" + this.snooperEnabled);
            printwriter.println("fullscreen:" + this.fullScreen);
            printwriter.println("enableVsync:" + this.enableVsync);
            printwriter.println("hideServerAddress:" + this.hideServerAddress);
            printwriter.println("advancedItemTooltips:" + this.advancedItemTooltips);
            printwriter.println("pauseOnLostFocus:" + this.pauseOnLostFocus);
            printwriter.println("showCape:" + this.showCape);
            printwriter.println("touchscreen:" + this.touchscreen);
            printwriter.println("overrideWidth:" + this.overrideWidth);
            printwriter.println("overrideHeight:" + this.overrideHeight);
            printwriter.println("heldItemTooltips:" + this.heldItemTooltips);
            printwriter.println("chatHeightFocused:" + this.chatHeightFocused);
            printwriter.println("chatHeightUnfocused:" + this.chatHeightUnfocused);
            printwriter.println("chatScale:" + this.chatScale);
            printwriter.println("chatWidth:" + this.chatWidth);
            printwriter.println("showInventoryAchievementHint:" + this.showInventoryAchievementHint);
            printwriter.println("mipmapLevels:" + this.mipmapLevels);
            printwriter.println("anisotropicFiltering:" + this.anisotropicFiltering);
            printwriter.println("streamBytesPerPixel:" + this.field_152400_J);
            printwriter.println("streamMicVolume:" + this.field_152401_K);
            printwriter.println("streamSystemVolume:" + this.field_152402_L);
            printwriter.println("streamKbps:" + this.field_152403_M);
            printwriter.println("streamFps:" + this.field_152404_N);
            printwriter.println("streamCompression:" + this.field_152405_O);
            printwriter.println("streamSendMetadata:" + this.field_152406_P);
            printwriter.println("streamPreferredServer:" + this.field_152407_Q);
            printwriter.println("streamChatEnabled:" + this.field_152408_R);
            printwriter.println("streamChatUserFilter:" + this.field_152409_S);
            printwriter.println("streamMicToggleBehavior:" + this.field_152410_T);
            printwriter.println("forceUnicodeFont:" + this.forceUnicodeFont);
            for (final KeyBinding keybinding : this.keyBindings) {
                printwriter.println("key_" + keybinding.getKeyDescription() + ":" + keybinding.getKeyCode());
            }
            for (final SoundCategory soundcategory : SoundCategory.values()) {
                printwriter.println("soundCategory_" + soundcategory.getCategoryName() + ":" + this.getSoundLevel(soundcategory));
            }
            printwriter.close();
        }
        catch (final Exception exception) {
            TitanGameSettings.logger.error("Failed to save options", exception);
        }
        this.sendSettingsToServer();
    }
    
    public float getSoundLevel(final SoundCategory p_151438_1_) {
        return this.mapSoundLevels.containsKey(p_151438_1_) ? (float) this.mapSoundLevels.get(p_151438_1_) : 1.0f;
    }
    
    public void setSoundLevel(final SoundCategory p_151439_1_, final float p_151439_2_) {
        this.mc.getSoundHandler().setSoundLevel(p_151439_1_, p_151439_2_);
        this.mapSoundLevels.put(p_151439_1_, p_151439_2_);
    }
    
    public void sendSettingsToServer() {
        if (this.mc.thePlayer != null) {
            this.mc.thePlayer.sendQueue.addToSendQueue(new C15PacketClientSettings(this.language, this.renderDistanceChunks, this.chatVisibility, this.chatColours, this.difficulty, this.showCape));
        }
    }
    
    public boolean shouldRenderClouds() {
        return this.renderDistanceChunks >= 4 && this.clouds;
    }
    
    static {
        logger = LogManager.getLogger();
        gson = new Gson();
        typeListString = new ParameterizedType() {
            @Override
            public Type[] getActualTypeArguments() {
                return new Type[] { String.class };
            }
            
            @Override
            public Type getRawType() {
                return List.class;
            }
            
            @Override
            public Type getOwnerType() {
                return null;
            }
        };
        GUISCALES = new String[] { "options.guiScale.auto", "options.guiScale.small", "options.guiScale.normal", "options.guiScale.large" };
        PARTICLES = new String[] { "options.particles.all", "options.particles.decreased", "options.particles.minimal" };
        AMBIENT_OCCLUSIONS = new String[] { "options.ao.off", "options.ao.min", "options.ao.max" };
        field_152391_aS = new String[] { "options.stream.compression.low", "options.stream.compression.medium", "options.stream.compression.high" };
        field_152392_aT = new String[] { "options.stream.chat.enabled.streaming", "options.stream.chat.enabled.always", "options.stream.chat.enabled.never" };
        field_152393_aU = new String[] { "options.stream.chat.userFilter.all", "options.stream.chat.userFilter.subs", "options.stream.chat.userFilter.mods" };
        field_152394_aV = new String[] { "options.stream.mic_toggle.mute", "options.stream.mic_toggle.talk" };
    }
    
    @SideOnly(Side.CLIENT)
    static final class SwitchOptions
    {
        static final int[] optionIds;
        
        static {
            optionIds = new int[Options.values().length];
            try {
                SwitchOptions.optionIds[Options.INVERT_MOUSE.ordinal()] = 1;
            }
            catch (final NoSuchFieldError noSuchFieldError) {}
            try {
                SwitchOptions.optionIds[Options.VIEW_BOBBING.ordinal()] = 2;
            }
            catch (final NoSuchFieldError noSuchFieldError2) {}
            try {
                SwitchOptions.optionIds[Options.ANAGLYPH.ordinal()] = 3;
            }
            catch (final NoSuchFieldError noSuchFieldError3) {}
            try {
                SwitchOptions.optionIds[Options.ADVANCED_OPENGL.ordinal()] = 4;
            }
            catch (final NoSuchFieldError noSuchFieldError4) {}
            try {
                SwitchOptions.optionIds[Options.FBO_ENABLE.ordinal()] = 5;
            }
            catch (final NoSuchFieldError noSuchFieldError5) {}
            try {
                SwitchOptions.optionIds[Options.RENDER_CLOUDS.ordinal()] = 6;
            }
            catch (final NoSuchFieldError noSuchFieldError6) {}
            try {
                SwitchOptions.optionIds[Options.CHAT_COLOR.ordinal()] = 7;
            }
            catch (final NoSuchFieldError noSuchFieldError7) {}
            try {
                SwitchOptions.optionIds[Options.CHAT_LINKS.ordinal()] = 8;
            }
            catch (final NoSuchFieldError noSuchFieldError8) {}
            try {
                SwitchOptions.optionIds[Options.CHAT_LINKS_PROMPT.ordinal()] = 9;
            }
            catch (final NoSuchFieldError noSuchFieldError9) {}
            try {
                SwitchOptions.optionIds[Options.SNOOPER_ENABLED.ordinal()] = 10;
            }
            catch (final NoSuchFieldError noSuchFieldError10) {}
            try {
                SwitchOptions.optionIds[Options.USE_FULLSCREEN.ordinal()] = 11;
            }
            catch (final NoSuchFieldError noSuchFieldError11) {}
            try {
                SwitchOptions.optionIds[Options.ENABLE_VSYNC.ordinal()] = 12;
            }
            catch (final NoSuchFieldError noSuchFieldError12) {}
            try {
                SwitchOptions.optionIds[Options.SHOW_CAPE.ordinal()] = 13;
            }
            catch (final NoSuchFieldError noSuchFieldError13) {}
            try {
                SwitchOptions.optionIds[Options.TOUCHSCREEN.ordinal()] = 14;
            }
            catch (final NoSuchFieldError noSuchFieldError14) {}
            try {
                SwitchOptions.optionIds[Options.STREAM_SEND_METADATA.ordinal()] = 15;
            }
            catch (final NoSuchFieldError noSuchFieldError15) {}
            try {
                SwitchOptions.optionIds[Options.FORCE_UNICODE_FONT.ordinal()] = 16;
            }
            catch (final NoSuchFieldError noSuchFieldError16) {}
        }
    }
}
