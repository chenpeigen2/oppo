package com.oplus.systemui.media.seedling.client.loader.album;

import android.graphics.Bitmap;
import com.oplus.systemui.media.seedling.client.loader.album.artwrok.IArtworkLoader;
import com.oplus.systemui.media.seedling.client.loader.album.artwrok.UriArtworkLoader;
import com.oplus.systemui.media.seedling.client.loader.album.background.IArtworkBgColorLoader;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Pair;
import kotlin.Triple;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CombinedAlbumLoader implements IAlbumLoader {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CombinedAlbumLoader";
    private final IArtworkLoader artworkLoader;
    private final IArtworkBgColorLoader firstArtworkBgColorLoader;
    private final IArtworkBgColorLoader secondArtworkBgColorLoader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CombinedAlbumLoader(IArtworkLoader iArtworkLoader, IArtworkBgColorLoader iArtworkBgColorLoader, IArtworkBgColorLoader iArtworkBgColorLoader2) {
        this.artworkLoader = iArtworkLoader;
        this.firstArtworkBgColorLoader = iArtworkBgColorLoader;
        this.secondArtworkBgColorLoader = iArtworkBgColorLoader2;
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.album.IAlbumLoader
    public Triple<Object, Pair<Object, Object>, Boolean> load(String str, String str2, SeedlingMediaData seedlingMediaData) {
        Triple<Object, Bitmap, Boolean> tripleLoad = this.artworkLoader.load(str, str2, seedlingMediaData);
        Object objComponent1 = tripleLoad.component1();
        Bitmap bitmap = (Bitmap) tripleLoad.component2();
        if (!((Boolean) tripleLoad.component3()).booleanValue()) {
            return new Triple<>(objComponent1, null, Boolean.FALSE);
        }
        if (bitmap == null) {
            return new Triple<>(null, null, Boolean.TRUE);
        }
        Object objLoad = this.firstArtworkBgColorLoader.load(str, seedlingMediaData, objComponent1, bitmap);
        return objLoad != null ? new Triple<>(objComponent1, new Pair(objLoad, null), Boolean.TRUE) : new Triple<>(objComponent1, new Pair(null, this.secondArtworkBgColorLoader.load(str, seedlingMediaData, objComponent1, bitmap)), Boolean.TRUE);
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.album.IAlbumLoader
    public final void onDestroy() {
        ((UriArtworkLoader) this.artworkLoader).onDestroy();
        this.firstArtworkBgColorLoader.getClass();
        this.secondArtworkBgColorLoader.getClass();
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.album.IAlbumLoader
    public boolean update(Object obj, Pair<Object, Object> pair, boolean z, SeedlingMediaData seedlingMediaData) {
        OplusNotificationLogger.logMediaSeedling(TAG, "update artwork " + obj + " artworkBackground " + pair + " artworkChanged " + z);
        if ((pair != null ? pair.getFirst() : null) != null) {
            return this.firstArtworkBgColorLoader.update(obj, pair.getFirst(), z, seedlingMediaData);
        }
        if ((pair != null ? pair.getSecond() : null) != null) {
            return this.secondArtworkBgColorLoader.update(obj, pair.getSecond(), z, seedlingMediaData);
        }
        OplusNotificationLogger.logMediaSeedling(TAG, "set Default background");
        return this.secondArtworkBgColorLoader.update(null, null, true, seedlingMediaData);
    }
}
