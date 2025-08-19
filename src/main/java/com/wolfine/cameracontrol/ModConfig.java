package com.wolfine.cameracontrol;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment;

@Config(name = "camera_control")
public class ModConfig implements ConfigData{
    @ConfigEntry.Gui.Excluded
    public static ModConfig instance;

    public static void init() {
        AutoConfig.register(ModConfig.class, JanksonConfigSerializer::new);
        instance = AutoConfig.getConfigHolder(ModConfig.class).getConfig();
    }

    @ConfigEntry.Gui.Tooltip()
    @Comment("Speed in degrees per tick")
    public float rotationSpeed = 2.5f;
}
