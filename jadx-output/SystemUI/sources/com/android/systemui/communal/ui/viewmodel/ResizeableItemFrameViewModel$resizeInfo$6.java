package com.android.systemui.communal.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ResizeableItemFrameViewModel$resizeInfo$6 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ResizeableItemFrameViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResizeableItemFrameViewModel$resizeInfo$6(ResizeableItemFrameViewModel resizeableItemFrameViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = resizeableItemFrameViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ResizeableItemFrameViewModel$resizeInfo$6(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResizeableItemFrameViewModel$resizeInfo$6) create((ResizeInfo) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo(r6, r1, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L13:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L34
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r6 = r5.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState r6 = r6.getTopDragState()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r5.label = r4
            java.lang.Object r6 = androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo(r6, r1, r5)
            if (r6 != r0) goto L34
            goto L46
        L34:
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r6 = r5.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState r6 = r6.getBottomDragState()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r5.label = r3
            java.lang.Object r5 = androidx.compose.foundation.gestures.AnchoredDraggableKt.snapTo(r6, r1, r5)
            if (r5 != r0) goto L47
        L46:
            return r0
        L47:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$resizeInfo$6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
