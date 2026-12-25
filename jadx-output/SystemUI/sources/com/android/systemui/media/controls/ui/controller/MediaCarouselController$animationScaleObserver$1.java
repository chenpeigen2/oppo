package com.android.systemui.media.controls.ui.controller;

import android.database.ContentObserver;
import com.android.systemui.media.controls.ui.binder.SeekBarObserver;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselController$animationScaleObserver$1 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        for (MediaControlPanel mediaControlPanel : MediaPlayerData.INSTANCE.players()) {
            SeekBarObserver seekBarObserver = mediaControlPanel.mSeekBarObserver;
            if (seekBarObserver != null) {
                seekBarObserver.setAnimationEnabled(mediaControlPanel.mGlobalSettings.getFloat(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f) > 0.0f);
            }
        }
    }
}
