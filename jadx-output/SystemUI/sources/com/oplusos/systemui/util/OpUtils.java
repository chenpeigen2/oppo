package com.oplusos.systemui.util;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.OplusPackageManager;
import android.content.res.Configuration;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OpUtils {
    public static int sAccentColor;
    public static Context sContext;
    public static String sOpFacelockPackageName;
    public static int sOplusScreenResolution;
    public static OplusPackageManager sOpm;
    public static int sSubAccentColor;
    public static final List PACKAGE_LISTENERS = new CopyOnWriteArrayList();
    public static boolean sIsClosedSuperFirewall = false;
    public static AnonymousClass1 sPkgReceiver = null;
    public static final Object RECEIVER_REGISTRATION_LOCK = new Object();
    public static volatile boolean sPkgReceiverRegistered = false;
    public static boolean sEditTileBefore = false;
    public static boolean sIsRunningTest = false;
    public static long sLastSetThemeTime = -1;
    public static boolean sIsOpFacelockAppExist = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.util.OpUtils$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if ("android.intent.action.PACKAGE_ADDED".equals(action)) {
                    OpUtils.updateCfwDirect();
                    if (OpUtils.sIsClosedSuperFirewall) {
                        OpUtils.sIsRunningTest = true;
                    }
                } else if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                    OpUtils.updateCfwDirect();
                    if (OpUtils.sIsRunningTest && !OpUtils.sIsClosedSuperFirewall) {
                        OpUtils.sIsRunningTest = false;
                    }
                }
                Iterator it = ((CopyOnWriteArrayList) OpUtils.PACKAGE_LISTENERS).iterator();
                while (it.hasNext()) {
                    BroadcastReceiver broadcastReceiver = (BroadcastReceiver) it.next();
                    if (broadcastReceiver != null) {
                        broadcastReceiver.onReceive(context, intent);
                    }
                }
            } catch (Exception e) {
                Log.w("OpUtils", "sPkgReceiver error", e);
            }
        }
    }

    public static void addListener(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            List list = PACKAGE_LISTENERS;
            if (((CopyOnWriteArrayList) list).contains(broadcastReceiver)) {
                return;
            }
            ((CopyOnWriteArrayList) list).add(broadcastReceiver);
            Log.i("OpUtils", "OpUtils: add pkg broadcast receiver, total: " + ((CopyOnWriteArrayList) list).size());
        }
    }

    public static int getDarkThemeAccentColor(Context context) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.uiMode = 32;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context.createConfigurationContext(configuration), R.style.Theme_SystemUI);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        return OplusContextUtil.getAttrColor(contextThemeWrapper, R.attr.couiColorPrimary);
    }

    public static boolean getIsEditTileBefore() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            return sEditTileBefore;
        }
        return true;
    }

    public static int getThemeAccentColor(Context context, boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - sLastSetThemeTime < 200) {
            return z ? sAccentColor : sSubAccentColor;
        }
        COUIThemeOverlay.getInstance().getClass();
        if (COUIThemeOverlay.isRejectTheme(context)) {
            Log.w("OpUtils", "getThemeAccentColor isRejectTheme");
            return z ? sAccentColor : sSubAccentColor;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_SystemUI);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        int attrColor = OplusContextUtil.getAttrColor(contextThemeWrapper, R.attr.couiColorPrimary);
        if (sAccentColor != attrColor || sSubAccentColor != attrColor) {
            Log.d("OpUtils", "getThemeAccentColor: color=0x" + Integer.toHexString(sAccentColor) + "->0x" + Integer.toHexString(attrColor) + ", subColor=0x" + Integer.toHexString(sSubAccentColor) + "->0x" + Integer.toHexString(attrColor) + ", now=" + jUptimeMillis + ", lastSet=" + sLastSetThemeTime);
            ContentResolver contentResolver = context.getContentResolver();
            StringBuilder sb = new StringBuilder("#");
            sb.append(Integer.toHexString(attrColor));
            Settings.Secure.putStringForUser(contentResolver, "sysui_type_accent_color", sb.toString(), KeyguardUpdateMonitor.getCurrentUser());
        }
        sAccentColor = attrColor;
        sSubAccentColor = attrColor;
        sLastSetThemeTime = jUptimeMillis;
        return attrColor;
    }

    public static void initOpFaceUnlock(Context context) {
        if (!TextUtils.isEmpty(sOpFacelockPackageName) || context == null) {
            return;
        }
        String str = "com." + SystemProperties.get("ro.product.vendor.brand", "").toLowerCase() + ".faceunlock";
        sOpFacelockPackageName = str;
        sIsOpFacelockAppExist = AppInfoUtil.isPackageInstalled(context, str);
        Log.i("OpUtils", "initOpFaceUnlock, sIsOpFacelockAppExist:" + sIsOpFacelockAppExist + ", facePackageName: " + sOpFacelockPackageName);
    }

    public static boolean isGoogleDarkTheme(Context context) {
        return (context.getResources().getConfiguration().uiMode & 32) != 0;
    }

    public static boolean isPacManVersion() {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return FlavorTwoFeatureOption.sIsSupportPacMan;
    }

    public static boolean isUseOpFacelock() {
        if (!sIsOpFacelockAppExist) {
            return false;
        }
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return FlavorTwoFeatureOption.isFlavorTwoDevice();
    }

    public static void updateCfwDirect() {
        boolean z = sIsClosedSuperFirewall;
        OplusPackageManager oplusPackageManager = sOpm;
        if (oplusPackageManager == null) {
            Log.e("OpUtils", "mOpm null");
            return;
        }
        boolean zIsClosedSuperFirewall = oplusPackageManager.isClosedSuperFirewall();
        sIsClosedSuperFirewall = zIsClosedSuperFirewall;
        if (z != zIsClosedSuperFirewall) {
            Log.i("OpUtils", "updateCfwDirect, sIsClosedSuperFirewall:" + sIsClosedSuperFirewall);
        }
    }

    public static int updateResolution() {
        Context context = sContext;
        if (context == null) {
            Log.e("OpUtils", "sContext is null in updateResolution");
            return -1;
        }
        int i = context.getResources().getDisplayMetrics().widthPixels;
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "checkResolutionChanged, tempRate = ", ", mOplusScreenResolution = ");
        sbM.append(sOplusScreenResolution);
        Log.i("OpUtils", sbM.toString());
        if (i == 1440) {
            sOplusScreenResolution = 1440;
        } else if (i == 1080) {
            sOplusScreenResolution = OneHandedConstant.DEFAULT_SCREEN_WIDTH;
        } else {
            sOplusScreenResolution = -1;
        }
        return sOplusScreenResolution;
    }
}
