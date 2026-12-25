package com.oplus.systemui.media.seedling.client.loader.album.artwrok;

import android.graphics.Bitmap;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import kotlin.Triple;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IArtworkLoader {
    int getArtworkCount();

    Triple<Object, Bitmap, Boolean> load(String str, String str2, SeedlingMediaData seedlingMediaData);

    void setArtworkCount(int i);
}
