package com.oplusos.systemui.common.util;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.util.OplusDarkModeUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnePlusQsColorUtil {
    public static final OnePlusQsColorUtil INSTANCE = new OnePlusQsColorUtil();
    private static final String TAG = "OnePlusQsColorUtil";
    public static boolean enableSeparateNotificationAndQS;
    public static boolean enableTwoToneTheme;

    public static final boolean getEnableTwoToneThemeState() {
        return enableTwoToneTheme;
    }

    public static final boolean getSeparateNotificationAndQSState() {
        return enableSeparateNotificationAndQS;
    }

    public static final boolean isNeedSeparateDarkThemeColor(Context context) {
        return !OplusDarkModeUtil.isNightMode(context) && enableSeparateNotificationAndQS;
    }

    public static final int obtainOnePlusColorForQsPanelBackground(Context context) {
        return context.getColor(R.color.oneplus_status_bar_qs_tile_bg_color_inactive);
    }

    public static final int obtainOnePlusColorForTileUnavailable(Context context) {
        return context.getColor(R.color.oneplus_status_bar_qs_tile_bg_color_unavailable);
    }

    public static final void setEnableTwoToneThemeState(boolean z) {
        enableTwoToneTheme = z;
    }

    public static final void setSeparateNotificationAndQSState(boolean z) {
        enableSeparateNotificationAndQS = z;
    }

    public final boolean getEnableSeparateNotificationAndQS() {
        return enableSeparateNotificationAndQS;
    }

    public final boolean getEnableTwoToneTheme() {
        return enableTwoToneTheme;
    }

    public final void setEnableSeparateNotificationAndQS(boolean z) {
        enableSeparateNotificationAndQS = z;
    }

    public final void setEnableTwoToneTheme(boolean z) {
        enableTwoToneTheme = z;
    }
}
