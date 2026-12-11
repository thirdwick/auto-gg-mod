package com.thirdwick.autogg.config;

import cc.polyfrost.oneconfig.config.Config;
import cc.polyfrost.oneconfig.config.annotations.Dropdown;
import cc.polyfrost.oneconfig.config.annotations.Slider;
import cc.polyfrost.oneconfig.config.annotations.Switch;
import cc.polyfrost.oneconfig.config.annotations.Text;
import cc.polyfrost.oneconfig.config.data.Mod;
import cc.polyfrost.oneconfig.config.data.ModType;
import com.thirdwick.autogg.AutoGG;

public class AutoGGConfig extends Config {
    public static final String[] PHRASES = { "gg", "gg wp", "Good game!", "Well played!", "Custom message" };

    public static final String[] RANDOM_PHRASES = { "gg", "gg wp", "Good game!", "Well played!" };

    @Switch(name = "Enable Auto GG", description = "Automatically send a chat message when a matching game-end title appears.", category = "General")
    public static boolean enabled = true;

    @Dropdown(name = "Phrase", description = "Choose the message to send when random phrases are disabled.", options = {
            "gg", "gg wp", "Good game!", "Well played!", "Custom message" }, category = "Messages")
    public static int phraseIndex = 0;

    @Switch(name = "Random phrase", description = "Choose a random phrase from the built-in list each game.", category = "Messages")
    public static boolean randomPhrase = false;

    @Text(name = "Custom phrase", description = "Used when Phrase is set to Custom message.", category = "Messages")
    public static String customPhrase = "gg";

    @Switch(name = "Include custom phrase in random picks", description = "Add your custom phrase to the random phrase pool.", category = "Messages")
    public static boolean includeCustomPhrase = false;

    @Slider(name = "Delay (milliseconds)", description = "Wait this long after detecting the end title before sending the message.", min = 0, max = 10000, step = 250, category = "Messages")
    public static float delayMilliseconds = 1000F;

    @Text(name = "End-title keywords", description = "Words or phrases matched against the on-screen title; separate them with commas or new lines.", multiline = true, category = "Detection")
    public static String endTitleKeywords = "VICTORY,DEFEAT,GAME OVER,WINNER";

    public AutoGGConfig() {
        super(new Mod(AutoGG.MOD_NAME, ModType.UTIL_QOL), AutoGG.MOD_ID + ".json");
        initialize();
    }
}
