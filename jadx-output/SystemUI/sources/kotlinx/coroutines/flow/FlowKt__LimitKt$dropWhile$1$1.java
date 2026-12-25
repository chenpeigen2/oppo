package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlowKt__LimitKt$dropWhile$1$1 implements FlowCollector {
    public /* synthetic */ Ref$BooleanRef $matched;
    public /* synthetic */ Function2 $predicate;
    public /* synthetic */ FlowCollector $this_flow;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r0.emit(r9, r2) == r3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (r0.emit(r9, r2) == r3) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            kotlinx.coroutines.flow.FlowCollector r0 = r8.$this_flow
            kotlin.jvm.internal.Ref$BooleanRef r1 = r8.$matched
            boolean r2 = r10 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            if (r2 == 0) goto L17
            r2 = r10
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r2 = (kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r2 = new kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            r2.<init>(r8, r10)
        L1c:
            java.lang.Object r10 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 3
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L44
            if (r4 == r7) goto L40
            if (r4 == r6) goto L3a
            if (r4 != r5) goto L33
            kotlin.ResultKt.throwOnFailure(r10)
            goto L83
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L3a:
            java.lang.Object r9 = r2.L$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6a
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5a
        L44:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r1.element
            if (r10 == 0) goto L5d
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r2.L$0 = r8
            r2.label = r7
            java.lang.Object r8 = r0.emit(r9, r2)
            if (r8 != r3) goto L5a
            goto L82
        L5a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L5d:
            kotlin.jvm.functions.Function2 r8 = r8.$predicate
            r2.L$0 = r9
            r2.label = r6
            java.lang.Object r10 = r8.invoke(r9, r2)
            if (r10 != r3) goto L6a
            goto L82
        L6a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r8 = r10.booleanValue()
            if (r8 != 0) goto L86
            r1.element = r7
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r2.L$0 = r8
            r2.label = r5
            java.lang.Object r8 = r0.emit(r9, r2)
            if (r8 != r3) goto L83
        L82:
            return r3
        L83:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L86:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
