package com.thirdwick.autogg.listener;

import com.thirdwick.autogg.config.AutoGGConfig;
import com.thirdwick.autogg.mixin.GuiIngameAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class GameEndListener {
    private static final int NO_PENDING_MESSAGE = -1;

    private final Minecraft minecraft = Minecraft.getMinecraft();
    private boolean endTitleHandled;
    private int pendingTicks = NO_PENDING_MESSAGE;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (minecraft.thePlayer == null || minecraft.theWorld == null || minecraft.ingameGUI == null) {
            endTitleHandled = false;
            pendingTicks = NO_PENDING_MESSAGE;
            return;
        }

        GuiIngameAccessor titleAccess = (GuiIngameAccessor) (Object) minecraft.ingameGUI;
        String title = titleAccess.autogg$getDisplayedTitle();
        boolean titleVisible = titleAccess.autogg$getTitlesTimer() > 0 && title != null && !title.trim().isEmpty();

        if (!titleVisible && pendingTicks == NO_PENDING_MESSAGE) {
            endTitleHandled = false;
        }

        boolean detectedThisTick = false;
        if (titleVisible && pendingTicks == NO_PENDING_MESSAGE && !endTitleHandled && AutoGGConfig.enabled
                && isEndTitle(title)) {
            endTitleHandled = true;
            pendingTicks = millisecondsToTicks(AutoGGConfig.delayMilliseconds);
            detectedThisTick = true;
        }

        if (pendingTicks == NO_PENDING_MESSAGE) {
            return;
        }
        if (pendingTicks > 0) {
            if (!detectedThisTick) {
                pendingTicks--;
            }
            if (pendingTicks > 0 || detectedThisTick) {
                return;
            }
        }

        if (AutoGGConfig.enabled && minecraft.thePlayer != null && minecraft.theWorld != null) {
            minecraft.thePlayer.sendChatMessage(selectPhrase());
        }
        pendingTicks = NO_PENDING_MESSAGE;
    }

    private static boolean isEndTitle(String title) {
        String plainTitle = EnumChatFormatting.getTextWithoutFormattingCodes(title);
        if (plainTitle == null) {
            return false;
        }

        String keywords = AutoGGConfig.endTitleKeywords;
        if (keywords == null || keywords.trim().isEmpty()) {
            return false;
        }

        String normalizedTitle = plainTitle.toLowerCase(Locale.ROOT);
        for (String keyword : keywords.split("[,\\r\\n]+")) {
            String normalizedKeyword = keyword.trim().toLowerCase(Locale.ROOT);
            if (!normalizedKeyword.isEmpty() && normalizedTitle.contains(normalizedKeyword)) {
                return true;
            }
        }
        return false;
    }

    private static int millisecondsToTicks(float milliseconds) {
        if (Float.isNaN(milliseconds) || Float.isInfinite(milliseconds) || milliseconds <= 0) {
            return 0;
        }
        return (int) Math.ceil(milliseconds / 50.0F);
    }

    private static String selectPhrase() {
        if (AutoGGConfig.randomPhrase) {
            List<String> phrases = new ArrayList<String>();
            for (String phrase : AutoGGConfig.RANDOM_PHRASES) {
                phrases.add(phrase);
            }
            if (AutoGGConfig.includeCustomPhrase && isValidPhrase(AutoGGConfig.customPhrase)) {
                phrases.add(AutoGGConfig.customPhrase.trim());
            }
            return phrases.get(ThreadLocalRandom.current().nextInt(phrases.size()));
        }

        int index = AutoGGConfig.phraseIndex;
        if (index == AutoGGConfig.PHRASES.length - 1) {
            return isValidPhrase(AutoGGConfig.customPhrase) ? AutoGGConfig.customPhrase.trim() : "gg";
        }
        if (index < 0 || index >= AutoGGConfig.RANDOM_PHRASES.length) {
            return AutoGGConfig.RANDOM_PHRASES[0];
        }
        return AutoGGConfig.RANDOM_PHRASES[index];
    }

    private static boolean isValidPhrase(String phrase) {
        return phrase != null && !phrase.trim().isEmpty();
    }
}
