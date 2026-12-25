package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyListState$prefetchScope$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ LazyListMeasureResult f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        int i = this.f$1;
        LazyListMeasureResult lazyListMeasureResult = this.f$2;
        LazyLayoutPrefetchState.PrefetchResultScope prefetchResultScope = (LazyLayoutPrefetchState.PrefetchResultScope) obj;
        if (function1 != null) {
            int placeablesCount = prefetchResultScope.getPlaceablesCount();
            int iM602getSizeYEO4UFw = 0;
            for (int i2 = 0; i2 < placeablesCount; i2++) {
                iM602getSizeYEO4UFw += (int) (lazyListMeasureResult.getOrientation() == Orientation.Vertical ? ((PrefetchHandleProvider.HandleAndRequestImpl) prefetchResultScope).m602getSizeYEO4UFw(i2) & 4294967295L : ((PrefetchHandleProvider.HandleAndRequestImpl) prefetchResultScope).m602getSizeYEO4UFw(i2) >> 32);
            }
            LazyListPrefetchResultScopeImpl lazyListPrefetchResultScopeImpl = new LazyListPrefetchResultScopeImpl();
            lazyListPrefetchResultScopeImpl.index = i;
            lazyListPrefetchResultScopeImpl.mainAxisSize = iM602getSizeYEO4UFw;
            VarHandle.storeStoreFence();
            function1.invoke(lazyListPrefetchResultScopeImpl);
        }
        return Unit.INSTANCE;
    }
}
