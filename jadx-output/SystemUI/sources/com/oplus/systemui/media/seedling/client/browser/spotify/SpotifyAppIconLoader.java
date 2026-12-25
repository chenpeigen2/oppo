package com.oplus.systemui.media.seedling.client.browser.spotify;

import android.content.Context;
import com.oplus.systemui.media.seedling.client.loader.appicon.IAppIconLoader;
import com.oplus.systemui.seedlingservice.R;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpotifyAppIconLoader implements IAppIconLoader {
    private final Context context;

    public SpotifyAppIconLoader(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.appicon.IAppIconLoader
    public String load(SeedlingMediaData seedlingMediaData) {
        return this.context.getString(R.string.spotifyAppIconRes);
    }

    @Override // com.oplus.systemui.media.seedling.client.loader.appicon.IAppIconLoader
    public boolean update(String str, SeedlingMediaData seedlingMediaData) {
        if (Intrinsics.areEqual(seedlingMediaData.getAppIconResId(), str)) {
            return false;
        }
        seedlingMediaData.setAppIconResId(str);
        return true;
    }
}
