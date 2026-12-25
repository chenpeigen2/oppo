package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridMeasureKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LazyGridMeasuredLineProvider f$0;
    public /* synthetic */ LazyGridMeasuredItemProvider f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyGridMeasuredLineProvider lazyGridMeasuredLineProvider = this.f$0;
        LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        int iSpanOf = lazyGridMeasuredLineProvider.spanOf(iIntValue);
        return lazyGridMeasuredItemProvider.mo551getAndMeasurehBUhpc(iIntValue, 0, iSpanOf, lazyGridMeasuredLineProvider.m567childConstraintsJhjzzOo$foundation(0, iSpanOf));
    }
}
