package net.minecraft.theTitans.client.api.userInterface;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.profiler.Profiler;
import net.minecraft.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class GuiDialogueTip extends Gui {
    public static final List<GuiDialogueTip> instances = new ArrayList<>();
    public static GuiEventPreTitanTip preTitan;

    protected static final int TEXT_COLOR = 0xFFFFFF;
    protected static final int TEXT_SHADOW_COLOR = 0x000000;
    protected static final int PADDING = 10;
    protected static final int LINE_SPACING = 4;

    protected final Minecraft mc;
    protected final Profiler profiler;
    protected final FontRenderer fontRenderer;

    protected String[] dialogueText;
    protected int currentSentenceIndex;
    protected float dialogueProgress = 1.0f;
    protected List<String> wrappedLines;
    protected int totalChars;

    protected int boxWidth;
    protected int boxHeight;
    protected int boxLeft;
    protected int boxTop;

    public static void init() {
        instances.clear();
        preTitan = new GuiEventPreTitanTip(Minecraft.getMinecraft());
        instances.add(preTitan);
    }

    protected GuiDialogueTip(final Minecraft mc) {
        this.mc = mc;
        if (mc != null) {
            this.profiler = mc.mcProfiler;
            this.fontRenderer = mc.fontRenderer;
        }
        else {
            this.profiler = null;
            this.fontRenderer = null;
        }
    }

    public void emit(Object... args) {
        if (args.length >= 2 && args[0] instanceof String[] && args[1] instanceof Integer) {
            dialogueText = (String[]) args[0];
            int newIndex = (Integer) args[1];

            if (newIndex >= 0 && newIndex < dialogueText.length) {
                currentSentenceIndex = newIndex;
                dialogueProgress = 0.0f;
                wrappedLines = null;
                totalChars = dialogueText[currentSentenceIndex] != null ?
                        dialogueText[currentSentenceIndex].length() : 0;
            }
        }
    }

    public void showNextSentence() {
        if (dialogueText != null && dialogueText.length > 0) {
            int nextIndex = (currentSentenceIndex + 1) % dialogueText.length;
            emit(dialogueText, nextIndex);
        }
    }

    public void showPreviousSentence() {
        if (dialogueText != null && dialogueText.length > 0) {
            int prevIndex = (currentSentenceIndex - 1 + dialogueText.length) % dialogueText.length;
            emit(dialogueText, prevIndex);
        }
    }

    public abstract void handleEventTick();

    public void increaseProgress(float progressDelta) {
        if (dialogueProgress < 1.0f && false)
            mc.theWorld.playSound(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ, "thetitans:text", 1.0f, 1.0f, false);
        dialogueProgress = Math.min(1.0f, dialogueProgress + progressDelta);
    }

    public void increaseProgress(int progressDeltaInt) {
        increaseProgress((1.0f / dialogueText[currentSentenceIndex].length()) * progressDeltaInt);
    }

    public void render() {
        Objects.requireNonNull(this.profiler).startSection("titanRender_EventTip");

        ScaledResolution sr = new ScaledResolution(mc, mc.displayWidth, mc.displayHeight);
        int screenWidth = sr.getScaledWidth();
        int screenHeight = sr.getScaledHeight();

        boxWidth = screenWidth / 2;
        boxHeight = screenHeight / 5;

        boxLeft = (screenWidth - boxWidth) / 2;
        boxTop = screenHeight * 2 / 3 - boxHeight / 2;

        this.drawBackground();

        if (dialogueText != null && dialogueText.length > 1) {
            String pageText = (currentSentenceIndex + 1) + "/" + dialogueText.length;
            int pageWidth = Objects.requireNonNull(fontRenderer).getStringWidth(pageText);
            int pageX = boxLeft + boxWidth - pageWidth - 8;
            int pageY = boxTop + boxHeight - fontRenderer.FONT_HEIGHT - 4;

            fontRenderer.drawStringWithShadow(
                    pageText,
                    pageX,
                    pageY,
                    0xAAAAAA
            );
        }

        if (dialogueText != null && dialogueText.length > 0 &&
                currentSentenceIndex < dialogueText.length &&
                dialogueText[currentSentenceIndex] != null &&
                !dialogueText[currentSentenceIndex].isEmpty() &&
                fontRenderer != null) {

            drawDialogueText(boxLeft, boxTop, boxWidth, boxHeight);
        }
        this.profiler.endSection();
    }

    protected void drawBackground() {
        int borderColor = 0xFFFF00FF;
        int fillColor = 0xFF400080;
        int borderThickness = 2;

        drawRect(
                boxLeft,
                boxTop,
                boxLeft + boxWidth,
                boxTop + boxHeight,
                fillColor
        );

        drawRect(
                boxLeft,
                boxTop,
                boxLeft + boxWidth,
                boxTop + borderThickness,
                borderColor
        );
        drawRect(
                boxLeft,
                boxTop + boxHeight - borderThickness,
                boxLeft + boxWidth,
                boxTop + boxHeight,
                borderColor
        );
        drawRect(
                boxLeft,
                boxTop,
                boxLeft + borderThickness,
                boxTop + boxHeight,
                borderColor
        );
        drawRect(
                boxLeft + boxWidth - borderThickness,
                boxTop,
                boxLeft + boxWidth,
                boxTop + boxHeight,
                borderColor
        );
    }

    private void drawDialogueText(int x, int y, int width, int height) {
        int textWidth = width - 2 * PADDING;
        int textHeight = height - 2 * PADDING;

        String currentText = dialogueText[currentSentenceIndex];

        if (wrappedLines == null) {
            wrappedLines = wrapText(currentText, textWidth);
        }

        int totalTextHeight = wrappedLines.size() * (Objects.requireNonNull(fontRenderer).FONT_HEIGHT + LINE_SPACING) - LINE_SPACING;
        int startY = y + PADDING + (textHeight - totalTextHeight) / 2;
        int charsToShow = (int)(totalChars * dialogueProgress);
        int charsDrawn = 0;
        for (int i = 0; i < wrappedLines.size(); i++) {
            String line = wrappedLines.get(i);
            int lineCharCount = line.length();

            int lineCharsToShow = Math.min(lineCharCount, charsToShow - charsDrawn);

            if (lineCharsToShow <= 0) break;

            String displayLine = line.substring(0, lineCharsToShow);
            charsDrawn += lineCharsToShow;

            int lineWidth = fontRenderer.getStringWidth(displayLine);
            int lineX = x + PADDING + (textWidth - lineWidth) / 2;
            int lineY = startY + i * (fontRenderer.FONT_HEIGHT + LINE_SPACING);

            fontRenderer.drawStringWithShadow(
                    displayLine,
                    lineX,
                    lineY,
                    TEXT_COLOR
            );

            if (charsDrawn >= charsToShow) break;
        }
    }

    private List<String> wrapText(String text, int maxWidth) {
        List<String> lines = new ArrayList<>();

        if (StringUtils.isNullOrEmpty(text)) {
            return lines;
        }

        String[] words = text.split(" ");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {
            String testLine = currentLine.length() > 0
                    ? currentLine + " " + word
                    : word;

            int testWidth = Objects.requireNonNull(fontRenderer).getStringWidth(testLine);

            if (testWidth <= maxWidth) {
                currentLine = new StringBuilder(testLine);
            } else {
                if (currentLine.length() > 0) {
                    lines.add(currentLine.toString());
                    currentLine = new StringBuilder();
                }

                if (fontRenderer.getStringWidth(word) > maxWidth) {
                    String remaining = word;
                    while (!remaining.isEmpty()) {
                        int splitIndex = fitSubstring(remaining, maxWidth);
                        lines.add(remaining.substring(0, splitIndex));
                        remaining = remaining.substring(splitIndex);
                    }
                } else {
                    currentLine = new StringBuilder(word);
                }
            }
        }

        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }

        return lines;
    }

    private int fitSubstring(String text, int maxWidth) {
        for (int i = 1; i <= text.length(); i++) {
            if (Objects.requireNonNull(fontRenderer).getStringWidth(text.substring(0, i)) > maxWidth) {
                return i - 1;
            }
        }
        return text.length();
    }
}