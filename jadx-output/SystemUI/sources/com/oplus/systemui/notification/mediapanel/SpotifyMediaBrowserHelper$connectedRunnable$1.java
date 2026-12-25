package com.oplus.systemui.notification.mediapanel;

import android.media.session.MediaController;
import com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpotifyMediaBrowserHelper$connectedRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SpotifyMediaBrowserHelper this$0;

    public /* synthetic */ SpotifyMediaBrowserHelper$connectedRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SpotifyMediaBrowserHelper.SpotifyPluginCallBack spotifyPluginCallBack;
        switch (this.$r8$classId) {
            case 0:
                SpotifyMediaBrowserHelper.access$onConnected(this.this$0);
                break;
            case 1:
                SpotifyMediaBrowserHelper.access$onConnectError(this.this$0);
                break;
            case 2:
                if (this.this$0.isConnected() && (spotifyPluginCallBack = this.this$0.pluginCallBack) != null) {
                    MediaController mediaController = this.this$0.mediaController;
                    ((AodMediaPromptController$spotifyPluginCallBack$1) spotifyPluginCallBack).onPlaybackStateChanged(mediaController != null ? mediaController.getPlaybackState() : null);
                    break;
                }
                break;
            default:
                SpotifyMediaBrowserHelper.SpotifyPluginCallBack spotifyPluginCallBack2 = this.this$0.pluginCallBack;
                if (spotifyPluginCallBack2 != null) {
                    ((AodMediaPromptController$spotifyPluginCallBack$1) spotifyPluginCallBack2).onSubscribeMediaItemsChange(this.this$0.mediaItems);
                    break;
                }
                break;
        }
    }
}
