package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyListMeasureKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LazyListMeasuredItemProvider f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyListMeasuredItemProvider lazyListMeasuredItemProvider = this.f$0;
        return lazyListMeasuredItemProvider.m552getAndMeasure0kLqBqw(((Integer) obj).intValue(), lazyListMeasuredItemProvider.childConstraints);
    }
}
