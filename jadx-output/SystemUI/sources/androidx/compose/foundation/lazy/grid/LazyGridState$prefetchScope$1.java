package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyGridState$prefetchScope$1 implements LazyGridPrefetchScope {
    public /* synthetic */ LazyGridState this$0;

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope
    public final List scheduleLinePrefetch(int i, Function1 function1) {
        Function1 function12 = function1;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = function12 == null ? null : new ArrayList();
        Snapshot.Companion companion = Snapshot.Companion;
        LazyGridState lazyGridState = this.this$0;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            LazyGridMeasureResult approachLayoutInfo$foundation = lazyGridState.getHasLookaheadOccurred$foundation() ? lazyGridState.getApproachLayoutInfo$foundation() : (LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue();
            if (approachLayoutInfo$foundation != null) {
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = 1;
                List list = (List) approachLayoutInfo$foundation.getPrefetchInfoRetriever().invoke(Integer.valueOf(i));
                int size = list.size();
                int i2 = 0;
                while (i2 < size) {
                    Pair pair = (Pair) list.get(i2);
                    LazyLayoutPrefetchState prefetchState$foundation = lazyGridState.getPrefetchState$foundation();
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int i3 = size;
                    int i4 = i2;
                    long j = ((Constraints) pair.getSecond()).value;
                    LazyGridState.Companion companion2 = LazyGridState.Companion;
                    LazyGridState$prefetchScope$1$$ExternalSyntheticLambda0 lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0 = new LazyGridState$prefetchScope$1$$ExternalSyntheticLambda0();
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$0 = arrayList2;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$1 = ref$IntRef;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$2 = list;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$3 = function12;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$4 = i;
                    lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0.f$5 = approachLayoutInfo$foundation;
                    VarHandle.storeStoreFence();
                    arrayList.add(prefetchState$foundation.m593schedulePrecompositionAndPremeasure_EkL_Y$foundation(iIntValue, j, false, lazyGridState$prefetchScope$1$$ExternalSyntheticLambda0));
                    i2 = i4 + 1;
                    size = i3;
                    function12 = function1;
                }
            }
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            return arrayList;
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope
    public final List scheduleLinePrefetch(int i) {
        return scheduleLinePrefetch(i, null);
    }
}
