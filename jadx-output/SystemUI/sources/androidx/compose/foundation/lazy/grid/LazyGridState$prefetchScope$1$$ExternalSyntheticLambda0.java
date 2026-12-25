package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridState$prefetchScope$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Ref$IntRef f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ LazyGridMeasureResult f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        Ref$IntRef ref$IntRef = this.f$1;
        List list2 = this.f$2;
        Function1 function1 = this.f$3;
        int i = this.f$4;
        LazyGridMeasureResult lazyGridMeasureResult = this.f$5;
        LazyLayoutPrefetchState.PrefetchResultScope prefetchResultScope = (LazyLayoutPrefetchState.PrefetchResultScope) obj;
        int placeablesCount = prefetchResultScope.getPlaceablesCount();
        int iM602getSizeYEO4UFw = 0;
        for (int i2 = 0; i2 < placeablesCount; i2++) {
            iM602getSizeYEO4UFw += (int) (lazyGridMeasureResult.getOrientation() == Orientation.Vertical ? ((PrefetchHandleProvider.HandleAndRequestImpl) prefetchResultScope).m602getSizeYEO4UFw(i2) & 4294967295L : ((PrefetchHandleProvider.HandleAndRequestImpl) prefetchResultScope).m602getSizeYEO4UFw(i2) >> 32);
        }
        if (list != null) {
            list.add(Integer.valueOf(iM602getSizeYEO4UFw));
        }
        if (ref$IntRef.element != list2.size()) {
            ref$IntRef.element++;
        } else if (function1 != null && list != null) {
            function1.invoke(new LazyGridPrefetchResultScopeImpl(i, list));
        }
        return Unit.INSTANCE;
    }
}
