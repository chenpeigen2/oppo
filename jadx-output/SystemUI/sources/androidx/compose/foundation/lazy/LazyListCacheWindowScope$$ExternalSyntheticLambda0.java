package androidx.compose.foundation.lazy;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyListCacheWindowScope$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function2 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyListPrefetchResultScopeImpl lazyListPrefetchResultScopeImpl = (LazyListPrefetchResultScopeImpl) ((LazyListPrefetchResultScope) obj);
        this.f$0.invoke(Integer.valueOf(lazyListPrefetchResultScopeImpl.getIndex()), Integer.valueOf(lazyListPrefetchResultScopeImpl.getMainAxisSize()));
        return Unit.INSTANCE;
    }
}
