package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.ui.semantics.CollectionInfo;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutSemanticStateKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.pager.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1, reason: invalid class name */
    public final class AnonymousClass1 implements LazyLayoutSemanticState {
        public /* synthetic */ boolean $isVertical;
        public /* synthetic */ PagerState $state;

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public final CollectionInfo collectionInfo() {
            boolean z = this.$isVertical;
            PagerState pagerState = this.$state;
            return z ? new CollectionInfo(pagerState.getPageCount(), 1) : new CollectionInfo(1, pagerState.getPageCount());
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public int getContentPadding() {
            PagerState pagerState = this.$state;
            return ((PagerMeasureResult) pagerState.getLayoutInfo()).getAfterContentPadding() + ((PagerMeasureResult) pagerState.getLayoutInfo()).getBeforeContentPadding();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public float getMaxScrollOffset() {
            PagerState pagerState = this.$state;
            return PagerStateKt.calculateNewMaxScrollOffset(pagerState.getLayoutInfo(), pagerState.getPageCount());
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public float getScrollOffset() {
            return PagerScrollPositionKt.currentAbsoluteScrollOffset(this.$state);
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public int getViewport() {
            PagerState pagerState = this.$state;
            return (int) (((PagerMeasureResult) pagerState.getLayoutInfo()).getOrientation() == Orientation.Vertical ? ((PagerMeasureResult) pagerState.getLayoutInfo()).mo609getViewportSizeYbymL2g() & 4294967295L : ((PagerMeasureResult) pagerState.getLayoutInfo()).mo609getViewportSizeYbymL2g() >> 32);
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
        public final Object scrollToItem(int i, Continuation continuation) {
            Object objScrollToPage = this.$state.scrollToPage(i, 0.0f, continuation);
            return objScrollToPage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScrollToPage : Unit.INSTANCE;
        }
    }

    public static final LazyLayoutSemanticState LazyLayoutSemanticState(PagerState pagerState, boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$state = pagerState;
        anonymousClass1.$isVertical = z;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
