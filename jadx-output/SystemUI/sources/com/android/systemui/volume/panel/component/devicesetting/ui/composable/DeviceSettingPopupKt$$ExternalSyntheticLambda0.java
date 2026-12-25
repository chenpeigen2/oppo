package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopupKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DeviceSettingModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DeviceSettingStateModel.MultiTogglePreferenceState multiTogglePreferenceState = (DeviceSettingStateModel.MultiTogglePreferenceState) obj;
        Function1 updateState = ((DeviceSettingModel.ActionSwitchPreference) this.f$0).getUpdateState();
        if (updateState != null) {
            updateState.invoke(new DeviceSettingStateModel.ActionSwitchPreferenceState(multiTogglePreferenceState.getSelectedIndex() == 1));
        }
        return Unit.INSTANCE;
    }
}
