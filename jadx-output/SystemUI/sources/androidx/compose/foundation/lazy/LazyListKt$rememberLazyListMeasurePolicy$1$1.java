package androidx.compose.foundation.lazy;

import android.os.Trace;
import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.CacheWindowLogic;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.StickyItemsPlacement;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyListKt$rememberLazyListMeasurePolicy$1$1 implements LazyLayoutMeasurePolicy {
    public /* synthetic */ int $beyondBoundsItemCount;
    public /* synthetic */ PaddingValues $contentPadding;
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ GraphicsContext $graphicsContext;
    public /* synthetic */ Alignment.Horizontal $horizontalAlignment;
    public /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ Function0 $itemProviderLambda;
    public /* synthetic */ boolean $reverseLayout;
    public /* synthetic */ LazyListState $state;
    public /* synthetic */ StickyItemsPlacement $stickyItemsPlacement;
    public /* synthetic */ Alignment.Vertical $verticalAlignment;
    public /* synthetic */ Arrangement.Vertical $verticalArrangement;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
    /* renamed from: measure-0kLqBqw, reason: not valid java name */
    public final MeasureResult mo543measure0kLqBqw(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j) {
        float fMo390getSpacingD9Ej5fM;
        boolean z;
        long j2;
        boolean z2 = this.$reverseLayout;
        PaddingValues paddingValues = this.$contentPadding;
        boolean z3 = this.$isVertical;
        LazyListState lazyListState = this.$state;
        lazyListState.m555getMeasurementScopeInvalidatorzYiylxw$foundation().getValue();
        boolean z4 = lazyListState.getHasLookaheadOccurred$foundation() || ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).isLookingAhead();
        CheckScrollableContainerConstraintsKt.m157checkScrollableContainerConstraintsK40F9xA(j, z3 ? Orientation.Vertical : Orientation.Horizontal);
        int iMo233roundToPx0680j_4 = z3 ? ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(paddingValues.mo429calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo233roundToPx0680j_42 = z3 ? ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(paddingValues.mo430calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
        final LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl = (LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope;
        int iMo233roundToPx0680j_43 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(paddingValues.mo431calculateTopPaddingD9Ej5fM());
        int iMo233roundToPx0680j_44 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(paddingValues.mo428calculateBottomPaddingD9Ej5fM());
        int i = iMo233roundToPx0680j_43 + iMo233roundToPx0680j_44;
        int i2 = iMo233roundToPx0680j_4 + iMo233roundToPx0680j_42;
        int i3 = z3 ? i : i2;
        final int i4 = (!z3 || z2) ? (z3 && z2) ? iMo233roundToPx0680j_44 : (z3 || z2) ? iMo233roundToPx0680j_42 : iMo233roundToPx0680j_4 : iMo233roundToPx0680j_43;
        final int i5 = i3 - i4;
        final long jM4510offsetNN6EwU = ConstraintsKt.m4510offsetNN6EwU(-i2, -i, j);
        final LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) this.$itemProviderLambda.invoke();
        lazyListItemProvider.getItemScope().setMaxSize(Constraints.m4498getMaxWidthimpl(jM4510offsetNN6EwU), Constraints.m4497getMaxHeightimpl(jM4510offsetNN6EwU));
        if (z3) {
            Arrangement.Vertical vertical = this.$verticalArrangement;
            if (vertical == null) {
                throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null verticalArrangement when isVertical == true");
            }
            fMo390getSpacingD9Ej5fM = vertical.mo390getSpacingD9Ej5fM();
        } else {
            Arrangement.Horizontal horizontal = this.$horizontalArrangement;
            if (horizontal == null) {
                throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null horizontalAlignment when isVertical == false");
            }
            fMo390getSpacingD9Ej5fM = horizontal.mo390getSpacingD9Ej5fM();
        }
        final int iMo233roundToPx0680j_45 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(fMo390getSpacingD9Ej5fM);
        final int itemCount = lazyListItemProvider.getItemCount();
        int iM4497getMaxHeightimpl = z3 ? Constraints.m4497getMaxHeightimpl(j) - i : Constraints.m4498getMaxWidthimpl(j) - i2;
        final boolean z5 = this.$reverseLayout;
        if (!z5 || iM4497getMaxHeightimpl > 0) {
            z = true;
            j2 = (iMo233roundToPx0680j_4 << 32) | (iMo233roundToPx0680j_43 & 4294967295L);
        } else {
            if (!z3) {
                iMo233roundToPx0680j_4 += iM4497getMaxHeightimpl;
            }
            if (z3) {
                iMo233roundToPx0680j_43 += iM4497getMaxHeightimpl;
            }
            z = true;
            j2 = (iMo233roundToPx0680j_4 << 32) | (iMo233roundToPx0680j_43 & 4294967295L);
        }
        final long j3 = j2;
        final boolean z6 = this.$isVertical;
        final Alignment.Horizontal horizontal2 = this.$horizontalAlignment;
        final Alignment.Vertical vertical2 = this.$verticalAlignment;
        final LazyListState lazyListState2 = this.$state;
        LazyListMeasuredItemProvider lazyListMeasuredItemProvider = new LazyListMeasuredItemProvider(jM4510offsetNN6EwU, z6, lazyListItemProvider, lazyLayoutMeasureScopeImpl, itemCount, iMo233roundToPx0680j_45, horizontal2, vertical2, z5, i4, i5, j3, lazyListState2) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
            public final /* synthetic */ int $afterContentPadding;
            public final /* synthetic */ int $beforeContentPadding;
            public final /* synthetic */ Alignment.Horizontal $horizontalAlignment;
            public final /* synthetic */ boolean $isVertical;
            public final /* synthetic */ int $itemsCount;
            public final /* synthetic */ boolean $reverseLayout;
            public final /* synthetic */ int $spaceBetweenItems;
            public final /* synthetic */ LazyListState $state;
            public final /* synthetic */ LazyLayoutMeasureScopeImpl $this_LazyLayoutMeasurePolicy;
            public final /* synthetic */ Alignment.Vertical $verticalAlignment;
            public final /* synthetic */ long $visualItemOffset;

            {
                this.$isVertical = z6;
                this.$this_LazyLayoutMeasurePolicy = lazyLayoutMeasureScopeImpl;
                this.$itemsCount = itemCount;
                this.$spaceBetweenItems = iMo233roundToPx0680j_45;
                this.$horizontalAlignment = horizontal2;
                this.$verticalAlignment = vertical2;
                this.$reverseLayout = z5;
                this.$beforeContentPadding = i4;
                this.$afterContentPadding = i5;
                this.$visualItemOffset = j3;
                this.$state = lazyListState2;
            }

            @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
            /* renamed from: createItem-X9ElhV4, reason: not valid java name */
            public final LazyListMeasuredItem mo544createItemX9ElhV4(int i6, Object obj, Object obj2, List list, long j4) {
                return new LazyListMeasuredItem(i6, list, this.$isVertical, this.$horizontalAlignment, this.$verticalAlignment, this.$this_LazyLayoutMeasurePolicy.getLayoutDirection(), this.$reverseLayout, this.$beforeContentPadding, this.$afterContentPadding, i6 == this.$itemsCount + (-1) ? 0 : this.$spaceBetweenItems, this.$visualItemOffset, obj, obj2, this.$state.getItemAnimator$foundation(), j4);
            }
        };
        int i6 = i4;
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        int i7 = iM4497getMaxHeightimpl;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation = lazyListState.updateScrollPositionIfTheFirstItemWasMoved$foundation(lazyListItemProvider, lazyListState.getFirstVisibleItemIndex());
            int firstVisibleItemScrollOffset = lazyListState.getFirstVisibleItemScrollOffset();
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            List<Integer> listCalculateLazyLayoutPinnedIndices = LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyListItemProvider, lazyListState.getPinnedItems$foundation(), lazyListState.getBeyondBoundsInfo$foundation());
            float scrollToBeConsumed$foundation = (lazyLayoutMeasureScopeImpl.isLookingAhead() || !z4) ? lazyListState.getScrollToBeConsumed$foundation() : lazyListState.getScrollDeltaBetweenPasses$foundation();
            boolean z7 = this.$isVertical;
            Arrangement.Vertical vertical3 = this.$verticalArrangement;
            Arrangement.Horizontal horizontal3 = this.$horizontalArrangement;
            boolean z8 = this.$reverseLayout;
            LazyLayoutItemAnimator itemAnimator$foundation = lazyListState.getItemAnimator$foundation();
            float f = scrollToBeConsumed$foundation;
            int i8 = this.$beyondBoundsItemCount;
            boolean zIsLookingAhead = lazyLayoutMeasureScopeImpl.isLookingAhead();
            CoroutineScope coroutineScope = this.$coroutineScope;
            MutableState mutableStateM556getPlacementScopeInvalidatorzYiylxw$foundation = lazyListState.m556getPlacementScopeInvalidatorzYiylxw$foundation();
            GraphicsContext graphicsContext = this.$graphicsContext;
            StickyItemsPlacement stickyItemsPlacement = this.$stickyItemsPlacement;
            boolean z9 = !lazyListState.getSkipItemPlacementAnimation$foundation();
            LazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0 lazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0();
            lazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$0 = lazyLayoutMeasureScopeImpl;
            lazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$1 = j;
            lazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$2 = i2;
            lazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            LazyListMeasureResult lazyListMeasureResultM546measureLazyListpIk1_oM = LazyListMeasureKt.m546measureLazyListpIk1_oM(itemCount, lazyListMeasuredItemProvider, i7, i6, i5, iMo233roundToPx0680j_45, iUpdateScrollPositionIfTheFirstItemWasMoved$foundation, firstVisibleItemScrollOffset, f, jM4510offsetNN6EwU, z7, vertical3, horizontal3, z8, lazyLayoutMeasureScopeImpl, itemAnimator$foundation, i8, listCalculateLazyLayoutPinnedIndices, z4, zIsLookingAhead, coroutineScope, mutableStateM556getPlacementScopeInvalidatorzYiylxw$foundation, graphicsContext, stickyItemsPlacement, z9, lazyListKt$rememberLazyListMeasurePolicy$1$1$$ExternalSyntheticLambda0);
            lazyListState.applyMeasureResult$foundation(lazyListMeasureResultM546measureLazyListpIk1_oM, lazyLayoutMeasureScopeImpl.isLookingAhead(), false);
            Object prefetchStrategy$foundation = lazyListState.getPrefetchStrategy$foundation();
            CacheWindowLogic cacheWindowLogic = prefetchStrategy$foundation instanceof CacheWindowLogic ? (CacheWindowLogic) prefetchStrategy$foundation : null;
            if (cacheWindowLogic == null) {
                return lazyListMeasureResultM546measureLazyListpIk1_oM;
            }
            List<LazyListMeasuredItem> visibleItemsInfo = lazyListMeasureResultM546measureLazyListpIk1_oM.getVisibleItemsInfo();
            Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
            try {
                if (cacheWindowLogic.hasValidBounds() && !visibleItemsInfo.isEmpty()) {
                    int index = ((LazyListMeasuredItem) CollectionsKt___CollectionsKt.first((List) visibleItemsInfo)).getIndex();
                    int index2 = ((LazyListMeasuredItem) CollectionsKt___CollectionsKt.last((List) visibleItemsInfo)).getIndex();
                    for (int prefetchWindowStartLine$foundation = cacheWindowLogic.getPrefetchWindowStartLine$foundation(); prefetchWindowStartLine$foundation < index; prefetchWindowStartLine$foundation++) {
                        lazyListMeasuredItemProvider.keepAround(prefetchWindowStartLine$foundation);
                    }
                    int i9 = index2 + 1;
                    int prefetchWindowEndLine$foundation = cacheWindowLogic.getPrefetchWindowEndLine$foundation();
                    if (i9 <= prefetchWindowEndLine$foundation) {
                        while (true) {
                            lazyListMeasuredItemProvider.keepAround(i9);
                            if (i9 == prefetchWindowEndLine$foundation) {
                                break;
                            }
                            i9++;
                        }
                    }
                }
                return lazyListMeasureResultM546measureLazyListpIk1_oM;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
