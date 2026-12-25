package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialWallpaperHelper$5$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PictorialWallpaperHelper.AnonymousClass5 f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.this$0.mPictorialLoader.setPreloadWallpaperChangeListener((PictorialWallpaperHelper.IPictorialPreloadListener) obj);
    }
}
