package com.oplus.charge.util;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.SystemProperties;
import android.view.WindowManagerGlobal;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ChargeUtil {
    public static int mCurrentUser;
    public static boolean mHasVoocFrame;
    public static boolean mIsChargeProtectionStatus;
    public static boolean mIsFoldDevice;
    public static boolean mIsHighFramePlatform;
    public static boolean mIsTablet;
    public static boolean mIsUseFrameCharge;
    public static Typeface mTypeface;
    public static Interpolator pathInterpolator;
    public static int sInitialDisplayDensity;
    public static int sInitialSimpleModeDisplayDensity;
    public static boolean sIsShowing;
    public static boolean sIsSubDisplayShow;
    public static final Map sTypefaceMap = new HashMap();

    public static Interpolator getChargeInterpolator() {
        if (pathInterpolator == null) {
            pathInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        }
        return pathInterpolator;
    }

    public static int getCurrentUser() {
        return mCurrentUser;
    }

    public static int getInitialDisplayDensity() throws NumberFormatException {
        int i;
        int i2;
        try {
            int i3 = Integer.parseInt(SystemProperties.get("persist.sys.display.density", "0"));
            ChargeLogUtil.normal("getInitialDisplayDensity persist.sys.display.density density=" + i3 + ", sInitialDisplayDensity:" + sInitialDisplayDensity);
            if (i3 == 0 && (i2 = sInitialDisplayDensity) > 0) {
                return i2;
            }
            if (mIsFoldDevice && i3 == 0 && (i = sInitialDisplayDensity) > 0) {
                return i;
            }
            if (i3 != 0) {
                return i3;
            }
            int initialDisplayDensity = WindowManagerGlobal.getWindowManagerService().getInitialDisplayDensity(0);
            sInitialDisplayDensity = initialDisplayDensity;
            ChargeLogUtil.normal("fail to read this property, get density form windowManagerService : " + initialDisplayDensity);
            return initialDisplayDensity;
        } catch (Exception e) {
            ChargeLogUtil.warning("ChargeUtil", "fail to getInitialDisplayDensity, e " + e);
            return ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP;
        }
    }

    public static boolean getIsHighFramePlatform() {
        return mIsHighFramePlatform;
    }

    public static boolean getIsUseFrameCharge() {
        return mIsUseFrameCharge;
    }

    public static Typeface getSansTypeFace(Context context) {
        Typeface typeface = mTypeface;
        if (typeface != null) {
            return typeface;
        }
        try {
            mTypeface = new Typeface.Builder(context.getAssets(), "OPPOSans4.0Charge.ttf").build();
        } catch (Exception unused) {
            mTypeface = Typeface.DEFAULT;
        }
        return mTypeface;
    }

    public static Typeface getSansTypefaceWithWeight(Context context, String str) {
        Map map = sTypefaceMap;
        Typeface typeface = (Typeface) map.get(str);
        if (typeface != null) {
            ChargeLogUtil.i("ChargeUtil", "getSansTypefaceWithWeight exist " + str);
            return typeface;
        }
        Typeface sansTypeFace = getSansTypeFace(context);
        Paint paint = new Paint();
        paint.setTypeface(sansTypeFace);
        paint.setFontVariationSettings(str);
        ChargeLogUtil.i("ChargeUtil", "create getSansTypefaceWithWeight " + str);
        Typeface typeface2 = paint.getTypeface();
        map.put(str, typeface2);
        return typeface2;
    }

    public static boolean getTablet() {
        return mIsTablet;
    }

    public static boolean isFloatEqual(float f, float f2) {
        return Math.abs(f - f2) <= 0.001f;
    }

    public static boolean isSuperVoocCharge(int i) {
        return i == 3;
    }

    public static boolean isWirelessVoocCharge(int i, boolean z) {
        return z && isSuperVoocCharge(i);
    }

    public static void setChargeProtectionStatus(boolean z) {
        mIsChargeProtectionStatus = z;
    }

    public static void setFoldDevice(boolean z) {
        mIsFoldDevice = z;
    }

    public static void setHasVoocFrame(boolean z) {
        mHasVoocFrame = z;
    }

    public static void setIsHighFramePlatform(boolean z) {
        mIsHighFramePlatform = z;
    }

    public static void setKeyguardShowing(boolean z) {
        ChargeLogUtil.normal("isKeyguardShowing : " + z);
        sIsShowing = z;
    }

    public static void setSubDisplayShow(boolean z) {
        sIsSubDisplayShow = z;
    }

    public static void setTablet(boolean z) {
        ChargeLogUtil.normal("isTablet : " + z);
        mIsTablet = z;
    }

    public static void setUseFrameCharge(boolean z) {
        mIsUseFrameCharge = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Context updateDisplayConfiguration(android.content.Context r4) throws java.lang.NumberFormatException {
        /*
            getInitialDisplayDensity()
            int r0 = com.oplus.charge.util.ChargeUtil.sInitialDisplayDensity
            if (r0 <= 0) goto L4d
            android.content.ContentResolver r0 = r4.getContentResolver()     // Catch: java.lang.Exception -> L39
            java.lang.String r1 = "simple_mode_enabled"
            int r2 = getCurrentUser()     // Catch: java.lang.Exception -> L39
            r3 = 0
            int r0 = android.provider.Settings.Secure.getIntForUser(r0, r1, r3, r2)     // Catch: java.lang.Exception -> L39
            r1 = 1
            if (r0 != r1) goto L4d
            int r0 = getInitialDisplayDensity()
            float r0 = (float) r0
            r1 = 1067450368(0x3fa00000, float:1.25)
            float r0 = r0 * r1
            int r0 = (int) r0
            com.oplus.charge.util.ChargeUtil.sInitialSimpleModeDisplayDensity = r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[SimpleMode] isSimpleMode - update density to "
            r1.<init>(r2)
            int r2 = com.oplus.charge.util.ChargeUtil.sInitialSimpleModeDisplayDensity
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.oplus.charge.util.ChargeLogUtil.normal(r1)
            goto L53
        L39:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isSimpleMode exception: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "ChargeUtil"
            com.oplus.charge.util.ChargeLogUtil.warning(r1, r0)
        L4d:
            int r0 = getInitialDisplayDensity()
            com.oplus.charge.util.ChargeUtil.sInitialDisplayDensity = r0
        L53:
            android.content.res.Configuration r1 = new android.content.res.Configuration
            android.content.res.Resources r2 = r4.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            r1.<init>(r2)
            r1.densityDpi = r0
            android.content.Context r4 = r4.createConfigurationContext(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.util.ChargeUtil.updateDisplayConfiguration(android.content.Context):android.content.Context");
    }
}
