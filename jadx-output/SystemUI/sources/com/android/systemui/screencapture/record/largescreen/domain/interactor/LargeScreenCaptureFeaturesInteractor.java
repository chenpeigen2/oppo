package com.android.systemui.screencapture.record.largescreen.domain.interactor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LargeScreenCaptureFeaturesInteractor {
    public final boolean getAppWindowRegionSupported() {
        return true;
    }

    public final boolean getCustomSaveLocationSupported() {
        return false;
    }

    public final boolean getFrontCameraSupported() {
        return false;
    }

    public final boolean getRegionRecordingSupported() {
        return false;
    }

    public final boolean getScreenRecordingSupported() {
        return true;
    }

    public final boolean getShowClicksAndKeysSupported() {
        return false;
    }
}
