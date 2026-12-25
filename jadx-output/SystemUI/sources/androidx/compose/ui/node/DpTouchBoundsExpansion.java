package androidx.compose.ui.node;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.TouchBoundsExpansion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DpTouchBoundsExpansion {
    public static final Companion Companion = new Companion();
    public final float bottom;
    public final float end;
    public final boolean isLayoutDirectionAware;
    public final float start;
    public final float top;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: Absolute-a9UjIt4, reason: not valid java name */
        public final DpTouchBoundsExpansion m3914Absolutea9UjIt4(float f, float f2, float f3, float f4) {
            return new DpTouchBoundsExpansion(f, f2, f3, f4, false);
        }
    }

    public DpTouchBoundsExpansion(float f, float f2, float f3, float f4, boolean z) {
        this.start = f;
        this.top = f2;
        this.end = f3;
        this.bottom = f4;
        this.isLayoutDirectionAware = z;
        if (f < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Left must be non-negative");
        }
        if (f2 < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Top must be non-negative");
        }
        if (f3 < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Right must be non-negative");
        }
        if (f4 >= 0.0f) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Bottom must be non-negative");
    }

    /* renamed from: copy-lDy3nrA, reason: not valid java name */
    public final DpTouchBoundsExpansion m3908copylDy3nrA(float f, float f2, float f3, float f4, boolean z) {
        return new DpTouchBoundsExpansion(f, f2, f3, f4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpTouchBoundsExpansion)) {
            return false;
        }
        DpTouchBoundsExpansion dpTouchBoundsExpansion = (DpTouchBoundsExpansion) obj;
        return Dp.m4515equalsimpl0(this.start, dpTouchBoundsExpansion.start) && Dp.m4515equalsimpl0(this.top, dpTouchBoundsExpansion.top) && Dp.m4515equalsimpl0(this.end, dpTouchBoundsExpansion.end) && Dp.m4515equalsimpl0(this.bottom, dpTouchBoundsExpansion.bottom) && this.isLayoutDirectionAware == dpTouchBoundsExpansion.isLayoutDirectionAware;
    }

    /* renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m3909getBottomD9Ej5fM() {
        return this.bottom;
    }

    /* renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m3910getEndD9Ej5fM() {
        return this.end;
    }

    /* renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m3911getStartD9Ej5fM() {
        return this.start;
    }

    /* renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m3912getTopD9Ej5fM() {
        return this.top;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        return Boolean.hashCode(this.isLayoutDirectionAware) + ChangeSize$$ExternalSyntheticOutline0.m(this.bottom, ChangeSize$$ExternalSyntheticOutline0.m(this.end, ChangeSize$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(this.start) * 31, 31), 31), 31);
    }

    /* renamed from: roundToTouchBoundsExpansion-TW6G1oQ, reason: not valid java name */
    public final long m3913roundToTouchBoundsExpansionTW6G1oQ(Density density) {
        TouchBoundsExpansion.Companion companion = TouchBoundsExpansion.Companion;
        int iMo233roundToPx0680j_4 = density.mo233roundToPx0680j_4(this.start);
        int iMo233roundToPx0680j_42 = density.mo233roundToPx0680j_4(this.top);
        int iMo233roundToPx0680j_43 = density.mo233roundToPx0680j_4(this.end);
        int iMo233roundToPx0680j_44 = density.mo233roundToPx0680j_4(this.bottom);
        companion.getClass();
        return TouchBoundsExpansion.Companion.pack$ui(iMo233roundToPx0680j_4, iMo233roundToPx0680j_42, iMo233roundToPx0680j_43, iMo233roundToPx0680j_44, this.isLayoutDirectionAware);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DpTouchBoundsExpansion(start=");
        ClickableElement$$ExternalSyntheticOutline0.m(this.start, ", top=", sb);
        ClickableElement$$ExternalSyntheticOutline0.m(this.top, ", end=", sb);
        ClickableElement$$ExternalSyntheticOutline0.m(this.end, ", bottom=", sb);
        ClickableElement$$ExternalSyntheticOutline0.m(this.bottom, ", isLayoutDirectionAware=", sb);
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isLayoutDirectionAware, ')');
    }
}
