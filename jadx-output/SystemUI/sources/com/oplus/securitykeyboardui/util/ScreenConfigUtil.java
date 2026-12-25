package com.oplus.securitykeyboardui.util;

import android.content.Context;
import android.util.Log;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.keyguard.util.FeatureOption;

/* loaded from: classes8.dex */
public abstract class ScreenConfigUtil {
    public static boolean sIsPad;

    public static boolean isFoldScreen(Context context) {
        int identifier = context.getResources().getIdentifier(FeatureOption.FOLD_CONFIG_KEY, "bool", "android");
        if (identifier > 0) {
            return context.getResources().getBoolean(identifier);
        }
        try {
            if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold")) {
                if (!OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.fold_remap_display_disabled")) {
                    return true;
                }
            }
        } catch (Throwable th) {
            Log.e("ScreenConfigUtil", "get FEATURE_FOLD failed. error = " + th.getMessage());
        }
        try {
            if (isPad()) {
                return false;
            }
            return OplusFeatureConfigManager.getInstance().hasFeature(FantasyWindowDBConstants.FEATURE_COMPACT_WINDOW);
        } catch (Throwable th2) {
            Log.e("ScreenConfigUtil", "get OplusFeatureConfigManager failed. error = " + th2.getMessage());
            return false;
        }
    }

    public static boolean isPad() {
        try {
            sIsPad = OplusFeatureConfigManager.getInstance().hasFeature(FantasyWindowDBConstants.FEATURE_TABLET);
        } catch (Throwable th) {
            Log.e("ScreenConfigUtil", "get isPad failed. error = " + th.getMessage());
        }
        return sIsPad;
    }
}
