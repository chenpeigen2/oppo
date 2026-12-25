package com.android.systemui.brightness.ui.viewmodel;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessIcons {
    public final int brightnessHigh;
    public final int brightnessLow;
    public final int brightnessMid;

    public BrightnessIcons(int i, int i2, int i3) {
        this.brightnessLow = i;
        this.brightnessMid = i2;
        this.brightnessHigh = i3;
    }

    public final BrightnessIcons copy(int i, int i2, int i3) {
        return new BrightnessIcons(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrightnessIcons)) {
            return false;
        }
        BrightnessIcons brightnessIcons = (BrightnessIcons) obj;
        return this.brightnessLow == brightnessIcons.brightnessLow && this.brightnessMid == brightnessIcons.brightnessMid && this.brightnessHigh == brightnessIcons.brightnessHigh;
    }

    public final int getBrightnessHigh() {
        return this.brightnessHigh;
    }

    public final int getBrightnessLow() {
        return this.brightnessLow;
    }

    public final int getBrightnessMid() {
        return this.brightnessMid;
    }

    public final int hashCode() {
        return Integer.hashCode(this.brightnessHigh) + MonoSpline$$ExternalSyntheticOutline0.m(this.brightnessMid, Integer.hashCode(this.brightnessLow) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.brightnessHigh, ")", FloatList$$ExternalSyntheticOutline0.m("BrightnessIcons(brightnessLow=", this.brightnessLow, this.brightnessMid, ", brightnessMid=", ", brightnessHigh="));
    }
}
