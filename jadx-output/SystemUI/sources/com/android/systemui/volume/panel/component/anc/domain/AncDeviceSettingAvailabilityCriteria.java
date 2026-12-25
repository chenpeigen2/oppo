package com.android.systemui.volume.panel.component.anc.domain;

import com.android.systemui.volume.panel.component.anc.domain.interactor.AncDeviceSettingInteractor;
import com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AncDeviceSettingAvailabilityCriteria implements ComponentAvailabilityCriteria {
    private final AncDeviceSettingInteractor interactor;

    public AncDeviceSettingAvailabilityCriteria(AncDeviceSettingInteractor ancDeviceSettingInteractor) {
        this.interactor = ancDeviceSettingInteractor;
    }

    @Override // com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria
    public Flow isAvailable() {
        Flow setting = this.interactor.getSetting();
        AncDeviceSettingAvailabilityCriteria$isAvailable$$inlined$map$1 ancDeviceSettingAvailabilityCriteria$isAvailable$$inlined$map$1 = new AncDeviceSettingAvailabilityCriteria$isAvailable$$inlined$map$1();
        ancDeviceSettingAvailabilityCriteria$isAvailable$$inlined$map$1.$this_unsafeTransform$inlined = setting;
        VarHandle.storeStoreFence();
        return ancDeviceSettingAvailabilityCriteria$isAvailable$$inlined$map$1;
    }
}
