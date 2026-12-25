package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyGridScrollScopeKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridScrollScopeKt$LazyLayoutScrollScope$1, reason: invalid class name */
    public final class AnonymousClass1 implements LazyLayoutScrollScope, ScrollScope {
        public /* synthetic */ ScrollScope $$delegate_0;
        public /* synthetic */ LazyGridState $state;

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public final int calculateDistanceTo(int i) {
            Integer numValueOf;
            LazyGridItemInfo lazyGridItemInfo;
            LazyGridState lazyGridState = this.$state;
            LazyGridLayoutInfo layoutInfo = lazyGridState.getLayoutInfo();
            if (!layoutInfo.getVisibleItemsInfo().isEmpty()) {
                int firstVisibleItemIndex = getFirstVisibleItemIndex();
                if (i > getLastVisibleItemIndex() || firstVisibleItemIndex > i) {
                    int slotsPerLine$foundation = lazyGridState.getSlotsPerLine$foundation();
                    return (((((slotsPerLine$foundation - 1) * (i < getFirstVisibleItemIndex() ? -1 : 1)) + (i - getFirstVisibleItemIndex())) / slotsPerLine$foundation) * LazyGridLayoutInfoKt.visibleLinesAverageMainAxisSize(layoutInfo)) - getFirstVisibleItemScrollOffset();
                }
                List<LazyGridItemInfo> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
                int size = visibleItemsInfo.size();
                int i2 = 0;
                while (true) {
                    numValueOf = null;
                    if (i2 >= size) {
                        lazyGridItemInfo = null;
                        break;
                    }
                    lazyGridItemInfo = visibleItemsInfo.get(i2);
                    if (((LazyGridMeasuredItem) lazyGridItemInfo).getIndex() == i) {
                        break;
                    }
                    i2++;
                }
                LazyGridItemInfo lazyGridItemInfo2 = lazyGridItemInfo;
                if (layoutInfo.getOrientation() == Orientation.Vertical) {
                    if (lazyGridItemInfo2 != null) {
                        numValueOf = Integer.valueOf((int) (((LazyGridMeasuredItem) lazyGridItemInfo2).mo560getOffsetnOccac() & 4294967295L));
                    }
                } else if (lazyGridItemInfo2 != null) {
                    numValueOf = Integer.valueOf((int) (((LazyGridMeasuredItem) lazyGridItemInfo2).mo560getOffsetnOccac() >> 32));
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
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
            return this.$state.getLayoutInfo().getTotalItemsCount();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope
        public int getLastVisibleItemIndex() {
            LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt___CollectionsKt.lastOrNull((List) this.$state.getLayoutInfo().getVisibleItemsInfo());
            if (lazyGridItemInfo != null) {
                return ((LazyGridMeasuredItem) lazyGridItemInfo).getIndex();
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

    public static final LazyLayoutScrollScope LazyLayoutScrollScope(LazyGridState lazyGridState, ScrollScope scrollScope) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$state = lazyGridState;
        anonymousClass1.$$delegate_0 = scrollScope;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
