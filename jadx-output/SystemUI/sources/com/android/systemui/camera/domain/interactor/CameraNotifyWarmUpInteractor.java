package com.android.systemui.camera.domain.interactor;

import com.android.systemui.camera.data.repository.CameraNotifyWarmUpRepository;
import com.android.systemui.camera.data.repository.CameraNotifyWarmUpRepositoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CameraNotifyWarmUpInteractor {
    private final CameraNotifyWarmUpRepository cameraNotifyWarmUpRepository;

    public CameraNotifyWarmUpInteractor(CameraNotifyWarmUpRepository cameraNotifyWarmUpRepository) {
        this.cameraNotifyWarmUpRepository = cameraNotifyWarmUpRepository;
    }

    public final void notifyCameraWarmUp() {
        ((CameraNotifyWarmUpRepositoryImpl) this.cameraNotifyWarmUpRepository).notifyCameraWarmUp();
    }
}
