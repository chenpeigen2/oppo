package android.content.res;

import oplus.content.res.OplusExtraConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBaseConfigurationAddon {
    public static final OplusBaseConfigurationAddon INSTANCE = new OplusBaseConfigurationAddon();

    public static final int getFlipFont(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration = getOplusExtraConfiguration(configuration);
        if (oplusExtraConfiguration != null) {
            return oplusExtraConfiguration.mFlipFont;
        }
        return -1;
    }

    public static final int getFontVariation(Configuration configuration) {
        return getFontVariationSettings(configuration) & 4095;
    }

    public static final int getFontVariationSettings(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration = getOplusExtraConfiguration(configuration);
        if (oplusExtraConfiguration != null) {
            return oplusExtraConfiguration.mFontVariationSettings;
        }
        return -1;
    }

    public static final int getFontVariationStatus(Configuration configuration) {
        return (getFontVariationSettings(configuration) & 61440) >> 12;
    }

    public static final OplusExtraConfiguration getOplusExtraConfiguration(Configuration configuration) {
        if (configuration != null) {
            return configuration.mOplusExtraConfiguration;
        }
        return null;
    }

    public static final int getThemeChanged(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration = getOplusExtraConfiguration(configuration);
        if (oplusExtraConfiguration != null) {
            return oplusExtraConfiguration.mThemeChanged;
        }
        return -1;
    }

    public static final long getThemeChangedFlags(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration = getOplusExtraConfiguration(configuration);
        if (oplusExtraConfiguration != null) {
            return oplusExtraConfiguration.mThemeChangedFlags;
        }
        return -1L;
    }

    public static final int getUserId(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration = getOplusExtraConfiguration(configuration);
        if (oplusExtraConfiguration != null) {
            return oplusExtraConfiguration.mUserId;
        }
        return -1;
    }

    public static final long getUxIconConfig(Configuration configuration) {
        OplusExtraConfiguration oplusExtraConfiguration = getOplusExtraConfiguration(configuration);
        if (oplusExtraConfiguration != null) {
            return oplusExtraConfiguration.mUxIconConfig;
        }
        return -1L;
    }
}
