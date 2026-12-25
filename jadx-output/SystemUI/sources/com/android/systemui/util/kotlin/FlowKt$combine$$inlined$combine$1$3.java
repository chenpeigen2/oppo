package com.android.systemui.util.kotlin;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlowKt$combine$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function7 $transform$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt$combine$$inlined$combine$1$3(Continuation continuation, Function7 function7) {
        super(3, continuation);
        this.$transform$inlined = function7;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlowKt$combine$$inlined$combine$1$3 flowKt$combine$$inlined$combine$1$3 = new FlowKt$combine$$inlined$combine$1$3((Continuation) obj3, this.$transform$inlined);
        flowKt$combine$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        flowKt$combine$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return flowKt$combine$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0088, code lost:
    
        if (r3.emit(r15, r13) == r2) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r14.L$1
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r14.label
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L33
            if (r3 == r6) goto L22
            if (r3 != r5) goto L1c
            kotlin.ResultKt.throwOnFailure(r15)
            goto L8b
        L1c:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
            return r4
        L22:
            java.lang.Object r3 = r14.L$4
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.lang.Object r3 = r14.L$3
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r3 = r14.L$2
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r15)
            r13 = r14
            goto L70
        L33:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r6
            kotlin.jvm.functions.Function7 r6 = r14.$transform$inlined
            r3 = 0
            r7 = r1[r3]
            r8 = r1[r15]
            r9 = r1[r5]
            r10 = 3
            r10 = r1[r10]
            r11 = 4
            r11 = r1[r11]
            r12 = 5
            r12 = r1[r12]
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r14.L$0 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r14.L$1 = r13
            r14.L$2 = r0
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r14.L$3 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r14.L$4 = r13
            r14.I$0 = r3
            r14.label = r15
            r13 = r14
            java.lang.Object r15 = r6.invoke(r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r2) goto L6f
            goto L8a
        L6f:
            r3 = r0
        L70:
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r13.L$0 = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r13.L$1 = r14
            r13.L$2 = r4
            r13.L$3 = r4
            r13.L$4 = r4
            r13.label = r5
            java.lang.Object r14 = r3.emit(r15, r13)
            if (r14 != r2) goto L8b
        L8a:
            return r2
        L8b:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$combine$$inlined$combine$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
