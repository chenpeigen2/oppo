package androidx.compose.foundation.lazy.grid;

import androidx.collection.IntList;
import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.compose.foundation.lazy.LazyListIntervalContent$$ExternalSyntheticLambda0;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyGridIntervalContent extends LazyLayoutIntervalContent implements LazyGridScope {
    private static final Companion Companion = new Companion();
    private static final Function2 DefaultSpan = new LazyGridIntervalContent$$ExternalSyntheticLambda4();
    private MutableIntList _headerIndexes;
    public boolean hasCustomSpans;
    private final LazyGridSpanLayoutProvider spanLayoutProvider = new LazyGridSpanLayoutProvider(this);
    private final MutableIntervalList intervals = new MutableIntervalList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Function2 getDefaultSpan() {
            return LazyGridIntervalContent.DefaultSpan;
        }
    }

    public LazyGridIntervalContent(Function1 function1) {
        function1.invoke(this);
    }

    public final boolean getHasCustomSpans$foundation() {
        return this.hasCustomSpans;
    }

    public final IntList getHeaderIndexes() {
        MutableIntList mutableIntList = this._headerIndexes;
        return mutableIntList != null ? mutableIntList : IntListKt.emptyIntList();
    }

    public final LazyGridSpanLayoutProvider getSpanLayoutProvider$foundation() {
        return this.spanLayoutProvider;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void item(Object obj, Function1 function1, Object obj2, Function3 function3) {
        LazyListIntervalContent$$ExternalSyntheticLambda0 lazyListIntervalContent$$ExternalSyntheticLambda0;
        Function2 function2;
        MutableIntervalList intervals = getIntervals();
        if (obj != null) {
            lazyListIntervalContent$$ExternalSyntheticLambda0 = new LazyListIntervalContent$$ExternalSyntheticLambda0(0);
            lazyListIntervalContent$$ExternalSyntheticLambda0.f$0 = obj;
            VarHandle.storeStoreFence();
        } else {
            lazyListIntervalContent$$ExternalSyntheticLambda0 = null;
        }
        if (function1 != null) {
            LazyGridIntervalContent$$ExternalSyntheticLambda2 lazyGridIntervalContent$$ExternalSyntheticLambda2 = new LazyGridIntervalContent$$ExternalSyntheticLambda2();
            lazyGridIntervalContent$$ExternalSyntheticLambda2.f$0 = function1;
            VarHandle.storeStoreFence();
            function2 = lazyGridIntervalContent$$ExternalSyntheticLambda2;
        } else {
            function2 = DefaultSpan;
        }
        LazyListIntervalContent$$ExternalSyntheticLambda0 lazyListIntervalContent$$ExternalSyntheticLambda02 = new LazyListIntervalContent$$ExternalSyntheticLambda0(1);
        lazyListIntervalContent$$ExternalSyntheticLambda02.f$0 = obj2;
        VarHandle.storeStoreFence();
        LazyGridIntervalContent$$ExternalSyntheticLambda3 lazyGridIntervalContent$$ExternalSyntheticLambda3 = new LazyGridIntervalContent$$ExternalSyntheticLambda3();
        lazyGridIntervalContent$$ExternalSyntheticLambda3.f$0 = function3;
        VarHandle.storeStoreFence();
        intervals.addInterval(1, new LazyGridInterval(lazyListIntervalContent$$ExternalSyntheticLambda0, function2, lazyListIntervalContent$$ExternalSyntheticLambda02, ComposableLambdaKt.composableLambdaInstance(-291643851, true, lazyGridIntervalContent$$ExternalSyntheticLambda3)));
        if (function1 != null) {
            this.hasCustomSpans = true;
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void items(int i, Function1 function1, Function2 function2, Function1 function12, Function4 function4) {
        getIntervals().addInterval(i, new LazyGridInterval(function1, function2 == null ? DefaultSpan : function2, function12, function4));
        if (function2 != null) {
            this.hasCustomSpans = true;
        }
    }

    public final void setHasCustomSpans$foundation(boolean z) {
        this.hasCustomSpans = z;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void stickyHeader(Object obj, Object obj2, Function4 function4) {
        MutableIntList mutableIntList = this._headerIndexes;
        if (mutableIntList == null) {
            mutableIntList = new MutableIntList();
            this._headerIndexes = mutableIntList;
        }
        int size = getIntervals().getSize();
        mutableIntList.add(size);
        LazyGridIntervalContent$$ExternalSyntheticLambda0 lazyGridIntervalContent$$ExternalSyntheticLambda0 = new LazyGridIntervalContent$$ExternalSyntheticLambda0();
        LazyGridIntervalContent$$ExternalSyntheticLambda1 lazyGridIntervalContent$$ExternalSyntheticLambda1 = new LazyGridIntervalContent$$ExternalSyntheticLambda1();
        lazyGridIntervalContent$$ExternalSyntheticLambda1.f$0 = function4;
        lazyGridIntervalContent$$ExternalSyntheticLambda1.f$1 = size;
        VarHandle.storeStoreFence();
        item(obj, lazyGridIntervalContent$$ExternalSyntheticLambda0, obj2, ComposableLambdaKt.composableLambdaInstance(46791243, true, lazyGridIntervalContent$$ExternalSyntheticLambda1));
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    public MutableIntervalList getIntervals() {
        return this.intervals;
    }
}
