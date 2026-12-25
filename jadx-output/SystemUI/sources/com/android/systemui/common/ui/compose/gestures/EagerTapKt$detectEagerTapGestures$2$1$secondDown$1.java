package com.android.systemui.common.ui.compose.gestures;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EagerTapKt$detectEagerTapGestures$2$1$secondDown$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ PointerInputChange $upOrCancel;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EagerTapKt$detectEagerTapGestures$2$1$secondDown$1(PointerInputChange pointerInputChange, Continuation continuation) {
        super(2, continuation);
        this.$upOrCancel = pointerInputChange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EagerTapKt$detectEagerTapGestures$2$1$secondDown$1 eagerTapKt$detectEagerTapGestures$2$1$secondDown$1 = new EagerTapKt$detectEagerTapGestures$2$1$secondDown$1(this.$upOrCancel, continuation);
        eagerTapKt$detectEagerTapGestures$2$1$secondDown$1.L$0 = obj;
        return eagerTapKt$detectEagerTapGestures$2$1$secondDown$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EagerTapKt$detectEagerTapGestures$2$1$secondDown$1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0045 -> B:12:0x0048). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L20
            if (r2 != r4) goto L1a
            long r5 = r9.J$0
            java.lang.Object r2 = r9.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L48
        L1a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.ui.input.pointer.PointerInputChange r10 = r9.$upOrCancel
            long r5 = r10.getUptimeMillis()
            androidx.compose.ui.platform.ViewConfiguration r10 = r0.getViewConfiguration()
            long r7 = r10.getDoubleTapMinTimeMillis()
            long r7 = r7 + r5
            r10 = r3
            r5 = r7
        L34:
            r9.L$0 = r0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$1 = r10
            r9.J$0 = r5
            r9.label = r4
            r10 = 3
            java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r3, r9, r10)
            if (r10 != r1) goto L48
            return r1
        L48:
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            long r7 = r10.getUptimeMillis()
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 < 0) goto L34
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.compose.gestures.EagerTapKt$detectEagerTapGestures$2$1$secondDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
