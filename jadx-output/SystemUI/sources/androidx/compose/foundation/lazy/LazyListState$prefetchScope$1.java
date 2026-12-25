package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.snapshots.Snapshot;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyListState$prefetchScope$1 implements LazyListPrefetchScope {
    public /* synthetic */ LazyListState this$0;

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchScope
    public final LazyLayoutPrefetchState.PrefetchHandle schedulePrefetch(int i, Function1 function1) {
        Snapshot.Companion companion = Snapshot.Companion;
        LazyListState lazyListState = this.this$0;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListState.layoutInfoState.getValue();
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            LazyLayoutPrefetchState prefetchState$foundation = lazyListState.getPrefetchState$foundation();
            long jM547getChildConstraintsmsEJaDk = lazyListMeasureResult.m547getChildConstraintsmsEJaDk();
            boolean z = lazyListState.executeRequestsInHighPriorityMode;
            LazyListState$prefetchScope$1$$ExternalSyntheticLambda0 lazyListState$prefetchScope$1$$ExternalSyntheticLambda0 = new LazyListState$prefetchScope$1$$ExternalSyntheticLambda0();
            lazyListState$prefetchScope$1$$ExternalSyntheticLambda0.f$0 = function1;
            lazyListState$prefetchScope$1$$ExternalSyntheticLambda0.f$1 = i;
            lazyListState$prefetchScope$1$$ExternalSyntheticLambda0.f$2 = lazyListMeasureResult;
            VarHandle.storeStoreFence();
            return prefetchState$foundation.m593schedulePrecompositionAndPremeasure_EkL_Y$foundation(i, jM547getChildConstraintsmsEJaDk, z, lazyListState$prefetchScope$1$$ExternalSyntheticLambda0);
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
