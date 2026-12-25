package com.android.systemui.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.provider.Settings;
import android.view.DisplayCutout;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.R;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class Utils {
    public static volatile Boolean sUseQsMediaPlayer;

    public static int getStatusBarHeaderHeightKeyguard(Context context) {
        int statusBarHeight = SystemBarUtils.getStatusBarHeight(context);
        DisplayCutout cutout = context.getDisplay().getCutout();
        return Math.max(statusBarHeight, context.getResources().getDimensionPixelSize(R.dimen.status_bar_header_height_keyguard) + (cutout == null ? 0 : cutout.getWaterfallInsets().top));
    }

    public static boolean isDeviceFoldable(DeviceStateManager deviceStateManager) {
        List supportedDeviceStates = deviceStateManager.getSupportedDeviceStates();
        for (int i = 0; i < supportedDeviceStates.size(); i++) {
            DeviceState deviceState = (DeviceState) supportedDeviceStates.get(i);
            if (deviceState.hasProperty(11) || deviceState.hasProperty(12)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isHeadlessRemoteDisplayProvider(PackageManager packageManager, String str) {
        if (packageManager.checkPermission("android.permission.REMOTE_DISPLAY_PROVIDER", str) != 0) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        return packageManager.queryIntentActivities(intent, 0).isEmpty();
    }

    public static boolean useMediaResumption(Context context) {
        if (((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic()) {
            return ((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).useMediaResumption();
        }
        return useQsMediaPlayer(context) && Settings.Secure.getInt(context.getContentResolver(), "qs_media_resumption", 1) > 0;
    }

    public static boolean useQsMediaPlayer(Context context) {
        if (sUseQsMediaPlayer == null) {
            synchronized (Utils.class) {
                try {
                    if (sUseQsMediaPlayer == null) {
                        boolean z = true;
                        int i = Settings.Global.getInt(context.getContentResolver(), "qs_media_controls", 1);
                        boolean z2 = context.getResources().getBoolean(android.R.bool.config_tintNotificationActionButtons);
                        if (i <= 0 || !z2) {
                            z = false;
                        }
                        sUseQsMediaPlayer = Boolean.valueOf(z);
                    }
                } finally {
                }
            }
        }
        return sUseQsMediaPlayer.booleanValue();
    }
}
