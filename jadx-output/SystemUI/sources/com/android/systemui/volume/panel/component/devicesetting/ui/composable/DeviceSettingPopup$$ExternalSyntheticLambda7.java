package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopup$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ DeviceSettingModel.MultiTogglePreference f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.getUpdateState().invoke(new DeviceSettingStateModel.MultiTogglePreferenceState(this.f$1));
        return Unit.INSTANCE;
    }
}
