package com.android.systemui.util.kotlin;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlowKt$combine$$inlined$combine$2$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function8 $transform$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt$combine$$inlined$combine$2$3(Continuation continuation, Function8 function8) {
        super(3, continuation);
        this.$transform$inlined = function8;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlowKt$combine$$inlined$combine$2$3 flowKt$combine$$inlined$combine$2$3 = new FlowKt$combine$$inlined$combine$2$3((Continuation) obj3, this.$transform$inlined);
        flowKt$combine$$inlined$combine$2$3.L$0 = (FlowCollector) obj;
        flowKt$combine$$inlined$combine$2$3.L$1 = (Object[]) obj2;
        return flowKt$combine$$inlined$combine$2$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0097, code lost:
    
        if (r1.emit(r0, r16) == r11) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r8 = r16
            java.lang.Object r0 = r8.L$0
            r9 = r0
            kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
            java.lang.Object r0 = r8.L$1
            r10 = r0
            java.lang.Object[] r10 = (java.lang.Object[]) r10
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r12 = 0
            r13 = 2
            r1 = 1
            if (r0 == 0) goto L39
            if (r0 == r1) goto L26
            if (r0 != r13) goto L20
            kotlin.ResultKt.throwOnFailure(r17)
            goto L9a
        L20:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r12
        L26:
            java.lang.Object r0 = r8.L$4
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object r0 = r8.L$3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r0 = r8.L$2
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r17)
            r1 = r0
            r0 = r17
            goto L7e
        L39:
            kotlin.ResultKt.throwOnFailure(r17)
            kotlin.jvm.functions.Function8 r0 = r8.$transform$inlined
            r2 = 0
            r3 = r10[r2]
            r4 = r10[r1]
            r5 = r3
            r3 = r10[r13]
            r6 = 3
            r6 = r10[r6]
            r7 = 4
            r7 = r10[r7]
            r14 = 5
            r14 = r10[r14]
            r15 = 6
            r15 = r10[r15]
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r8.L$1 = r13
            r8.L$2 = r9
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r8.L$3 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r8.L$4 = r13
            r8.I$0 = r2
            r8.label = r1
            r2 = r4
            r1 = r5
            r4 = r6
            r5 = r7
            r6 = r14
            r7 = r15
            java.lang.Object r0 = r0.invoke(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r11) goto L7d
            goto L99
        L7d:
            r1 = r9
        L7e:
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r8.L$1 = r2
            r8.L$2 = r12
            r8.L$3 = r12
            r8.L$4 = r12
            r2 = 2
            r8.label = r2
            java.lang.Object r0 = r1.emit(r0, r8)
            if (r0 != r11) goto L9a
        L99:
            return r11
        L9a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$combine$$inlined$combine$2$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
