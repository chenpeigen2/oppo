package com.oplus.systemui.wallpapers;

import com.android.systemui.wallpapers.ImageWallpaper;
import com.oplus.content.IOplusFeatureConfigManager;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplusos.systemui.common.utils.CustomizeWallpaperUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultCanvasEngineExImpl$customizeWallpaperObserver$1 implements OplusFeatureConfigManager.OnFeatureActionObserver {
    public /* synthetic */ DefaultCanvasEngineExImpl this$0;

    public final void onFeaturesActionUpdate(String str, String str2, IOplusFeatureConfigManager.FeatureID featureID) {
        if (CustomizeWallpaperUtilsKt.ACTION_COTA_MOUNTED.equals(str) && str2 != null && CustomizeWallpaperUtilsKt.shouldUpdWallpaper(1)) {
            int i = ImageWallpaperExt.$r8$clinit;
            if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper.separate_wallpaper_for_multi_display")) {
                return;
            }
            ((ImageWallpaper.CanvasEngine.AnonymousClass1) this.this$0.getEngineWrapper()).drawFrame$1();
        }
    }
}
