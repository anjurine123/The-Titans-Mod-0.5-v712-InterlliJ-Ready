// 
// Decompiled by Procyon v0.6.0
// 

package net.mrbt0907.util;

import net.minecraft.theTitans.TheTitans;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.logging.log4j.Logger;

public class DebugExtender
{
    public final Logger logger;
    public boolean showDebug;
    
    public DebugExtender(final Logger logger) {
        this.logger = logger;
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
        if (this.logger == null) {
            this.fatal("Logger was not initialized correctly", new NullPointerException());
        }
        Objects.requireNonNull(this.logger).debug(message);
        if (shouldPrint || this.showDebug) {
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
    
    public static class Profiler
    {
        private static List<Profiler> instances;
        private final String name;
        private boolean enabled;
        private Long started;
        private final List<String> sections;
        private final List<Long> sectionStart;
        private final List<List<Long>> sectionEnd;
        
        Profiler(final String profilerName) {
            this.sections = new ArrayList<>();
            this.sectionStart = new ArrayList<>();
            this.sectionEnd = new ArrayList<>();
            this.name = profilerName;
        }
        
        public static Profiler create(final String profilerName) {
            Profiler.instances.add(new Profiler(profilerName));
            return Profiler.instances.get(Profiler.instances.size() - 1);
        }
        
        public static String[] startAll() {
            final String[] list = new String[Profiler.instances.size()];
            for (int i = 0; i < Profiler.instances.size(); ++i) {
                list[i] = Profiler.instances.get(i).start();
            }
            return list;
        }
        
        public static String[] stopAll() {
            final String[] list = new String[Profiler.instances.size()];
            for (int i = 0; i < Profiler.instances.size(); ++i) {
                list[i] = Profiler.instances.get(i).stop();
            }
            return list;
        }
        
        public String start() {
            String output = null;
            if (!this.enabled) {
                this.sections.clear();
                this.sectionStart.clear();
                this.sectionEnd.clear();
                this.enabled = true;
                this.started = System.nanoTime();
                output = TheTitans.translate("misc", "profiler.start.success", this.name);
            }
            else {
                output = TheTitans.translate("misc", "profiler.start.failed", this.name);
            }
            return output;
        }
        
        public String stop() {
            StringBuilder output = new StringBuilder(TheTitans.translate("misc", "profiler.stop.failed.a", this.name));
            long nanoSeconds = 0L;
            double seconds = 0.0;
            double ticks = 0.0;
            if (this.enabled) {
                nanoSeconds = System.nanoTime() - this.started;
                ticks = Math.max(nanoSeconds / 5.0E10, 0.0);
                seconds = Math.max(nanoSeconds / 1.0E8, 0.0);
                output = new StringBuilder(TheTitans.translate("misc", "profiler.stop.success", this.name, String.format("%.6f", seconds), String.format("%.0f", ticks), nanoSeconds));
                for (final String section : this.sections) {
                    if (this.sectionEnd.isEmpty() || this.sectionEnd.get(this.sections.indexOf(section)).isEmpty()) {
                        this.end(section);
                    }
                    nanoSeconds = (long)Maths.mean(this.sectionEnd.get(this.sections.indexOf(section)).toArray());
                    ticks = Math.max(nanoSeconds / 5000000.0, 0.0);
                    seconds = Math.max(nanoSeconds / 1.0E8, 0.0);
                    if (ticks < 0.5) {
                        output.append("\n  > ").append(TheTitans.translate("misc", "profiler.stop.success.a", section, String.format("%.6f", seconds), String.format("%.1f", ticks), nanoSeconds));
                    }
                    else {
                        output.append("\n  > ").append(TheTitans.translate("misc", "profiler.stop.success.b", section, String.format("%.6f", seconds), String.format("%.1f", ticks), nanoSeconds));
                    }
                }
                this.sections.clear();
                this.sectionStart.clear();
                this.sectionEnd.clear();
                this.enabled = false;
                this.started = 0L;
            }
            else {
                output = new StringBuilder(TheTitans.translate("misc", "profiler.stop.failed.b", this.name));
            }
            return output.toString();
        }
        
        public void section(final String sectionName) {
            if (this.enabled) {
                if (this.sections.contains(sectionName)) {
                    this.sectionStart.set(this.sections.indexOf(sectionName), System.nanoTime());
                }
                else {
                    TheTitans.info("Adding new section " + sectionName);
                    this.sections.add(sectionName);
                    this.sectionStart.add(System.nanoTime());
                }
            }
        }
        
        public <T> T timeMethod(final T methodResult) {
            return methodResult;
        }
        
        public void end(final String sectionName) {
            if (this.enabled && this.sections.contains(sectionName)) {
                if (this.sections.size() > this.sectionEnd.size()) {
                    this.sectionEnd.add(new ArrayList<>());
                    this.sectionEnd.get(this.sectionEnd.size() - 1).add(System.nanoTime() - this.sectionStart.get(this.sections.indexOf(sectionName)));
                }
                else {
                    this.sectionEnd.get(this.sections.indexOf(sectionName)).add(System.nanoTime() - this.sectionStart.get(this.sections.indexOf(sectionName)));
                }
            }
        }
        
        static {
            Profiler.instances = new ArrayList<>();
        }
    }
}
