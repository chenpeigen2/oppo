package com.android.systemui.motioncues;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MotionCue {
    public float radius;
    public float x;
    public float y;

    public MotionCue(float f, float f2, float f3) {
        this.x = f;
        this.y = f2;
        this.radius = f3;
    }

    public final MotionCue copy(float f, float f2, float f3) {
        return new MotionCue(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionCue)) {
            return false;
        }
        MotionCue motionCue = (MotionCue) obj;
        return Float.compare(this.x, motionCue.x) == 0 && Float.compare(this.y, motionCue.y) == 0 && Float.compare(this.radius, motionCue.radius) == 0;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Float.hashCode(this.radius) + ChangeSize$$ExternalSyntheticOutline0.m(this.y, Float.hashCode(this.x) * 31, 31);
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.radius, ")", MonoSpline$$ExternalSyntheticOutline0.m("MotionCue(x=", this.x, ", y=", this.y, ", radius="));
    }
}
