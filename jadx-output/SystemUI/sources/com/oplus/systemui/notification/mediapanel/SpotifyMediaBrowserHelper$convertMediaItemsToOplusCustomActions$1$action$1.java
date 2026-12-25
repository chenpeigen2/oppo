package com.oplus.systemui.notification.mediapanel;

import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpotifyMediaBrowserHelper$convertMediaItemsToOplusCustomActions$1$action$1 implements Runnable {
    public /* synthetic */ MediaBrowser.MediaItem $mediaItem;
    public /* synthetic */ SpotifyMediaBrowserHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MediaController.TransportControls transportControls;
        OplusNotificationLogger.logAodMediaPanel("SpotifyMediaBrowserHelp", "click media panel spotify special customAction: click Action--> mediaItem.id = " + this.$mediaItem.getMediaId() + "--playable = " + this.$mediaItem.isPlayable());
        String mediaId = this.$mediaItem.getMediaId();
        if (mediaId != null) {
            MediaBrowser.MediaItem mediaItem = this.$mediaItem;
            SpotifyMediaBrowserHelper spotifyMediaBrowserHelper = this.this$0;
            if (!mediaItem.isPlayable()) {
                if (mediaItem.isBrowsable()) {
                    spotifyMediaBrowserHelper.subscribe(mediaId);
                }
            } else {
                MediaController mediaController = spotifyMediaBrowserHelper.mediaController;
                if (mediaController == null || (transportControls = mediaController.getTransportControls()) == null) {
                    return;
                }
                transportControls.playFromMediaId(mediaItem.getMediaId(), mediaItem.getDescription().getExtras());
            }
        }
    }
}
