package com.oplus.keyguard.security.anim;

import android.animation.TimeInterpolator;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimationOption {
    public long delay;
    public long duration;
    public float endValue;
    private TimeInterpolator interpolator;
    public float startValue;

    public AnimationOption(float f, float f2, long j, long j2, TimeInterpolator timeInterpolator) {
        this.startValue = f;
        this.endValue = f2;
        this.delay = j;
        this.duration = j2;
        this.interpolator = timeInterpolator;
    }

    public final TimeInterpolator component5() {
        return this.interpolator;
    }

    public final AnimationOption copy(float f, float f2, long j, long j2, TimeInterpolator timeInterpolator) {
        return new AnimationOption(f, f2, j, j2, timeInterpolator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationOption)) {
            return false;
        }
        AnimationOption animationOption = (AnimationOption) obj;
        return Float.compare(this.startValue, animationOption.startValue) == 0 && Float.compare(this.endValue, animationOption.endValue) == 0 && this.delay == animationOption.delay && this.duration == animationOption.duration && Intrinsics.areEqual(this.interpolator, animationOption.interpolator);
    }

    public final long getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final float getEndValue() {
        return this.endValue;
    }

    public final TimeInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final float getStartValue() {
        return this.startValue;
    }

    public final int hashCode() {
        return this.interpolator.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.endValue, Float.hashCode(this.startValue) * 31, 31), 31, this.delay), 31, this.duration);
    }

    public final void setDelay(long j) {
        this.delay = j;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEndValue(float f) {
        this.endValue = f;
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.interpolator = timeInterpolator;
    }

    public final void setStartValue(float f) {
        this.startValue = f;
    }

    public String toString() {
        float f = this.startValue;
        float f2 = this.endValue;
        long j = this.delay;
        long j2 = this.duration;
        TimeInterpolator timeInterpolator = this.interpolator;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("AnimationOption(startValue=", f, ", endValue=", f2, ", delay=");
        sbM.append(j);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", duration=", j2, ", interpolator=");
        sbM.append(timeInterpolator);
        sbM.append(")");
        return sbM.toString();
    }
}
