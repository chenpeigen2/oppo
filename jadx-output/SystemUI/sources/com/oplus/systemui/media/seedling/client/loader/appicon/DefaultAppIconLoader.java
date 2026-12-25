package com.oplus.systemui.media.seedling.client.loader.appicon;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.media.seedling.utils.FileUtil;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultAppIconLoader implements IAppIconLoader {
    private final Context context;

    public DefaultAppIconLoader(Context context) {
        this.context = context;
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.appicon.IAppIconLoader
    public Uri load(SeedlingMediaData seedlingMediaData) {
        return FileUtil.loadAppIconToUri(this.context, seedlingMediaData);
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.appicon.IAppIconLoader
    public boolean update(Uri uri, SeedlingMediaData seedlingMediaData) {
        if (Intrinsics.areEqual(seedlingMediaData.getAppIconUri(), uri)) {
            return false;
        }
        seedlingMediaData.setAppIconUri(uri);
        return true;
    }
}
