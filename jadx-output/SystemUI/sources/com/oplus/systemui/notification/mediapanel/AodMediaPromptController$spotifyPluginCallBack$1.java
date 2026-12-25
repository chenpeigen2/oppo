package com.oplus.systemui.notification.mediapanel;

import android.media.session.PlaybackState;
import com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper;
import com.oplusos.systemui.aod.mediapanel.AodMediaController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.List;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaPromptController$spotifyPluginCallBack$1 implements SpotifyMediaBrowserHelper.SpotifyPluginCallBack {
    public /* synthetic */ CoroutineDispatcher $backgroundDispatcher;
    public /* synthetic */ CoroutineScope $backgroundScope;
    public /* synthetic */ AodMediaPromptController this$0;

    @Override // com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper.SpotifyPluginCallBack
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        AodMediaPromptController aodMediaPromptController = this.this$0;
        if (AodMediaPromptController.access$canShowSpotifyMediaPrompt(aodMediaPromptController, playbackState)) {
            BuildersKt.launch$default(this.$backgroundScope, null, null, new AodMediaPromptController$spotifyPluginCallBack$1$onPlaybackStateChanged$1(this.$backgroundDispatcher, aodMediaPromptController, playbackState, null), 3);
        }
    }

    @Override // com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper.SpotifyPluginCallBack
    public final void onSubscribeMediaItemsChange(List list) {
        AodMediaController aodMediaController;
        OplusNotificationLogger.logAodMediaPanel("OplusAodMediaDataExtImp", "onSubscribeMediaItemsChange mediaItemsSize = " + list.size());
        AodMediaPromptController aodMediaPromptController = this.this$0;
        if (aodMediaPromptController.aodController == null || !aodMediaPromptController.isSpotifyActive() || (aodMediaController = aodMediaPromptController.aodMediaController) == null) {
            return;
        }
        aodMediaController.rebindAodMediaPanelView();
    }
}
