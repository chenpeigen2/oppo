package com.android.systemui.volume.panel.component.anc.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.volume.panel.component.anc.domain.interactor.AncDeviceSettingInteractor;
import com.android.systemui.volume.panel.component.devicesetting.ui.viewmodel.DeviceSettingComponentViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AncSettingViewModel extends HydratedActivatable implements DeviceSettingComponentViewModel {
    private final State setting$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AncSettingViewModel create();
    }

    public AncSettingViewModel(AncDeviceSettingInteractor ancDeviceSettingInteractor) {
        super(3, null, false);
        this.setting$delegate = hydratedStateOf(ancDeviceSettingInteractor.getSetting(), "ancSetting", null);
    }

    @Override // com.android.systemui.volume.panel.component.devicesetting.ui.viewmodel.DeviceSettingComponentViewModel
    public DeviceSettingModel getSetting() {
        return (DeviceSettingModel) this.setting$delegate.getValue();
    }
}
