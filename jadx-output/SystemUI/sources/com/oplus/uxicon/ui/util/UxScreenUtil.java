package com.oplus.uxicon.ui.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.OplusBaseConfiguration;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.Log;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.keyguard.util.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class UxScreenUtil {
    public static int sFgSizeEndId;
    public static int sFgSizeStartId;
    public static boolean sIsFoldSmallScreen;
    public static boolean sIsSupportThemeIcon;

    public static int getID(Context context, String str) {
        return context.getResources().getIdentifier(str, "integer", context.getPackageName());
    }

    public static void initUxScreenInfo(Context context) {
        if ((isFoldScreen(context.getResources()) && Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1) == 0) != sIsFoldSmallScreen || sFgSizeStartId == 0) {
            boolean z = isFoldScreen(context.getResources()) && Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1) == 0;
            try {
                if (z) {
                    sFgSizeStartId = getID(context, "small_screen_foreground_size_start");
                    sFgSizeEndId = getID(context, "small_screen_foreground_size_end");
                    getID(context, "small_screen_ux_icon_size_start");
                    getID(context, "small_screen_ux_icon_size_end");
                    getID(context, "small_screen_ux_icon_size_default");
                } else if (OplusFeatureConfigManager.getInstance().hasFeature(FantasyWindowDBConstants.FEATURE_TABLET)) {
                    sFgSizeStartId = getID(context, "pad_screen_foreground_size_start");
                    sFgSizeEndId = getID(context, "pad_screen_foreground_size_end");
                    getID(context, "pad_screen_icon_size_start");
                    getID(context, "pad_screen_icon_size_end");
                    getID(context, "pad_screen_icon_size_default");
                } else if (!sIsSupportThemeIcon || supportUxIcon()) {
                    sFgSizeStartId = getID(context, "ux_foreground_size_start");
                    sFgSizeEndId = getID(context, "ux_foreground_size_end");
                    getID(context, "ux_icon_size_start");
                    getID(context, "ux_icon_size_end");
                    getID(context, "ux_icon_size_default");
                } else {
                    sFgSizeStartId = getID(context, "ux_foreground_size_start");
                    sFgSizeEndId = getID(context, "ux_foreground_size_end");
                    getID(context, "ux_icon_size_start");
                    getID(context, "ux_themed_icon_size_end");
                    getID(context, "ux_themed_icon_size_default");
                }
            } catch (Exception e) {
                Log.d("UxScreenUtil", "error: " + e);
            }
            sIsFoldSmallScreen = z;
            isFoldScreen(context.getResources());
            if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold")) {
                OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.fold_remap_display_disabled");
            }
        }
    }

    public static boolean isFoldScreen(Resources resources) {
        int identifier = resources.getIdentifier(FeatureOption.FOLD_CONFIG_KEY, "bool", "android");
        if (identifier > 0 && resources.getBoolean(identifier)) {
            return true;
        }
        if (OplusFeatureConfigManager.getInstance().hasFeature(FantasyWindowDBConstants.FEATURE_TABLET)) {
            return false;
        }
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold");
    }

    public static void setIsSupportThemeIcon(boolean z) {
        sIsSupportThemeIcon = z;
    }

    public static boolean supportUxIcon() {
        try {
            OplusBaseConfiguration configuration = ActivityManager.getService().getConfiguration();
            if (!OplusBaseConfiguration.class.isInstance(configuration)) {
                configuration = null;
            }
            if (configuration != null && configuration.getOplusExtraConfiguration() != null) {
                long j = configuration.getOplusExtraConfiguration().mThemeChangedFlags;
                boolean z = (16 & j) == 0;
                Log.d("supportUxIcon", "themeflag " + j + " is supportUxIcon : " + z);
                return z;
            }
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("supportUxIcon failed.Fail message is "), "supportUxIcon");
        }
        return true;
    }
}
