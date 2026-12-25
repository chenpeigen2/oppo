package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyGridSnapLayoutInfoProviderKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements SnapLayoutInfoProvider {
        public /* synthetic */ LazyGridState $lazyGridState;
        public /* synthetic */ SnapPosition $snapPosition;

        private final int getAverageItemSize() {
            LazyGridLayoutInfo layoutInfo = getLayoutInfo();
            if (layoutInfo.getVisibleItemsInfo().isEmpty()) {
                return 0;
            }
            int size = layoutInfo.getVisibleItemsInfo().size();
            List<LazyGridItemInfo> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
            int size2 = visibleItemsInfo.size();
            int iSizeOnMainAxis = 0;
            for (int i = 0; i < size2; i++) {
                iSizeOnMainAxis += LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis(visibleItemsInfo.get(i), layoutInfo.getOrientation());
            }
            return iSizeOnMainAxis / size;
        }

        private final LazyGridLayoutInfo getLayoutInfo() {
            return this.$lazyGridState.getLayoutInfo();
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
            List<LazyGridItemInfo> visibleItemsInfo = getLayoutInfo().getVisibleItemsInfo();
            SnapPosition snapPosition = this.$snapPosition;
            int size = visibleItemsInfo.size();
            float f2 = Float.NEGATIVE_INFINITY;
            float f3 = Float.POSITIVE_INFINITY;
            for (int i = 0; i < size; i++) {
                LazyGridItemInfo lazyGridItemInfo = visibleItemsInfo.get(i);
                float fCalculateDistanceToDesiredSnapPosition = SnapPositionKt.calculateDistanceToDesiredSnapPosition(LazyGridSnapLayoutInfoProviderKt.getSingleAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis(lazyGridItemInfo, getLayoutInfo().getOrientation()), LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(lazyGridItemInfo, getLayoutInfo().getOrientation()), ((LazyGridMeasuredItem) lazyGridItemInfo).getIndex(), snapPosition, getLayoutInfo().getTotalItemsCount());
                if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f2) {
                    f2 = fCalculateDistanceToDesiredSnapPosition;
                }
                if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f3) {
                    f3 = fCalculateDistanceToDesiredSnapPosition;
                }
            }
            return SnapFlingBehaviorKt.m349calculateFinalOffsetFhqu1e0(f2, f3, LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(this.$lazyGridState.getDensity$foundation(), f));
        }
    }

    public static final SnapLayoutInfoProvider SnapLayoutInfoProvider(LazyGridState lazyGridState, SnapPosition snapPosition) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$lazyGridState = lazyGridState;
        anonymousClass1.$snapPosition = snapPosition;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final int getSingleAxisViewportSize(LazyGridLayoutInfo lazyGridLayoutInfo) {
        return (int) (lazyGridLayoutInfo.getOrientation() == Orientation.Vertical ? lazyGridLayoutInfo.mo563getViewportSizeYbymL2g() & 4294967295L : lazyGridLayoutInfo.mo563getViewportSizeYbymL2g() >> 32);
    }

    public static final int offsetOnMainAxis(LazyGridItemInfo lazyGridItemInfo, Orientation orientation) {
        return (int) (orientation == Orientation.Vertical ? ((LazyGridMeasuredItem) lazyGridItemInfo).mo560getOffsetnOccac() & 4294967295L : ((LazyGridMeasuredItem) lazyGridItemInfo).mo560getOffsetnOccac() >> 32);
    }

    public static final FlingBehavior rememberSnapFlingBehavior(LazyGridState lazyGridState, SnapPosition snapPosition, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            snapPosition = SnapPosition.Center.INSTANCE;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-234434234, i, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyGridSnapLayoutInfoProvider.kt:115)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(lazyGridState)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapLayoutInfoProvider(lazyGridState, snapPosition);
            composer.updateRememberedValue(objRememberedValue);
        }
        TargetedFlingBehavior targetedFlingBehaviorRememberSnapFlingBehavior = SnapFlingBehaviorKt.rememberSnapFlingBehavior((SnapLayoutInfoProvider) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return targetedFlingBehaviorRememberSnapFlingBehavior;
    }

    public static final int sizeOnMainAxis(LazyGridItemInfo lazyGridItemInfo, Orientation orientation) {
        return (int) (orientation == Orientation.Vertical ? ((LazyGridMeasuredItem) lazyGridItemInfo).mo561getSizeYbymL2g() & 4294967295L : ((LazyGridMeasuredItem) lazyGridItemInfo).mo561getSizeYbymL2g() >> 32);
    }
}
