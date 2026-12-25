package com.oplus.keyguard;

import com.oplus.keyguard.color.ShaderLayersConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseCapabilityConstants$MixColorShaderLayersConfig {
    public static final BaseCapabilityConstants$MixColorShaderLayersConfig INSTANCE = new BaseCapabilityConstants$MixColorShaderLayersConfig();
    public static final ShaderLayersConfig CONFIG_GENERAL_FOR_LEVEL_1 = new ShaderLayersConfig("1", false, false);
    private static final ShaderLayersConfig CONFIG_GENERAL_FOR_LEVEL_2 = new ShaderLayersConfig("2", false, false);
    private static final ShaderLayersConfig CONFIG_SPECIAL_FOR_LEVEL_2 = new ShaderLayersConfig("2", true, false);
    private static final ShaderLayersConfig CONFIG_EDITBOX_FOR_LEVEL_2 = new ShaderLayersConfig("2-EditBox", false, false);

    public final ShaderLayersConfig getCONFIG_EDITBOX_FOR_LEVEL_2() {
        return CONFIG_EDITBOX_FOR_LEVEL_2;
    }

    public final ShaderLayersConfig getCONFIG_GENERAL_FOR_LEVEL_2() {
        return CONFIG_GENERAL_FOR_LEVEL_2;
    }

    public final ShaderLayersConfig getCONFIG_SPECIAL_FOR_LEVEL_2() {
        return CONFIG_SPECIAL_FOR_LEVEL_2;
    }
}
