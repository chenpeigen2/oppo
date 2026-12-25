package androidx.compose.material3;

import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.unit.Dp;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class RippleKt {
    private static final RippleNodeFactory DefaultBoundedRipple;
    private static final RippleNodeFactory DefaultUnboundedRipple;
    private static final ProvidableCompositionLocal<RippleConfiguration> LocalRippleConfiguration = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new RippleKt$$ExternalSyntheticLambda0());

    static {
        Dp.Companion companion = Dp.Companion;
        float fM4522getUnspecifiedD9Ej5fM = companion.m4522getUnspecifiedD9Ej5fM();
        Color.Companion companion2 = Color.Companion;
        DefaultBoundedRipple = new RippleNodeFactory(true, fM4522getUnspecifiedD9Ej5fM, null, companion2.m3028getUnspecified0d7_KjU());
        DefaultUnboundedRipple = new RippleNodeFactory(false, companion.m4522getUnspecifiedD9Ej5fM(), null, companion2.m3028getUnspecified0d7_KjU());
    }

    public static final ProvidableCompositionLocal<RippleConfiguration> getLocalRippleConfiguration() {
        return LocalRippleConfiguration;
    }

    /* renamed from: ripple-H2RKhps, reason: not valid java name */
    public static final IndicationNodeFactory m1555rippleH2RKhps(boolean z, float f, long j) {
        return (Dp.m4515equalsimpl0(f, Dp.Companion.m4522getUnspecifiedD9Ej5fM()) && ULong.m10838equalsimpl0(j, Color.Companion.m3028getUnspecified0d7_KjU())) ? z ? DefaultBoundedRipple : DefaultUnboundedRipple : new RippleNodeFactory(z, f, null, j);
    }

    /* renamed from: ripple-H2RKhps$default, reason: not valid java name */
    public static /* synthetic */ IndicationNodeFactory m1556rippleH2RKhps$default(float f, int i, long j, boolean z) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            f = Dp.Companion.m4522getUnspecifiedD9Ej5fM();
        }
        if ((i & 4) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        return m1555rippleH2RKhps(z, f, j);
    }

    /* renamed from: ripple-wH6b6FI, reason: not valid java name */
    public static final IndicationNodeFactory m1557ripplewH6b6FI(ColorProducer colorProducer, boolean z, float f) {
        return new RippleNodeFactory(z, f, colorProducer, Color.Companion.m3028getUnspecified0d7_KjU());
    }
}
