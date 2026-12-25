package com.oplus.systemui.keyguard.wallpaper;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusWallpaperManagerUtilKt {
    private static final String TAG = "OplusWallpaperManagerUtil";

    public static final Pair<WallpaperInfo, Boolean> getLockscreenWallpaperInfo(WallpaperManager wallpaperManager) {
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        try {
            WallpaperInfo wallpaperInfo = wallpaperManager != null ? wallpaperManager.getWallpaperInfo(2, currentUser) : null;
            boolean z = false;
            if (wallpaperManager != null && wallpaperManager.getWallpaperIdForUser(2, currentUser) == -1) {
                z = true;
            }
            return new Pair<>(wallpaperInfo, Boolean.valueOf(!z));
        } catch (IllegalStateException e) {
            KgdLogUtil.e(TAG, "getLockscreenWallpaperInfo exception:" + e);
            return new Pair<>(null, Boolean.FALSE);
        }
    }
}
