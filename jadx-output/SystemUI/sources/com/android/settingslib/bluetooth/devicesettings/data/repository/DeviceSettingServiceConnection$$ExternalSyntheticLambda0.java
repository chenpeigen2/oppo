package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.content.Intent;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService;
import com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceSettingServiceConnection$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceSettingServiceConnection f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DeviceSettingServiceConnection$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DeviceSettingServiceConnection deviceSettingServiceConnection = this.f$0;
                return FlowKt.shareIn(FlowKt.m11148catch(FlowKt.callbackFlow(new DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1(deviceSettingServiceConnection, (IDeviceSettingsProviderService) this.f$1, null)), new DeviceSettingServiceConnection$getDeviceSettingsFromService$1$2(3, null)), deviceSettingServiceConnection.coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 1000L, 2), 1);
            default:
                DeviceSettingServiceConnection deviceSettingServiceConnection2 = this.f$0;
                return FlowKt.stateIn(DeviceSettingServiceConnection.access$getService(deviceSettingServiceConnection2, (Intent) this.f$1, DeviceSettingServiceConnection$settingsProviderServices$1$1$1$1$1.INSTANCE), CoroutineScopeKt.plus(deviceSettingServiceConnection2.coroutineScope, deviceSettingServiceConnection2.backgroundCoroutineContext), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 1000L, 2), ServiceConnectionStatus.Connecting.INSTANCE);
        }
    }
}
