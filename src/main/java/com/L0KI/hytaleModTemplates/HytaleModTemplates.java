package com.L0KI.hytaleModTemplates;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.util.Config;
import lombok.Getter;

import javax.annotation.Nonnull;

public class HytaleModTemplates extends JavaPlugin {
    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    @Getter
    private static HytaleModTemplates Instance;
    public final Config<HytaleModTemplatesConfig> Config;

    public HytaleModTemplates(@Nonnull JavaPluginInit init, Config<HytaleModTemplatesConfig> config) {
        super(init);
        this.Config = this.withConfig(HytaleModTemplatesConfig.CODEC);
    }

    @Override
    protected void setup() {
        super.setup();
    }

    @Override
    protected void start() {
        super.start();

    }
}
