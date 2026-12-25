package com.oplus.systemui.notification.row;

import android.content.Context;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.theme.OplusThirdPartUtil;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotificationMenuRowItemResourceHelperKt {
    public static final String getDeleteItemLottieRes(Context context, MaterialColorMode materialColorMode) {
        if (!SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme) {
                return ScrimUtil.isLowGaussianLevel(context, false) ? 32 == (context.getResources().getConfiguration().uiMode & 48) ? "notification_menu_delete_icon_lottie_white_final.json" : "notification_menu_delete_icon_lottie_night_final.json" : materialColorMode != MaterialColorMode.NORMAL_LIGHT ? "notification_menu_delete_icon_lottie_white_final.json" : "notification_menu_delete_icon_lottie_night_final.json";
            }
        }
        return 32 == (context.getResources().getConfiguration().uiMode & 48) ? "notification_menu_delete_icon_lottie_white_final.json" : "notification_menu_delete_icon_lottie_night_final.json";
    }

    public static final boolean shouldShowDeleteAnimation(Context context) {
        if (ScrimUtil.isMiddleOrHighAnimLevel(context, false)) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme) {
                return true;
            }
        }
        return OplusThirdPartUtil.getDefaultTheme();
    }
}
