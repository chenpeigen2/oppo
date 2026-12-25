package com.oplus.systemui.navigationbar.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.util.OpUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LauncherCompatVersionUtil {
    public static final LauncherCompatVersionUtil INSTANCE = new LauncherCompatVersionUtil();
    private static final String KEY_LAUNCHER_TASKBAR_METADATA = "systemui_launcher_compat_version";
    private static final String PACKAGENAME_LAUNCHER = "com.android.launcher";
    private static final String TAG = "LauncherCompatVersionUtil";
    private static final LauncherCompatVersionUtil$appChangeReceiver$1 appChangeReceiver;
    public static volatile int launcherCompatVersion = -1;

    static {
        LauncherCompatVersionUtil$appChangeReceiver$1 launcherCompatVersionUtil$appChangeReceiver$1 = new LauncherCompatVersionUtil$appChangeReceiver$1();
        appChangeReceiver = launcherCompatVersionUtil$appChangeReceiver$1;
        OpUtils.addListener(launcherCompatVersionUtil$appChangeReceiver$1);
    }

    public static final int getLauncherCompatVersion(Context context) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(launcherCompatVersion, " launcherCompatVersion: ", "LauncherCompatVersionUtil-->", "SystemUi--NavBar");
        }
        if (launcherCompatVersion != -1) {
            return launcherCompatVersion;
        }
        if (context == null) {
            return -1;
        }
        INSTANCE.getClass();
        Integer launcherCompatVersion2 = readLauncherCompatVersion(context);
        if (launcherCompatVersion2 == null) {
            return 0;
        }
        int iIntValue = launcherCompatVersion2.intValue();
        launcherCompatVersion = iIntValue;
        return iIntValue;
    }

    public static Integer readLauncherCompatVersion(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo("com.android.launcher", 128).metaData;
            return Integer.valueOf(bundle != null ? bundle.getInt(KEY_LAUNCHER_TASKBAR_METADATA, 0) : 0);
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, TAG, "failed to get launcher metadata", null, 8);
            return null;
        }
    }
}
