package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.DevicePostureRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DevicePostureInteractor {
    private final Flow posture;

    public DevicePostureInteractor(DevicePostureRepository devicePostureRepository) {
        this.posture = devicePostureRepository.mo5957getCurrentDevicePosture();
    }

    public final Flow getPosture() {
        return this.posture;
    }
}
