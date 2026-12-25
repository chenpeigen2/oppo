package com.android.compose.animation.scene;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Scale {
    public static final Companion Companion = new Companion();
    private static final Scale Default;
    private static final Scale Unspecified;
    private static final Scale Zero;
    public final long pivot;
    public final float scaleX;
    public final float scaleY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Scale getDefault() {
            return Scale.Default;
        }

        public final Scale getUnspecified() {
            return Scale.Unspecified;
        }

        public final Scale getZero() {
            return Scale.Zero;
        }
    }

    static {
        Offset.Companion companion = Offset.Companion;
        Default = new Scale(1.0f, 1.0f, companion.m2842getUnspecifiedF1C5BW0());
        Zero = new Scale(0.0f, 0.0f, companion.m2843getZeroF1C5BW0());
        Unspecified = new Scale(Float.MAX_VALUE, Float.MAX_VALUE, companion.m2842getUnspecifiedF1C5BW0());
    }

    public Scale(float f, float f2, long j) {
        this.scaleX = f;
        this.scaleY = f2;
        this.pivot = j;
    }

    /* renamed from: copy-0AR0LA0, reason: not valid java name */
    public final Scale m4901copy0AR0LA0(float f, float f2, long j) {
        return new Scale(f, f2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scale)) {
            return false;
        }
        Scale scale = (Scale) obj;
        return Float.compare(this.scaleX, scale.scaleX) == 0 && Float.compare(this.scaleY, scale.scaleY) == 0 && Offset.m2831equalsimpl0(this.pivot, scale.pivot);
    }

    /* renamed from: getPivot-F1C5BW0, reason: not valid java name */
    public final long m4902getPivotF1C5BW0() {
        return this.pivot;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final int hashCode() {
        return Long.hashCode(this.pivot) + ChangeSize$$ExternalSyntheticOutline0.m(this.scaleY, Float.hashCode(this.scaleX) * 31, 31);
    }

    public String toString() {
        return DebugInfo$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("Scale(scaleX=", this.scaleX, ", scaleY=", this.scaleY, ", pivot="), Offset.m2837toStringimpl(this.pivot), ")");
    }
}
