package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyListScrollScopeKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.LazyListScrollScopeKt$LazyLayoutScrollScope$1, reason: invalid class name */
    public final class AnonymousClass1 implements LazyLayoutScrollScope, ScrollScope {
        public /* synthetic */ ScrollScope $$delegate_0;
        public /* synthetic */ LazyListState $state;

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public final int calculateDistanceTo(int i) {
            LazyListMeasuredItem lazyListMeasuredItem;
            LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) this.$state.getLayoutInfo();
            if (!lazyListMeasureResult.getVisibleItemsInfo().isEmpty()) {
                int firstVisibleItemIndex = getFirstVisibleItemIndex();
                if (i > getLastVisibleItemIndex() || firstVisibleItemIndex > i) {
                    return ((i - getFirstVisibleItemIndex()) * LazyListLayoutInfoKt.visibleItemsAverageSize(lazyListMeasureResult)) - getFirstVisibleItemScrollOffset();
                }
                List<LazyListMeasuredItem> visibleItemsInfo = lazyListMeasureResult.getVisibleItemsInfo();
                int size = visibleItemsInfo.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        lazyListMeasuredItem = null;
                        break;
                    }
                    lazyListMeasuredItem = visibleItemsInfo.get(i2);
                    if (lazyListMeasuredItem.getIndex() == i) {
                        break;
                    }
                    i2++;
                }
                LazyListMeasuredItem lazyListMeasuredItem2 = lazyListMeasuredItem;
                if (lazyListMeasuredItem2 != null) {
                    return lazyListMeasuredItem2.getOffset();
                }
            }
            return 0;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getFirstVisibleItemIndex() {
            return this.$state.getFirstVisibleItemIndex();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getFirstVisibleItemScrollOffset() {
            return this.$state.getFirstVisibleItemScrollOffset();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getItemCount() {
            return ((LazyListMeasureResult) this.$state.getLayoutInfo()).getTotalItemsCount();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getLastVisibleItemIndex() {
            LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt___CollectionsKt.lastOrNull((List) ((LazyListMeasureResult) this.$state.getLayoutInfo()).getVisibleItemsInfo());
            if (lazyListItemInfo != null) {
                return ((LazyListMeasuredItem) lazyListItemInfo).getIndex();
            }
            return 0;
        }

        @Override // androidx.compose.foundation.gestures.ScrollScope
        public final float scrollBy(float f) {
            return this.$$delegate_0.scrollBy(f);
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public final void snapToItem(int i, int i2) {
            this.$state.snapToItemIndexInternal$foundation(i, i2);
        }
    }

    public static final LazyLayoutScrollScope LazyLayoutScrollScope(LazyListState lazyListState, ScrollScope scrollScope) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$state = lazyListState;
        anonymousClass1.$$delegate_0 = scrollScope;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
