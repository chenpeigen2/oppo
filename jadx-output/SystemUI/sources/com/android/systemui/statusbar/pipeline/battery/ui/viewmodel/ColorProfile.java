package com.android.systemui.statusbar.pipeline.battery.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ColorProfile {
    private final BatteryColors.DarkTheme dark;
    private final BatteryColors.LightTheme light;

    public ColorProfile(BatteryColors.DarkTheme darkTheme, BatteryColors.LightTheme lightTheme) {
        this.dark = darkTheme;
        this.light = lightTheme;
    }

    public final BatteryColors.DarkTheme component1() {
        return this.dark;
    }

    public final BatteryColors.LightTheme component2() {
        return this.light;
    }

    public final ColorProfile copy(BatteryColors.DarkTheme darkTheme, BatteryColors.LightTheme lightTheme) {
        return new ColorProfile(darkTheme, lightTheme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorProfile)) {
            return false;
        }
        ColorProfile colorProfile = (ColorProfile) obj;
        return Intrinsics.areEqual(this.dark, colorProfile.dark) && Intrinsics.areEqual(this.light, colorProfile.light);
    }

    public final BatteryColors.DarkTheme getDark() {
        return this.dark;
    }

    public final BatteryColors.LightTheme getLight() {
        return this.light;
    }

    public final int hashCode() {
        return this.light.hashCode() + (this.dark.hashCode() * 31);
    }

    public String toString() {
        return "ColorProfile(dark=" + this.dark + ", light=" + this.light + ")";
    }
}
