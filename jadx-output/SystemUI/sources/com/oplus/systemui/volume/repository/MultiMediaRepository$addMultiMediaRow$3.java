package com.oplus.systemui.volume.repository;

import android.media.AudioManager;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplusos.systemui.volume.utils.MultiMediaVolumeUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MultiMediaRepository$addMultiMediaRow$3 implements Runnable {
    public /* synthetic */ int $oldLevel;
    public /* synthetic */ OplusVolumeRow $row;
    public /* synthetic */ MultiMediaRepository this$0;

    @Override // java.lang.Runnable
    public final void run() {
        float f = this.$oldLevel / 100.0f;
        AudioManager audioManager = this.this$0.mAudioManager;
        if (audioManager != null) {
            audioManager.setParameters(MultiMediaRepository.MULTI_MEDIA_SET_TRACK_VOLUME + f + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + this.$row.getUid());
        }
        AudioManager audioManager2 = this.this$0.mAudioManager;
        if (audioManager2 != null) {
            audioManager2.setParameters(MultiMediaRepository.MULTI_MEDIA_SET_TRACK_VOLUME + f + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + MultiMediaVolumeUtil.getAppCloneUid(this.$row.getUid()));
        }
    }
}
