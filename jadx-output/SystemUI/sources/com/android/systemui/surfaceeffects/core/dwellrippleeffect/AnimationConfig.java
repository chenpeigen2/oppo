package com.android.systemui.surfaceeffects.core.dwellrippleeffect;

import androidx.core.animation.Interpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AnimationConfig {
    public static final Companion Companion = new Companion();
    public final float duration;
    private final Interpolator interpolator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AnimationConfig(float f, Interpolator interpolator) {
        this.duration = f;
        this.interpolator = interpolator;
    }

    public final Interpolator component2() {
        return this.interpolator;
    }

    public final AnimationConfig copy(float f, Interpolator interpolator) {
        return new AnimationConfig(f, interpolator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationConfig)) {
            return false;
        }
        AnimationConfig animationConfig = (AnimationConfig) obj;
        return Float.compare(this.duration, animationConfig.duration) == 0 && Intrinsics.areEqual(this.interpolator, animationConfig.interpolator);
    }

    public final float getDuration() {
        return this.duration;
    }

    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    public final int hashCode() {
        return this.interpolator.hashCode() + (Float.hashCode(this.duration) * 31);
    }

    public String toString() {
        return "AnimationConfig(duration=" + this.duration + ", interpolator=" + this.interpolator + ")";
    }
}
