package com.android.systemui.util.kotlin;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlowKt$combine$$inlined$combine$5$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function11 $transform$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt$combine$$inlined$combine$5$3(Continuation continuation, Function11 function11) {
        super(3, continuation);
        this.$transform$inlined = function11;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlowKt$combine$$inlined$combine$5$3 flowKt$combine$$inlined$combine$5$3 = new FlowKt$combine$$inlined$combine$5$3((Continuation) obj3, this.$transform$inlined);
        flowKt$combine$$inlined$combine$5$3.L$0 = (FlowCollector) obj;
        flowKt$combine$$inlined$combine$5$3.L$1 = (Object[]) obj2;
        return flowKt$combine$$inlined$combine$5$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00aa, code lost:
    
        if (r6.emit(r4, r21) == r3) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            java.lang.Object r1 = r0.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            java.lang.Object r2 = r0.L$1
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r0.label
            r5 = 0
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L37
            if (r4 == r7) goto L24
            if (r4 != r6) goto L1e
            kotlin.ResultKt.throwOnFailure(r22)
            goto Lad
        L1e:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r5
        L24:
            java.lang.Object r4 = r0.L$4
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object r4 = r0.L$3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r4 = r0.L$2
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r22)
            r6 = r4
            r4 = r22
            goto L91
        L37:
            kotlin.ResultKt.throwOnFailure(r22)
            kotlin.jvm.functions.Function11 r4 = r0.$transform$inlined
            r8 = 0
            r10 = r2[r8]
            r11 = r2[r7]
            r12 = r2[r6]
            r9 = 3
            r13 = r2[r9]
            r9 = 4
            r14 = r2[r9]
            r9 = 5
            r15 = r2[r9]
            r9 = 6
            r16 = r2[r9]
            r9 = 7
            r17 = r2[r9]
            r9 = 8
            r18 = r2[r9]
            r9 = 9
            r9 = r2[r9]
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r6
            r0.L$2 = r1
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$3 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$4 = r6
            r0.I$0 = r8
            r0.label = r7
            androidx.compose.runtime.internal.ComposableLambdaImpl r4 = (androidx.compose.runtime.internal.ComposableLambdaImpl) r4
            r4.getClass()
            r19 = r9
            androidx.compose.runtime.Composer r19 = (androidx.compose.runtime.Composer) r19
            r6 = r0
            java.lang.Number r6 = (java.lang.Number) r6
            int r20 = r6.intValue()
            r9 = r4
            java.lang.Object r4 = r9.invoke(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            if (r4 != r3) goto L90
            goto Lac
        L90:
            r6 = r1
        L91:
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r0.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r1
            r0.L$2 = r5
            r0.L$3 = r5
            r0.L$4 = r5
            r1 = 2
            r0.label = r1
            java.lang.Object r0 = r6.emit(r4, r0)
            if (r0 != r3) goto Lad
        Lac:
            return r3
        Lad:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$combine$$inlined$combine$5$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
