package androidx.compose.foundation.lazy;

import androidx.collection.IntList;
import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyListIntervalContent extends LazyLayoutIntervalContent implements LazyListScope {
    private MutableIntList _headerIndexes;
    private final MutableIntervalList intervals = new MutableIntervalList();

    public LazyListIntervalContent(Function1 function1) {
        function1.invoke(this);
    }

    public final IntList getHeaderIndexes() {
        MutableIntList mutableIntList = this._headerIndexes;
        return mutableIntList != null ? mutableIntList : IntListKt.emptyIntList();
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void item(Object obj, Object obj2, Function3 function3) {
        LazyListIntervalContent$$ExternalSyntheticLambda0 lazyListIntervalContent$$ExternalSyntheticLambda0;
        MutableIntervalList intervals = getIntervals();
        if (obj != null) {
            lazyListIntervalContent$$ExternalSyntheticLambda0 = new LazyListIntervalContent$$ExternalSyntheticLambda0(0);
            lazyListIntervalContent$$ExternalSyntheticLambda0.f$0 = obj;
            VarHandle.storeStoreFence();
        } else {
            lazyListIntervalContent$$ExternalSyntheticLambda0 = null;
        }
        LazyListIntervalContent$$ExternalSyntheticLambda0 lazyListIntervalContent$$ExternalSyntheticLambda02 = new LazyListIntervalContent$$ExternalSyntheticLambda0(1);
        lazyListIntervalContent$$ExternalSyntheticLambda02.f$0 = obj2;
        VarHandle.storeStoreFence();
        LazyListIntervalContent$$ExternalSyntheticLambda2 lazyListIntervalContent$$ExternalSyntheticLambda2 = new LazyListIntervalContent$$ExternalSyntheticLambda2();
        lazyListIntervalContent$$ExternalSyntheticLambda2.f$0 = function3;
        VarHandle.storeStoreFence();
        intervals.addInterval(1, new LazyListInterval(lazyListIntervalContent$$ExternalSyntheticLambda0, lazyListIntervalContent$$ExternalSyntheticLambda02, ComposableLambdaKt.composableLambdaInstance(-857469575, true, lazyListIntervalContent$$ExternalSyntheticLambda2)));
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void items(int i, Function1 function1, Function1 function12, Function4 function4) {
        getIntervals().addInterval(i, new LazyListInterval(function1, function12, function4));
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void stickyHeader(Object obj, Object obj2, Function4 function4) {
        MutableIntList mutableIntList = this._headerIndexes;
        if (mutableIntList == null) {
            mutableIntList = new MutableIntList();
            this._headerIndexes = mutableIntList;
        }
        mutableIntList.add(getIntervals().getSize());
        int size = getIntervals().getSize();
        LazyListIntervalContent$$ExternalSyntheticLambda3 lazyListIntervalContent$$ExternalSyntheticLambda3 = new LazyListIntervalContent$$ExternalSyntheticLambda3();
        lazyListIntervalContent$$ExternalSyntheticLambda3.f$0 = function4;
        lazyListIntervalContent$$ExternalSyntheticLambda3.f$1 = size;
        VarHandle.storeStoreFence();
        item(obj, obj2, ComposableLambdaKt.composableLambdaInstance(-1588696110, true, lazyListIntervalContent$$ExternalSyntheticLambda3));
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    public MutableIntervalList getIntervals() {
        return this.intervals;
    }
}
