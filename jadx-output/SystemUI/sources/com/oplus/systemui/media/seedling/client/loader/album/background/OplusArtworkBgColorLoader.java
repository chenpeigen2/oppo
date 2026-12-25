package com.oplus.systemui.media.seedling.client.loader.album.background;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.systemui.media.seedling.utils.ArtWorkOption;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusArtworkBgColorLoader implements IArtworkBgColorLoader {
    @Override // com.oplus.systemui.media.seedling.client.loader.album.background.IArtworkBgColorLoader
    public String load(String str, SeedlingMediaData seedlingMediaData, Uri uri, Bitmap bitmap) {
        return ArtWorkOption.Companion.getInstance().getBgColorFromBitmap(bitmap);
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.album.background.IArtworkBgColorLoader
    public boolean update(Uri uri, String str, boolean z, SeedlingMediaData seedlingMediaData) {
        seedlingMediaData.setArtworkUri(uri);
        if (str != null) {
            seedlingMediaData.setArtworkBgColor(str);
        }
        seedlingMediaData.setArtworkUriContentChanged(z);
        return true;
    }
}
