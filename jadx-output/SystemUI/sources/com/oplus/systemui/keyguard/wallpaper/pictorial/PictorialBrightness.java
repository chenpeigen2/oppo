package com.oplus.systemui.keyguard.wallpaper.pictorial;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PictorialBrightness {
    public final int clockBrightnessValue;
    public final int leftBottomBrightnessValue;
    public final int rightBottomBrightnessValue;

    public PictorialBrightness(int i, int i2, int i3) {
        this.clockBrightnessValue = i;
        this.leftBottomBrightnessValue = i2;
        this.rightBottomBrightnessValue = i3;
    }

    public final PictorialBrightness copy(int i, int i2, int i3) {
        return new PictorialBrightness(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PictorialBrightness)) {
            return false;
        }
        PictorialBrightness pictorialBrightness = (PictorialBrightness) obj;
        return this.clockBrightnessValue == pictorialBrightness.clockBrightnessValue && this.leftBottomBrightnessValue == pictorialBrightness.leftBottomBrightnessValue && this.rightBottomBrightnessValue == pictorialBrightness.rightBottomBrightnessValue;
    }

    public final int getClockBrightnessValue() {
        return this.clockBrightnessValue;
    }

    public final int getLeftBottomBrightnessValue() {
        return this.leftBottomBrightnessValue;
    }

    public final int getRightBottomBrightnessValue() {
        return this.rightBottomBrightnessValue;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rightBottomBrightnessValue) + MonoSpline$$ExternalSyntheticOutline0.m(this.leftBottomBrightnessValue, Integer.hashCode(this.clockBrightnessValue) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.rightBottomBrightnessValue, ")", FloatList$$ExternalSyntheticOutline0.m("PictorialBrightness(clockBrightnessValue=", this.clockBrightnessValue, this.leftBottomBrightnessValue, ", leftBottomBrightnessValue=", ", rightBottomBrightnessValue="));
    }
}
