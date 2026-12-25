package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyListSnapLayoutInfoProviderKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements SnapLayoutInfoProvider {
        public /* synthetic */ LazyListState $lazyListState;
        public /* synthetic */ SnapPosition $snapPosition;

        private final int getAverageItemSize() {
            LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) getLayoutInfo();
            if (lazyListMeasureResult.getVisibleItemsInfo().isEmpty()) {
                return 0;
            }
            int size = lazyListMeasureResult.getVisibleItemsInfo().size();
            List<LazyListMeasuredItem> visibleItemsInfo = lazyListMeasureResult.getVisibleItemsInfo();
            int size2 = visibleItemsInfo.size();
            int size3 = 0;
            for (int i = 0; i < size2; i++) {
                size3 += visibleItemsInfo.get(i).getSize();
            }
            return size3 / size;
        }

        private final LazyListLayoutInfo getLayoutInfo() {
            return this.$lazyListState.getLayoutInfo();
        }

        @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
        public final float calculateApproachOffset(float f, float f2) {
            float fAbs = Math.abs(f2) - getAverageItemSize();
            if (fAbs < 0.0f) {
                fAbs = 0.0f;
            }
            return Math.signum(f2) * fAbs;
        }

        @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
        public final float calculateSnapOffset(float f) {
            List<LazyListMeasuredItem> visibleItemsInfo = ((LazyListMeasureResult) getLayoutInfo()).getVisibleItemsInfo();
            SnapPosition snapPosition = this.$snapPosition;
            int size = visibleItemsInfo.size();
            float f2 = Float.NEGATIVE_INFINITY;
            float f3 = Float.POSITIVE_INFINITY;
            for (int i = 0; i < size; i++) {
                LazyListMeasuredItem lazyListMeasuredItem = visibleItemsInfo.get(i);
                LazyListMeasuredItem lazyListMeasuredItem2 = lazyListMeasuredItem instanceof LazyLayoutMeasuredItem ? lazyListMeasuredItem : null;
                if (lazyListMeasuredItem2 == null || !lazyListMeasuredItem2.getNonScrollableItem()) {
                    LazyListMeasuredItem lazyListMeasuredItem3 = lazyListMeasuredItem;
                    float fCalculateDistanceToDesiredSnapPosition = SnapPositionKt.calculateDistanceToDesiredSnapPosition(LazyListSnapLayoutInfoProviderKt.getSingleAxisViewportSize(getLayoutInfo()), ((LazyListMeasureResult) getLayoutInfo()).getBeforeContentPadding(), ((LazyListMeasureResult) getLayoutInfo()).getAfterContentPadding(), lazyListMeasuredItem3.getSize(), lazyListMeasuredItem3.getOffset(), lazyListMeasuredItem3.getIndex(), snapPosition, ((LazyListMeasureResult) getLayoutInfo()).getTotalItemsCount());
                    if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f2) {
                        f2 = fCalculateDistanceToDesiredSnapPosition;
                    }
                    if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f3) {
                        f3 = fCalculateDistanceToDesiredSnapPosition;
                    }
                }
            }
            return SnapFlingBehaviorKt.m349calculateFinalOffsetFhqu1e0(f2, f3, LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(this.$lazyListState.getDensity$foundation(), f));
        }
    }

    public static final SnapLayoutInfoProvider SnapLayoutInfoProvider(LazyListState lazyListState, SnapPosition snapPosition) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$lazyListState = lazyListState;
        anonymousClass1.$snapPosition = snapPosition;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final int calculateFinalSnappingItem(Density density, float f) {
        return Math.abs(f) < density.mo239toPx0680j_4(SnapFlingBehaviorKt.getMinFlingVelocityDp()) ? FinalSnappingItem.Companion.m346getClosestItembbeMdSM() : f > 0.0f ? FinalSnappingItem.Companion.m347getNextItembbeMdSM() : FinalSnappingItem.Companion.m348getPreviousItembbeMdSM();
    }

    public static final int getSingleAxisViewportSize(LazyListLayoutInfo lazyListLayoutInfo) {
        LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListLayoutInfo;
        return (int) (lazyListMeasureResult.getOrientation() == Orientation.Vertical ? lazyListMeasureResult.mo545getViewportSizeYbymL2g() & 4294967295L : lazyListMeasureResult.mo545getViewportSizeYbymL2g() >> 32);
    }

    public static final FlingBehavior rememberSnapFlingBehavior(LazyListState lazyListState, SnapPosition snapPosition, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            snapPosition = SnapPosition.Center.INSTANCE;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-338621290, i, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyListSnapLayoutInfoProvider.kt:116)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(lazyListState)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapLayoutInfoProvider(lazyListState, snapPosition);
            composer.updateRememberedValue(objRememberedValue);
        }
        TargetedFlingBehavior targetedFlingBehaviorRememberSnapFlingBehavior = SnapFlingBehaviorKt.rememberSnapFlingBehavior((SnapLayoutInfoProvider) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return targetedFlingBehaviorRememberSnapFlingBehavior;
    }
}
