package com.android.settingslib.bluetooth.devicesettings.data.repository;

import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceSettingServiceConnection$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(!((DeviceSettingServiceConnection.EndPoint) obj).isOptional);
            case 1:
                return ((DeviceSettingServiceConnection.EndPoint) obj).toIntent();
            default:
                return String.valueOf(((DeviceSettingItem) obj).getSettingId());
        }
    }
}
