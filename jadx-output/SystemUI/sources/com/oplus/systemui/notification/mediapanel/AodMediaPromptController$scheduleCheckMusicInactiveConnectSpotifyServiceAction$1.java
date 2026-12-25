package com.oplus.systemui.notification.mediapanel;

import android.media.AudioManager;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaPromptController$scheduleCheckMusicInactiveConnectSpotifyServiceAction$1 implements Runnable {
    public /* synthetic */ AodMediaPromptController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        AudioManager audioManager = this.this$0.audioManager;
        Boolean boolValueOf = audioManager != null ? Boolean.valueOf(audioManager.isMusicActive()) : null;
        OplusNotificationLogger.logAodMediaPanel("OplusAodMediaDataExtImp", "scheduleCheckMusicInactiveConnectSpotifyServiceAction connectServiceCheckCycleTimes: " + this.this$0.connectServiceCheckCycleTimes + " isMusicActive: " + boolValueOf);
        boolean zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        AodMediaPromptController aodMediaPromptController = this.this$0;
        if (!zAreEqual) {
            aodMediaPromptController.connectServiceCheckCycleTimes = -1;
            SpotifyMediaBrowserHelper.Companion.getInstance().requestConnectMediaService(this.this$0.spotifyPluginCallBack);
            return;
        }
        int i = aodMediaPromptController.connectServiceCheckCycleTimes;
        if (i < 10) {
            aodMediaPromptController.connectServiceCheckCycleTimes = i + 1;
            aodMediaPromptController.mainHandler.postDelayed(this, 3000L);
        }
    }
}
