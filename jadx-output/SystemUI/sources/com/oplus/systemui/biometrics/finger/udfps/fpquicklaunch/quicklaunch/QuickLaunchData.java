package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Region;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchData implements IReinitializeCallback {
    public static final String ALIPAY_PACKAGE_NAME = "com.eg.android.AlipayGphone";
    public static final String BREENO_CLASS_NAME = "com.heytap.speechassist.launcher.SpeechAssistMainActivity";
    public static final String BREENO_PACKAGE_NAME = "com.heytap.speechassist";
    public static final String BREENO_SERVICE_NAME = "com.heytap.speechassist.core.SpeechService";
    public static final String KGD_QUICK_LAUNCH_CONFIG_KEY = "sys_keyguard_quick_launch_config";
    public static final String KGD_QUICK_LAUNCH_CONFIG_NAME = "sys_keyguard_quick_launch_config.xml";
    public static final String KGD_QUICK_LAUNCH_GESTURE_ANIMATION_JSON = "fp_ql_gesture_animation.json";
    public static final String OCR_SCANNER_PACKAGE_NAME = "com.coloros.ocrscanner";
    private static final String TAG = "QuickLaunchData";
    public static int editIconSize = 0;
    public static int editLayoutMarginBottom = 0;
    public static int editLayoutSize = 0;
    public static int editRegionHeight = 0;
    public static int editShowY = 0;
    public static int foregroundIconSize = 0;
    private static Region fpValidArea = null;
    public static int gestureMarginBottom = 0;
    public static int gestureViewHeight = 0;
    public static int gestureViewWidth = 0;
    public static int iconSize = 303;
    public static int imageLayoutSize = 0;
    public static int imageSize = 0;
    public static int labelTextMarginBottom = 0;
    public static int labelTextMarginTop = 0;
    public static float labelTextSize = 0.0f;
    public static float maxAngle = 180.0f;
    public static int maxItems = 5;
    public static int moveEnd;
    public static int moveStart;
    public static int nameTextMarginBottom;
    public static float nameTextSize;
    public static int roundIconSize;
    public static int secondImageSize;
    public static int tipsTextMarginBottom;
    public static float tipsTextSize;
    public static final QuickLaunchData INSTANCE = new QuickLaunchData();
    public static int iconMarginBottom = 624 - (303 / 2);

    public final int getEditIconSize() {
        return editIconSize;
    }

    public final int getEditLayoutMarginBottom() {
        return editLayoutMarginBottom;
    }

    public final int getEditLayoutSize() {
        return editLayoutSize;
    }

    public final int getEditRegionHeight() {
        return editRegionHeight;
    }

    public final int getEditShowY() {
        return editShowY;
    }

    public final int getForegroundIconSize() {
        return foregroundIconSize;
    }

    public final Region getFpValidArea() {
        return fpValidArea;
    }

    public final int getGestureMarginBottom() {
        return gestureMarginBottom;
    }

    public final int getGestureViewHeight() {
        return gestureViewHeight;
    }

    public final int getGestureViewWidth() {
        return gestureViewWidth;
    }

    public final int getIconMarginBottom() {
        return iconMarginBottom;
    }

    public final int getIconSize() {
        return iconSize;
    }

    public final int getImageLayoutSize() {
        return imageLayoutSize;
    }

    public final int getImageSize() {
        return imageSize;
    }

    public final int getLabelTextMarginBottom() {
        return labelTextMarginBottom;
    }

    public final int getLabelTextMarginTop() {
        return labelTextMarginTop;
    }

    public final float getLabelTextSize() {
        return labelTextSize;
    }

    public final float getMaxAngle() {
        return maxAngle;
    }

    public final int getMaxItems() {
        return maxItems;
    }

    public final int getMoveEnd() {
        return moveEnd;
    }

    public final int getMoveStart() {
        return moveStart;
    }

    public final int getNameTextMarginBottom() {
        return nameTextMarginBottom;
    }

    public final float getNameTextSize() {
        return nameTextSize;
    }

    public final int getRoundIconSize() {
        return roundIconSize;
    }

    public final int getSecondImageSize() {
        return secondImageSize;
    }

    public final int getTipsTextMarginBottom() {
        return tipsTextMarginBottom;
    }

    public final float getTipsTextSize() {
        return tipsTextSize;
    }

    public final void initData(Context context) {
        ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
        int baseDisplayWidth = companion.getInstance(context).getBaseDisplayWidth();
        int baseDisplayHeight = companion.getInstance(context).getBaseDisplayHeight();
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        iconSize = keyguardFingerprintUtils.getPressedIconSize();
        iconMarginBottom = keyguardFingerprintUtils.getIconMarginBottom() - (iconSize / 2);
        maxItems = context.getResources().getInteger(R.integer.kgd_fp_ql_app_nums);
        maxAngle = context.getResources().getInteger(R.integer.kgd_fp_ql_diffusion_angle);
        KeyguardUtils.Companion companion2 = KeyguardUtils.Companion;
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(companion2, context, false, 6);
        Resources resources = contextUpdateDisplayConfiguration$default != null ? contextUpdateDisplayConfiguration$default.getResources() : null;
        if (resources != null) {
            imageLayoutSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_image_layout_size);
            imageSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_image_size);
            secondImageSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_shortcut_second_app_size);
            int dimensionPixelSize = companion2.isSimpleMode(context) ? resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_image_move_end_simple_mode) : resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_image_move_end);
            moveEnd = dimensionPixelSize;
            moveStart = dimensionPixelSize - resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_image_move_distance);
            roundIconSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_round_icon_size);
            foregroundIconSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_foreground_icon_size);
            nameTextMarginBottom = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_app_or_shortcuts_name_margin_bottom) + iconMarginBottom;
            nameTextSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_app_or_shortcuts_name_text_size);
            labelTextMarginBottom = (iconSize / 2) + resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_shortcuts_label_margin_bottom) + iconMarginBottom;
            labelTextMarginTop = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_shortcuts_label_margin_top);
            labelTextSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_shortcuts_label_text_size);
            tipsTextMarginBottom = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_long_press_tips_margin_bottom);
            tipsTextSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_long_press_tips_text_size);
            int i = ((iconSize / 2) + iconMarginBottom) - (imageLayoutSize / 2);
            int dimensionPixelSize2 = i - resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_edit_layout_margin_top);
            editRegionHeight = dimensionPixelSize2;
            if (dimensionPixelSize2 < resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_edit_region_height)) {
                editRegionHeight = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_edit_region_height);
            }
            editIconSize = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_edit_icon_size);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_edit_layout_size);
            editLayoutSize = dimensionPixelSize3;
            editLayoutMarginBottom = (((iconSize / 2) + iconMarginBottom) - (imageLayoutSize / 2)) - dimensionPixelSize3;
            editShowY = (baseDisplayHeight - i) + ((i - editRegionHeight) / 2);
            gestureViewWidth = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_gesture_anim_view_width);
            gestureViewHeight = resources.getDimensionPixelSize(R.dimen.kgd_fp_ql_gesture_anim_view_height);
        }
        gestureMarginBottom = iconMarginBottom;
        int i2 = iconSize / 2;
        fpValidArea = new Region(new Rect((r0 - i2) - 125, (r7 - r3) - 125, i2 + (baseDisplayWidth / 2) + 125, (baseDisplayHeight - iconMarginBottom) + 125));
        FpQLHelper.Companion.getInstance(context).loadAppBlackList();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.IReinitializeCallback
    public void reinitialize(Context context) {
        initData(context);
    }

    public final void setEditIconSize(int i) {
        editIconSize = i;
    }

    public final void setEditLayoutMarginBottom(int i) {
        editLayoutMarginBottom = i;
    }

    public final void setEditLayoutSize(int i) {
        editLayoutSize = i;
    }

    public final void setEditRegionHeight(int i) {
        editRegionHeight = i;
    }

    public final void setEditShowY(int i) {
        editShowY = i;
    }

    public final void setForegroundIconSize(int i) {
        foregroundIconSize = i;
    }

    public final void setFpValidArea(Region region) {
        fpValidArea = region;
    }

    public final void setGestureMarginBottom(int i) {
        gestureMarginBottom = i;
    }

    public final void setGestureViewHeight(int i) {
        gestureViewHeight = i;
    }

    public final void setGestureViewWidth(int i) {
        gestureViewWidth = i;
    }

    public final void setIconMarginBottom(int i) {
        iconMarginBottom = i;
    }

    public final void setIconSize(int i) {
        iconSize = i;
    }

    public final void setImageLayoutSize(int i) {
        imageLayoutSize = i;
    }

    public final void setImageSize(int i) {
        imageSize = i;
    }

    public final void setLabelTextMarginBottom(int i) {
        labelTextMarginBottom = i;
    }

    public final void setLabelTextMarginTop(int i) {
        labelTextMarginTop = i;
    }

    public final void setLabelTextSize(float f) {
        labelTextSize = f;
    }

    public final void setMaxAngle(float f) {
        maxAngle = f;
    }

    public final void setMaxItems(int i) {
        maxItems = i;
    }

    public final void setMoveEnd(int i) {
        moveEnd = i;
    }

    public final void setMoveStart(int i) {
        moveStart = i;
    }

    public final void setNameTextMarginBottom(int i) {
        nameTextMarginBottom = i;
    }

    public final void setNameTextSize(float f) {
        nameTextSize = f;
    }

    public final void setRoundIconSize(int i) {
        roundIconSize = i;
    }

    public final void setSecondImageSize(int i) {
        secondImageSize = i;
    }

    public final void setTipsTextMarginBottom(int i) {
        tipsTextMarginBottom = i;
    }

    public final void setTipsTextSize(float f) {
        tipsTextSize = f;
    }
}
