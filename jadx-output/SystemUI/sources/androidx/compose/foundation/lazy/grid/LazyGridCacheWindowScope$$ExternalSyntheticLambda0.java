package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridCacheWindowScope$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function2 function2 = this.f$0;
        int i = this.f$1;
        LazyGridPrefetchResultScope lazyGridPrefetchResultScope = (LazyGridPrefetchResultScope) obj;
        int lineItemCount = lazyGridPrefetchResultScope.getLineItemCount();
        int iMaxOf = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < lineItemCount; i2++) {
            iMaxOf = ComparisonsKt___ComparisonsJvmKt.maxOf(((LazyGridPrefetchResultScopeImpl) lazyGridPrefetchResultScope).getMainAxisSize(i2), new int[0]);
        }
        if (iMaxOf != Integer.MIN_VALUE) {
            function2.invoke(Integer.valueOf(i), Integer.valueOf(iMaxOf));
        }
        return Unit.INSTANCE;
    }
}
