package com.android.systemui.screencapture.common.ui.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSwitchViewModelImpl implements AudioSwitchViewModel {
    private final MutableState _captureAudio;
    private final State captureAudio;

    public AudioSwitchViewModelImpl() {
        MutableState mutableStateMutableStateOf = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        this._captureAudio = mutableStateMutableStateOf;
        this.captureAudio = mutableStateMutableStateOf;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    public State getCaptureAudio() {
        return this.captureAudio;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    public void setCaptureAudio(boolean z) {
        this._captureAudio.setValue(Boolean.valueOf(z));
    }
}
