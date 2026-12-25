package com.android.systemui.screencapture.sharescreen.domain.interactor;

import com.android.systemui.screencapture.data.repository.ScreenCaptureDeviceStateRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureShareScreenFeaturesInteractor {
    private final ScreenCaptureDeviceStateRepository screenCaptureDeviceStateRepository;

    public ScreenCaptureShareScreenFeaturesInteractor(ScreenCaptureDeviceStateRepository screenCaptureDeviceStateRepository) {
        this.screenCaptureDeviceStateRepository = screenCaptureDeviceStateRepository;
    }

    public final boolean isLargeScreenSharingEnabled() {
        return ((Boolean) this.screenCaptureDeviceStateRepository.isLargeScreen().getValue()).booleanValue();
    }
}
