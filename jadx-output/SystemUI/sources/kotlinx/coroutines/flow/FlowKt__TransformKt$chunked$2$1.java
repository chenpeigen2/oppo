package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlowKt__TransformKt$chunked$2$1 implements FlowCollector {
    public /* synthetic */ Ref$ObjectRef $result;
    public /* synthetic */ int $size;
    public /* synthetic */ FlowCollector $this_flow;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.util.ArrayList] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            int r0 = r7.$size
            kotlin.jvm.internal.Ref$ObjectRef r1 = r7.$result
            boolean r2 = r9 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1$emit$1
            if (r2 == 0) goto L17
            r2 = r9
            kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1$emit$1 r2 = (kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1$emit$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1$emit$1 r2 = new kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1$emit$1
            r2.<init>(r7, r9)
        L1c:
            java.lang.Object r9 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L38
            if (r4 != r6) goto L32
            java.lang.Object r7 = r2.L$1
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L68
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r5
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            T r9 = r1.element
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            if (r9 != 0) goto L48
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>(r0)
            r1.element = r9
        L48:
            r9.add(r8)
            int r4 = r9.size()
            if (r4 != r0) goto L6a
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_flow
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r2.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r2.L$1 = r8
            r2.label = r6
            java.lang.Object r7 = r7.emit(r9, r2)
            if (r7 != r3) goto L68
            return r3
        L68:
            r1.element = r5
        L6a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
