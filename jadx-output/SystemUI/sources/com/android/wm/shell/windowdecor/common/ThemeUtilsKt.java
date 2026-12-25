package com.android.wm.shell.windowdecor.common;

import android.graphics.Color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ThemeUtilsKt {
    public static final int OPACITY_100 = 255;
    public static final int OPACITY_11 = 28;
    public static final int OPACITY_12 = 31;
    public static final int OPACITY_15 = 38;
    public static final int OPACITY_40 = 102;
    public static final int OPACITY_55 = 140;
    public static final int OPACITY_60 = 153;
    public static final int OPACITY_65 = 166;

    public static final boolean isDark(Theme theme) {
        return theme == Theme.DARK;
    }

    public static final boolean isLight(Theme theme) {
        return theme == Theme.LIGHT;
    }

    public static final int withAlpha(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }
}
