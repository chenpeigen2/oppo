package com.android.systemui.keyguard.data.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardClockRepositoryImpl$special$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ KeyguardClockRepositoryImpl this$0;

    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardClockRepositoryImpl$special$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ce, code lost:
    
        if (r9.emit(r10, r1) == r2) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl r0 = r8.this$0
            boolean r1 = r10 instanceof com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r10
            com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2$1 r1 = (com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2$1 r1 = new com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2$1
            r1.<init>(r10)
        L1a:
            java.lang.Object r10 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L5c
            if (r3 == r5) goto L3e
            if (r3 != r4) goto L38
            java.lang.Object r8 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
            java.lang.Object r8 = r1.L$1
            com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2$1 r8 = (com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto Ld1
        L38:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r6
        L3e:
            int r8 = r1.I$0
            java.lang.Object r9 = r1.L$6
            kotlin.Unit r9 = (kotlin.Unit) r9
            java.lang.Object r9 = r1.L$5
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            java.lang.Object r9 = r1.L$4
            kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
            java.lang.Object r0 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r3 = r1.L$2
            java.lang.Object r5 = r1.L$1
            com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2$1 r5 = (com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1) r5
            java.lang.Object r7 = r1.L$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto La8
        L5c:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
            r10 = r9
            kotlin.Unit r10 = (kotlin.Unit) r10
            kotlinx.coroutines.CoroutineDispatcher r3 = com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl.access$getBackgroundDispatcher$p(r0)
            com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$selectedClockSize$2$1 r7 = new com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$selectedClockSize$2$1
            r7.<init>(r0, r6)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r1.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r1.L$1 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r1.L$2 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r1.L$3 = r0
            r1.L$4 = r8
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r1.L$5 = r0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r1.L$6 = r10
            r10 = 0
            r1.I$0 = r10
            r1.I$1 = r10
            r1.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r7, r1)
            if (r0 != r2) goto La1
            goto Ld0
        La1:
            r3 = r9
            r7 = r3
            r5 = r1
            r9 = r8
            r8 = r10
            r10 = r0
            r0 = r9
        La8:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$0 = r7
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r1.L$1 = r5
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r1.L$2 = r3
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r1.L$3 = r0
            r1.L$4 = r6
            r1.L$5 = r6
            r1.L$6 = r6
            r1.I$0 = r8
            r1.label = r4
            java.lang.Object r8 = r9.emit(r10, r1)
            if (r8 != r2) goto Ld1
        Ld0:
            return r2
        Ld1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
