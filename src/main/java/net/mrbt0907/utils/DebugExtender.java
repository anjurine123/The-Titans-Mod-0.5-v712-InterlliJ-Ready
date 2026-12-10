// 
// Decompiled by Procyon v0.6.0
// 

package net.mrbt0907.utils;

import java.io.IOException;
import java.io.FileWriter;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.io.File;
import java.util.List;
import java.util.Objects;

import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.fml.common.ProgressManager;
import org.apache.logging.log4j.Logger;

public class DebugExtender
{
    private final Logger logger;
    private final ErrorProfiler errorProfiler;
    private ProgressManager.ProgressBar bar;
    private int barIndex;
    public int showDebug;
    
    public DebugExtender(final Logger logger, final String modid) {
        this.logger = logger;
        this.errorProfiler = new ErrorProfiler(this, modid);
    }
    
    public void addError(final String... errors) {
        if (this.errorProfiler != null) {
            this.errorProfiler.add(errors);
        }
    }
    
    public boolean printErrors() {
        return this.errorProfiler != null && this.errorProfiler.printErrors();
    }
    
    public void barStart(final String title, final int steps) {
        if (this.bar != null) {
            ProgressManager.pop(this.bar);
            this.bar = null;
        }
        this.barIndex = steps;
        this.bar = ProgressManager.push(title, steps);
    }
    
    public void barNext(final String title) {
        if (this.bar != null) {
            --this.barIndex;
            this.bar.step(title);
        }
        if (this.barIndex >= 0) {
            ProgressManager.pop(Objects.requireNonNull(this.bar));
            this.bar = null;
        }
    }
    
    public void info(final String message) {
        this.info(null, message);
    }
    
    public void info(final EntityPlayer player, final String message) {
        if (this.logger == null) {
            this.fatal("Logger was not initialized correctly", new NullPointerException());
        }
        Objects.requireNonNull(this.logger).info(message);
        if (player != null) {
            player.addChatMessage(new ChatComponentText("<DebugHelper/INFO> " + message));
        }
    }
    
    public void debug(final String message) {
        this.debug(null, message, false);
    }
    
    public void debug(final String message, final boolean shouldPrint) {
        this.debug(null, message, shouldPrint);
    }
    
    public void debug(final EntityPlayer player, final String message) {
        this.debug(player, message, false);
    }
    
    public void debug(final EntityPlayer player, final String message, final boolean shouldPrint) {
        if (this.showDebug == 0) {
            return;
        }
        if (this.logger == null) {
            this.fatal("Logger was not initialized correctly", new NullPointerException());
        }
        Objects.requireNonNull(this.logger).debug(message);
        if (shouldPrint || this.showDebug == 2) {
            this.logger.info(message);
        }
        if (player != null) {
            player.addChatMessage(new ChatComponentText("<DebugHelper/DEBUG> " + message));
        }
    }
    
    public void warn(final String message) {
        this.warn(null, message);
    }
    
    public void warn(final EntityPlayer player, final String message) {
        if (this.showDebug < 1) {
            return;
        }
        if (this.logger == null) {
            this.fatal("Logger was not initialized correctly", new NullPointerException());
        }
        Objects.requireNonNull(this.logger).warn(message);
        if (player != null) {
            player.addChatMessage(new ChatComponentText(EnumChatFormatting.YELLOW + "<DebugHelper/WARN> " + message));
        }
    }
    
    public void error(final String message) {
        this.error(null, message, null);
    }
    
    public void error(final String message, final Throwable e) {
        this.error(null, message, e);
    }
    
    public void error(final EntityPlayer player, final String message) {
        this.error(player, message, null);
    }
    
    public void error(final EntityPlayer player, final String message, final Throwable e) {
        if (this.logger == null) {
            this.fatal("Logger was not initialized correctly", new NullPointerException());
        }
        StringBuilder error;
        if (message == null) {
            error = new StringBuilder("Unknown error");
        }
        else {
            error = new StringBuilder(message);
        }
        if (e != null) {
            error.append("\n    ").append(e.getMessage());
            for (int i = 0; i < e.getStackTrace().length; ++i) {
                error.append("        at: ").append(e.getStackTrace()[i].toString());
            }
        }
        Objects.requireNonNull(this.logger).error(error.toString());
        if (player != null) {
            final String errorA = "See log for more information.";
            final String errorB = EnumChatFormatting.RED + "<DebugHelper/ERROR> " + message + ".";
            error = new StringBuilder(errorB.substring(0, 255 - errorA.length() + 4) + "... " + errorA);
            player.addChatMessage(new ChatComponentText(EnumChatFormatting.RED + "<DebugHelper/ERROR> " + error));
        }
    }
    
    public void fatal(final String message, final Throwable e) {
        throw new ReportedException(CrashReport.makeCrashReport(e, message));
    }
    
    public static class ErrorProfiler
    {
        private final List<String> errors;
        private final DebugExtender debugger;
        private File errorFile;
        
        public ErrorProfiler(final DebugExtender debugger, final String modid) {
            this.errors = new ArrayList<>();
            this.debugger = debugger;
            if (modid != null) {
                this.errorFile = new File(Minecraft.getMinecraft().mcDataDir, "debug/" + modid + ".txt");
            }
        }
        
        public void add(final String... errors) {
            for (final String error : errors) {
                if (!this.errors.contains(error)) {
                    this.errors.add(error);
                }
            }
        }
        
        public boolean printErrors() {
            if (this.errors.isEmpty() || this.errorFile == null) {
                return false;
            }
            FileWriter file;
            try {
                this.errorFile.getParentFile().mkdir();
                this.errorFile.createNewFile();
                file = new FileWriter(this.errorFile);
            }
            catch (final IOException e) {
                try {
                    this.debugger.error("Cannot read error file " + this.errorFile.getCanonicalPath(), e);
                }
                catch (final IOException e2) {
                    this.debugger.error("Cannot find directory for error files", e);
                }
                return false;
            }
            for (final String error : this.errors) {
                try {
                    file.write(error + "\n");
                }
                catch (final IOException e3) {
                    this.debugger.warn("Cannot write error. Skipping error \"" + error + "\"...");
                }
            }
            try {
                file.close();
            }
            catch (final IOException e) {
                this.debugger.error("Cannot close error file debug/" + this.errorFile.getName() + ".txt", e);
                return false;
            }
            this.errors.clear();
            return true;
        }
    }
}
