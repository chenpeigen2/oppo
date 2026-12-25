package com.oplus.systemui.media.seedling.client.browser;

import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaBrowserClient$connectedTask$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaBrowserClient this$0;

    public /* synthetic */ MediaBrowserClient$connectedTask$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (!this.this$0.isDestroyed) {
                    MediaBrowserClient.access$handleMediaBrowserConnected(this.this$0);
                    break;
                }
                break;
            case 1:
                if (!this.this$0.isDestroyed) {
                    MediaBrowserClient mediaBrowserClient = this.this$0;
                    OplusNotificationLogger.logMediaSeedling("MediaBrowserClient", "handleMediaBrowserConnectError");
                    mediaBrowserClient.requestDisconnectMediaBrowserService();
                    break;
                }
                break;
            default:
                if (!this.this$0.isDestroyed) {
                    MediaBrowserClient mediaBrowserClient2 = this.this$0;
                    mediaBrowserClient2.handleOnChildrenLoaded(mediaBrowserClient2.currentSubscribeMediaId, this.this$0.currentSubscriptionChildren);
                    break;
                }
                break;
        }
    }
}
