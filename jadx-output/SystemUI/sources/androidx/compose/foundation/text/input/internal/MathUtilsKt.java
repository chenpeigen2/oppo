package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MathUtilsKt {
    public static final int addExactOrElse(int i, int i2, Function0 function0) {
        int i3 = i + i2;
        return ((i ^ i3) & (i2 ^ i3)) < 0 ? ((Number) function0.invoke()).intValue() : i3;
    }

    /* renamed from: distanceSquaredToClosestCornerFromOutside-3MmeM6k, reason: not valid java name */
    public static final float m845distanceSquaredToClosestCornerFromOutside3MmeM6k(long j, Rect rect) {
        if (SelectionManagerKt.m1000containsInclusiveUv8p0NA(rect, j)) {
            return 0.0f;
        }
        float fM2833getDistanceSquaredimpl = Offset.m2833getDistanceSquaredimpl(Offset.m2834minusMKHz9U(rect.m2856getTopLeftF1C5BW0(), j));
        if (fM2833getDistanceSquaredimpl >= Float.MAX_VALUE) {
            fM2833getDistanceSquaredimpl = Float.MAX_VALUE;
        }
        float fM2833getDistanceSquaredimpl2 = Offset.m2833getDistanceSquaredimpl(Offset.m2834minusMKHz9U(rect.m2857getTopRightF1C5BW0(), j));
        if (fM2833getDistanceSquaredimpl2 < fM2833getDistanceSquaredimpl) {
            fM2833getDistanceSquaredimpl = fM2833getDistanceSquaredimpl2;
        }
        float fM2833getDistanceSquaredimpl3 = Offset.m2833getDistanceSquaredimpl(Offset.m2834minusMKHz9U(rect.m2849getBottomLeftF1C5BW0(), j));
        if (fM2833getDistanceSquaredimpl3 < fM2833getDistanceSquaredimpl) {
            fM2833getDistanceSquaredimpl = fM2833getDistanceSquaredimpl3;
        }
        float fM2833getDistanceSquaredimpl4 = Offset.m2833getDistanceSquaredimpl(Offset.m2834minusMKHz9U(rect.m2850getBottomRightF1C5BW0(), j));
        return fM2833getDistanceSquaredimpl4 < fM2833getDistanceSquaredimpl ? fM2833getDistanceSquaredimpl4 : fM2833getDistanceSquaredimpl;
    }

    /* renamed from: findClosestRect-9KIMszo, reason: not valid java name */
    public static final int m846findClosestRect9KIMszo(long j, Rect rect, Rect rect2) {
        float fM845distanceSquaredToClosestCornerFromOutside3MmeM6k = m845distanceSquaredToClosestCornerFromOutside3MmeM6k(j, rect);
        float fM845distanceSquaredToClosestCornerFromOutside3MmeM6k2 = m845distanceSquaredToClosestCornerFromOutside3MmeM6k(j, rect2);
        if (fM845distanceSquaredToClosestCornerFromOutside3MmeM6k == fM845distanceSquaredToClosestCornerFromOutside3MmeM6k2) {
            return 0;
        }
        return fM845distanceSquaredToClosestCornerFromOutside3MmeM6k < fM845distanceSquaredToClosestCornerFromOutside3MmeM6k2 ? -1 : 1;
    }

    public static final int subtractExactOrElse(int i, int i2, Function0 function0) {
        int i3 = i - i2;
        return ((i ^ i3) & (i2 ^ i)) < 0 ? ((Number) function0.invoke()).intValue() : i3;
    }
}
