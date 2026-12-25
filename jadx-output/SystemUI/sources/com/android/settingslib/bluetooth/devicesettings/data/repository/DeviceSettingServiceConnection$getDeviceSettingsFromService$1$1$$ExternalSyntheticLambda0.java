package com.android.settingslib.bluetooth.devicesettings.data.repository;

import com.android.settingslib.bluetooth.devicesettings.DeviceInfo;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IDeviceSettingsProviderService f$0;
    public /* synthetic */ DeviceInfo f$1;
    public /* synthetic */ DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1$listener$1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterDeviceSettingsListener(this.f$1, this.f$2);
        return Unit.INSTANCE;
    }
}
