package com.oplus.systemui.keyguard.wallpaper;

import com.oplus.content.IOplusFeatureConfigManager;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.utils.CustomizeWallpaperUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockScreenWallpaperController$mCustomizeWallpaperObserver$1 implements OplusFeatureConfigManager.OnFeatureActionObserver {
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    public final void onFeaturesActionUpdate(String str, String str2, IOplusFeatureConfigManager.FeatureID featureID) {
        LocalWallpaperHelper localWallpaperHelper;
        KgdLogUtil.i("OplusLockScreenWallpaper", "OplusLockScreenWallpaper onFeaturesActionUpdate action:" + str);
        if (CustomizeWallpaperUtilsKt.ACTION_COTA_MOUNTED.equals(str) && str2 != null && CustomizeWallpaperUtilsKt.shouldUpdWallpaper(2) && (localWallpaperHelper = this.this$0.mLocalWallpaperHelper) != null && (this.this$0.mWallpaperHelper instanceof LocalWallpaperHelper)) {
            localWallpaperHelper.mIsSetWallpaper = true;
            localWallpaperHelper.mForceUpdate = true;
            localWallpaperHelper.setDisplayCacheAndUpdateWallpaperState();
        }
    }
}
