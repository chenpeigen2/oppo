package com.oplus.systemui.utils;

import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusThemeControllerKt {
    public static final boolean isOplusCustomTheme(Configuration configuration) {
        return (oplusThirdThemeChangedFlag(configuration) & 1) != 0;
    }

    public static final int oplusThirdThemeChange(Configuration configuration) {
        return OplusBaseConfigurationAddon.getThemeChanged(configuration);
    }

    public static final long oplusThirdThemeChangedFlag(Configuration configuration) {
        return OplusBaseConfigurationAddon.getThemeChangedFlags(configuration);
    }
}
