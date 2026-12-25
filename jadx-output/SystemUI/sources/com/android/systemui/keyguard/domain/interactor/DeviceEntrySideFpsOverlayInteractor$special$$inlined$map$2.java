package com.android.systemui.keyguard.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ DeviceEntrySideFpsOverlayInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DeviceEntrySideFpsOverlayInteractor this$0;

        /* renamed from: com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x008b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor r0 = r5.this$0
                boolean r1 = r7 instanceof com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r7
                com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2$2$1 r1 = (com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2$2$1 r1 = new com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2$2$1
                r1.<init>(r7)
            L1a:
                java.lang.Object r7 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3a
                if (r3 != r4) goto L33
                java.lang.Object r5 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r1.L$1
                com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2$2$1 r5 = (com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L8c
            L33:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L3a:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                r7 = r6
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                r3 = 0
                if (r7 == 0) goto L64
                com.android.keyguard.KeyguardUpdateMonitor r7 = com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor.access$getKeyguardUpdateMonitor$p(r0)
                boolean r7 = r7.isFingerprintDetectionRunning()
                if (r7 == 0) goto L64
                com.android.keyguard.KeyguardUpdateMonitor r7 = com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor.access$getKeyguardUpdateMonitor$p(r0)
                r7.getClass()
                android.hardware.biometrics.BiometricSourceType r0 = android.hardware.biometrics.BiometricSourceType.FINGERPRINT
                boolean r7 = r7.isUnlockingWithBiometricAllowed(r0)
                if (r7 == 0) goto L64
                r7 = r4
                goto L65
            L64:
                r7 = r3
            L65:
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r1.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r1.L$3 = r6
                r1.I$0 = r3
                r1.label = r4
                java.lang.Object r5 = r5.emit(r7, r1)
                if (r5 != r2) goto L8c
                return r2
            L8c:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                DeviceEntrySideFpsOverlayInteractor deviceEntrySideFpsOverlayInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = deviceEntrySideFpsOverlayInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow = this.$this_unsafeTransform$inlined;
                DeviceEntrySideFpsOverlayInteractor deviceEntrySideFpsOverlayInteractor2 = this.this$0;
                DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2 deviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2 = new DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2();
                deviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                deviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2.this$0 = deviceEntrySideFpsOverlayInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(deviceEntrySideFpsOverlayInteractor$special$$inlined$map$3$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
