package com.android.settingslib.bluetooth.devicesettings.data.repository;

import com.android.settingslib.bluetooth.devicesettings.DeviceSetting;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceSettingRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceSettingRepositoryImpl f$0;
    public /* synthetic */ DeviceSettingServiceConnection f$1;
    public /* synthetic */ DeviceSetting f$2;

    public /* synthetic */ DeviceSettingRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DeviceSettingRepositoryImpl.$r8$lambda$erIn5BCjdoeY4bkyC_gcQXn4liU(this.f$0, this.f$1, this.f$2, (DeviceSettingStateModel.ActionSwitchPreferenceState) obj);
            default:
                return DeviceSettingRepositoryImpl.$r8$lambda$H8o__dQ9233cpAm8Uqg4V4xwZQw(this.f$0, this.f$1, this.f$2, (DeviceSettingStateModel.MultiTogglePreferenceState) obj);
        }
    }
}
