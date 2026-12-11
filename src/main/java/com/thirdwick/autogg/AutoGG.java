package com.thirdwick.autogg;

import cc.polyfrost.oneconfig.utils.commands.CommandManager;
import com.thirdwick.autogg.config.AutoGGConfig;
import com.thirdwick.autogg.listener.GameEndListener;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = AutoGG.MOD_ID, name = AutoGG.MOD_NAME, version = AutoGG.VERSION, clientSideOnly = true)
public class AutoGG {
    public static final String MOD_ID = "@ID@";
    public static final String MOD_NAME = "@NAME@";
    public static final String VERSION = "@VER@";

    public static AutoGGConfig CONFIG;

    @Mod.EventHandler
    public void onInitialize(FMLInitializationEvent event) {
        CONFIG = new AutoGGConfig();
        MinecraftForge.EVENT_BUS.register(new GameEndListener());
        CommandManager.INSTANCE.registerCommand(new AutoGGCommand());
    }
}
