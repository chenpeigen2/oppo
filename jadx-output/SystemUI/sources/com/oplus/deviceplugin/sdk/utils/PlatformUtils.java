package com.oplus.deviceplugin.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.TypedValue;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.volume.utils.material.VolumeMaterialCapability;
import com.oplus.util.OplusPlatformLevelUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PlatformUtils {
    public static final String CLASSIC_DEVICE_CARD_BG = "status_qs_device_classic_rectangle_card_bg_inactive";
    public static final String CLASSIC_DEVICE_NOTCONNDE_CARD_BG = "status_qs_device_classic_rectangle_card_bg_active";
    public static final String COLORS_CARD_BG = "status_qs_device_classic_pattern_container_bg";
    public static final String COLORS_ID = "status_bar_qs_tile_icon_color_active";
    public static final String COLORS_ID_CHARGING = "status_qs_device_charging_image_color";
    public static final String COLORS_ID_CHARGING_UNDER = "status_qs_device_charging_image_color_under";
    public static final String COLORS_ID_TITLE = "status_bar_qs_highlight_tile_label_color_active";
    public static final String COLORS_ID_UN = "status_bar_qs_tile_icon_color_inactive";
    public static final String COLORS_ID_UNTITLE = "status_bar_qs_tile_label_color";
    public static final String META_SUPPORT_SYSTEMUI_LIGHT_MATERIAL_STROKE = "support_systemui_light_material_stroke";
    public static final String META_SUPPORT_SYSTEMUI_UNNECESSARY_4G_FEATURE = "support_systemui_unnecessary_4g_feature";
    public static final String PACKAGE_NAME = "com.android.systemui";
    private static final String RES_TYPE = "drawable";
    private static final String TAG = "PlatformUtils";
    private static volatile Boolean blurStrokeEnableCache;
    public static boolean isEditMode;
    private static volatile Boolean lightMaterialStrokeSupportCache;
    private static volatile Boolean unnecessary4GSupportCache;
    public static final PlatformUtils INSTANCE = new PlatformUtils();
    public static final int DEBUG_LEVEL = SystemProperties.getInt("debug.systemui.gaussblur_level", -1);
    public static final int ANIM_LEVEL = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
    public static final int CLASSIC_ANIM_LEVEL = SystemProperties.getInt("persist.sys.oplus.classic_anim_level", -1);
    public static boolean isSpotLightEffectEnable = COUIMaterialStateManager.INSTANCE.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release();

    public static final int getAttrColor(Context context, int i) {
        try {
            if (!shouldForceNightResource(context)) {
                return COUIContextUtil.getAttrColor(context, i);
            }
            TypedValue typedValue = new TypedValue();
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.uiMode = (configuration.uiMode & (-49)) | 32;
            Resources resources = context.createConfigurationContext(configuration).getResources();
            Resources.Theme themeNewTheme = resources.newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.applyStyle(context.getThemeResId(), true);
            if (themeNewTheme.resolveAttribute(i, typedValue, true)) {
                int i2 = typedValue.type;
                if (i2 >= 28 && i2 <= 31) {
                    return typedValue.data;
                }
                int i3 = typedValue.resourceId;
                if (i3 != 0) {
                    return resources.getColor(i3, themeNewTheme);
                }
                PluginLog.INSTANCE.e(TAG, "Attribute is not a color, type: " + i2);
            } else {
                PluginLog.INSTANCE.e(TAG, "Failed to resolve attribute: 0x" + Integer.toHexString(i));
            }
            return -1;
        } catch (IllegalArgumentException e) {
            PluginLog.INSTANCE.e(TAG, "getAttrColor error: " + e.getMessage());
            return -1;
        }
    }

    public static final Drawable getDrawable(Context context, int i) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | 32;
        if (shouldForceNightResource(context)) {
            context = context.createConfigurationContext(configuration);
        }
        return context.getDrawable(i);
    }

    public static final boolean getIsEditMode() {
        return isEditMode;
    }

    public static final boolean getSpotLightEffectEnable() {
        return isSpotLightEffectEnable;
    }

    @SuppressLint({"DiscouragedApi"})
    public static final Integer getSystemUIColor(String str, float f) throws Resources.NotFoundException {
        Context sysUiContext = GlobalManager.Companion.getInstance().getSysUiContext();
        ColorStateList colorStateList = ResourcesCompat.getColorStateList(sysUiContext.getTheme(), sysUiContext.getResources(), sysUiContext.getResources().getIdentifier(str, LauncherMessenger.KEY_COLOR, "com.android.systemui"));
        int i = (int) (255.0f * f);
        try {
            int color = Color.parseColor("#" + (colorStateList != null ? Integer.toHexString(colorStateList.getDefaultColor()) : null));
            return Integer.valueOf(Color.argb(i, Color.red(color), Color.green(color), Color.blue(color)));
        } catch (IllegalArgumentException e) {
            PluginLog.INSTANCE.e(TAG, "getSystemUIColor error=" + e.getMessage());
            return Integer.valueOf(Color.argb(i, 255, 255, 255));
        }
    }

    public static final Drawable getSystemUIDrawable(String str) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i(TAG, "getSystemUIDrawable name " + str);
        Context sysUiContext = GlobalManager.Companion.getInstance().getSysUiContext();
        try {
            Drawable drawable = sysUiContext.getDrawable(sysUiContext.getResources().getIdentifier(str, "drawable", "com.android.systemui"));
            pluginLog.i(TAG, "getSystemUIDrawable drawable " + drawable);
            return drawable;
        } catch (Resources.NotFoundException e) {
            PluginLog.INSTANCE.e(TAG, "getSystemUIDrawable error=" + e.getMessage());
            return null;
        }
    }

    public static final boolean isBlurEnable(Context context, Resources resources) {
        if (isClassicAnimLevelAtMostC3() && !isGlobalThemeApplied(resources)) {
            return true;
        }
        PluginLog pluginLog = PluginLog.INSTANCE;
        int i = DEBUG_LEVEL;
        int i2 = ANIM_LEVEL;
        pluginLog.i(TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "isLowGaussianLevel: DEBUG_LEVEL = ", ", ANIM_LEVEL = "));
        if (i != -1) {
            if (i >= 3) {
                return false;
            }
        } else if (i2 == -1) {
            int platformGaussianLevel = OplusPlatformLevelUtils.getInstance(context).getPlatformGaussianLevel();
            pluginLog.i(TAG, "getGaussianLevel level=" + platformGaussianLevel);
            if (platformGaussianLevel == 1) {
                return false;
            }
        } else if (i2 >= 3) {
            return false;
        }
        return !isGlobalThemeApplied(resources);
    }

    public static final boolean isBlurStrokeEnable(Context context) {
        Boolean bool = blurStrokeEnableCache;
        return bool != null ? bool.booleanValue() : refreshBlurStrokeEnable(context);
    }

    public static final boolean isClassicAnimLevelAtMostC3() {
        PluginLog pluginLog = PluginLog.INSTANCE;
        StringBuilder sb = new StringBuilder("isClassicAnimLevelAtMostC3 CLASSIC_ANIM_LEVEL: ");
        int i = CLASSIC_ANIM_LEVEL;
        sb.append(i);
        pluginLog.i(TAG, sb.toString());
        return i != -1 && i <= 2;
    }

    public static final boolean isDarkMode(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean isEditModeGlobalThemeApplied(Resources resources) {
        return resources.getBoolean(R.bool.status_bar_qs_icon_bg_drawable_global_theme);
    }

    public static final boolean isEffectiveMaterialBlurEnable(Context context) {
        return PluginUtils.isMaterialBlurEnable(context);
    }

    public static final boolean isGlobalThemeApplied(Resources resources) {
        return resources.getBoolean(R.bool.status_bar_qs_icon_bg_drawable_global_theme) && !isEditMode;
    }

    public static final boolean isHeightGaussianLevel() {
        PluginLog pluginLog = PluginLog.INSTANCE;
        int i = DEBUG_LEVEL;
        int i2 = ANIM_LEVEL;
        pluginLog.i(TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "isHeightGaussianLevel: DEBUG_LEVEL = ", ", ANIM_LEVEL = "));
        return i != -1 ? i >= 3 : i2 != -1 && i2 == 1;
    }

    public static final boolean isLightBlurEnable(Context context, Resources resources) {
        int i;
        if (isClassicAnimLevelAtMostC3()) {
            return false;
        }
        if (FluidGlassFeature.INSTANCE.isLightBlurDisabledFeature(context)) {
            PluginLog.INSTANCE.i(TAG, "isLightBlurDisabledFeature true");
            return false;
        }
        int i2 = DEBUG_LEVEL;
        if (i2 == -1 ? !((i = ANIM_LEVEL) == -1 || (i != 3 && i != 4)) : !(i2 != 3 && i2 != 4)) {
            if (!isGlobalThemeApplied(resources)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isLightBlurStrokeEnable(Context context) {
        boolean zBooleanValue;
        Boolean bool = lightMaterialStrokeSupportCache;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Boolean boolQuerySystemUiBooleanMetaData = querySystemUiBooleanMetaData(context, META_SUPPORT_SYSTEMUI_LIGHT_MATERIAL_STROKE);
            if (boolQuerySystemUiBooleanMetaData != null) {
                boolean zBooleanValue2 = boolQuerySystemUiBooleanMetaData.booleanValue();
                lightMaterialStrokeSupportCache = boolQuerySystemUiBooleanMetaData;
                zBooleanValue = zBooleanValue2;
            } else {
                zBooleanValue = false;
            }
        }
        return zBooleanValue && isBlurStrokeEnable(context);
    }

    public static final boolean isSystemUiUnnecessary4gFeatureSupported(Context context) {
        Boolean bool = unnecessary4GSupportCache;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolQuerySystemUiBooleanMetaData = querySystemUiBooleanMetaData(context, META_SUPPORT_SYSTEMUI_UNNECESSARY_4G_FEATURE);
        if (boolQuerySystemUiBooleanMetaData == null) {
            return false;
        }
        boolean zBooleanValue = boolQuerySystemUiBooleanMetaData.booleanValue();
        unnecessary4GSupportCache = boolQuerySystemUiBooleanMetaData;
        return zBooleanValue;
    }

    public static final Boolean querySystemUiBooleanMetaData(Context context, String str) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo("com.android.systemui", 128).metaData;
            boolean z = bundle != null ? bundle.getBoolean(str, false) : false;
            PluginLog.INSTANCE.i(TAG, "querySystemUiBooleanMetaData key=" + str + " supported=" + z);
            return Boolean.valueOf(z);
        } catch (Exception e) {
            PluginLog pluginLog = PluginLog.INSTANCE;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("querySystemUiBooleanMetaData key=", str, " error=", simpleName, UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            sbM.append(message);
            pluginLog.e(TAG, sbM.toString());
            return null;
        }
    }

    public static final boolean refreshBlurStrokeEnable(Context context) {
        Context contextCreateCurrentUserContext = PluginUtils.createCurrentUserContext(context);
        boolean z = PluginUtils.safeGetSettingSystemIntForUser(contextCreateCurrentUserContext, VolumeMaterialCapability.MATERIAL_STROKE_ENABLE_KEY) == 1;
        blurStrokeEnableCache = Boolean.valueOf(z);
        PluginLog.INSTANCE.d(TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("refreshBlurStrokeEnable enable=", z, ", userId=", contextCreateCurrentUserContext.getUserId()));
        return z;
    }

    public static final void setEditMode(boolean z) {
        isEditMode = z;
    }

    public static final void setSpotLightEffectEnable(boolean z) {
        PluginLog.INSTANCE.d(TAG, "setSpotLightEffectEnable enable = " + z);
        isSpotLightEffectEnable = z;
    }

    public static final boolean shouldForceNightResource(Context context) {
        Resources resources = context.getResources();
        resources.getClass();
        if (isBlurEnable(context, resources)) {
            return true;
        }
        return isLightBlurEnable(context, resources) && isLightBlurStrokeEnable(context);
    }
}
