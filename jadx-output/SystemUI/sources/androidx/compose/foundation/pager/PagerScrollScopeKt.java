package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PagerScrollScopeKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.pager.PagerScrollScopeKt$LazyLayoutScrollScope$1, reason: invalid class name */
    public final class AnonymousClass1 implements LazyLayoutScrollScope, ScrollScope {
        public /* synthetic */ ScrollScope $$delegate_0;
        public /* synthetic */ PagerState $state;

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public final int calculateDistanceTo(int i) {
            PagerState pagerState = this.$state;
            return (int) (RangesKt___RangesKt.coerceIn(PagerScrollPositionKt.currentAbsoluteScrollOffset(pagerState) + MathKt.roundToInt(((pagerState.getPageSizeWithSpacing$foundation() * (i - pagerState.getCurrentPage())) - (pagerState.getCurrentPageOffsetFraction() * pagerState.getPageSizeWithSpacing$foundation())) + 0.0f), pagerState.getMinScrollOffset$foundation(), pagerState.getMaxScrollOffset$foundation()) - PagerScrollPositionKt.currentAbsoluteScrollOffset(pagerState));
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getFirstVisibleItemIndex() {
            return this.$state.getFirstVisiblePage$foundation();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getFirstVisibleItemScrollOffset() {
            return this.$state.getFirstVisiblePageOffset$foundation();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getItemCount() {
            return this.$state.getPageCount();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getLastVisibleItemIndex() {
            return ((MeasuredPage) ((PageInfo) CollectionsKt___CollectionsKt.last((List) ((PagerMeasureResult) this.$state.getLayoutInfo()).getVisiblePagesInfo()))).getIndex();
        }

        @Override // androidx.compose.foundation.gestures.ScrollScope
        public final float scrollBy(float f) {
            return this.$$delegate_0.scrollBy(f);
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public final void snapToItem(int i, int i2) {
            PagerState pagerState = this.$state;
            float pageSizeWithSpacing$foundation = pagerState.getPageSizeWithSpacing$foundation();
            pagerState.snapToItem$foundation(pageSizeWithSpacing$foundation != 0.0f ? i2 / pageSizeWithSpacing$foundation : 0.0f, true, i);
        }
    }

    public static final LazyLayoutScrollScope LazyLayoutScrollScope(PagerState pagerState, ScrollScope scrollScope) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$state = pagerState;
        anonymousClass1.$$delegate_0 = scrollScope;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
