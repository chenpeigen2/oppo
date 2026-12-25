package com.android.wm.shell.sysui;

import android.content.res.Configuration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface ConfigurationChangeListener {
    default void onConfigurationChanged(Configuration configuration) {
    }

    default void onDensityOrFontScaleChanged() {
    }

    default void onLocaleOrLayoutDirectionChanged() {
    }

    default void onSmallestScreenWidthChanged() {
    }

    default void onThemeChanged() {
    }
}
