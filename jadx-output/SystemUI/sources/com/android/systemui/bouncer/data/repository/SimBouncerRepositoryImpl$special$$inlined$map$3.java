package com.android.systemui.bouncer.data.repository;

import android.telephony.euicc.EuiccManager;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SimBouncerRepositoryImpl$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SimBouncerRepositoryImpl this$0;

        /* renamed from: com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00c7, code lost:
        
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
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl r0 = r8.this$0
                boolean r1 = r10 instanceof com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r10
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r1 = (com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r1 = new com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1
                r1.<init>(r10)
            L1a:
                java.lang.Object r10 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 2
                r5 = 1
                r6 = 0
                if (r3 == 0) goto L58
                if (r3 == r5) goto L3e
                if (r3 != r4) goto L38
                java.lang.Object r8 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r1.L$1
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r8 = (com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lca
            L38:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r6
            L3e:
                int r8 = r1.I$0
                java.lang.Object r9 = r1.L$5
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r9 = r1.L$4
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r0 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r3 = r1.L$2
                java.lang.Object r5 = r1.L$1
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r5 = (com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r5
                java.lang.Object r7 = r1.L$0
                kotlin.ResultKt.throwOnFailure(r10)
                goto La3
            L58:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                r10 = r9
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                kotlinx.coroutines.CoroutineDispatcher r3 = com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl.access$getBackgroundDispatcher$p(r0)
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$activeSubscriptionInfo$1$1 r7 = new com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$activeSubscriptionInfo$1$1
                r7.<init>(r0, r10, r6)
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
                r0 = 0
                r1.I$0 = r0
                r1.I$1 = r10
                r1.I$2 = r0
                r1.label = r5
                java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r3, r7, r1)
                if (r10 != r2) goto L9d
                goto Lc9
            L9d:
                r3 = r9
                r7 = r3
                r5 = r1
                r9 = r8
                r8 = r0
                r0 = r9
            La3:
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
                r1.I$0 = r8
                r1.label = r4
                java.lang.Object r8 = r9.emit(r10, r1)
                if (r8 != r2) goto Lca
            Lc9:
                return r2
            Lca:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ SimBouncerRepositoryImpl$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = this.$this_unsafeTransform$inlined;
                SimBouncerRepositoryImpl simBouncerRepositoryImpl = (SimBouncerRepositoryImpl) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = simBouncerRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow2 = this.$this_unsafeTransform$inlined;
                EuiccManager euiccManager = (EuiccManager) this.this$0;
                SimBouncerRepositoryImpl$special$$inlined$map$4$2 simBouncerRepositoryImpl$special$$inlined$map$4$2 = new SimBouncerRepositoryImpl$special$$inlined$map$4$2();
                simBouncerRepositoryImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                simBouncerRepositoryImpl$special$$inlined$map$4$2.$euiccManager$inlined = euiccManager;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(simBouncerRepositoryImpl$special$$inlined$map$4$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
