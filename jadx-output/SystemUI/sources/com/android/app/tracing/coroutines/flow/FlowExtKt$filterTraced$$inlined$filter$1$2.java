package com.android.app.tracing.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FlowExtKt$filterTraced$$inlined$filter$1$2 implements FlowCollector {
    public /* synthetic */ Function2 $predicate$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowExtKt$filterTraced$$inlined$filter$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x009f, code lost:
    
        if (r7.emit(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2$1 r0 = (com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2$1 r0 = new com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2$1 r6 = (com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto La2
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3c:
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r2 = r0.L$2
            java.lang.Object r4 = r0.L$1
            com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2$1 r4 = (com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2.AnonymousClass1) r4
            java.lang.Object r5 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L77
        L4e:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
            kotlin.jvm.functions.Function2 r6 = r6.$predicate$inlined
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r2
            r0.L$2 = r7
            r0.L$3 = r8
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r6 = r6.invoke(r7, r0)
            if (r6 != r1) goto L71
            goto La1
        L71:
            r5 = r7
            r4 = r0
            r7 = r8
            r8 = r6
            r6 = r2
            r2 = r5
        L77:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto La2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$3 = r8
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r6 = r7.emit(r2, r0)
            if (r6 != r1) goto La2
        La1:
            return r1
        La2:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.flow.FlowExtKt$filterTraced$$inlined$filter$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
