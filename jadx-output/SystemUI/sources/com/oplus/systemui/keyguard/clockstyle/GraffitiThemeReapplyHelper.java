package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManager;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GraffitiThemeReapplyHelper {
    private static final String INSPIRATION_THEME_APPLY_ACTION = "com.oplus.wallpapers.action.INSPIRATION_THEME_APPLY";
    public static final GraffitiThemeReapplyHelper INSTANCE = new GraffitiThemeReapplyHelper();
    private static final String KEY_CLOCK_STYLE_DATA_VERSION = "clock_style_data_version";
    private static final String META_CLOCK_STYLE_DATA_VERSION = "clockStyleDataVersion";
    private static final String PREF_NAME = "keyguard_graffiti_theme_reapply";
    private static final String TAG = "GraffitiThemeReapplyHelper";
    private static final String WALLPAPER_PACKAGE_NAME = "com.oplus.wallpapers";

    public final String getLocalClockStyleDataVersion(UserFileManager userFileManager, int i) {
        return userFileManager.getSharedPreferences(PREF_NAME, 0, i).getString(KEY_CLOCK_STYLE_DATA_VERSION, null);
    }

    public final boolean isGraffitiClock(String str) {
        return Intrinsics.areEqual(str, SmoothTransitionController.KEYGUARD_GRAFFITI_CLOCK);
    }

    public final String readRemoteClockStyleDataVersion(Context context) {
        Bundle bundle;
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(UtilsKt$$ExternalSyntheticOutline0.m(INSPIRATION_THEME_APPLY_ACTION, WALLPAPER_PACKAGE_NAME), 128);
        if (resolveInfoResolveService == null) {
            KgdLogUtil.w(TAG, "readRemoteClockStyleDataVersion: resolveService null");
            return null;
        }
        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
        Object obj = (serviceInfo == null || (bundle = serviceInfo.metaData) == null) ? null : bundle.get(META_CLOCK_STYLE_DATA_VERSION);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Integer) {
            return String.valueOf(((Number) obj).intValue());
        }
        return null;
    }

    public final void saveLocalClockStyleDataVersion(UserFileManager userFileManager, String str, int i) {
        userFileManager.getSharedPreferences(PREF_NAME, 0, i).edit().putString(KEY_CLOCK_STYLE_DATA_VERSION, str).apply();
    }

    public final String shouldUpgradeGraffitiTheme(String str, Context context, UserFileManager userFileManager, int i) {
        if (!isGraffitiClock(str)) {
            return null;
        }
        String remoteClockStyleDataVersion = readRemoteClockStyleDataVersion(context);
        if (remoteClockStyleDataVersion == null) {
            KgdLogUtil.w(TAG, "shouldUpgradeGraffitiTheme: skip, remoteVersion unavailable");
            return null;
        }
        String localClockStyleDataVersion = getLocalClockStyleDataVersion(userFileManager, i);
        if (remoteClockStyleDataVersion.equals(localClockStyleDataVersion)) {
            return null;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("shouldUpgradeGraffitiTheme: need upgrade, remote=", remoteClockStyleDataVersion, ", local=", localClockStyleDataVersion, "GraffitiThemeReapplyHelper-->"));
        }
        return remoteClockStyleDataVersion;
    }
}
