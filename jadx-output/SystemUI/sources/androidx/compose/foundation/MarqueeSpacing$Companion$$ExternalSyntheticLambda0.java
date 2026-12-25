package androidx.compose.foundation;

import androidx.compose.ui.unit.Density;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MarqueeSpacing$Companion$$ExternalSyntheticLambda0 implements MarqueeSpacing {
    public /* synthetic */ float f$0;

    @Override // androidx.compose.foundation.MarqueeSpacing
    public final int calculateSpacing(Density density, int i, int i2) {
        return MathKt.roundToInt(this.f$0 * i2);
    }
}
