package androidx.compose.foundation.pager;

import android.os.Trace;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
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
public final class PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 implements LazyLayoutMeasurePolicy {
    public /* synthetic */ int $beyondViewportPageCount;
    public /* synthetic */ PaddingValues $contentPadding;
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ Alignment.Horizontal $horizontalAlignment;
    public /* synthetic */ Function0 $itemProviderLambda;
    public /* synthetic */ Orientation $orientation;
    public /* synthetic */ Function0 $pageCount;
    public /* synthetic */ PageSize $pageSize;
    public /* synthetic */ float $pageSpacing;
    public /* synthetic */ boolean $reverseLayout;
    public /* synthetic */ SnapPosition $snapPosition;
    public /* synthetic */ PagerState $state;
    public /* synthetic */ Alignment.Vertical $verticalAlignment;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
    /* renamed from: measure-0kLqBqw */
    public final MeasureResult mo543measure0kLqBqw(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j) {
        int i;
        long j2;
        boolean z = this.$reverseLayout;
        PaddingValues paddingValues = this.$contentPadding;
        PagerState pagerState = this.$state;
        pagerState.m614getMeasurementScopeInvalidatorzYiylxw$foundation().getValue();
        Orientation orientation = this.$orientation;
        Orientation orientation2 = Orientation.Vertical;
        boolean z2 = orientation == orientation2;
        CheckScrollableContainerConstraintsKt.m157checkScrollableContainerConstraintsK40F9xA(j, z2 ? orientation2 : Orientation.Horizontal);
        int iMo233roundToPx0680j_4 = z2 ? ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(paddingValues.mo429calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo233roundToPx0680j_42 = z2 ? ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(paddingValues.mo430calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : ((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo233roundToPx0680j_4(PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl = (LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope;
        int iMo233roundToPx0680j_43 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(paddingValues.mo431calculateTopPaddingD9Ej5fM());
        int iMo233roundToPx0680j_44 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(paddingValues.mo428calculateBottomPaddingD9Ej5fM());
        int i2 = iMo233roundToPx0680j_43 + iMo233roundToPx0680j_44;
        int i3 = iMo233roundToPx0680j_4 + iMo233roundToPx0680j_42;
        int i4 = z2 ? i2 : i3;
        int i5 = (!z2 || z) ? (z2 && z) ? iMo233roundToPx0680j_44 : (z2 || z) ? iMo233roundToPx0680j_42 : iMo233roundToPx0680j_4 : iMo233roundToPx0680j_43;
        int i6 = i4 - i5;
        long jM4510offsetNN6EwU = ConstraintsKt.m4510offsetNN6EwU(-i3, -i2, j);
        pagerState.setDensity$foundation(lazyLayoutMeasureScopeImpl);
        int iMo233roundToPx0680j_45 = lazyLayoutMeasureScopeImpl.mo233roundToPx0680j_4(this.$pageSpacing);
        int iM4497getMaxHeightimpl = z2 ? Constraints.m4497getMaxHeightimpl(j) - i2 : Constraints.m4498getMaxWidthimpl(j) - i3;
        if (!z || iM4497getMaxHeightimpl > 0) {
            i = iMo233roundToPx0680j_45;
            j2 = (iMo233roundToPx0680j_4 << 32) | (iMo233roundToPx0680j_43 & 4294967295L);
        } else {
            if (!z2) {
                iMo233roundToPx0680j_4 += iM4497getMaxHeightimpl;
            }
            if (z2) {
                iMo233roundToPx0680j_43 += iM4497getMaxHeightimpl;
            }
            j2 = (iMo233roundToPx0680j_4 << 32) | (iMo233roundToPx0680j_43 & 4294967295L);
            i = iMo233roundToPx0680j_45;
        }
        long j3 = j2;
        int i7 = i;
        int iCalculateMainAxisPageSize = this.$pageSize.calculateMainAxisPageSize(lazyLayoutMeasureScopeImpl, iM4497getMaxHeightimpl, i7);
        int i8 = iCalculateMainAxisPageSize < 0 ? 0 : iCalculateMainAxisPageSize;
        pagerState.m618setPremeasureConstraintsBRTryo0$foundation(ConstraintsKt.Constraints$default(0, orientation == orientation2 ? Constraints.m4498getMaxWidthimpl(jM4510offsetNN6EwU) : i8, 0, orientation != orientation2 ? Constraints.m4497getMaxHeightimpl(jM4510offsetNN6EwU) : i8, 5));
        PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider = (PagerLazyLayoutItemProvider) this.$itemProviderLambda.invoke();
        int i9 = iM4497getMaxHeightimpl + i5 + i6;
        Snapshot.Companion companion = Snapshot.Companion;
        SnapPosition snapPosition = this.$snapPosition;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            int iMatchScrollPositionWithKey$foundation = pagerState.matchScrollPositionWithKey$foundation(pagerLazyLayoutItemProvider, pagerState.getCurrentPage());
            int i10 = i5;
            int i11 = i8;
            int iCurrentPageOffset = PagerKt.currentPageOffset(snapPosition, i9, i11, i7, i10, i6, pagerState.getCurrentPage(), pagerState.getCurrentPageOffsetFraction(), pagerState.getPageCount());
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            List<Integer> listCalculateLazyLayoutPinnedIndices = LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(pagerLazyLayoutItemProvider, pagerState.getPinnedPages$foundation(), pagerState.getBeyondBoundsInfo$foundation());
            MutableIntObjectMap mutableIntObjectMapMutableIntObjectMapOf = IntObjectMapKt.mutableIntObjectMapOf();
            int iIntValue = ((Number) this.$pageCount.invoke()).intValue();
            MutableState mutableStateM615getPlacementScopeInvalidatorzYiylxw$foundation = pagerState.m615getPlacementScopeInvalidatorzYiylxw$foundation();
            Orientation orientation3 = this.$orientation;
            Alignment.Vertical vertical = this.$verticalAlignment;
            Alignment.Horizontal horizontal = this.$horizontalAlignment;
            boolean z3 = this.$reverseLayout;
            int i12 = this.$beyondViewportPageCount;
            SnapPosition snapPosition2 = this.$snapPosition;
            CoroutineScope coroutineScope = this.$coroutineScope;
            PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0 pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0 = new PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0();
            pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$0 = lazyLayoutMeasureScopeImpl;
            pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$1 = j;
            pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$2 = i3;
            pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0.f$3 = i2;
            VarHandle.storeStoreFence();
            PagerMeasureResult pagerMeasureResultM611measurePager7L1iB3k = PagerMeasureKt.m611measurePager7L1iB3k(lazyLayoutMeasureScopeImpl, iIntValue, pagerLazyLayoutItemProvider, iM4497getMaxHeightimpl, i10, i6, i7, iMatchScrollPositionWithKey$foundation, iCurrentPageOffset, jM4510offsetNN6EwU, orientation3, vertical, horizontal, z3, j3, i11, i12, listCalculateLazyLayoutPinnedIndices, snapPosition2, mutableStateM615getPlacementScopeInvalidatorzYiylxw$foundation, coroutineScope, lazyLayoutMeasureScopeImpl, pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$$ExternalSyntheticLambda0, mutableIntObjectMapMutableIntObjectMapOf);
            pagerState.applyMeasureResult$foundation(pagerMeasureResultM611measurePager7L1iB3k, lazyLayoutMeasureScopeImpl.isLookingAhead(), false);
            PagerCacheWindowLogic cacheWindowLogic$foundation = pagerState.getCacheWindowLogic$foundation();
            List<MeasuredPage> visiblePagesInfo = pagerMeasureResultM611measurePager7L1iB3k.getVisiblePagesInfo();
            Trace.beginSection("compose:pager:cache_window:keepAroundItems");
            try {
                if (cacheWindowLogic$foundation.hasValidBounds() && !visiblePagesInfo.isEmpty()) {
                    int index = ((MeasuredPage) ((PageInfo) CollectionsKt___CollectionsKt.first((List) visiblePagesInfo))).getIndex();
                    int index2 = ((MeasuredPage) ((PageInfo) CollectionsKt___CollectionsKt.last((List) visiblePagesInfo))).getIndex();
                    for (int prefetchWindowStartLine$foundation = cacheWindowLogic$foundation.getPrefetchWindowStartLine$foundation(); prefetchWindowStartLine$foundation < index; prefetchWindowStartLine$foundation++) {
                        lazyLayoutMeasureScopeImpl.compose(prefetchWindowStartLine$foundation);
                    }
                    int i13 = index2 + 1;
                    int prefetchWindowEndLine$foundation = cacheWindowLogic$foundation.getPrefetchWindowEndLine$foundation();
                    if (i13 <= prefetchWindowEndLine$foundation) {
                        while (true) {
                            lazyLayoutMeasureScopeImpl.compose(i13);
                            if (i13 == prefetchWindowEndLine$foundation) {
                                break;
                            }
                            i13++;
                        }
                    }
                }
                return pagerMeasureResultM611measurePager7L1iB3k;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
