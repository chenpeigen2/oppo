package com.android.systemui.volume.panel.component.anc.domain.interactor;

import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepository;
import com.android.systemui.volume.domain.interactor.AudioOutputInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AncDeviceSettingInteractor {
    private final AudioOutputInteractor audioOutputInteractor;
    private final DeviceSettingRepository deviceSettingRepository;

    public AncDeviceSettingInteractor(AudioOutputInteractor audioOutputInteractor, DeviceSettingRepository deviceSettingRepository) {
        this.audioOutputInteractor = audioOutputInteractor;
        this.deviceSettingRepository = deviceSettingRepository;
    }

    public final Flow getSetting() {
        return FlowKt.transformLatest(this.audioOutputInteractor.getCurrentAudioDevice(), new AncDeviceSettingInteractor$getSetting$$inlined$flatMapLatest$1(null, this));
    }
}
