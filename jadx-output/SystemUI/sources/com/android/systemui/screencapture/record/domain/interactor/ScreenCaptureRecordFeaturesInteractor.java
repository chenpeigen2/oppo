package com.android.systemui.screencapture.record.domain.interactor;

import com.android.systemui.screencapture.data.repository.ScreenCaptureDeviceStateRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureRecordFeaturesInteractor {
    private final ScreenCaptureDeviceStateRepository screenCaptureDeviceStateRepository;

    public ScreenCaptureRecordFeaturesInteractor(ScreenCaptureDeviceStateRepository screenCaptureDeviceStateRepository) {
        this.screenCaptureDeviceStateRepository = screenCaptureDeviceStateRepository;
    }

    public final boolean getShouldShowNewRecordingToolbar() {
        return isSmallScreenRecordingEnabled() || isLargeScreenScreencaptureEnabled();
    }

    public final boolean isLargeScreenScreencaptureEnabled() {
        return ((Boolean) this.screenCaptureDeviceStateRepository.isLargeScreen().getValue()).booleanValue();
    }

    public final boolean isSmallScreenRecordingEnabled() {
        return !((Boolean) this.screenCaptureDeviceStateRepository.isLargeScreen().getValue()).booleanValue();
    }
}
