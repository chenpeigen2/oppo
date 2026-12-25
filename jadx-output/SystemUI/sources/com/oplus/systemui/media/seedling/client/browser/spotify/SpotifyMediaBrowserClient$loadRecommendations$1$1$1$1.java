package com.oplus.systemui.media.seedling.client.browser.spotify;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpotifyMediaBrowserClient$loadRecommendations$1$1$1$1 implements Callable {
    public /* synthetic */ String $artworkFileName;
    public /* synthetic */ String $mediaId;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return CursorUtil$$ExternalSyntheticOutline0.m("get recommendation artworkBitmap success: ", this.$artworkFileName, "; mediaId: ", this.$mediaId);
    }
}
