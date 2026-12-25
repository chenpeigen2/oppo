package com.android.compose.ui.util;

import androidx.compose.ui.geometry.OffsetKt;
import com.android.compose.animation.scene.Scale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MathHelpersKt {
    public static final Scale lerp(Scale scale, Scale scale2, float f) {
        return new Scale(androidx.compose.ui.util.MathHelpersKt.lerp(scale.getScaleX(), scale2.getScaleX(), f), androidx.compose.ui.util.MathHelpersKt.lerp(scale.getScaleY(), scale2.getScaleY(), f), ((scale.m4902getPivotF1C5BW0() & 9223372034707292159L) == 9205357640488583168L || (scale2.m4902getPivotF1C5BW0() & 9223372034707292159L) == 9205357640488583168L) ? (scale.m4902getPivotF1C5BW0() & 9223372034707292159L) != 9205357640488583168L ? scale.m4902getPivotF1C5BW0() : scale2.m4902getPivotF1C5BW0() : OffsetKt.m2844lerpWko1d7g(scale.m4902getPivotF1C5BW0(), scale2.m4902getPivotF1C5BW0(), f));
    }

    /* renamed from: lerp-e0twbBA, reason: not valid java name */
    public static final long m5116lerpe0twbBA(long j, long j2, float f) {
        return (androidx.compose.ui.util.MathHelpersKt.lerp(f, (int) (j >> 32), (int) (j2 >> 32)) << 32) | (androidx.compose.ui.util.MathHelpersKt.lerp(f, (int) (j & 4294967295L), (int) (j2 & 4294967295L)) & 4294967295L);
    }
}
