package com.android.systemui.deviceentry.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricMessageInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r7 instanceof com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1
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
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1$2$1 r5 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L87
            L31:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L38:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                r7 = r6
                kotlin.Pair r7 = (kotlin.Pair) r7
                java.lang.Object r7 = r7.component1()
                com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus r7 = (com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus) r7
                int r2 = r7.msgId
                r4 = 7
                if (r2 == r4) goto L5a
                r4 = 9
                if (r2 != r4) goto L50
                goto L5a
            L50:
                com.android.systemui.deviceentry.shared.model.FingerprintMessage r2 = new com.android.systemui.deviceentry.shared.model.FingerprintMessage
                java.lang.String r7 = r7.getMsg()
                r2.<init>(r7)
                goto L63
            L5a:
                com.android.systemui.deviceentry.shared.model.FingerprintLockoutMessage r2 = new com.android.systemui.deviceentry.shared.model.FingerprintLockoutMessage
                java.lang.String r7 = r7.getMsg()
                r2.<init>(r7)
            L63:
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r7
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r5 = r5.emit(r2, r0)
                if (r5 != r1) goto L87
                return r1
            L87:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ BiometricMessageInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$1 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = biometricMessageInteractor$special$$inlined$filter$1.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$12 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$filter$4$2 biometricMessageInteractor$special$$inlined$filter$4$2 = new BiometricMessageInteractor$special$$inlined$filter$4$2();
                biometricMessageInteractor$special$$inlined$filter$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = biometricMessageInteractor$special$$inlined$filter$12.collect(biometricMessageInteractor$special$$inlined$filter$4$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$13 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$map$2$2 biometricMessageInteractor$special$$inlined$map$2$2 = new BiometricMessageInteractor$special$$inlined$map$2$2();
                biometricMessageInteractor$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = biometricMessageInteractor$special$$inlined$filter$13.collect(biometricMessageInteractor$special$$inlined$map$2$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$14 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$map$5$2 biometricMessageInteractor$special$$inlined$map$5$2 = new BiometricMessageInteractor$special$$inlined$map$5$2();
                biometricMessageInteractor$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = biometricMessageInteractor$special$$inlined$filter$14.collect(biometricMessageInteractor$special$$inlined$map$5$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
