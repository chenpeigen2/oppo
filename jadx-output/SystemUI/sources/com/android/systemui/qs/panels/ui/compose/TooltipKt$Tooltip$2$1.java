package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.State;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class TooltipKt$Tooltip$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $isHovered$delegate;
    final /* synthetic */ TooltipState $tooltipState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$Tooltip$2$1(TooltipState tooltipState, State state, Continuation continuation) {
        super(2, continuation);
        this.$tooltipState = tooltipState;
        this.$isHovered$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TooltipKt$Tooltip$2$1(this.$tooltipState, this.$isHovered$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TooltipKt$Tooltip$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r6.show(androidx.compose.foundation.MutatePriority.Default, r5) != r0) goto L19;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L39
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.runtime.State r6 = r5.$isHovered$delegate
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L46
            r5.label = r3
            r3 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r6 != r0) goto L39
            goto L45
        L39:
            androidx.compose.material3.TooltipState r6 = r5.$tooltipState
            r5.label = r2
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r5 = r6.show(r1, r5)
            if (r5 != r0) goto L4b
        L45:
            return r0
        L46:
            androidx.compose.material3.TooltipState r5 = r5.$tooltipState
            r5.dismiss()
        L4b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.TooltipKt$Tooltip$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
