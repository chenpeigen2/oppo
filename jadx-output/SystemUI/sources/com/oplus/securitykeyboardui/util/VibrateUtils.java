package com.oplus.securitykeyboardui.util;

import android.util.Log;
import com.oplus.content.OplusFeatureConfigManager;

/* loaded from: classes8.dex */
public abstract class VibrateUtils {
    public static boolean isLinearMotorVersion() {
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.vibrator_lmvibrator");
        } catch (Throwable th) {
            Log.e("VibrateUtils", "get isLinearMotorVersion failed. error = " + th.getMessage());
            return false;
        }
    }
}
