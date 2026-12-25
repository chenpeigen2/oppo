package com.android.systemui.plugins.keyguard.ui.clocks;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockPositionAnimationArgs {
    public static final int $stable = 0;
    private final int direction;
    private final float fraction;
    private final int fromLeft;

    public ClockPositionAnimationArgs(int i, int i2, float f) {
        this.fromLeft = i;
        this.direction = i2;
        this.fraction = f;
    }

    public static /* synthetic */ ClockPositionAnimationArgs copy$default(ClockPositionAnimationArgs clockPositionAnimationArgs, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = clockPositionAnimationArgs.fromLeft;
        }
        if ((i3 & 2) != 0) {
            i2 = clockPositionAnimationArgs.direction;
        }
        if ((i3 & 4) != 0) {
            f = clockPositionAnimationArgs.fraction;
        }
        return clockPositionAnimationArgs.copy(i, i2, f);
    }

    public final int component1() {
        return this.fromLeft;
    }

    public final int component2() {
        return this.direction;
    }

    public final float component3() {
        return this.fraction;
    }

    public final ClockPositionAnimationArgs copy(int i, int i2, float f) {
        return new ClockPositionAnimationArgs(i, i2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockPositionAnimationArgs)) {
            return false;
        }
        ClockPositionAnimationArgs clockPositionAnimationArgs = (ClockPositionAnimationArgs) obj;
        return this.fromLeft == clockPositionAnimationArgs.fromLeft && this.direction == clockPositionAnimationArgs.direction && Float.compare(this.fraction, clockPositionAnimationArgs.fraction) == 0;
    }

    public final int getDirection() {
        return this.direction;
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final int getFromLeft() {
        return this.fromLeft;
    }

    public int hashCode() {
        return Float.hashCode(this.fraction) + MonoSpline$$ExternalSyntheticOutline0.m(this.direction, Integer.hashCode(this.fromLeft) * 31, 31);
    }

    public String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.fraction, ")", FloatList$$ExternalSyntheticOutline0.m("ClockPositionAnimationArgs(fromLeft=", this.fromLeft, this.direction, ", direction=", ", fraction="));
    }
}
