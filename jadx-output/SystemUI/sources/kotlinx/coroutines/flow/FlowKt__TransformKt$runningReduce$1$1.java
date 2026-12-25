package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlowKt__TransformKt$runningReduce$1$1 implements FlowCollector {
    public /* synthetic */ Ref$ObjectRef $accumulator;
    public /* synthetic */ Function3 $operation;
    public /* synthetic */ FlowCollector $this_flow;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r8.emit(r9, r1) == r2) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = r8.$accumulator
            boolean r1 = r10 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1$emit$1
            if (r1 == 0) goto L15
            r1 = r10
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1$emit$1 r1 = (kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1$emit$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1$emit$1 r1 = new kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1$emit$1
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L3f
            if (r3 == r6) goto L35
            if (r3 != r5) goto L2f
            kotlin.ResultKt.throwOnFailure(r10)
            goto L78
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r4
        L35:
            java.lang.Object r9 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref$ObjectRef) r9
            java.lang.Object r3 = r1.L$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L61
        L3f:
            kotlin.ResultKt.throwOnFailure(r10)
            T r10 = r0.element
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL
            if (r10 != r3) goto L4c
            r10 = r9
            r3 = r10
        L4a:
            r9 = r0
            goto L61
        L4c:
            kotlin.jvm.functions.Function3 r3 = r8.$operation
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r1.L$0 = r7
            r1.L$1 = r0
            r1.label = r6
            java.lang.Object r10 = r3.invoke(r10, r9, r1)
            if (r10 != r2) goto L5f
            goto L77
        L5f:
            r3 = r9
            goto L4a
        L61:
            r9.element = r10
            kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_flow
            T r9 = r0.element
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r1.L$0 = r10
            r1.L$1 = r4
            r1.label = r5
            java.lang.Object r8 = r8.emit(r9, r1)
            if (r8 != r2) goto L78
        L77:
            return r2
        L78:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
