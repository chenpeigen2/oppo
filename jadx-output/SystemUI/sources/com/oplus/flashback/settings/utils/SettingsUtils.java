package com.oplus.flashback.settings.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.OplusBaseConfiguration;
import android.provider.Settings;
import android.text.TextUtils;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.util.OplusTypeCastingHelper;
import java.util.List;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SettingsUtils {
    public static Boolean sIsAodSupported;
    public static Boolean sIsFoldDevice;
    public static Boolean sIsRamlessAodSupported;
    public static Boolean sIsTabletDevice;

    public static String byte2HexFormatted(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return "";
        }
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length * 2);
        for (int i = 0; i < length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            if (!TextUtils.isEmpty(hexString)) {
                int length2 = hexString.length();
                if (length2 == 1) {
                    hexString = "0".concat(hexString);
                }
                if (length2 > 2) {
                    hexString = hexString.substring(length2 - 2, length2);
                }
                sb.append(hexString.toUpperCase(Locale.US));
                if (i < length - 1) {
                    sb.append(':');
                }
            }
        }
        return sb.toString();
    }

    public static String getAppName(int i, Context context) {
        String str;
        int iIndexOf;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
            str = "";
        } else {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == i) {
                    str = runningAppProcessInfo.processName;
                    break;
                }
            }
            str = "";
        }
        return (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) == -1) ? str : str.substring(0, iIndexOf);
    }

    public static boolean getMetaDataFromApp(Context context, String str) {
        ApplicationInfo applicationInfo;
        boolean z = false;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(str, 128)) != null) {
                z = applicationInfo.metaData.getBoolean("advice_combine");
            }
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("getMetaDataFromApp get an Exception: "), "SettingsUtils");
        }
        LogUtils.d("SettingsUtils", "getMetaDataFromApp packageName: " + str + " metaData: advice_combine result: " + z);
        return z;
    }

    public static int getToggleState(Context context, String str) {
        str.getClass();
        switch (str) {
        }
        return Settings.Secure.getInt(context.getContentResolver(), str, 1);
    }

    public static boolean hasOplusFeature(String str) {
        boolean zHasFeature = OplusFeatureConfigManager.getInstance().hasFeature(str);
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d("SettingsUtils", "hasOplusFeature " + str + " " + zHasFeature);
        }
        return zHasFeature;
    }

    public static boolean isDefaultTheme() {
        long j;
        try {
            j = ((OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, ActivityManager.getService().getConfiguration())).mOplusExtraConfiguration.mThemeChangedFlags;
        } catch (Exception unused) {
            j = 0;
        }
        return j == 0;
    }

    public static boolean isFoldDevice() {
        if (sIsFoldDevice == null) {
            sIsFoldDevice = Boolean.valueOf(hasOplusFeature("oplus.hardware.type.fold") && !hasOplusFeature("oplus.software.fold_remap_display_disabled"));
        }
        return sIsFoldDevice.booleanValue();
    }

    public static boolean isFoldExpandMode(Context context) {
        return 1 == Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1);
    }

    public static boolean isTabletDevice() {
        if (sIsTabletDevice == null) {
            sIsTabletDevice = Boolean.valueOf(hasOplusFeature(FantasyWindowDBConstants.FEATURE_TABLET));
        }
        return sIsTabletDevice.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isValidCaller(android.content.Context r13, java.lang.String r14) throws java.security.NoSuchAlgorithmException, android.content.pm.PackageManager.NameNotFoundException, java.security.cert.CertificateException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.settings.utils.SettingsUtils.isValidCaller(android.content.Context, java.lang.String):boolean");
    }
}
