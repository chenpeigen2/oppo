package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PagerStateKt {
    public static final float DefaultPositionThreshold = Dp.m4514constructorimpl(56.0f);
    private static final PagerMeasureResult EmptyLayoutInfo;
    private static final PagerStateKt$UnitDensity$1 UnitDensity;

    static {
        PagerStateKt$UnitDensity$1 pagerStateKt$UnitDensity$1 = new PagerStateKt$UnitDensity$1();
        VarHandle.storeStoreFence();
        UnitDensity = pagerStateKt$UnitDensity$1;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Orientation orientation = Orientation.Horizontal;
        SnapPosition.Start start = SnapPosition.Start.INSTANCE;
        PagerStateKt$EmptyLayoutInfo$1 pagerStateKt$EmptyLayoutInfo$1 = new PagerStateKt$EmptyLayoutInfo$1();
        pagerStateKt$EmptyLayoutInfo$1.alignmentLines = MapsKt__MapsKt.emptyMap();
        VarHandle.storeStoreFence();
        EmptyLayoutInfo = new PagerMeasureResult(listEmptyList, 0, 0, 0, orientation, 0, 0, 0, start, pagerStateKt$EmptyLayoutInfo$1, CoroutineScopeKt.CoroutineScope(EmptyCoroutineContext.INSTANCE), pagerStateKt$UnitDensity$1, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
    }

    public static final PagerState PagerState(int i, float f, Function0 function0) {
        return new DefaultPagerState(i, f, function0);
    }

    public static final Object animateToNextPage(PagerState pagerState, Continuation continuation) {
        Object objAnimateScrollToPage$default;
        return (pagerState.getCurrentPage() + 1 >= pagerState.getPageCount() || (objAnimateScrollToPage$default = PagerState.animateScrollToPage$default(pagerState, pagerState.getCurrentPage() + 1, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objAnimateScrollToPage$default;
    }

    public static final Object animateToPreviousPage(PagerState pagerState, Continuation continuation) {
        Object objAnimateScrollToPage$default;
        return (pagerState.getCurrentPage() + (-1) < 0 || (objAnimateScrollToPage$default = PagerState.animateScrollToPage$default(pagerState, pagerState.getCurrentPage() + (-1), continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objAnimateScrollToPage$default;
    }

    public static final long calculateNewMaxScrollOffset(PagerLayoutInfo pagerLayoutInfo, int i) {
        PagerMeasureResult pagerMeasureResult = (PagerMeasureResult) pagerLayoutInfo;
        long pageSize = (((i * (pagerMeasureResult.getPageSize() + pagerMeasureResult.getPageSpacing())) + pagerMeasureResult.getBeforeContentPadding()) + pagerMeasureResult.getAfterContentPadding()) - pagerMeasureResult.getPageSpacing();
        int iMo609getViewportSizeYbymL2g = (int) (pagerMeasureResult.getOrientation() == Orientation.Horizontal ? pagerMeasureResult.mo609getViewportSizeYbymL2g() >> 32 : pagerMeasureResult.mo609getViewportSizeYbymL2g() & 4294967295L);
        long jCoerceIn = pageSize - (iMo609getViewportSizeYbymL2g - RangesKt___RangesKt.coerceIn(pagerMeasureResult.getSnapPosition().position(iMo609getViewportSizeYbymL2g, pagerMeasureResult.getPageSize(), pagerMeasureResult.getBeforeContentPadding(), pagerMeasureResult.getAfterContentPadding(), i - 1, i), 0, iMo609getViewportSizeYbymL2g));
        if (jCoerceIn < 0) {
            return 0L;
        }
        return jCoerceIn;
    }

    public static final float getDefaultPositionThreshold() {
        return DefaultPositionThreshold;
    }

    public static final PagerMeasureResult getEmptyLayoutInfo() {
        return EmptyLayoutInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.pager.PagerState rememberPagerState(int r6, float r7, kotlin.jvm.functions.Function0 r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            r0 = r11 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r6 = r1
        L6:
            r11 = r11 & 2
            if (r11 == 0) goto Lb
            r7 = 0
        Lb:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L1a
            r11 = -1
            java.lang.String r0 = "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:93)"
            r2 = -1210768637(0xffffffffb7d52303, float:-2.5407882E-5)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r10, r11, r0)
        L1a:
            java.lang.Object[] r11 = new java.lang.Object[r1]
            androidx.compose.foundation.pager.DefaultPagerState$Companion r0 = androidx.compose.foundation.pager.DefaultPagerState.Companion
            androidx.compose.runtime.saveable.Saver r0 = r0.getSaver()
            r2 = r10 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 1
            if (r2 <= r3) goto L30
            boolean r2 = r9.changed(r6)
            if (r2 != 0) goto L34
        L30:
            r2 = r10 & 6
            if (r2 != r3) goto L36
        L34:
            r2 = r4
            goto L37
        L36:
            r2 = r1
        L37:
            r3 = r10 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L45
            boolean r3 = r9.changed(r7)
            if (r3 != 0) goto L49
        L45:
            r3 = r10 & 48
            if (r3 != r5) goto L4b
        L49:
            r3 = r4
            goto L4c
        L4b:
            r3 = r1
        L4c:
            r2 = r2 | r3
            r3 = r10 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 <= r5) goto L5b
            boolean r3 = r9.changed(r8)
            if (r3 != 0) goto L61
        L5b:
            r10 = r10 & 384(0x180, float:5.38E-43)
            if (r10 != r5) goto L60
            goto L61
        L60:
            r4 = r1
        L61:
            r10 = r2 | r4
            java.lang.Object r2 = r9.rememberedValue()
            if (r10 != 0) goto L71
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r2 != r10) goto L82
        L71:
            androidx.compose.foundation.pager.PagerStateKt$$ExternalSyntheticLambda0 r2 = new androidx.compose.foundation.pager.PagerStateKt$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r6
            r2.f$1 = r7
            r2.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r2)
        L82:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r11, r0, r2, r9, r1)
            androidx.compose.foundation.pager.DefaultPagerState r6 = (androidx.compose.foundation.pager.DefaultPagerState) r6
            androidx.compose.runtime.MutableState r7 = r6.getPageCountState()
            r7.setValue(r8)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L9a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerStateKt.rememberPagerState(int, float, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.pager.PagerState");
    }
}
