package androidx.compose.material.ripple;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RippleAnimationKt {
    public static final float BoundedRippleExtraRadius = Dp.m4514constructorimpl(10.0f);

    /* renamed from: getRippleEndRadius-cSwnlzA, reason: not valid java name */
    public static final float m1027getRippleEndRadiuscSwnlzA(Density density, boolean z, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fM2832getDistanceimpl = Offset.m2832getDistanceimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)) / 2.0f;
        return z ? density.mo239toPx0680j_4(BoundedRippleExtraRadius) + fM2832getDistanceimpl : fM2832getDistanceimpl;
    }
}
