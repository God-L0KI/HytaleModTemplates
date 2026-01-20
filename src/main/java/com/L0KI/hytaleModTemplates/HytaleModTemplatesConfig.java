package com.L0KI.hytaleModTemplates;

import com.hypixel.hytale.codec.builder.BuilderCodec;

public class HytaleModTemplatesConfig {
    public static final BuilderCodec<HytaleModTemplatesConfig> CODEC;

    static {
        BuilderCodec.Builder<HytaleModTemplatesConfig> builder = BuilderCodec.builder(
                HytaleModTemplatesConfig.class,
                HytaleModTemplatesConfig::new
        );

        CODEC = builder.build();
    }
}
