package com.oplus.systemui.notification.row.material;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ContextThemeWrapper;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMaterialColorConfig {
    public static final NotificationMaterialColorConfig INSTANCE;
    private static final String TAG = "NotificationMaterialColorConfig";
    public static int buttonBgMaterialColor;
    public static int buttonTextMaterialColor;
    private static PorterDuffColorFilter buttonTextMaterialColorFilter;
    public static int commonTextMaterialColor;
    private static final Lazy context$delegate;
    public static int couiColorButtonSubDisableDark;
    public static int couiColorButtonSubDisableLight;
    public static int couiColorContainer16Dark;
    public static int couiColorContainer16Light;
    public static int couiColorLabelPrimaryDark;
    public static int couiColorLabelPrimaryLight;
    public static int couiColorLabelSecondaryDark;
    public static int couiColorLabelSecondaryLight;
    public static int couiColorPrimaryNeutralDark;
    private static PorterDuffColorFilter couiColorPrimaryNeutralFilterDark;
    private static PorterDuffColorFilter couiColorPrimaryNeutralFilterLight;
    public static int couiColorPrimaryNeutralLight;
    public static int couiColorSecondaryNeutralDark;
    public static int couiColorSecondaryNeutralLight;
    public static int defaultNotificationIconFilterColorDark;
    public static int defaultNotificationIconFilterColorLight;
    public static int expandBtnAreaMaterialColor;
    public static int expandHeaderArrowColor;
    public static int expandHeaderArrowReverseColor;
    public static int expandHeaderTextColor;
    public static int expandHeaderTextReverseColor;
    public static int inputHintMaterialColor;
    public static int notificationIconBgColor;
    public static int notificationIconColorDark;
    public static int notificationIconColorLight;
    private static final OplusContrastColorUtil oplusContrastColorUtil;
    public static int progressBgMaterialColor;
    public static int progressFgMaterialColor;
    public static int progressFgNormalColor;
    public static int settingIconColorDark;
    public static int settingIconColorLight;
    public static int settingIconMaterialColor;
    public static int smallIconColorDark;
    public static int smallIconColorLight;
    public static int smallIconMaterialColor;

    static {
        NotificationMaterialColorConfig notificationMaterialColorConfig = new NotificationMaterialColorConfig();
        INSTANCE = notificationMaterialColorConfig;
        context$delegate = LazyKt__LazyJVMKt.lazy(new NotificationMaterialColorConfig$$ExternalSyntheticLambda0());
        couiColorPrimaryNeutralLight = NotificationColorUtil.getCouiColorPrimaryNeutral(notificationMaterialColorConfig.getContext());
        couiColorSecondaryNeutralLight = NotificationColorUtil.getCouiColorSecondaryNeutral(notificationMaterialColorConfig.getContext());
        couiColorLabelPrimaryLight = NotificationColorUtil.getCouiColorLabelPrimary(notificationMaterialColorConfig.getContext());
        couiColorLabelSecondaryLight = NotificationColorUtil.getCouiColorLabelSecondary(notificationMaterialColorConfig.getContext());
        NotificationColorUtil notificationColorUtil = NotificationColorUtil.INSTANCE;
        couiColorButtonSubDisableLight = notificationColorUtil.getCouiColorButtonSubDisable(notificationMaterialColorConfig.getContext());
        notificationIconColorLight = notificationColorUtil.getNotificationIconColor(notificationMaterialColorConfig.getContext());
        couiColorPrimaryNeutralDark = NotificationColorUtil.getCouiColorPrimaryNeutral(notificationMaterialColorConfig.getContext());
        couiColorSecondaryNeutralDark = NotificationColorUtil.getCouiColorSecondaryNeutral(notificationMaterialColorConfig.getContext());
        couiColorLabelPrimaryDark = NotificationColorUtil.getCouiColorLabelPrimary(notificationMaterialColorConfig.getContext());
        couiColorLabelSecondaryDark = NotificationColorUtil.getCouiColorLabelSecondary(notificationMaterialColorConfig.getContext());
        couiColorButtonSubDisableDark = notificationColorUtil.getCouiColorButtonSubDisable(notificationMaterialColorConfig.getContext());
        notificationIconColorDark = notificationColorUtil.getNotificationIconColor(notificationMaterialColorConfig.getContext());
        settingIconMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_setting_menu_row_color, notificationMaterialColorConfig.getContext().getTheme());
        commonTextMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_text_color_common, notificationMaterialColorConfig.getContext().getTheme());
        expandBtnAreaMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_expand_button_area, notificationMaterialColorConfig.getContext().getTheme());
        buttonBgMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_action_btn_bg, notificationMaterialColorConfig.getContext().getTheme());
        buttonTextMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_color_button_text, notificationMaterialColorConfig.getContext().getTheme());
        inputHintMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_input_text_hint, notificationMaterialColorConfig.getContext().getTheme());
        progressBgMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_progress_background_color, notificationMaterialColorConfig.getContext().getTheme());
        progressFgMaterialColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_material_blur_progress_color, notificationMaterialColorConfig.getContext().getTheme());
        expandHeaderTextReverseColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_expand_header_text_reverse_color, notificationMaterialColorConfig.getContext().getTheme());
        expandHeaderTextColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_expand_header_text_color, notificationMaterialColorConfig.getContext().getTheme());
        expandHeaderArrowReverseColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_expand_header_arrow_reverse_color, notificationMaterialColorConfig.getContext().getTheme());
        expandHeaderArrowColor = notificationMaterialColorConfig.getContext().getResources().getColor(R.color.notification_expand_header_arrow_color, notificationMaterialColorConfig.getContext().getTheme());
        oplusContrastColorUtil = OplusContrastColorUtil.getInstance(notificationMaterialColorConfig.getContext());
    }

    private final Context getContext() {
        return (Context) context$delegate.getValue();
    }

    public final int getButtonBgMaterialColor() {
        return buttonBgMaterialColor;
    }

    public final int getButtonTextMaterialColor() {
        return buttonTextMaterialColor;
    }

    public final PorterDuffColorFilter getButtonTextMaterialColorFilter() {
        return buttonTextMaterialColorFilter;
    }

    public final int getCommonTextMaterialColor() {
        return commonTextMaterialColor;
    }

    public final int getCouiColorButtonSubDisableDark() {
        return couiColorButtonSubDisableDark;
    }

    public final int getCouiColorButtonSubDisableLight() {
        return couiColorButtonSubDisableLight;
    }

    public final int getCouiColorContainer16Dark() {
        return couiColorContainer16Dark;
    }

    public final int getCouiColorContainer16Light() {
        return couiColorContainer16Light;
    }

    public final int getCouiColorLabelPrimaryDark() {
        return couiColorLabelPrimaryDark;
    }

    public final int getCouiColorLabelPrimaryLight() {
        return couiColorLabelPrimaryLight;
    }

    public final int getCouiColorLabelSecondaryDark() {
        return couiColorLabelSecondaryDark;
    }

    public final int getCouiColorLabelSecondaryLight() {
        return couiColorLabelSecondaryLight;
    }

    public final int getCouiColorPrimaryNeutralDark() {
        return couiColorPrimaryNeutralDark;
    }

    public final PorterDuffColorFilter getCouiColorPrimaryNeutralFilterDark() {
        return couiColorPrimaryNeutralFilterDark;
    }

    public final PorterDuffColorFilter getCouiColorPrimaryNeutralFilterLight() {
        return couiColorPrimaryNeutralFilterLight;
    }

    public final int getCouiColorPrimaryNeutralLight() {
        return couiColorPrimaryNeutralLight;
    }

    public final int getCouiColorSecondaryNeutralDark() {
        return couiColorSecondaryNeutralDark;
    }

    public final int getCouiColorSecondaryNeutralLight() {
        return couiColorSecondaryNeutralLight;
    }

    public final int getDefaultNotificationIconFilterColorDark() {
        return defaultNotificationIconFilterColorDark;
    }

    public final int getDefaultNotificationIconFilterColorLight() {
        return defaultNotificationIconFilterColorLight;
    }

    public final int getExpandBtnAreaMaterialColor() {
        return expandBtnAreaMaterialColor;
    }

    public final int getExpandHeaderArrowColor() {
        return expandHeaderArrowColor;
    }

    public final int getExpandHeaderArrowReverseColor() {
        return expandHeaderArrowReverseColor;
    }

    public final int getExpandHeaderTextColor() {
        return expandHeaderTextColor;
    }

    public final int getExpandHeaderTextReverseColor() {
        return expandHeaderTextReverseColor;
    }

    public final int getInputHintMaterialColor() {
        return inputHintMaterialColor;
    }

    public final int getNotificationIconBgColor() {
        return notificationIconBgColor;
    }

    public final int getNotificationIconColorDark() {
        return notificationIconColorDark;
    }

    public final int getNotificationIconColorLight() {
        return notificationIconColorLight;
    }

    public final OplusContrastColorUtil getOplusContrastColorUtil() {
        return oplusContrastColorUtil;
    }

    public final Context getOrCreateContext(boolean z) {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.uiMode & 48;
        int i2 = z ? 32 : 16;
        if (i == i2) {
            return getContext();
        }
        Configuration configuration2 = new Configuration(configuration);
        configuration2.uiMode = (configuration2.uiMode & (-49)) | i2;
        return new ContextThemeWrapper(getContext().createConfigurationContext(configuration2), z ? R.style.Theme_SystemUI : R.style.Theme_NotificationMaterialPaletteLight);
    }

    public final int getProgressBgMaterialColor() {
        return progressBgMaterialColor;
    }

    public final int getProgressFgMaterialColor() {
        return progressFgMaterialColor;
    }

    public final int getProgressFgNormalColor() {
        return progressFgNormalColor;
    }

    public final int getQSDateTimeColor() {
        return 0;
    }

    public final int getSettingIconColorDark() {
        return settingIconColorDark;
    }

    public final int getSettingIconColorLight() {
        return settingIconColorLight;
    }

    public final int getSettingIconMaterialColor() {
        return settingIconMaterialColor;
    }

    public final int getSmallIconColorDark() {
        return smallIconColorDark;
    }

    public final int getSmallIconColorLight() {
        return smallIconColorLight;
    }

    public final int getSmallIconMaterialColor() {
        return smallIconMaterialColor;
    }

    public final void loadConfig(String str) {
        if (ScrimUtil.isMiddleOrHighAnimLevel(getContext(), false)) {
            settingIconMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_setting_menu_row_color, getContext().getTheme());
            commonTextMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_text_color_common, getContext().getTheme());
            expandBtnAreaMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_expand_button_area, getContext().getTheme());
            buttonBgMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_action_btn_bg, getContext().getTheme());
            buttonTextMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_color_button_text, getContext().getTheme());
            inputHintMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_input_text_hint, getContext().getTheme());
            progressBgMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_progress_background_color, getContext().getTheme());
            progressFgMaterialColor = getContext().getResources().getColor(R.color.notification_material_blur_progress_color, getContext().getTheme());
            smallIconMaterialColor = commonTextMaterialColor;
            buttonTextMaterialColorFilter = new PorterDuffColorFilter(expandBtnAreaMaterialColor, PorterDuff.Mode.SRC_IN);
            notificationIconBgColor = getContext().getResources().getColor(R.color.notification_icon_background_color, getContext().getTheme());
        }
        expandHeaderTextReverseColor = getContext().getResources().getColor(R.color.notification_expand_header_text_reverse_color, getContext().getTheme());
        expandHeaderTextColor = getContext().getResources().getColor(R.color.notification_expand_header_text_color, getContext().getTheme());
        expandHeaderArrowReverseColor = getContext().getResources().getColor(R.color.notification_expand_header_arrow_reverse_color, getContext().getTheme());
        expandHeaderArrowColor = getContext().getResources().getColor(R.color.notification_expand_header_arrow_color, getContext().getTheme());
        progressFgNormalColor = QSFragmentHelper.getInstance().getActiveColorWithDarkMode(getContext());
        Context orCreateContext = getOrCreateContext(false);
        Context orCreateContext2 = getOrCreateContext(true);
        couiColorPrimaryNeutralLight = NotificationColorUtil.getCouiColorPrimaryNeutral(orCreateContext);
        couiColorSecondaryNeutralLight = NotificationColorUtil.getCouiColorSecondaryNeutral(orCreateContext);
        couiColorLabelPrimaryLight = NotificationColorUtil.getCouiColorLabelPrimary(orCreateContext);
        couiColorLabelSecondaryLight = NotificationColorUtil.getCouiColorLabelSecondary(orCreateContext);
        NotificationColorUtil notificationColorUtil = NotificationColorUtil.INSTANCE;
        couiColorButtonSubDisableLight = notificationColorUtil.getCouiColorButtonSubDisable(orCreateContext);
        notificationIconColorLight = notificationColorUtil.getNotificationIconColor(orCreateContext);
        OplusContrastColorUtil oplusContrastColorUtil2 = oplusContrastColorUtil;
        smallIconColorLight = oplusContrastColorUtil2 != null ? OplusContrastColorUtil.calculateContrastColor(orCreateContext, null) : 0;
        settingIconColorLight = orCreateContext.getResources().getColor(R.color.notification_setting_menu_row_color, orCreateContext.getTheme());
        int i = couiColorSecondaryNeutralLight;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        couiColorPrimaryNeutralFilterLight = new PorterDuffColorFilter(i, mode);
        defaultNotificationIconFilterColorLight = orCreateContext.getResources().getColor(R.color.notification_icon_filter, orCreateContext.getTheme());
        couiColorContainer16Light = COUIContextUtil.getAttrColor(orCreateContext, R.attr.couiColorContainer16);
        couiColorPrimaryNeutralDark = NotificationColorUtil.getCouiColorPrimaryNeutral(orCreateContext2);
        couiColorSecondaryNeutralDark = NotificationColorUtil.getCouiColorSecondaryNeutral(orCreateContext2);
        couiColorLabelPrimaryDark = NotificationColorUtil.getCouiColorLabelPrimary(orCreateContext2);
        couiColorLabelSecondaryDark = NotificationColorUtil.getCouiColorLabelSecondary(orCreateContext2);
        couiColorButtonSubDisableDark = notificationColorUtil.getCouiColorButtonSubDisable(orCreateContext2);
        notificationIconColorDark = notificationColorUtil.getNotificationIconColor(orCreateContext2);
        smallIconColorDark = oplusContrastColorUtil2 != null ? OplusContrastColorUtil.calculateContrastColor(orCreateContext2, null) : 0;
        settingIconColorDark = orCreateContext2.getResources().getColor(R.color.notification_setting_menu_row_color, orCreateContext2.getTheme());
        couiColorPrimaryNeutralFilterDark = new PorterDuffColorFilter(couiColorSecondaryNeutralDark, mode);
        defaultNotificationIconFilterColorDark = orCreateContext2.getResources().getColor(R.color.notification_icon_filter, orCreateContext2.getTheme());
        couiColorContainer16Dark = COUIContextUtil.getAttrColor(orCreateContext2, R.attr.couiColorContainer16);
        NotificationColorPalette.Companion.getClass();
        NotificationColorPalette.cachedMaterial = null;
        NotificationColorPalette.cachedNormalLight = null;
        NotificationColorPalette.cachedNormalDark = null;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, CursorUtil$$ExternalSyntheticOutline0.m("loadConfig: color:", Integer.toHexString(couiColorPrimaryNeutralLight), ", reason:", str), null, 8);
    }

    public final void onConfigurationChanged(String str) {
        loadConfig(str);
    }

    public final void setButtonTextMaterialColorFilter(PorterDuffColorFilter porterDuffColorFilter) {
        buttonTextMaterialColorFilter = porterDuffColorFilter;
    }
}
