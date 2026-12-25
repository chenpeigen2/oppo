package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FacePropertyInteractor {
    private final StateFlow sensorInfo;

    public FacePropertyInteractor(FacePropertyRepository facePropertyRepository) {
        this.sensorInfo = facePropertyRepository.getSensorInfo();
    }

    public final StateFlow getSensorInfo() {
        return this.sensorInfo;
    }
}
