package com.oplus.systemui.qs.media;

import android.media.AudioManager;
import com.android.systemui.plugins.VolumeDialogController;
import com.oplus.systemui.qs.media.VolumeSeekBarViewModel;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeSeekBarViewModel$mVolumeCallback$1 implements VolumeSeekBarViewModel.VolumeControllerCallbackAdapter {
    public /* synthetic */ VolumeSeekBarViewModel this$0;

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
    }

    @Override // com.oplus.systemui.qs.media.VolumeSeekBarViewModel.VolumeControllerCallbackAdapter, com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onShowSafetyWarning(int i) {
        OplusNotificationLogger.logMediaPanel("VolumeSeekBarViewModel", "onShowSafetyWarning");
        VolumeSeekBarViewModel.Companion companion = VolumeSeekBarViewModel.Companion;
        VolumeSeekBarViewModel volumeSeekBarViewModel = this.this$0;
        AudioManager audioManager = volumeSeekBarViewModel.mAudioManager;
        companion.getClass();
        int lastAudibleStreamVolume = audioManager != null ? audioManager.getLastAudibleStreamVolume(3) : 0;
        volumeSeekBarViewModel.savedMusicVolumeLevel(lastAudibleStreamVolume);
        volumeSeekBarViewModel.setVolumeBarProgress(lastAudibleStreamVolume * 100, "onShowSafetyWarning safeLevel= " + lastAudibleStreamVolume);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onStateChanged(VolumeDialogController.State state, int i, boolean z) {
        VolumeDialogController.StreamState streamState;
        VolumeSeekBarViewModel volumeSeekBarViewModel = this.this$0;
        super.onStateChanged(state, i, z);
        if (i != 3 || (streamState = state.states.get(i)) == null) {
            return;
        }
        volumeSeekBarViewModel.curVolumeLevel = VolumeSeekBarViewModel.Companion.access$convertVolumeLevelToProgress(VolumeSeekBarViewModel.Companion, streamState.level);
        if (volumeSeekBarViewModel.disallowHandleStateChange || volumeSeekBarViewModel.mIsUserTouchTracking || volumeSeekBarViewModel.isVolumeBarUnavailable()) {
            return;
        }
        volumeSeekBarViewModel.setVolumeBarProgress(volumeSeekBarViewModel.curVolumeLevel, "onStateChanged");
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onVolumeChangedFromKey() {
    }
}
