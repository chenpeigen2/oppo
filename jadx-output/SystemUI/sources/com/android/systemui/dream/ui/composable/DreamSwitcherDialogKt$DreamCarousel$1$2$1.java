package com.android.systemui.dream.ui.composable;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DreamSwitcherDialogKt$DreamCarousel$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $cardWidthPx;
    final /* synthetic */ LazyListState $lazyListState;
    final /* synthetic */ int $selectedIndex;
    int I$0;
    int I$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamSwitcherDialogKt$DreamCarousel$1$2$1(int i, LazyListState lazyListState, float f, Continuation continuation) {
        super(2, continuation);
        this.$selectedIndex = i;
        this.$lazyListState = lazyListState;
        this.$cardWidthPx = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DreamSwitcherDialogKt$DreamCarousel$1$2$1(this.$selectedIndex, this.$lazyListState, this.$cardWidthPx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamSwitcherDialogKt$DreamCarousel$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (r1.animateScrollToItem(r3, 0, r6) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r6.$lazyListState.animateScrollToItem(r6.$selectedIndex, -r1, r6) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1a
            if (r1 == r2) goto L16
            if (r1 != r3) goto Lf
            goto L16
        Lf:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L16:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            int r7 = r6.$selectedIndex
            r1 = -1
            if (r7 != r1) goto L25
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L25:
            androidx.compose.foundation.lazy.LazyListState r7 = r6.$lazyListState
            androidx.compose.foundation.lazy.LazyListLayoutInfo r7 = r7.getLayoutInfo()
            androidx.compose.foundation.lazy.LazyListMeasureResult r7 = (androidx.compose.foundation.lazy.LazyListMeasureResult) r7
            long r4 = r7.mo545getViewportSizeYbymL2g()
            r7 = 32
            long r4 = r4 >> r7
            int r7 = (int) r4
            if (r7 != 0) goto L47
            androidx.compose.foundation.lazy.LazyListState r1 = r6.$lazyListState
            int r3 = r6.$selectedIndex
            r6.I$0 = r7
            r6.label = r2
            r7 = 0
            java.lang.Object r6 = r1.animateScrollToItem(r3, r7, r6)
            if (r6 != r0) goto L63
            goto L62
        L47:
            int r1 = r7 / 2
            float r1 = (float) r1
            float r2 = r6.$cardWidthPx
            r4 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r4
            float r1 = r1 - r2
            int r1 = (int) r1
            androidx.compose.foundation.lazy.LazyListState r2 = r6.$lazyListState
            int r4 = r6.$selectedIndex
            int r5 = -r1
            r6.I$0 = r7
            r6.I$1 = r1
            r6.label = r3
            java.lang.Object r6 = r2.animateScrollToItem(r4, r5, r6)
            if (r6 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt$DreamCarousel$1$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
