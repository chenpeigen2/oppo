package com.android.systemui.media.controls.ui.controller;

import android.content.res.Resources;
import android.provider.Settings;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaCarouselController this$0;

    public /* synthetic */ MediaCarouselController$setUpListenersAndCallbacks$5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.globalSettings.registerContentObserverSync(Settings.Global.getUriFor(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE), this.this$0.animationScaleObserver);
                break;
            default:
                MediaCarouselController mediaCarouselController = this.this$0;
                MediaCarouselController.Companion companion = MediaCarouselController.Companion;
                mediaCarouselController.reorderAllPlayers();
                break;
        }
    }
}
