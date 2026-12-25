package com.oplus.keyguard.color;

import android.graphics.Rect;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SamplingResult {
    public final float brightness;
    public final float hue;
    public final int pixelCount;
    private final Rect samplingContentArea;
    public final float saturation;

    public SamplingResult(Rect rect, float f, float f2, float f3, int i) {
        this.samplingContentArea = rect;
        this.hue = f;
        this.saturation = f2;
        this.brightness = f3;
        this.pixelCount = i;
    }

    public final Rect component1() {
        return this.samplingContentArea;
    }

    public final SamplingResult copy(Rect rect, float f, float f2, float f3, int i) {
        return new SamplingResult(rect, f, f2, f3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SamplingResult)) {
            return false;
        }
        SamplingResult samplingResult = (SamplingResult) obj;
        return Intrinsics.areEqual(this.samplingContentArea, samplingResult.samplingContentArea) && Float.compare(this.hue, samplingResult.hue) == 0 && Float.compare(this.saturation, samplingResult.saturation) == 0 && Float.compare(this.brightness, samplingResult.brightness) == 0 && this.pixelCount == samplingResult.pixelCount;
    }

    public final float getBrightness() {
        return this.brightness;
    }

    public final float getHue() {
        return this.hue;
    }

    public final int getPixelCount() {
        return this.pixelCount;
    }

    public final Rect getSamplingContentArea() {
        return this.samplingContentArea;
    }

    public final float getSaturation() {
        return this.saturation;
    }

    public final int hashCode() {
        return Integer.hashCode(this.pixelCount) + ChangeSize$$ExternalSyntheticOutline0.m(this.brightness, ChangeSize$$ExternalSyntheticOutline0.m(this.saturation, ChangeSize$$ExternalSyntheticOutline0.m(this.hue, this.samplingContentArea.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        Rect rect = this.samplingContentArea;
        StringBuilder sb = new StringBuilder("SamplingResult(samplingContentArea=");
        sb.append(rect);
        sb.append(", hue=");
        sb.append(this.hue);
        sb.append(", saturation=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, this.saturation, ", brightness=", this.brightness, ", pixelCount=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.pixelCount, ")", sb);
    }
}
