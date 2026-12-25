package com.oplusos.systemui.common.util;

import android.content.Context;
import android.os.SystemProperties;
import com.oplus.util.OplusPlatformLevelUtils;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ScrimUtil {
    public static final String ANIM_DYNAMIC_BLUR;
    public static final int ANIM_LEVEL;
    public static final int ANIM_LEVEL_CLASSIC;
    public static final int DEBUG_LEVEL = SystemProperties.getInt("debug.systemui.gaussblur_level", -1);
    public static final boolean IS_4GB_DEVICE;
    public static final int PERSIST_SYS_OPLUS_ANIM_LEVEL;

    static {
        SystemProperties.getInt("ro.oplus.volume.gaussianlevel", -1);
        int i = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        ANIM_LEVEL_CLASSIC = SystemProperties.getInt("persist.sys.oplus.classic_anim_level", -1);
        int classicAnimLevel = getClassicAnimLevel();
        if (classicAnimLevel != -1) {
            i = classicAnimLevel;
        }
        ANIM_LEVEL = i;
        ANIM_DYNAMIC_BLUR = SystemProperties.get("persist.sys.oplus.systemui.dynamic_blur", "false");
        PERSIST_SYS_OPLUS_ANIM_LEVEL = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        IS_4GB_DEVICE = SystemProperties.getBoolean("ro.oplus.4gb_device", false);
    }

    public static int getAnimLevel(boolean z) {
        int i = DEBUG_LEVEL;
        return i != -1 ? i : z ? PERSIST_SYS_OPLUS_ANIM_LEVEL : ANIM_LEVEL;
    }

    public static int getClassicAnimLevel() {
        return ANIM_LEVEL_CLASSIC;
    }

    public static boolean isBAnimLevel(boolean z) {
        int i = DEBUG_LEVEL;
        return i != -1 ? i == 4 : z ? PERSIST_SYS_OPLUS_ANIM_LEVEL == 4 : ANIM_LEVEL == 4;
    }

    public static boolean isBPAnimLevel(boolean z) {
        int i = DEBUG_LEVEL;
        return i != -1 ? i == 3 : z ? PERSIST_SYS_OPLUS_ANIM_LEVEL == 3 : ANIM_LEVEL == 3;
    }

    public static boolean isC3AnimLevel() {
        return ANIM_LEVEL_CLASSIC == 2;
    }

    public static boolean isClassicAnimLevel() {
        return ANIM_LEVEL_CLASSIC != -1;
    }

    public static boolean isHighGaussianLevel(Context context) {
        int i = DEBUG_LEVEL;
        if (i == -1) {
            int i2 = ANIM_LEVEL;
            if (i2 != -1) {
                if (i2 != 1) {
                    return false;
                }
            } else if (OplusPlatformLevelUtils.getInstance(context).getPlatformGaussianLevel() != 3) {
                return false;
            }
        } else if (i != 1) {
            return false;
        }
        return true;
    }

    public static boolean isLightOsGaussianLevel() {
        int i = DEBUG_LEVEL;
        return i != -1 ? i == 3 : ANIM_LEVEL == 3;
    }

    public static boolean isLowGaussianLevel(Context context, boolean z) {
        int i;
        int i2 = DEBUG_LEVEL;
        if (i2 != -1) {
            if (i2 < 3) {
                return false;
            }
        } else if (!z || (i = PERSIST_SYS_OPLUS_ANIM_LEVEL) == -1) {
            int i3 = ANIM_LEVEL;
            if (i3 != -1) {
                if (i3 < 3) {
                    return false;
                }
            } else if (OplusPlatformLevelUtils.getInstance(context).getPlatformGaussianLevel() != 1) {
                return false;
            }
        } else if (i < 3) {
            return false;
        }
        return true;
    }

    public static boolean isMiddleGaussianLevel(Context context) {
        int i = DEBUG_LEVEL;
        if (i != -1) {
            return i == 2;
        }
        int i2 = ANIM_LEVEL;
        return i2 != -1 ? i2 == 2 : OplusPlatformLevelUtils.getInstance(context).getPlatformGaussianLevel() == 2;
    }

    public static boolean isMiddleOrHighAnimLevel(Context context, boolean z) {
        int i;
        int i2 = DEBUG_LEVEL;
        if (i2 != -1) {
            return i2 <= 2;
        }
        if (z && (i = PERSIST_SYS_OPLUS_ANIM_LEVEL) != -1) {
            return i <= 2;
        }
        int i3 = ANIM_LEVEL;
        return i3 != -1 ? i3 <= 2 : OplusPlatformLevelUtils.getInstance(context).getPlatformGaussianLevel() >= 2;
    }

    public static boolean isWallpaperBlurDisable() {
        NotificationFeatureOption.INSTANCE.getClass();
        return NotificationFeatureOption.isWallpaperBlurDisabled;
    }

    public static int getAnimLevel() {
        return getAnimLevel(false);
    }
}
