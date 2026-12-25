package com.oplus.systemui.navigationbar.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SupportOutUtils {
    public static final SupportOutUtils INSTANCE = new SupportOutUtils();
    private static final String KEY_LAUNCHER_BOTTOM_GESTURE_METADATA = "com.android.launcher.support.update_gesture_area";
    private static final String PACKAGENAME_LAUNCHER = "com.android.launcher";
    private static final String TAG = "SupportOutUtils";
    public static int isLauncherSupportBottomGestureArea = -1;

    public static final boolean isSystemUiSupportClearBottomGestureArea(Context context) throws PackageManager.NameNotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(isLauncherSupportBottomGestureArea, " isLauncherSupportBottomGestureArea ", "SupportOutUtils-->", "SystemUi--NavBar");
        }
        int i = isLauncherSupportBottomGestureArea;
        if (i != -1) {
            return i == 1;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.android.launcher", 128);
            Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
            if (bundle != null && bundle.getBoolean(KEY_LAUNCHER_BOTTOM_GESTURE_METADATA, false)) {
                isLauncherSupportBottomGestureArea = 1;
                return true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, TAG, "failed to get bottom gesture area metadata", null, 8);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "SupportOutUtils-->launcher not support bottom gesture area");
        }
        isLauncherSupportBottomGestureArea = 0;
        return false;
    }
}
