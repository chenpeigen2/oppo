package com.android.settingslib.bluetooth.devicesettings.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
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
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1$2$1 r0 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1$2$1 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L30
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r6)
                goto L42
            L29:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L30:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                boolean r6 = r5 instanceof com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus.Connected
                if (r6 == 0) goto L42
                r0.label = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L42
                return r1
            L42:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1(int i) {
        this.$r8$classId = i;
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
            case 1:
                DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1 deviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1 = (DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1) this.$this_unsafeTransform$inlined;
                DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2 deviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2 = new DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2();
                deviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = deviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1.collect(deviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1 deviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$12 = (DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1) this.$this_unsafeTransform$inlined;
                DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2 deviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2 = new DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2();
                deviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = deviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$12.collect(deviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                DeviceSettingServiceConnection$updateDeviceSettings$lambda$8$lambda$6$$inlined$filterIsInstance$1$2 deviceSettingServiceConnection$updateDeviceSettings$lambda$8$lambda$6$$inlined$filterIsInstance$1$2 = new DeviceSettingServiceConnection$updateDeviceSettings$lambda$8$lambda$6$$inlined$filterIsInstance$1$2();
                deviceSettingServiceConnection$updateDeviceSettings$lambda$8$lambda$6$$inlined$filterIsInstance$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = stateFlow.collect(deviceSettingServiceConnection$updateDeviceSettings$lambda$8$lambda$6$$inlined$filterIsInstance$1$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
