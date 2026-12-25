package com.oplus.systemui.media.seedling.client;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AbsMediaClient$loadArtworkAndUpdate$1$1 implements Runnable {
    public /* synthetic */ Object $albumBgColor;
    public /* synthetic */ Object $artworkUri;
    public /* synthetic */ boolean $it;
    public /* synthetic */ AbsMediaClient this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.isDestroyed) {
            return;
        }
        this.this$0.getAlbumLoader().update(this.$artworkUri, this.$albumBgColor, this.$it, this.this$0.getMediaData());
        this.this$0.dispatchMediaDataLoaded(0, "loadArtworkAndUpdate");
    }
}
