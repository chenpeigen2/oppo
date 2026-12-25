package com.oplus.systemui.media.seedling.client.loader.album;

import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import kotlin.Triple;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IAlbumLoader {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    Triple<Object, Object, Boolean> load(String str, String str2, SeedlingMediaData seedlingMediaData);

    void onDestroy();

    boolean update(Object obj, Object obj2, boolean z, SeedlingMediaData seedlingMediaData);
}
