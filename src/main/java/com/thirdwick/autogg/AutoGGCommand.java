package com.thirdwick.autogg;

import cc.polyfrost.oneconfig.utils.commands.annotations.Command;
import cc.polyfrost.oneconfig.utils.commands.annotations.Main;

@Command(value = "autogg", description = "Open Auto GG settings")
public class AutoGGCommand {
    @Main
    public void openSettings() {
        AutoGG.CONFIG.openGui();
    }
}
