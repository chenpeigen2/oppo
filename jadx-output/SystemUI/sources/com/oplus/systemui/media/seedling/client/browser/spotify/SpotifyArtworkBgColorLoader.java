package com.oplus.systemui.media.seedling.client.browser.spotify;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.systemui.media.seedling.OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.media.seedling.client.loader.album.background.IArtworkBgColorLoader;
import com.oplus.systemui.media.seedling.utils.ArtWorkOption;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpotifyArtworkBgColorLoader implements IArtworkBgColorLoader {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SpotifyArtworkBgColorLoader";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.album.background.IArtworkBgColorLoader
    public String load(String str, SeedlingMediaData seedlingMediaData, Uri uri, Bitmap bitmap) {
        String bgColorFromBitmap = ArtWorkOption.Companion.getInstance().getBgColorFromBitmap(bitmap);
        OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("spotifyArtworkColor ", bgColorFromBitmap, TAG);
        return bgColorFromBitmap;
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.album.background.IArtworkBgColorLoader
    public boolean update(Uri uri, String str, boolean z, SeedlingMediaData seedlingMediaData) {
        OplusNotificationLogger.logMediaSeedling(TAG, "update artwork " + uri + "  artworkChanged " + z);
        seedlingMediaData.setArtworkUri(uri);
        if (str != null) {
            seedlingMediaData.setArtworkBgColor(str);
        }
        seedlingMediaData.setArtworkUriContentChanged(z);
        return true;
    }
}
