package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DeviceSettingPopupKt {
    public static final String getLabel(DeviceSettingModel deviceSettingModel) {
        if (deviceSettingModel instanceof DeviceSettingModel.MultiTogglePreference) {
            return ((DeviceSettingModel.MultiTogglePreference) deviceSettingModel).getTitle();
        }
        if (deviceSettingModel instanceof DeviceSettingModel.ActionSwitchPreference) {
            return ((DeviceSettingModel.ActionSwitchPreference) deviceSettingModel).getTitle();
        }
        JobSupport$$ExternalSyntheticBUOutline0.m(deviceSettingModel, "Unsupported setting type: ");
        return null;
    }
}
