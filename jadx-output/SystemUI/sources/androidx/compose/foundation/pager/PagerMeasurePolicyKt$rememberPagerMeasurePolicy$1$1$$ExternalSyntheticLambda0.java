package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ LazyLayoutMeasureScopeImpl f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl = this.f$0;
        long j = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        return lazyLayoutMeasureScopeImpl.layout(ConstraintsKt.m4509constrainWidthK40F9xA(iIntValue + i, j), ConstraintsKt.m4508constrainHeightK40F9xA(iIntValue2 + i2, j), MapsKt__MapsKt.emptyMap(), (Function1) obj3);
    }
}
