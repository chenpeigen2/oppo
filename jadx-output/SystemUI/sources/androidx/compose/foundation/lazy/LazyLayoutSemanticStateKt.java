package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.semantics.CollectionInfo;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutSemanticStateKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1, reason: invalid class name */
    public final class AnonymousClass1 implements LazyLayoutSemanticState {
        public /* synthetic */ boolean $isVertical;
        public /* synthetic */ LazyListState $state;
        public State totalItemsCount$delegate;

        private final int getTotalItemsCount() {
            return ((Number) this.totalItemsCount$delegate.getValue()).intValue();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public final CollectionInfo collectionInfo() {
            return this.$isVertical ? new CollectionInfo(getTotalItemsCount(), 1) : new CollectionInfo(1, getTotalItemsCount());
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public int getContentPadding() {
            LazyListState lazyListState = this.$state;
            return ((LazyListMeasureResult) lazyListState.getLayoutInfo()).getAfterContentPadding() + ((LazyListMeasureResult) lazyListState.getLayoutInfo()).getBeforeContentPadding();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public float getMaxScrollOffset() {
            LazyListState lazyListState = this.$state;
            int firstVisibleItemIndex = lazyListState.getFirstVisibleItemIndex();
            int firstVisibleItemScrollOffset = lazyListState.getFirstVisibleItemScrollOffset();
            return lazyListState.getCanScrollForward() ? (firstVisibleItemIndex * 500) + firstVisibleItemScrollOffset + 100.0f : (firstVisibleItemIndex * 500) + firstVisibleItemScrollOffset;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public float getScrollOffset() {
            LazyListState lazyListState = this.$state;
            return (lazyListState.getFirstVisibleItemIndex() * 500) + lazyListState.getFirstVisibleItemScrollOffset();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public int getViewport() {
            LazyListState lazyListState = this.$state;
            return (int) (((LazyListMeasureResult) lazyListState.getLayoutInfo()).getOrientation() == Orientation.Vertical ? ((LazyListMeasureResult) lazyListState.getLayoutInfo()).mo545getViewportSizeYbymL2g() & 4294967295L : ((LazyListMeasureResult) lazyListState.getLayoutInfo()).mo545getViewportSizeYbymL2g() >> 32);
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public final Object scrollToItem(int i, Continuation continuation) {
            LazyListState lazyListState = this.$state;
            LazyListState.Companion companion = LazyListState.Companion;
            Object objScrollToItem = lazyListState.scrollToItem(i, 0, continuation);
            return objScrollToItem == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScrollToItem : Unit.INSTANCE;
        }
    }

    public static final LazyLayoutSemanticState LazyLayoutSemanticState(LazyListState lazyListState, boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$state = lazyListState;
        anonymousClass1.$isVertical = z;
        LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1$$ExternalSyntheticLambda0 lazyLayoutSemanticStateKt$LazyLayoutSemanticState$1$$ExternalSyntheticLambda0 = new LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1$$ExternalSyntheticLambda0();
        lazyLayoutSemanticStateKt$LazyLayoutSemanticState$1$$ExternalSyntheticLambda0.f$0 = lazyListState;
        VarHandle.storeStoreFence();
        anonymousClass1.totalItemsCount$delegate = SnapshotStateKt.derivedStateOf(lazyLayoutSemanticStateKt$LazyLayoutSemanticState$1$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
