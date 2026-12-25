package com.oplusos.systemui.common.utils;

import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.cust.OplusCfgFilePolicy;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CustomizeWallpaperUtilsKt {
    public static final String ACTION_COTA_MOUNTED = "cotaMounted";
    private static final String DEFAULT_LOCK_WALLPAPER_NAME = "default_wallpaper_lock.png";
    private static final String DEFAULT_WALLPAPER_NAME = "default_wallpaper.png";
    private static final String DEFAULT_WALLPAPER_PTAH_PREFIX = "/decouping_wallpaper/default/";
    private static final String TAG = "shouldUpdWallpaper";

    public static final boolean getWallpaperFeature() {
        return CustomizeFeatureOption.sIsGetWallpaperFeature;
    }

    public static final boolean isCfgFileExist(String str) {
        return OplusCfgFilePolicy.getCfgTopPriorityFile(str, DEFAULT_WALLPAPER_PTAH_PREFIX, -1) != null;
    }

    public static final boolean shouldUpdWallpaper(int i) {
        if (!getWallpaperFeature()) {
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("shouldUpdWallpaper-->", "SystemUi--Statusbar", new StringBuilder("feature:"), CustomizeFeatureOption.sIsGetWallpaperFeature);
        }
        if (i == 1) {
            return isCfgFileExist(DEFAULT_WALLPAPER_NAME);
        }
        if (i != 2) {
            return false;
        }
        return isCfgFileExist(DEFAULT_LOCK_WALLPAPER_NAME);
    }
}
