package com.oplus.systemui.keyguard.clockstyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotWallpaperLayerCapture$stopAfterPresented$1$commit$1 implements Runnable {
    public /* synthetic */ int $generation;
    public /* synthetic */ String $reason;
    public /* synthetic */ OneShotWallpaperLayerCapture this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.pendingStopCommit = null;
        int i = this.$generation;
        OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture = this.this$0;
        if (i != oneShotWallpaperLayerCapture.stopGeneration) {
            return;
        }
        oneShotWallpaperLayerCapture.captureController.release(OneShotWallpaperLayerCapture.HOLDER, this.$reason.concat(" afterCommit"));
    }
}
