package net.minecraft.theTitans.client.api.userInterface;

import net.minecraft.client.Minecraft;

public class GuiEventPreTitanTip extends GuiDialogueTip {
    public boolean incomplete;
    public float shaderAmount = 1.0f;
    private EnumPostMode postMode;
    private int currentPhase;
    private int eventTick;
    private int cooldown;

    public GuiEventPreTitanTip(Minecraft mc) {
        super(mc);
    }

    @Override
    public void emit(Object... args) {
        incomplete = true;
        if (args.length == 3)
            postMode = (EnumPostMode) args[2];
        super.emit(args);
    }

    @Override
    public void handleEventTick() {
        if (incomplete) {
            ++this.eventTick;
            switch (postMode) {
                case INALL:
                    switch (this.currentPhase) {
                        case 0:
                            shaderAmount += (0.5f - shaderAmount) * 0.006f;
                            break;
                        case 1:
                        case 2:
                        case 3:
                            if (eventTick % 20 == 0)
                                increaseProgress(1);
                            if (dialogueProgress >= 1.0f) {
                                if (eventTick % 20 == 0)
                                    --cooldown;
                                if (cooldown <= 0)
                                    switchPhase(1);
                            }
                            break;
                        case 4:
                            shaderAmount += (1 - shaderAmount) * 0.006f;
                            break;
                    }
                    if ((this.currentPhase == 0 && shaderAmount < 0.51) || (this.currentPhase == 4 && shaderAmount > 0.99)) {
                        switchPhase(1);
                    }
                    break;
                case PRE_WITHER:
                case PRE_DRAGON:
                    switch (this.currentPhase) {
                        case 0:
                            shaderAmount += (0.5f - shaderAmount) * 0.006f;
                            break;
                        case 1:
                            if (eventTick % 20 == 0)
                                increaseProgress(1);
                            if (dialogueProgress >= 1.0f) {
                                if (eventTick % 20 == 0)
                                    --cooldown;
                                if (cooldown <= 0)
                                    switchPhase(1);
                            }
                            break;
                        case 2:
                            shaderAmount += (1 - shaderAmount) * 0.006f;
                            break;
                    }
                    if ((this.currentPhase == 0 && shaderAmount < 0.51)  || (this.currentPhase == 2 && shaderAmount > 0.99)) {
                        switchPhase(1);
                    }
                    break;
                case POST_WITHER:
                case POST_DRAGON:
                    switch (this.currentPhase) {
                        case 0:
                            shaderAmount += (0.5f - shaderAmount) * 0.006f;
                            break;
                        case 1:
                        case 2:
                            if (eventTick % 20 == 0)
                                increaseProgress(1);
                            if (dialogueProgress >= 1.0f) {
                                if (eventTick % 20 == 0)
                                    --cooldown;
                                if (cooldown <= 0)
                                    switchPhase(1);
                            }
                            break;
                        case 3:
                            shaderAmount += (1 - shaderAmount) * 0.006f;
                            break;
                    }
                    if ((this.currentPhase == 0 && shaderAmount < 0.51)  || (this.currentPhase == 3 && shaderAmount > 0.99)) {
                        switchPhase(1);
                    }
                    break;
            }
        }
    }

    private void switchPhase(int addition) {
        this.currentPhase += addition;
        switch (postMode) {
            case INALL:
                switch (currentPhase) {
                    case 1:
                        cooldown = 20;
                        break;
                    case 2:
                    case 3:
                        cooldown = 20;
                        showNextSentence();
                        break;
                    case 5:
                        incomplete = false;
                        break;
                }
                break;
            case PRE_WITHER:
            case PRE_DRAGON:
                switch (currentPhase) {
                    case 1:
                        cooldown = 20;
                        break;
                    case 3:
                        incomplete = false;
                        break;
                }
                break;
            case POST_WITHER:
            case POST_DRAGON:
                switch (currentPhase) {
                    case 1:
                        cooldown = 20;
                        break;
                    case 2:
                        cooldown = 20;
                        showNextSentence();
                        break;
                    case 4:
                        incomplete = false;
                        break;
                }
                break;
        }
    }

    @Override
    public void render() {
        switch (postMode) {
            case INALL:
                switch (this.currentPhase) {
                    case 1:
                    case 2:
                    case 3:
                        super.render();
                        break;
                }
                break;
            case PRE_WITHER:
            case PRE_DRAGON:
                switch (this.currentPhase) {
                    case 1:
                        super.render();
                        break;
                }
                break;
            case POST_WITHER:
            case POST_DRAGON:
                switch (this.currentPhase) {
                    case 1:
                    case 2:
                        super.render();
                        break;
                }
                break;
        }
    }
}