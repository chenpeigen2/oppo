package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.pager.MeasuredPage;
import androidx.compose.foundation.pager.PagerLayoutInfo;
import androidx.compose.foundation.pager.PagerLayoutInfoKt;
import androidx.compose.foundation.pager.PagerMeasureResult;
import androidx.compose.foundation.pager.PagerSnapDistance;
import androidx.compose.foundation.pager.PagerState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PagerSnapLayoutInfoProviderKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements SnapLayoutInfoProvider {
        public /* synthetic */ Function3 $calculateFinalSnappingBound;
        public /* synthetic */ PagerSnapDistance $pagerSnapDistance;
        public /* synthetic */ PagerState $pagerState;

        @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
        public final float calculateApproachOffset(float f, float f2) {
            PagerState pagerState = this.$pagerState;
            int pageSpacing$foundation = pagerState.getPageSpacing$foundation() + pagerState.getPageSize$foundation();
            if (pageSpacing$foundation == 0) {
                return 0.0f;
            }
            int firstVisiblePage$foundation = f < 0.0f ? pagerState.getFirstVisiblePage$foundation() + 1 : pagerState.getFirstVisiblePage$foundation();
            int iCoerceIn = RangesKt___RangesKt.coerceIn(((int) (f2 / pageSpacing$foundation)) + firstVisiblePage$foundation, 0, pagerState.getPageCount());
            PagerSnapDistance pagerSnapDistance = this.$pagerSnapDistance;
            pagerState.getPageSize$foundation();
            pagerState.getPageSpacing$foundation();
            int iAbs = Math.abs((RangesKt___RangesKt.coerceIn(pagerSnapDistance.calculateTargetPage(firstVisiblePage$foundation, iCoerceIn), 0, pagerState.getPageCount()) - firstVisiblePage$foundation) * pageSpacing$foundation) - pageSpacing$foundation;
            int i = iAbs >= 0 ? iAbs : 0;
            if (i == 0) {
                return i;
            }
            return Math.signum(f) * i;
        }

        @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
        public final float calculateSnapOffset(float f) {
            PagerState pagerState = this.$pagerState;
            SnapPosition snapPosition = ((PagerMeasureResult) pagerState.getLayoutInfo()).getSnapPosition();
            List<MeasuredPage> visiblePagesInfo = ((PagerMeasureResult) getLayoutInfo()).getVisiblePagesInfo();
            int size = visiblePagesInfo.size();
            float f2 = Float.NEGATIVE_INFINITY;
            float f3 = Float.POSITIVE_INFINITY;
            int i = 0;
            while (i < size) {
                MeasuredPage measuredPage = visiblePagesInfo.get(i);
                int i2 = i;
                float fCalculateDistanceToDesiredSnapPosition = SnapPositionKt.calculateDistanceToDesiredSnapPosition(PagerLayoutInfoKt.getMainAxisViewportSize(getLayoutInfo()), ((PagerMeasureResult) getLayoutInfo()).getBeforeContentPadding(), ((PagerMeasureResult) getLayoutInfo()).getAfterContentPadding(), ((PagerMeasureResult) getLayoutInfo()).getPageSize(), measuredPage.getOffset(), measuredPage.getIndex(), snapPosition, pagerState.getPageCount());
                if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f2) {
                    f2 = fCalculateDistanceToDesiredSnapPosition;
                }
                if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f3) {
                    f3 = fCalculateDistanceToDesiredSnapPosition;
                }
                i = i2 + 1;
            }
            if (f2 == Float.NEGATIVE_INFINITY) {
                f2 = f3;
            }
            if (f3 == Float.POSITIVE_INFINITY) {
                f3 = f2;
            }
            if (!pagerState.getCanScrollForward()) {
                if (PagerSnapLayoutInfoProviderKt.isScrollingForward(pagerState, f)) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
            }
            if (!pagerState.getCanScrollBackward()) {
                f2 = 0.0f;
                if (!PagerSnapLayoutInfoProviderKt.isScrollingForward(pagerState, f)) {
                    f3 = 0.0f;
                }
            }
            Pair pair = TuplesKt.to(Float.valueOf(f2), Float.valueOf(f3));
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            float fFloatValue3 = ((Number) this.$calculateFinalSnappingBound.invoke(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
            if (!(fFloatValue3 == fFloatValue || fFloatValue3 == fFloatValue2 || fFloatValue3 == 0.0f)) {
                InlineClassHelperKt.throwIllegalStateException("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
            }
            if (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) {
                return 0.0f;
            }
            return fFloatValue3;
        }

        public final PagerLayoutInfo getLayoutInfo() {
            return this.$pagerState.getLayoutInfo();
        }
    }

    public static final SnapLayoutInfoProvider SnapLayoutInfoProvider(PagerState pagerState, PagerSnapDistance pagerSnapDistance, Function3 function3) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pagerState = pagerState;
        anonymousClass1.$calculateFinalSnappingBound = function3;
        anonymousClass1.$pagerSnapDistance = pagerSnapDistance;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float calculateFinalSnappingBound(androidx.compose.foundation.pager.PagerState r5, androidx.compose.ui.unit.LayoutDirection r6, float r7, float r8, float r9, float r10) {
        /*
            boolean r0 = isScrollingForward(r5, r8)
            androidx.compose.foundation.pager.PagerLayoutInfo r1 = r5.getLayoutInfo()
            androidx.compose.foundation.pager.PagerMeasureResult r1 = (androidx.compose.foundation.pager.PagerMeasureResult) r1
            androidx.compose.foundation.gestures.Orientation r1 = r1.getOrientation()
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r1 != r2) goto L13
            goto L1d
        L13:
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r6 != r1) goto L18
            goto L1d
        L18:
            if (r0 != 0) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            androidx.compose.foundation.pager.PagerLayoutInfo r6 = r5.getLayoutInfo()
            androidx.compose.foundation.pager.PagerMeasureResult r6 = (androidx.compose.foundation.pager.PagerMeasureResult) r6
            int r6 = r6.getPageSize()
            r1 = 0
            if (r6 != 0) goto L2c
            r2 = r1
            goto L32
        L2c:
            float r2 = dragGestureDelta(r5)
            float r6 = (float) r6
            float r2 = r2 / r6
        L32:
            int r6 = (int) r2
            float r6 = (float) r6
            float r6 = r2 - r6
            androidx.compose.ui.unit.Density r3 = r5.getDensity$foundation()
            int r8 = androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(r3, r8)
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r3 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion
            int r4 = r3.m346getClosestItembbeMdSM()
            if (r8 != r4) goto L72
            float r6 = java.lang.Math.abs(r6)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L51
            if (r0 == 0) goto L70
            goto L71
        L51:
            float r6 = java.lang.Math.abs(r2)
            float r5 = r5.getPositionThresholdFraction$foundation()
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 < 0) goto L64
            if (r0 == 0) goto L71
            goto L70
        L64:
            float r5 = java.lang.Math.abs(r9)
            float r6 = java.lang.Math.abs(r10)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L71
        L70:
            return r9
        L71:
            return r10
        L72:
            int r5 = r3.m347getNextItembbeMdSM()
            if (r8 != r5) goto L79
            return r10
        L79:
            int r5 = r3.m348getPreviousItembbeMdSM()
            if (r8 != r5) goto L80
            return r9
        L80:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt.calculateFinalSnappingBound(androidx.compose.foundation.pager.PagerState, androidx.compose.ui.unit.LayoutDirection, float, float, float, float):float");
    }

    public static final float dragGestureDelta(PagerState pagerState) {
        return ((PagerMeasureResult) pagerState.getLayoutInfo()).getOrientation() == Orientation.Horizontal ? Float.intBitsToFloat((int) (pagerState.m617getUpDownDifferenceF1C5BW0$foundation() >> 32)) : Float.intBitsToFloat((int) (pagerState.m617getUpDownDifferenceF1C5BW0$foundation() & 4294967295L));
    }

    public static final boolean isScrollingForward(PagerState pagerState, float f) {
        boolean reverseLayout = ((PagerMeasureResult) pagerState.getLayoutInfo()).getReverseLayout();
        boolean z = (pagerState.isNotGestureAction$foundation() ? -f : dragGestureDelta(pagerState)) > 0.0f;
        return (z && reverseLayout) || !(z || reverseLayout);
    }
}
