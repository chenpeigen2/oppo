package com.android.systemui.biometrics.udfps;

import android.graphics.Rect;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NormalizedTouchData {
    public final long gestureStart;
    public final float major;
    public final float minor;
    public final float orientation;
    public final int pointerId;
    public final long time;
    public final float x;
    public final float y;

    public NormalizedTouchData(int i, float f, float f2, float f3, float f4, float f5, long j, long j2) {
        this.pointerId = i;
        this.x = f;
        this.y = f2;
        this.minor = f3;
        this.major = f4;
        this.orientation = f5;
        this.time = j;
        this.gestureStart = j2;
    }

    public final NormalizedTouchData copy(int i, float f, float f2, float f3, float f4, float f5, long j, long j2) {
        return new NormalizedTouchData(i, f, f2, f3, f4, f5, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NormalizedTouchData)) {
            return false;
        }
        NormalizedTouchData normalizedTouchData = (NormalizedTouchData) obj;
        return this.pointerId == normalizedTouchData.pointerId && Float.compare(this.x, normalizedTouchData.x) == 0 && Float.compare(this.y, normalizedTouchData.y) == 0 && Float.compare(this.minor, normalizedTouchData.minor) == 0 && Float.compare(this.major, normalizedTouchData.major) == 0 && Float.compare(this.orientation, normalizedTouchData.orientation) == 0 && this.time == normalizedTouchData.time && this.gestureStart == normalizedTouchData.gestureStart;
    }

    public final long getGestureStart() {
        return this.gestureStart;
    }

    public final float getMajor() {
        return this.major;
    }

    public final float getMinor() {
        return this.minor;
    }

    public final float getOrientation() {
        return this.orientation;
    }

    public final int getPointerId() {
        return this.pointerId;
    }

    public final long getTime() {
        return this.time;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Long.hashCode(this.gestureStart) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.orientation, ChangeSize$$ExternalSyntheticOutline0.m(this.major, ChangeSize$$ExternalSyntheticOutline0.m(this.minor, ChangeSize$$ExternalSyntheticOutline0.m(this.y, ChangeSize$$ExternalSyntheticOutline0.m(this.x, Integer.hashCode(this.pointerId) * 31, 31), 31), 31), 31), 31), 31, this.time);
    }

    public final boolean isWithinBounds(Rect rect) {
        float f = rect.left;
        float f2 = this.x;
        if (f > f2 || rect.right < f2) {
            return false;
        }
        float f3 = rect.top;
        float f4 = this.y;
        return f3 <= f4 && ((float) rect.bottom) >= f4;
    }

    public final String toPrettyString(String str) {
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.pointerId, "\n        |NormalizedTouchData [", str, "] {\n        |     pointerId: ", "\n        |             x: ");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM4621m, this.x, "\n        |             y: ", this.y, "\n        |         minor: ");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM4621m, this.minor, "\n        |         major: ", this.major, "\n        |   orientation: ");
        sbM4621m.append(this.orientation);
        sbM4621m.append("\n        |          time: ");
        sbM4621m.append(this.time);
        sbM4621m.append("\n        |  gestureStart: ");
        sbM4621m.append(this.gestureStart);
        sbM4621m.append("\n        |}\n        ");
        return StringsKt__IndentKt.trimMargin(sbM4621m.toString(), "|");
    }

    public String toString() {
        StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(this.x, this.pointerId, "NormalizedTouchData(pointerId=", ", x=", ", y=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.y, ", minor=", this.minor, ", major=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.major, ", orientation=", this.orientation, ", time=");
        sbM.append(this.time);
        sbM.append(", gestureStart=");
        sbM.append(this.gestureStart);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ NormalizedTouchData() {
        this(-1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L);
    }

    public final String toPrettyString() {
        return toPrettyString("");
    }
}
