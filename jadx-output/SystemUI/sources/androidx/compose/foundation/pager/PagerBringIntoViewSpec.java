package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Deprecated;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PagerBringIntoViewSpec implements BringIntoViewSpec {
    private final BringIntoViewSpec defaultBringIntoViewSpec;
    private final LayoutDirection layoutDirection;
    private final PagerState pagerState;

    public PagerBringIntoViewSpec(PagerState pagerState, BringIntoViewSpec bringIntoViewSpec, LayoutDirection layoutDirection) {
        this.pagerState = pagerState;
        this.defaultBringIntoViewSpec = bringIntoViewSpec;
        this.layoutDirection = layoutDirection;
    }

    private final float settlingScrollDistance(float f) {
        int pageSizeWithSpacing$foundation;
        float layoutAwareFirstOffset = getLayoutAwareFirstOffset(this.pagerState) * (-1.0f);
        boolean z = this.layoutDirection == LayoutDirection.Rtl && ((PagerMeasureResult) this.pagerState.getLayoutInfo()).getOrientation() == Orientation.Horizontal;
        PagerState pagerState = this.pagerState;
        if (z) {
            if (!pagerState.getLastScrolledForward()) {
                pageSizeWithSpacing$foundation = this.pagerState.getPageSizeWithSpacing$foundation();
                layoutAwareFirstOffset += pageSizeWithSpacing$foundation;
            }
        } else if (pagerState.getLastScrolledForward()) {
            pageSizeWithSpacing$foundation = this.pagerState.getPageSizeWithSpacing$foundation();
            layoutAwareFirstOffset += pageSizeWithSpacing$foundation;
        }
        return RangesKt___RangesKt.coerceIn(layoutAwareFirstOffset, -f, f);
    }

    @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
    public final float calculateScrollDistance(float f, float f2, float f3) {
        float fCalculateScrollDistance = this.defaultBringIntoViewSpec.calculateScrollDistance(f, f2, f3);
        boolean z = false;
        if (f <= 0.0f ? f + f2 <= VisibilityThresholdsKt.getVisibilityThreshold(IntCompanionObject.INSTANCE) : f + f2 > f3) {
            z = true;
        }
        if (Math.abs(fCalculateScrollDistance) == 0.0f || !z) {
            if (Math.abs(this.pagerState.getFirstVisiblePageOffset$foundation()) < 1.0E-6d) {
                return 0.0f;
            }
            return settlingScrollDistance(f3);
        }
        float layoutAwareFirstOffset = getLayoutAwareFirstOffset(this.pagerState) * (-1.0f);
        while (fCalculateScrollDistance > 0.0f && layoutAwareFirstOffset < fCalculateScrollDistance) {
            layoutAwareFirstOffset += this.pagerState.getPageSizeWithSpacing$foundation();
        }
        while (fCalculateScrollDistance < 0.0f && layoutAwareFirstOffset > fCalculateScrollDistance) {
            layoutAwareFirstOffset -= this.pagerState.getPageSizeWithSpacing$foundation();
        }
        return layoutAwareFirstOffset;
    }

    public final BringIntoViewSpec getDefaultBringIntoViewSpec() {
        return this.defaultBringIntoViewSpec;
    }

    public final int getLayoutAwareFirstOffset(PagerState pagerState) {
        if (this.layoutDirection != LayoutDirection.Rtl || ((PagerMeasureResult) pagerState.getLayoutInfo()).getOrientation() != Orientation.Horizontal) {
            return pagerState.getFirstVisiblePageOffset$foundation();
        }
        return pagerState.getPageSizeWithSpacing$foundation() + (-pagerState.getFirstVisiblePageOffset$foundation());
    }

    public final LayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    public final PagerState getPagerState() {
        return this.pagerState;
    }

    @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
    @Deprecated
    public /* bridge */ /* synthetic */ AnimationSpec getScrollAnimationSpec() {
        return super.getScrollAnimationSpec();
    }
}
