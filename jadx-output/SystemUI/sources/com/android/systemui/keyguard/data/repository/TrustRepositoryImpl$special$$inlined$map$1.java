package com.android.systemui.keyguard.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TrustRepositoryImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ TrustRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ TrustRepositoryImpl this$0;

        /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1$2$1 r5 = (com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L86
            L31:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                r2 = r6
                kotlin.Pair r2 = (kotlin.Pair) r2
                com.android.systemui.keyguard.data.repository.TrustRepositoryImpl r5 = r5.this$0
                java.util.Map r5 = com.android.systemui.keyguard.data.repository.TrustRepositoryImpl.access$getActiveUnlockRunningForUser$p(r5)
                java.lang.Object r2 = r2.getSecond()
                android.content.pm.UserInfo r2 = (android.content.pm.UserInfo) r2
                int r2 = r2.id
                java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
                java.lang.Object r5 = r5.get(r2)
                com.android.systemui.keyguard.shared.model.ActiveUnlockModel r5 = (com.android.systemui.keyguard.shared.model.ActiveUnlockModel) r5
                r2 = 0
                if (r5 == 0) goto L5e
                boolean r5 = r5.isRunning
                goto L5f
            L5e:
                r5 = r2
            L5f:
                java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r4
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r6
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r5 = r7.emit(r5, r0)
                if (r5 != r1) goto L86
                return r1
            L86:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ TrustRepositoryImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                TrustRepositoryImpl trustRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = trustRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                TrustRepositoryImpl trustRepositoryImpl2 = this.this$0;
                TrustRepositoryImpl$special$$inlined$map$2$2 trustRepositoryImpl$special$$inlined$map$2$2 = new TrustRepositoryImpl$special$$inlined$map$2$2();
                trustRepositoryImpl$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                trustRepositoryImpl$special$$inlined$map$2$2.this$0 = trustRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(trustRepositoryImpl$special$$inlined$map$2$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow flow3 = this.$this_unsafeTransform$inlined;
                TrustRepositoryImpl trustRepositoryImpl3 = this.this$0;
                TrustRepositoryImpl$special$$inlined$map$3$2 trustRepositoryImpl$special$$inlined$map$3$2 = new TrustRepositoryImpl$special$$inlined$map$3$2();
                trustRepositoryImpl$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                trustRepositoryImpl$special$$inlined$map$3$2.this$0 = trustRepositoryImpl3;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow3.collect(trustRepositoryImpl$special$$inlined$map$3$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow4 = this.$this_unsafeTransform$inlined;
                TrustRepositoryImpl trustRepositoryImpl4 = this.this$0;
                TrustRepositoryImpl$special$$inlined$map$5$2 trustRepositoryImpl$special$$inlined$map$5$2 = new TrustRepositoryImpl$special$$inlined$map$5$2();
                trustRepositoryImpl$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                trustRepositoryImpl$special$$inlined$map$5$2.this$0 = trustRepositoryImpl4;
                VarHandle.storeStoreFence();
                Object objCollect4 = flow4.collect(trustRepositoryImpl$special$$inlined$map$5$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
