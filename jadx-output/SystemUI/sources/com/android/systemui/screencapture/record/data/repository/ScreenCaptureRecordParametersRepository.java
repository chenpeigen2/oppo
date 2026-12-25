package com.android.systemui.screencapture.record.data.repository;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecordParametersRepository {
    private final MutableState audioSource$delegate = SnapshotStateKt.mutableStateOf(ScreenRecordingAudioSource.NONE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState shouldShowFrontCamera$delegate;
    private final MutableState shouldShowTaps$delegate;

    public ScreenCaptureRecordParametersRepository() {
        Boolean bool = Boolean.FALSE;
        this.shouldShowTaps$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.shouldShowFrontCamera$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
    }

    public final ScreenRecordingAudioSource getAudioSource() {
        return (ScreenRecordingAudioSource) this.audioSource$delegate.getValue();
    }

    public final boolean getShouldShowFrontCamera() {
        return ((Boolean) this.shouldShowFrontCamera$delegate.getValue()).booleanValue();
    }

    public final boolean getShouldShowTaps() {
        return ((Boolean) this.shouldShowTaps$delegate.getValue()).booleanValue();
    }

    public final void setAudioSource(ScreenRecordingAudioSource screenRecordingAudioSource) {
        this.audioSource$delegate.setValue(screenRecordingAudioSource);
    }

    public final void setShouldShowFrontCamera(boolean z) {
        this.shouldShowFrontCamera$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setShouldShowTaps(boolean z) {
        this.shouldShowTaps$delegate.setValue(Boolean.valueOf(z));
    }
}
