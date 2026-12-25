package com.oplus.systemui.notification.utlils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationColorUtil {
    public static final NotificationColorUtil INSTANCE = new NotificationColorUtil();
    private static final String TAG = "NotificationColorUtil";

    public static final int getCouiColorLabelPrimary(Context context) {
        return isGlobalThemeApplied(context) ? context.getResources().getColor(R.color.notification_color_primary_label_default) : context.getResources().getColor(R.color.coui_color_label_primary);
    }

    public static final int getCouiColorLabelSecondary(Context context) {
        return isGlobalThemeApplied(context) ? context.getResources().getColor(R.color.notification_color_secondary_label_default) : context.getResources().getColor(R.color.coui_color_label_secondary);
    }

    public static final int getCouiColorPrimaryNeutral(Context context) {
        return isGlobalThemeApplied(context) ? context.getResources().getColor(R.color.notification_color_primary_neutral_default) : context.getResources().getColor(R.color.coui_color_primary_neutral);
    }

    public static final int getCouiColorSecondaryNeutral(Context context) {
        return isGlobalThemeApplied(context) ? context.getResources().getColor(R.color.notification_color_secondary_neutral_default) : context.getResources().getColor(R.color.coui_color_secondary_neutral);
    }

    public static final int getDateTimeDefaultColor(Context context) {
        return ScrimUtil.isWallpaperBlurDisable() ? context.getColor(R.color.status_bar_qs_footer_text_color) : context.getResources().getColor(R.color.notification_panel_date_time_default_color);
    }

    public static final int getQSDateTimeColor(Context context) {
        if (!QsColorUtil.isTextNeedUseLightColorWhenLight(context, QsColorUtil.getQsColorState()) && isGlobalThemeApplied(context)) {
            return context.getColor(R.color.status_bar_qs_footer_text_color);
        }
        return getDateTimeDefaultColor(context);
    }

    public static final int getRemoteInputEditBgColor(Context context, int i) {
        return isGlobalThemeApplied(context) ? context.getResources().getColor(R.color.coui_color_container8_default) : context.getResources().getColor(R.color.remote_input_edit_Color);
    }

    public static final ColorStateList getRemoteInputMessageTextColor(Context context, ColorStateList colorStateList) throws Resources.NotFoundException {
        if (!isGlobalThemeApplied(context)) {
            return colorStateList;
        }
        ColorStateList colorStateList2 = context.getResources().getColorStateList(R.color.remote_input_text_default);
        colorStateList2.getClass();
        return colorStateList2;
    }

    public static final int getRemoteInputTextHintColor(Context context, int i) {
        return isGlobalThemeApplied(context) ? context.getColor(R.color.remote_input_hint_default) : i;
    }

    public static final boolean isColorChangedUnderThreshold(int i, int i2, int i3) {
        return Math.abs(Color.alpha(i) - Color.alpha(i2)) <= i3 && Math.abs(Color.red(i) - Color.red(i2)) <= i3 && Math.abs(Color.green(i) - Color.green(i2)) <= i3 && Math.abs(Color.blue(i) - Color.blue(i2)) <= i3;
    }

    public static final boolean isGlobalThemeApplied(Context context) {
        return QsColorUtil.isGlobalThemeApplied(context) || context.getResources().getBoolean(R.bool.notification_bg_drawable_global_theme_disable);
    }

    public final int getCouiColorButtonSubDisable(Context context) {
        return context.getResources().getColor(R.color.coui_button_sub_disable, context.getTheme());
    }

    public final int getNotificationIconColor(Context context) {
        return context.getResources().getColor(R.color.notification_popup_menu_icon_color, context.getTheme());
    }
}
