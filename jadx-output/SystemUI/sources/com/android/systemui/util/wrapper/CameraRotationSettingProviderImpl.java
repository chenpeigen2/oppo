package com.android.systemui.util.wrapper;

import com.android.systemui.camera.data.repository.CameraAutoRotateRepositoryImpl;
import com.android.systemui.util.settings.SecureSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CameraRotationSettingProviderImpl implements CameraRotationSettingProvider {
    private final SecureSettings secureSettings;

    public CameraRotationSettingProviderImpl(SecureSettings secureSettings) {
        this.secureSettings = secureSettings;
    }

    public final boolean isCameraRotationEnabled() {
        return this.secureSettings.getInt(CameraAutoRotateRepositoryImpl.SETTING_NAME, 0) == 1;
    }
}
