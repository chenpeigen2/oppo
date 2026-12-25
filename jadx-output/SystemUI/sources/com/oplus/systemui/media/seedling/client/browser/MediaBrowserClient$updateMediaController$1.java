package com.oplus.systemui.media.seedling.client.browser;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Handler;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaBrowserClient$updateMediaController$1 implements Runnable {
    public /* synthetic */ Object $playbackState;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaBrowserClient this$0;

    public /* synthetic */ MediaBrowserClient$updateMediaController$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaController mediaController = this.this$0.getMediaController();
                if (mediaController != null) {
                    mediaController.unregisterCallback(this.this$0.getMediaControllerCallback());
                }
                MediaController mediaController2 = this.this$0.getMediaController();
                if (mediaController2 != null) {
                    mediaController2.registerCallback(this.this$0.getMediaControllerCallback());
                }
                PlaybackState playbackState = (PlaybackState) this.$playbackState;
                if (playbackState != null) {
                    this.this$0.getMediaControllerCallback().onPlaybackStateChanged(playbackState);
                }
                Handler mainHandler = this.this$0.getMainHandler();
                PlaybackState playbackState2 = (PlaybackState) this.$playbackState;
                MediaBrowserClient mediaBrowserClient = this.this$0;
                MediaBrowserClient$updateMediaController$1 mediaBrowserClient$updateMediaController$1 = new MediaBrowserClient$updateMediaController$1(1);
                mediaBrowserClient$updateMediaController$1.$playbackState = playbackState2;
                mediaBrowserClient$updateMediaController$1.this$0 = mediaBrowserClient;
                VarHandle.storeStoreFence();
                mainHandler.post(mediaBrowserClient$updateMediaController$1);
                break;
            case 1:
                PlaybackState playbackState3 = (PlaybackState) this.$playbackState;
                if (playbackState3 != null) {
                    this.this$0.updateMediaButton(playbackState3);
                    break;
                }
                break;
            default:
                MediaController mediaController3 = (MediaController) this.$playbackState;
                if (mediaController3 != null) {
                    mediaController3.unregisterCallback(this.this$0.getMediaControllerCallback());
                    break;
                }
                break;
        }
    }
}
