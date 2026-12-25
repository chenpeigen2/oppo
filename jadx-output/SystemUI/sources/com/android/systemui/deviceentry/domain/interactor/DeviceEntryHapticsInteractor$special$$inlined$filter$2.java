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
public final class DeviceEntryHapticsInteractor$special$$inlined$filter$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ DeviceEntryHapticsInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DeviceEntryHapticsInteractor this$0;

        /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor r0 = r10.this$0
                boolean r1 = r12 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r12
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2$2$1 r1 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2$2$1 r1 = new com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2$2$1
                r1.<init>(r12)
            L1a:
                java.lang.Object r12 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L34
                java.lang.Object r10 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r1.L$1
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2$2$1 r10 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2.AnonymousClass2.AnonymousClass1) r10
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lb3
            L34:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                r10 = 0
                return r10
            L3b:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r10 = r10.$this_unsafeFlow
                r12 = r11
                kotlin.Triple r12 = (kotlin.Triple) r12
                java.lang.Object r3 = r12.component1()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                java.lang.Object r5 = r12.component2()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                java.lang.Object r12 = r12.component3()
                java.lang.Number r12 = (java.lang.Number) r12
                long r6 = r12.longValue()
                r12 = 0
                if (r5 != 0) goto L7a
                com.android.systemui.util.time.SystemClock r5 = com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor.access$getSystemClock$p(r0)
                com.android.systemui.util.time.SystemClockImpl r5 = (com.android.systemui.util.time.SystemClockImpl) r5
                r5.getClass()
                long r8 = android.os.SystemClock.uptimeMillis()
                long r8 = r8 - r6
                long r5 = r0.recentPowerButtonPressThresholdMs
                int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r5 <= 0) goto L7a
                r5 = r4
                goto L7b
            L7a:
                r5 = r12
            L7b:
                if (r3 == 0) goto L82
                if (r5 == 0) goto L80
                goto L82
            L80:
                r3 = r12
                goto L83
            L82:
                r3 = r4
            L83:
                if (r3 != 0) goto L8e
                com.android.keyguard.logging.BiometricUnlockLogger r0 = com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor.access$getLogger$p(r0)
                java.lang.String r5 = "Skip success haptic. Recent power button press or button is down."
                r0.d(r5)
            L8e:
                if (r3 == 0) goto Lb3
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$2 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$3 = r0
                r1.I$0 = r12
                r1.label = r4
                java.lang.Object r10 = r10.emit(r11, r1)
                if (r10 != r2) goto Lb3
                return r2
            Lb3:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor$special$$inlined$filter$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DeviceEntryHapticsInteractor$special$$inlined$filter$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                DeviceEntryHapticsInteractor deviceEntryHapticsInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = deviceEntryHapticsInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                DeviceEntryHapticsInteractor deviceEntryHapticsInteractor2 = this.this$0;
                DeviceEntryHapticsInteractor$special$$inlined$filter$4$2 deviceEntryHapticsInteractor$special$$inlined$filter$4$2 = new DeviceEntryHapticsInteractor$special$$inlined$filter$4$2();
                deviceEntryHapticsInteractor$special$$inlined$filter$4$2.$this_unsafeFlow = flowCollector;
                deviceEntryHapticsInteractor$special$$inlined$filter$4$2.this$0 = deviceEntryHapticsInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(deviceEntryHapticsInteractor$special$$inlined$filter$4$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
