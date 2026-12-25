package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.util.MathHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class IntRectKt {
    /* renamed from: IntRect-E1MhUcY, reason: not valid java name */
    public static final IntRect m4570IntRectE1MhUcY(long j, long j2) {
        return new IntRect((int) (j >> 32), (int) (j & 4294967295L), (int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    /* renamed from: IntRect-VbeCjmY, reason: not valid java name */
    public static final IntRect m4571IntRectVbeCjmY(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new IntRect(i, i2, ((int) (j2 >> 32)) + i, ((int) (j2 & 4294967295L)) + i2);
    }

    /* renamed from: IntRect-ar5cAso, reason: not valid java name */
    public static final IntRect m4572IntRectar5cAso(long j, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        return new IntRect(i2 - i, i3 - i, i2 + i, i3 + i);
    }

    public static final IntRect lerp(IntRect intRect, IntRect intRect2, float f) {
        return new IntRect(MathHelpersKt.lerp(f, intRect.getLeft(), intRect2.getLeft()), MathHelpersKt.lerp(f, intRect.getTop(), intRect2.getTop()), MathHelpersKt.lerp(f, intRect.getRight(), intRect2.getRight()), MathHelpersKt.lerp(f, intRect.getBottom(), intRect2.getBottom()));
    }

    public static final IntRect roundToIntRect(Rect rect) {
        return new IntRect(Math.round(rect.getLeft()), Math.round(rect.getTop()), Math.round(rect.getRight()), Math.round(rect.getBottom()));
    }

    public static final Rect toRect(IntRect intRect) {
        return new Rect(intRect.getLeft(), intRect.getTop(), intRect.getRight(), intRect.getBottom());
    }
}
