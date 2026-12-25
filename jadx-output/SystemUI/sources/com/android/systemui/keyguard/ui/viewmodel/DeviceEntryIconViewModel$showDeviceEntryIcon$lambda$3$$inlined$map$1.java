package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L32
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1$2$1 r7 = (com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L9d
            L32:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L39:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                com.android.systemui.keyguard.shared.model.TransitionStep r9 = (com.android.systemui.keyguard.shared.model.TransitionStep) r9
                com.android.systemui.keyguard.shared.model.KeyguardState r2 = r9.getTo()
                com.android.systemui.keyguard.shared.model.KeyguardState r4 = com.android.systemui.keyguard.shared.model.KeyguardState.AOD
                r5 = 0
                if (r2 == r4) goto L55
                com.android.systemui.keyguard.shared.model.KeyguardState r2 = r9.getTo()
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.DOZING
                if (r2 != r6) goto L53
                goto L55
            L53:
                r2 = r5
                goto L56
            L55:
                r2 = r3
            L56:
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = r9.getFrom()
                if (r6 == r4) goto L64
                com.android.systemui.keyguard.shared.model.KeyguardState r4 = r9.getFrom()
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.DOZING
                if (r4 != r6) goto L6e
            L64:
                com.android.systemui.keyguard.shared.model.KeyguardState r9 = r9.getTo()
                com.android.systemui.keyguard.shared.model.KeyguardState r4 = com.android.systemui.keyguard.shared.model.KeyguardState.UNDEFINED
                if (r9 != r4) goto L6e
                r9 = r3
                goto L6f
            L6e:
                r9 = r5
            L6f:
                if (r2 != 0) goto L75
                if (r9 != 0) goto L75
                r9 = r3
                goto L76
            L75:
                r9 = r5
            L76:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r8
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r7 = r7.emit(r9, r0)
                if (r7 != r1) goto L9d
                return r1
            L9d:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                DeviceEntryIconViewModel$accessibilityDelegateHint$lambda$12$$inlined$map$1$2 deviceEntryIconViewModel$accessibilityDelegateHint$lambda$12$$inlined$map$1$2 = new DeviceEntryIconViewModel$accessibilityDelegateHint$lambda$12$$inlined$map$1$2();
                deviceEntryIconViewModel$accessibilityDelegateHint$lambda$12$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(deviceEntryIconViewModel$accessibilityDelegateHint$lambda$12$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
