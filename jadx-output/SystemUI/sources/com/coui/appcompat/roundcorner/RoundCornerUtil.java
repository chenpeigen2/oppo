package com.coui.appcompat.roundcorner;

import android.content.Context;
import android.util.SparseIntArray;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RoundCornerUtil {
    public static Integer sAnimLevel;
    public static Float sDefaultWeight;
    public static Boolean sIsSmoothOn;
    public static SparseIntArray sRadiusMapping;
    public static Integer sSdkVersion;
    public static Integer sUpgradeAnimLevel;

    public static int getRoundCornerForOS17(float f, Context context) {
        int iRound = Math.round(f);
        if (sRadiusMapping == null) {
            SparseIntArray sparseIntArray = new SparseIntArray();
            sRadiusMapping = sparseIntArray;
            sparseIntArray.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXS, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_xs_radius_large_16_1));
            sRadiusMapping.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerS, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_s_radius_large_16_1));
            sRadiusMapping.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerM, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_m_radius_large_16_1));
            sRadiusMapping.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerL, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_l_radius_large_16_1));
            sRadiusMapping.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXL, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_xl_radius_large_16_1));
            sRadiusMapping.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXL, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_xxl_radius_large_16_1));
            sRadiusMapping.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXL, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_xxxl_radius_large_16_1));
            sRadiusMapping.put(COUIContextUtil.getAttrDimens(R.attr.couiRoundCornerXXXXL, context), context.getResources().getDimensionPixelSize(R.dimen.coui_round_corner_xxxxl_radius_large_16_1));
        }
        return sRadiusMapping.get(iRound, iRound);
    }

    public static int getSmoothStyleType() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        if (COUIVersionUtil.checkOPlusViewSubSDK(37, 1) && isSmoothRoundRectOn()) {
            return 1;
        }
        return (COUIVersionUtil.checkOPlusViewSubSDK(33, 34) && isSmoothRoundRectOn()) ? 0 : -1;
    }

    public static int getSystemProp(int i, String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (str2 != null) {
                String strTrim = str2.trim();
                if (!strTrim.isEmpty()) {
                    return Integer.parseInt(strTrim);
                }
            }
        } catch (ClassNotFoundException e) {
            COUILog.e("RoundCornerUtil", "Class not found:" + e);
        } catch (IllegalAccessException e2) {
            COUILog.e("RoundCornerUtil", "Illegal access:" + e2);
        } catch (NoSuchMethodException e3) {
            COUILog.e("RoundCornerUtil", "Method not found:" + e3);
        } catch (NumberFormatException e4) {
            COUILog.e("RoundCornerUtil", "Illegal access:" + e4);
        } catch (InvocationTargetException e5) {
            COUILog.e("RoundCornerUtil", "Invocation target exception:" + e5);
        }
        return i;
    }

    public static boolean isPathSupportSingleCorner() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        if (sSdkVersion.intValue() > 34) {
            return true;
        }
        return sSdkVersion.intValue() == 34 && COUIVersionUtil.getSDKSubVersion() >= 12;
    }

    public static boolean isSmoothRoundRectOn() {
        Boolean bool = sIsSmoothOn;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (isVersionSupport()) {
            if (sAnimLevel == null) {
                sAnimLevel = Integer.valueOf(getSystemProp(3, "persist.sys.oplus.anim_level"));
            }
            if (sUpgradeAnimLevel == null) {
                sUpgradeAnimLevel = Integer.valueOf(getSystemProp(3, "persist.sys.oplus.upgrade_anim_level"));
            }
            if (sDefaultWeight == null) {
                sDefaultWeight = Float.valueOf(getSystemProp(170, "persist.sys.oplus.default_smooth_weight") / 100.0f);
            }
            sIsSmoothOn = Boolean.valueOf((sAnimLevel.intValue() < 3 || sUpgradeAnimLevel.intValue() < 3) && sDefaultWeight.floatValue() != 2.0f);
        } else {
            sIsSmoothOn = Boolean.FALSE;
        }
        return sIsSmoothOn.booleanValue();
    }

    public static boolean isSupportRoundCornerWhenBlur() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        if (sSdkVersion.intValue() > 34) {
            return true;
        }
        return sSdkVersion.intValue() == 34 && COUIVersionUtil.getSDKSubVersion() >= 10;
    }

    public static boolean isVersionSupport() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        return sSdkVersion.intValue() >= 34;
    }

    public static boolean supportSRCCompatibleBlur(boolean z) {
        if (isVersionSupport()) {
            return !z || isSupportRoundCornerWhenBlur();
        }
        return false;
    }
}
