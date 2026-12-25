package com.oplus.systemui.keyguard.wallpaper.pictorial.factory;

import android.widget.ImageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialPreloadView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RmPictorialLoader$$ExternalSyntheticLambda0 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PictorialPreloadView pictorialPreloadView = (PictorialPreloadView) ((PictorialWallpaperHelper.IPictorialPreloadListener) obj);
        ImageView imageView = pictorialPreloadView.mIvPreloadPictoralImage;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        pictorialPreloadView.mWallpaperInfo = null;
    }
}
