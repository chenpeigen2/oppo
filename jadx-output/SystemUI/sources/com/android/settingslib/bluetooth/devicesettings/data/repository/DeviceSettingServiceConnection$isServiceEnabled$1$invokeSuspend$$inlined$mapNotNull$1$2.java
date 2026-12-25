package com.android.settingslib.bluetooth.devicesettings.data.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r9)
            goto Ld8
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L31:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
            java.util.List r8 = (java.util.List) r8
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r9 = r8 instanceof java.util.Collection
            r2 = 0
            if (r9 == 0) goto L49
            r5 = r8
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L49
            goto L63
        L49:
            java.util.Iterator r5 = r8.iterator()
        L4d:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L63
            java.lang.Object r6 = r5.next()
            com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus r6 = (com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus) r6
            boolean r6 = r6 instanceof com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus.Failed
            if (r6 == 0) goto L4d
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            goto Lcd
        L63:
            if (r9 == 0) goto L6f
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L6f
            goto L84
        L6f:
            java.util.Iterator r9 = r8.iterator()
        L73:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L84
            java.lang.Object r5 = r9.next()
            com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus r5 = (com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus) r5
            boolean r5 = r5 instanceof com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus.Connected
            if (r5 != 0) goto L73
            goto Lcd
        L84:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        L8d:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r8.next()
            boolean r5 = r3 instanceof com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus.Connected
            if (r5 == 0) goto L8d
            r9.add(r3)
            goto L8d
        L9f:
            boolean r8 = r9.isEmpty()
            if (r8 == 0) goto La7
        La5:
            r2 = r4
            goto Lc9
        La7:
            int r8 = r9.size()
            r3 = r2
        Lac:
            if (r3 >= r8) goto La5
            java.lang.Object r5 = r9.get(r3)
            int r3 = r3 + 1
            com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus$Connected r5 = (com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus.Connected) r5
            android.os.IInterface r5 = r5.getService()
            com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService r5 = (com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService) r5
            com.android.settingslib.bluetooth.devicesettings.DeviceSettingsProviderServiceStatus r5 = r5.getServiceStatus()
            if (r5 == 0) goto Lc9
            boolean r5 = r5.getEnabled()
            if (r5 != r4) goto Lc9
            goto Lac
        Lc9:
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
        Lcd:
            if (r3 == 0) goto Ld8
            r0.label = r4
            java.lang.Object r7 = r7.emit(r3, r0)
            if (r7 != r1) goto Ld8
            return r1
        Ld8:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$mapNotNull$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
