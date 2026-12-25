package com.android.systemui.battery.unified;

import android.graphics.Color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface BatteryColors {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final LightThemeColors LIGHT_THEME_COLORS = LightThemeColors.INSTANCE;
    public static final DarkThemeColors DARK_THEME_COLORS = DarkThemeColors.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DarkThemeColors implements BatteryColors {
        public static final DarkThemeColors INSTANCE = new DarkThemeColors();
        public static final int bg = Color.valueOf(0.0f, 0.0f, 0.0f, 0.18f).toArgb();
        public static final int fill = Color.parseColor("#5F6368");
        public static final int fillOnly = Color.parseColor("#BDC1C6");
        public static final int activeFill = Color.parseColor("#188038");
        public static final int warnFill = Color.parseColor("#F29900");
        public static final int errorFill = Color.parseColor("#C5221F");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DarkThemeColors);
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getActiveFill() {
            return activeFill;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getBg() {
            return bg;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getErrorFill() {
            return errorFill;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getFg() {
            return -1;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getFill() {
            return fill;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getFillOnly() {
            return fillOnly;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getWarnFill() {
            return warnFill;
        }

        public final int hashCode() {
            return -791469770;
        }

        public String toString() {
            return "DarkThemeColors";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LightThemeColors implements BatteryColors {
        public static final LightThemeColors INSTANCE = new LightThemeColors();
        public static final int bg = Color.valueOf(1.0f, 1.0f, 1.0f, 0.22f).toArgb();
        public static final int fill = Color.parseColor("#9AA0A6");
        public static final int fillOnly = Color.parseColor("#80868B");
        public static final int activeFill = Color.parseColor("#34A853");
        public static final int warnFill = Color.parseColor("#FBBC04");
        public static final int errorFill = Color.parseColor("#EA4335");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LightThemeColors);
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getActiveFill() {
            return activeFill;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getBg() {
            return bg;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getErrorFill() {
            return errorFill;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getFg() {
            return -16777216;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getFill() {
            return fill;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getFillOnly() {
            return fillOnly;
        }

        @Override // com.android.systemui.battery.unified.BatteryColors
        public int getWarnFill() {
            return warnFill;
        }

        public final int hashCode() {
            return 782959120;
        }

        public String toString() {
            return "LightThemeColors";
        }
    }

    int getActiveFill();

    int getBg();

    int getErrorFill();

    int getFg();

    int getFill();

    int getFillOnly();

    int getWarnFill();
}
