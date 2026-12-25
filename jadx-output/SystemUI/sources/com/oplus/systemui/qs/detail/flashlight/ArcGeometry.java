package com.oplus.systemui.qs.detail.flashlight;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ArcGeometry {
    public final float centerX;
    public float centerY;
    public final float radius;
    public final float sweepRadians;

    public ArcGeometry(float f, float f2, float f3, float f4) {
        this.centerX = f;
        this.centerY = f2;
        this.radius = f3;
        this.sweepRadians = f4;
    }

    public final ArcGeometry copy(float f, float f2, float f3, float f4) {
        return new ArcGeometry(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArcGeometry)) {
            return false;
        }
        ArcGeometry arcGeometry = (ArcGeometry) obj;
        return Float.compare(this.centerX, arcGeometry.centerX) == 0 && Float.compare(this.centerY, arcGeometry.centerY) == 0 && Float.compare(this.radius, arcGeometry.radius) == 0 && Float.compare(this.sweepRadians, arcGeometry.sweepRadians) == 0;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getSweepRadians() {
        return this.sweepRadians;
    }

    public final int hashCode() {
        return Float.hashCode(this.sweepRadians) + ChangeSize$$ExternalSyntheticOutline0.m(this.radius, ChangeSize$$ExternalSyntheticOutline0.m(this.centerY, Float.hashCode(this.centerX) * 31, 31), 31);
    }

    public final void setCenterY(float f) {
        this.centerY = f;
    }

    public String toString() {
        return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("ArcGeometry(centerX=", this.centerX, ", centerY=", this.centerY, ", radius="), this.radius, ", sweepRadians=", this.sweepRadians, ")");
    }
}
