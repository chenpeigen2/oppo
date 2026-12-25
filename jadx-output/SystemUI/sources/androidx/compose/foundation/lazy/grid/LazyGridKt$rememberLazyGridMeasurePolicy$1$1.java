package androidx.compose.foundation.lazy.grid;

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
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyGridKt$rememberLazyGridMeasurePolicy$1$1 implements LazyLayoutMeasurePolicy {
    public /* synthetic */ PaddingValues $contentPadding;
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ GraphicsContext $graphicsContext;
    public /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ Function0 $itemProviderLambda;
    public /* synthetic */ boolean $reverseLayout;
    public /* synthetic */ LazyGridSlotsProvider $slots;
    public /* synthetic */ LazyGridState $state;
    public /* synthetic */ StickyItemsPlacement $stickyItemsScrollBehavior;
    public /* synthetic */ Arrangement.Vertical $verticalArrangement;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r20v3, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider] */
    /* JADX WARN: Type inference failed for: r25v0, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider] */
    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
    /* renamed from: measure-0kLqBqw */
    public final MeasureResult mo543measure0kLqBqw(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j) {
        float fMo390getSpacingD9Ej5fM;
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0;
        Function1 readObserver;
        int lineIndexOfItem;
        int firstVisibleItemScrollOffset;
        boolean z = this.$reverseLayout;
        PaddingValues paddingValues = this.$contentPadding;
        boolean z2 = this.$isVertical;
        LazyGridState lazyGridState = this.$state;
        lazyGridState.m568getMeasurementScopeInvalidatorzYiylxw$foundation().getValue();
        boolean z3 = lazyGridState.getHasLookaheadOccurred$foundation() || ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).isLookingAhead();
        CheckScrollableContainerConstraintsKt.m157checkScrollableContainerConstraintsK40F9xA(j, z2 ? Orientation.Vertical : Orientation.Horizontal);
        int iMo233roundToPx0680j_4 = z2 ? ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(paddingValues.mo429calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo233roundToPx0680j_42 = z2 ? ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(paddingValues.mo430calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
        final LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl = (LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope;
        int iMo233roundToPx0680j_43 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(paddingValues.mo431calculateTopPaddingD9Ej5fM());
        int iMo233roundToPx0680j_44 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(paddingValues.mo428calculateBottomPaddingD9Ej5fM());
        int i = iMo233roundToPx0680j_43 + iMo233roundToPx0680j_44;
        int i2 = iMo233roundToPx0680j_4 + iMo233roundToPx0680j_42;
        int i3 = z2 ? i : i2;
        final int i4 = (!z2 || z) ? (z2 && z) ? iMo233roundToPx0680j_44 : (z2 || z) ? iMo233roundToPx0680j_42 : iMo233roundToPx0680j_4 : iMo233roundToPx0680j_43;
        final int i5 = i3 - i4;
        long jM4510offsetNN6EwU = ConstraintsKt.m4510offsetNN6EwU(-i2, -i, j);
        final LazyGridItemProvider lazyGridItemProvider = (LazyGridItemProvider) this.$itemProviderLambda.invoke();
        final LazyGridSpanLayoutProvider spanLayoutProvider = lazyGridItemProvider.getSpanLayoutProvider();
        final LazyGridSlots lazyGridSlotsMo559invoke0kLqBqw = this.$slots.mo559invoke0kLqBqw(lazyLayoutMeasureScopeImpl, jM4510offsetNN6EwU);
        int length = lazyGridSlotsMo559invoke0kLqBqw.getSizes().length;
        spanLayoutProvider.setSlotsPerLine(length);
        if (z2) {
            Arrangement.Vertical vertical = this.$verticalArrangement;
            if (vertical == null) {
                throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null verticalArrangement when isVertical == true");
            }
            fMo390getSpacingD9Ej5fM = vertical.mo390getSpacingD9Ej5fM();
        } else {
            Arrangement.Horizontal horizontal = this.$horizontalArrangement;
            if (horizontal == null) {
                throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("null horizontalArrangement when isVertical == false");
            }
            fMo390getSpacingD9Ej5fM = horizontal.mo390getSpacingD9Ej5fM();
        }
        final int iMo233roundToPx0680j_45 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(fMo390getSpacingD9Ej5fM);
        final int itemCount = lazyGridItemProvider.getItemCount();
        int iM4497getMaxHeightimpl = z2 ? Constraints.m4497getMaxHeightimpl(j) - i : Constraints.m4498getMaxWidthimpl(j) - i2;
        final boolean z4 = this.$reverseLayout;
        if (z4 && iM4497getMaxHeightimpl <= 0) {
            if (!z2) {
                iMo233roundToPx0680j_4 += iM4497getMaxHeightimpl;
            }
            if (z2) {
                iMo233roundToPx0680j_43 += iM4497getMaxHeightimpl;
            }
        }
        int i6 = iM4497getMaxHeightimpl;
        final long j2 = (iMo233roundToPx0680j_4 << 32) | (iMo233roundToPx0680j_43 & 4294967295L);
        final LazyGridState lazyGridState2 = this.$state;
        final boolean z5 = this.$isVertical;
        final ?? r25 = new LazyGridMeasuredItemProvider(lazyGridItemProvider, lazyLayoutMeasureScopeImpl, iMo233roundToPx0680j_45, lazyGridState2, z5, z4, i4, i5, j2) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1
            public final /* synthetic */ int $afterContentPadding;
            public final /* synthetic */ int $beforeContentPadding;
            public final /* synthetic */ boolean $isVertical;
            public final /* synthetic */ boolean $reverseLayout;
            public final /* synthetic */ LazyGridState $state;
            public final /* synthetic */ LazyLayoutMeasureScopeImpl $this_LazyLayoutMeasurePolicy;
            public final /* synthetic */ long $visualItemOffset;

            {
                this.$this_LazyLayoutMeasurePolicy = lazyLayoutMeasureScopeImpl;
                this.$state = lazyGridState2;
                this.$isVertical = z5;
                this.$reverseLayout = z4;
                this.$beforeContentPadding = i4;
                this.$afterContentPadding = i5;
                this.$visualItemOffset = j2;
            }

            @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider
            /* renamed from: createItem-O3s9Psw, reason: not valid java name */
            public final LazyGridMeasuredItem mo562createItemO3s9Psw(int i7, Object obj, Object obj2, int i8, int i9, List list, long j3, int i10, int i11) {
                LayoutDirection layoutDirection = this.$this_LazyLayoutMeasurePolicy.getLayoutDirection();
                LazyLayoutItemAnimator itemAnimator$foundation = this.$state.getItemAnimator$foundation();
                return new LazyGridMeasuredItem(i7, obj, this.$isVertical, i8, i9, this.$reverseLayout, layoutDirection, this.$beforeContentPadding, this.$afterContentPadding, list, this.$visualItemOffset, obj2, itemAnimator$foundation, j3, i10, i11);
            }
        };
        final boolean z6 = this.$isVertical;
        ?? r20 = new LazyGridMeasuredLineProvider(z6, lazyGridSlotsMo559invoke0kLqBqw, itemCount, iMo233roundToPx0680j_45, r25, spanLayoutProvider) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1
            public final /* synthetic */ boolean $isVertical;
            public final /* synthetic */ LazyGridSlots $resolvedSlots;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(z6, lazyGridSlotsMo559invoke0kLqBqw, itemCount, iMo233roundToPx0680j_45, r25, spanLayoutProvider);
                this.$isVertical = z6;
                this.$resolvedSlots = lazyGridSlotsMo559invoke0kLqBqw;
            }

            @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider
            public final LazyGridMeasuredLine createLine(int i7, LazyGridMeasuredItem[] lazyGridMeasuredItemArr, List list, int i8) {
                return new LazyGridMeasuredLine(i7, lazyGridMeasuredItemArr, this.$resolvedSlots, list, this.$isVertical, i8);
            }
        };
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda02 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0();
        lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda02.f$0 = spanLayoutProvider;
        lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda02.f$1 = r20;
        VarHandle.storeStoreFence();
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda1 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda1();
        lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda1.f$0 = spanLayoutProvider;
        VarHandle.storeStoreFence();
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        if (currentThreadSnapshot != null) {
            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda02;
            readObserver = currentThreadSnapshot.getReadObserver();
        } else {
            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda02;
            readObserver = null;
        }
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation = lazyGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation(lazyGridItemProvider, lazyGridState.getFirstVisibleItemIndex());
            if (iUpdateScrollPositionIfTheFirstItemWasMoved$foundation < itemCount || itemCount <= 0) {
                lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(iUpdateScrollPositionIfTheFirstItemWasMoved$foundation);
                firstVisibleItemScrollOffset = lazyGridState.getFirstVisibleItemScrollOffset();
            } else {
                lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(itemCount - 1);
                firstVisibleItemScrollOffset = 0;
            }
            int i7 = lineIndexOfItem;
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            List<Integer> listCalculateLazyLayoutPinnedIndices = LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyGridItemProvider, lazyGridState.getPinnedItems$foundation(), lazyGridState.getBeyondBoundsInfo$foundation());
            float scrollToBeConsumed$foundation = (lazyLayoutMeasureScopeImpl.isLookingAhead() || !z3) ? lazyGridState.getScrollToBeConsumed$foundation() : lazyGridState.getScrollDeltaBetweenPasses$foundation();
            LazyLayoutItemAnimator itemAnimator$foundation = lazyGridState.getItemAnimator$foundation();
            boolean zIsLookingAhead = lazyLayoutMeasureScopeImpl.isLookingAhead();
            LazyGridMeasureResult approachLayoutInfo$foundation = lazyGridState.getApproachLayoutInfo$foundation();
            MutableState mutableStateM569getPlacementScopeInvalidatorzYiylxw$foundation = lazyGridState.m569getPlacementScopeInvalidatorzYiylxw$foundation();
            boolean z7 = this.$isVertical;
            Arrangement.Vertical vertical2 = this.$verticalArrangement;
            Arrangement.Horizontal horizontal2 = this.$horizontalArrangement;
            boolean z8 = this.$reverseLayout;
            CoroutineScope coroutineScope = this.$coroutineScope;
            GraphicsContext graphicsContext = this.$graphicsContext;
            StickyItemsPlacement stickyItemsPlacement = this.$stickyItemsScrollBehavior;
            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2();
            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2.f$0 = lazyLayoutMeasureScopeImpl;
            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2.f$1 = j;
            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2.f$2 = i2;
            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            LazyGridMeasureResult lazyGridMeasureResultM564measureLazyGridt1x4au0 = LazyGridMeasureKt.m564measureLazyGridt1x4au0(itemCount, r20, r25, i6, i4, i5, iMo233roundToPx0680j_45, i7, firstVisibleItemScrollOffset, scrollToBeConsumed$foundation, jM4510offsetNN6EwU, z7, vertical2, horizontal2, z8, lazyLayoutMeasureScopeImpl, itemAnimator$foundation, length, listCalculateLazyLayoutPinnedIndices, z3, zIsLookingAhead, approachLayoutInfo$foundation, coroutineScope, mutableStateM569getPlacementScopeInvalidatorzYiylxw$foundation, graphicsContext, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda1, stickyItemsPlacement, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda2);
            lazyGridState.applyMeasureResult$foundation(lazyGridMeasureResultM564measureLazyGridt1x4au0, lazyLayoutMeasureScopeImpl.isLookingAhead(), false);
            Object prefetchStrategy$foundation = lazyGridState.getPrefetchStrategy$foundation();
            CacheWindowLogic cacheWindowLogic = prefetchStrategy$foundation instanceof CacheWindowLogic ? (CacheWindowLogic) prefetchStrategy$foundation : null;
            if (cacheWindowLogic == null) {
                return lazyGridMeasureResultM564measureLazyGridt1x4au0;
            }
            Orientation orientation = lazyGridMeasureResultM564measureLazyGridt1x4au0.getOrientation();
            List<LazyGridMeasuredItem> visibleItemsInfo = lazyGridMeasureResultM564measureLazyGridt1x4au0.getVisibleItemsInfo();
            Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
            try {
                if (cacheWindowLogic.hasValidBounds() && !visibleItemsInfo.isEmpty()) {
                    int iLineIndex = LazyGridItemInfoKt.lineIndex((LazyGridItemInfo) CollectionsKt___CollectionsKt.first((List) visibleItemsInfo), orientation);
                    int iLineIndex2 = LazyGridItemInfoKt.lineIndex((LazyGridItemInfo) CollectionsKt___CollectionsKt.last((List) visibleItemsInfo), orientation);
                    for (int prefetchWindowStartLine$foundation = cacheWindowLogic.getPrefetchWindowStartLine$foundation(); prefetchWindowStartLine$foundation < iLineIndex; prefetchWindowStartLine$foundation++) {
                        r20.keepAround(prefetchWindowStartLine$foundation);
                    }
                    int i8 = iLineIndex2 + 1;
                    int prefetchWindowEndLine$foundation = cacheWindowLogic.getPrefetchWindowEndLine$foundation();
                    if (i8 <= prefetchWindowEndLine$foundation) {
                        while (true) {
                            r20.keepAround(i8);
                            if (i8 == prefetchWindowEndLine$foundation) {
                                break;
                            }
                            i8++;
                        }
                    }
                }
                return lazyGridMeasureResultM564measureLazyGridt1x4au0;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
